package com.uti.gymbookingservice.service.impl;

import com.uti.gymbookingservice.dto.*;
import com.uti.gymbookingservice.model.BookingStatus;
import com.uti.gymbookingservice.model.ClassBooking;
import com.uti.gymbookingservice.repository.BookingRepository;
import com.uti.gymbookingservice.service.BookingService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;

    public BookingServiceImpl(BookingRepository bookingRepository
    ) {
        this.bookingRepository = bookingRepository;
    }

    @Override
    public BookingResponseDto createBooking(
            BookingRequestDto request,
            String memberUsername
    ) {

        ClassBooking booking = ClassBooking.builder()
                .memberUsername(memberUsername)
                .trainerUsername(request.trainerUsername())
                .className(request.className())
                .classDate(request.classDate())
                .status(BookingStatus.RESERVED)
                .build();

        ClassBooking saved = bookingRepository.save(booking);

        return toResponse(saved);
    }

    @Override
    public List<BookingResponseDto> getBookingsByMember(
            String memberUsername
    ) {

        return bookingRepository
                .findByMemberUsername(memberUsername)
                .stream()
                .map(this::toResponse)
                .toList();

    }

    @Override
    public List<BookingResponseDto> getBookingsByTrainer(
            String trainerUsername
    ) {

        return bookingRepository
                .findByTrainerUsername(trainerUsername)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public BookingResponseDto attendBooking(
            Long bookingId
    ) {

        ClassBooking booking =
                bookingRepository.findById(bookingId)
                        .orElseThrow(() ->
                                new NoSuchElementException(
                                        "No existe la reserva con id "
                                                + bookingId));

        if (booking.getStatus() != BookingStatus.RESERVED) {

            throw new IllegalStateException(
                    "Solo las reservas en estado RESERVED pueden cambiar a ATTENDED."
            );

        }

        booking.setStatus(BookingStatus.ATTENDED);

        ClassBooking updated =
                bookingRepository.save(booking);

        return toResponse(updated);
    }

    @Override
    public List<BookingResponseDto> getAllBookings() {

        return bookingRepository
                .findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public void deleteBooking(Long bookingId) {

        if (!bookingRepository.existsById(bookingId)) {

            throw new NoSuchElementException(
                    "No existe la reserva con id "
                            + bookingId
            );

        }

        bookingRepository.deleteById(bookingId);
    }

    private BookingResponseDto toResponse(
            ClassBooking booking
    ) {

        return new BookingResponseDto(

                booking.getId(),
                booking.getMemberUsername(),
                booking.getTrainerUsername(),
                booking.getClassName(),
                booking.getClassDate(),
                booking.getStatus()
        );
    }
}
