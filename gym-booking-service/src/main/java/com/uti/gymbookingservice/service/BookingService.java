package com.uti.gymbookingservice.service;

import com.uti.gymbookingservice.dto.*;

import java.util.List;

public interface BookingService {
    BookingResponseDto createBooking(BookingRequestDto request, String memberUsername);

    List<BookingResponseDto> getBookingsByMember(String memberUsername);

    List<BookingResponseDto> getBookingsByTrainer(String trainerUsername);

    BookingResponseDto attendBooking(Long bookingId);

    List<BookingResponseDto> getAllBookings();

    void deleteBooking(Long bookingId);
}
