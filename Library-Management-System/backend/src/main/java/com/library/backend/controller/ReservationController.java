
package com.library.backend.controller;

import com.library.backend.Reservation;
import com.library.backend.Book;
import com.library.backend.Member;
import com.library.backend.repository.ReservationRepository;
import com.library.backend.repository.BookRepository;
import com.library.backend.repository.MemberRepository;
import com.library.backend.repository.BorrowingRepository;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.List;
import com.library.backend.service.ReservationService;

import org.springframework.security.core.Authentication;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/reservations")
@CrossOrigin(origins = "http://localhost:5173")
public class ReservationController {

    private final ReservationRepository reservationRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final BorrowingRepository borrowingRepository;
    private final ReservationService reservationService;

    public ReservationController(
            ReservationRepository reservationRepository,
            BookRepository bookRepository,
            MemberRepository memberRepository,
            BorrowingRepository borrowingRepository,
            ReservationService reservationService) {

        this.reservationRepository = reservationRepository;
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.borrowingRepository = borrowingRepository;
        this.reservationService = reservationService;
    }

    // Get all reservations
    @GetMapping
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    // Create a reservation
    @PostMapping
    public ResponseEntity<?> createReservation(
            @RequestParam Long bookId,
            @RequestParam Long memberId) {

        Book book = bookRepository.findById(bookId).orElse(null);
        Member member = memberRepository.findById(memberId).orElse(null);

        if (book == null) {
            return ResponseEntity.badRequest().body("Book not found");
        }

        if (member == null) {
            return ResponseEntity.badRequest().body("Member not found");
        }

        if (reservationService.hasActiveBorrowing(bookId, memberId)) {
            return ResponseEntity.badRequest()
                    .body("You have already borrowed this book. Return it before reserving it again.");
        }

        long borrowedCount =
                borrowingRepository.countByBook_IdAndStatus(bookId, "BORROWED");

        List<Reservation> availableReservations =
                reservationRepository
                        .findByBook_IdAndStatusOrderByReservationDateAscIdAsc(
                                bookId, "AVAILABLE");

        long allocatedCount = borrowedCount + availableReservations.size();

        if (allocatedCount < book.getQuantity()) {
            return ResponseEntity.badRequest()
                    .body("Book is available. You can borrow it instead of reserving.");
        }

        boolean alreadyReserved = reservationRepository
                .existsByBook_IdAndMember_IdAndStatusIn(
                        bookId,
                        memberId,
                        List.of("PENDING", "AVAILABLE")
                );

        if (alreadyReserved) {
            return ResponseEntity.badRequest()
                    .body("You already have a pending reservation for this book.");
        }

        Reservation reservation = new Reservation(
                book, member, LocalDate.now(), "PENDING");

        return ResponseEntity.ok(reservationRepository.save(reservation));
    }

    // Cancel a reservation
    @PutMapping("/cancel/{id}")
    public ResponseEntity<?> cancelReservation(@PathVariable Long id) {

        Reservation reservation = reservationRepository.findById(id).orElse(null);

        if (reservation == null) {
            return ResponseEntity.badRequest().body("Reservation not found");
        }

        if ("CANCELLED".equals(reservation.getStatus())) {
            return ResponseEntity.badRequest().body("Reservation already cancelled");
        }

        if ("FULFILLED".equals(reservation.getStatus())) {
            return ResponseEntity.badRequest().body("Reservation already fulfilled");
        }

        boolean wasAvailable = "AVAILABLE".equals(reservation.getStatus());

        Long bookId = reservation.getBook().getId();

        reservation.setStatus("CANCELLED");
        reservationRepository.save(reservation);

        if (wasAvailable) {
            reservationService.makeNextReservationAvailable(bookId);
        }

        return ResponseEntity.ok("Reservation cancelled successfully");
    }

    // Get reservations of the logged-in student or faculty
    @GetMapping("/student/my-reservations")
    public List<Reservation> getMyReservations(
            Authentication authentication) {

        if (authentication == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Please login first"
            );
        }

        String email = authentication.getName();

        Member member = memberRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Member record not found"
                ));

        return reservationRepository.findByMember_Id(member.getId());
    }

    @PostMapping("/student")
    public ResponseEntity<?> createStudentReservation(
            @RequestParam Long bookId,
            Authentication authentication) {

        if (authentication == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Please login first"
            );
        }

        String email = authentication.getName();

        Member member = memberRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Member record not found"
                ));

        return createReservation(bookId, member.getId());
    }

    // Cancel reservation belonging to the logged-in student or faculty
    @PutMapping("/student/cancel/{id}")
    public ResponseEntity<?> cancelStudentReservation(
            @PathVariable Long id,
            Authentication authentication) {

        if (authentication == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Please login first"
            );
        }

        String email = authentication.getName();

        Member member = memberRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Member record not found"
                ));

        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Reservation not found"
                ));

        if (!reservation.getMember().getId().equals(member.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You cannot cancel another member's reservation"
            );
        }

        if ("CANCELLED".equals(reservation.getStatus())) {
            return ResponseEntity.badRequest().body("Reservation already cancelled");
        }

        if ("FULFILLED".equals(reservation.getStatus())) {
            return ResponseEntity.badRequest().body("Reservation already fulfilled");
        }

        boolean wasAvailable = "AVAILABLE".equals(reservation.getStatus());

        Long bookId = reservation.getBook().getId();

        reservation.setStatus("CANCELLED");
        reservationRepository.save(reservation);

        if (wasAvailable) {
            reservationService.makeNextReservationAvailable(bookId);
        }

        return ResponseEntity.ok("Reservation cancelled successfully");
    }
}