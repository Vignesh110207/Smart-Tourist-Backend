package com.tourist.smart_tour_backend.service;

import com.tourist.smart_tour_backend.dto.BookingDTO;
import com.tourist.smart_tour_backend.entity.*;
import com.tourist.smart_tour_backend.exception.BadRequestException;
import com.tourist.smart_tour_backend.exception.ResourceNotFoundException;
import com.tourist.smart_tour_backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.UUID;

@Service
public class BookingService {

    @Autowired private BookingRepository bookingRepository;
    @Autowired private TourPackageRepository packageRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private GuideRepository guideRepository;

    @Transactional
    public BookingDTO.Response create(BookingDTO.Request request, String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        TourPackage pkg = packageRepository.findById(request.getPackageId())
                .orElseThrow(() -> new ResourceNotFoundException("Package not found"));

        if (pkg.getAvailableSlots() < request.getNumberOfPersons()) {
            throw new BadRequestException("Not enough available slots");
        }

        Guide guide = null;
        if (request.getGuideId() != null) {
            guide = guideRepository.findById(request.getGuideId())
                    .orElseThrow(() -> new ResourceNotFoundException("Guide not found"));
        }

        BigDecimal totalAmount = pkg.getPrice().multiply(BigDecimal.valueOf(request.getNumberOfPersons()));

        Booking booking = Booking.builder()
                .bookingReference(generateBookingRef())
                .user(user)
                .tourPackage(pkg)
                .guide(guide)
                .tourDate(request.getTourDate())
                .numberOfPersons(request.getNumberOfPersons())
                .totalAmount(totalAmount)
                .status(Booking.BookingStatus.PENDING)
                .paymentStatus(Booking.PaymentStatus.PENDING)
                .specialRequests(request.getSpecialRequests())
                .build();

        pkg.setAvailableSlots(pkg.getAvailableSlots() - request.getNumberOfPersons());
        packageRepository.save(pkg);

        return toResponse(bookingRepository.save(booking));
    }

    public Page<BookingDTO.Response> getUserBookings(String userEmail, Pageable pageable) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return bookingRepository.findByUserId(user.getId(), pageable).map(this::toResponse);
    }

    public Page<BookingDTO.Response> getAllBookings(Pageable pageable) {
        return bookingRepository.findAll(pageable).map(this::toResponse);
    }

    public BookingDTO.Response getById(Long id) {
        return toResponse(bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found")));
    }

    @Transactional
    public BookingDTO.Response updateStatus(Long id, Booking.BookingStatus status) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
        booking.setStatus(status);
        if (status == Booking.BookingStatus.CONFIRMED) {
            booking.setPaymentStatus(Booking.PaymentStatus.PAID);
        }
        return toResponse(bookingRepository.save(booking));
    }

    @Transactional
    public BookingDTO.Response cancelBooking(Long id, String userEmail) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

        if (!booking.getUser().getEmail().equals(userEmail)) {
            throw new BadRequestException("Unauthorized to cancel this booking");
        }

        if (booking.getStatus() == Booking.BookingStatus.COMPLETED) {
            throw new BadRequestException("Cannot cancel a completed booking");
        }

        TourPackage pkg = booking.getTourPackage();
        pkg.setAvailableSlots(pkg.getAvailableSlots() + booking.getNumberOfPersons());
        packageRepository.save(pkg);

        booking.setStatus(Booking.BookingStatus.CANCELLED);
        if (booking.getPaymentStatus() == Booking.PaymentStatus.PAID) {
            booking.setPaymentStatus(Booking.PaymentStatus.REFUNDED);
        }
        return toResponse(bookingRepository.save(booking));
    }

    private String generateBookingRef() {
        return "BK" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private BookingDTO.Response toResponse(Booking b) {
        BookingDTO.Response r = new BookingDTO.Response();
        r.setId(b.getId());
        r.setBookingReference(b.getBookingReference());
        r.setTourDate(b.getTourDate());
        r.setNumberOfPersons(b.getNumberOfPersons());
        r.setTotalAmount(b.getTotalAmount());
        r.setStatus(b.getStatus());
        r.setPaymentStatus(b.getPaymentStatus());
        r.setSpecialRequests(b.getSpecialRequests());
        r.setCreatedAt(b.getCreatedAt());
        if (b.getUser() != null) { r.setUserId(b.getUser().getId()); r.setUserName(b.getUser().getName()); }
        if (b.getTourPackage() != null) { r.setPackageId(b.getTourPackage().getId()); r.setPackageTitle(b.getTourPackage().getTitle()); }
        if (b.getGuide() != null) { r.setGuideId(b.getGuide().getId()); r.setGuideName(b.getGuide().getName()); }
        return r;
    }
}
