package com.uti.gymbookingservice.controller;

import com.uti.gymbookingservice.dto.BookingRequestDto;
import com.uti.gymbookingservice.dto.BookingResponseDto;
import com.uti.gymbookingservice.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<BookingResponseDto> createBooking(
            @Valid @RequestBody BookingRequestDto request,
            @AuthenticationPrincipal Jwt jwt) {

        String memberUsername =
                jwt.getClaimAsString("preferred_username");

        BookingResponseDto created =
                bookingService.createBooking(
                        request,
                        memberUsername
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(created);
    }

    @GetMapping("/my-bookings")
    public ResponseEntity<List<BookingResponseDto>> getMyBookings(
            @AuthenticationPrincipal Jwt jwt) {

        String memberUsername =
                jwt.getClaimAsString("preferred_username");

        return ResponseEntity.ok(
                bookingService.getBookingsByMember(
                        memberUsername
                )
        );
    }

    @GetMapping("/my-classes")
    public ResponseEntity<List<BookingResponseDto>> getMyClasses(
            @AuthenticationPrincipal Jwt jwt) {

        String trainerUsername =
                jwt.getClaimAsString("preferred_username");

        return ResponseEntity.ok(
                bookingService.getBookingsByTrainer(
                        trainerUsername
                )
        );
    }

    @PatchMapping("/{id}/attend")
    public ResponseEntity<BookingResponseDto> attendBooking(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                bookingService.attendBooking(id)
        );
    }

    @GetMapping
    public ResponseEntity<List<BookingResponseDto>> getAllBookings() {

        return ResponseEntity.ok(
                bookingService.getAllBookings()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBooking(
            @PathVariable Long id) {

        bookingService.deleteBooking(id);

        return ResponseEntity
                .noContent()
                .build();
    }
}
