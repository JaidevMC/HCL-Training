
package com.library.backend.controller;

import com.library.backend.Borrowing;
import com.library.backend.repository.BorrowingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.library.backend.Book;
import com.library.backend.Member;
import com.library.backend.repository.BookRepository;
import com.library.backend.repository.MemberRepository;

import org.springframework.security.core.Authentication;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.Optional;

import java.util.List;
import com.library.backend.service.ReservationService;
import com.library.backend.service.FineService;
import org.springframework.beans.factory.annotation.Value;

@RestController
@RequestMapping("/api/borrowings")
@CrossOrigin(origins = "http://localhost:5173")
public class BorrowingController {

    @Autowired
    private BorrowingRepository borrowingRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private ReservationService reservationService;

    @Autowired
    private FineService fineService;

    @Value("${library.borrowing-limit.student}")
    private int studentBorrowingLimit;

    @Value("${library.borrowing-limit.faculty}")
    private int facultyBorrowingLimit;

    // Get all borrowing records
    @GetMapping
    public List<Borrowing> getAllBorrowings() {
        return borrowingRepository.findAll();
    }

    @PostMapping("/issue")
    public String issueBook(@RequestParam Long bookId,
                            @RequestParam Long memberId) {

        Optional<Book> bookOptional = bookRepository.findById(bookId);
        Optional<Member> memberOptional = memberRepository.findById(memberId);

        if (bookOptional.isEmpty()) {
            return "Book not found";
        }

        if (memberOptional.isEmpty()) {
            return "Member not found";
        }

        Book book = bookOptional.get();
        Member member = memberOptional.get();

        boolean alreadyBorrowed =
                borrowingRepository.existsByBook_IdAndMember_IdAndStatus(
                        bookId, memberId, "BORROWED"
                );

        if (alreadyBorrowed) {
            return "You have already borrowed this book.";
        }

        long currentBorrowedCount =
                borrowingRepository.countByMember_IdAndStatus(
                        memberId, "BORROWED"
                );

        int borrowingLimit;

        if (member.getMembershipType().equalsIgnoreCase("Student")) {
            borrowingLimit = studentBorrowingLimit;
        } else if (member.getMembershipType().equalsIgnoreCase("Faculty")) {
            borrowingLimit = facultyBorrowingLimit;
        } else {
            return "Invalid member type";
        }

        if (currentBorrowedCount >= borrowingLimit) {
            return "Borrowing limit reached. Your limit is "
                    + borrowingLimit + " books.";
        }

        boolean reservedForAnotherMember =
                reservationService.isReservedForAnotherMember(bookId, memberId);

        if (reservedForAnotherMember) {
            return "This book is reserved for another member.";
        }

        long borrowedCount =
                borrowingRepository.countByBook_IdAndStatus(bookId, "BORROWED");

        if (borrowedCount >= book.getQuantity()) {
            return "No copies available";
        }

        Borrowing borrowing = new Borrowing(
                book,
                member,
                LocalDate.now(),
                LocalDate.now().plusDays(14),
                "BORROWED"
        );

        borrowingRepository.save(borrowing);

        reservationService.fulfillReservation(bookId, memberId);

        return "Book issued successfully";
    }

    @PostMapping("/student/issue")
    public String studentIssueBook(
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

        return issueBook(bookId, member.getId());
    }

    @GetMapping("/student/my-borrowings")
    public List<Borrowing> getMyBorrowings(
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

        return borrowingRepository.findByMember_Id(member.getId());
    }


    @PutMapping("/student/return/{id}")
    public String studentReturnBook(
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

        Borrowing borrowing = borrowingRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Borrowing record not found"
                ));

        // Verify that this borrowing belongs to the logged-in member
        if (!borrowing.getMember().getId().equals(member.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You cannot return another member's book"
            );
        }

        if (borrowing.getStatus().equals("RETURNED")) {
            return "Book already returned";
        }

        borrowing.setReturnDate(LocalDate.now());
        borrowing.setStatus("RETURNED");

        borrowingRepository.save(borrowing);

        // Calculate fine if the book is returned late
        fineService.calculateFine(borrowing);

        // Make the next reservation available
        Long bookId = borrowing.getBook().getId();
        reservationService.makeNextReservationAvailable(bookId);

        return "Book returned successfully";
    }

    @PutMapping("/return/{id}")
    public String returnBook(@PathVariable Long id) {

        Optional<Borrowing> borrowingOptional =
                borrowingRepository.findById(id);

        if (borrowingOptional.isEmpty()) {
            return "Borrowing record not found";
        }

        Borrowing borrowing = borrowingOptional.get();

        if (borrowing.getStatus().equals("RETURNED")) {
            return "Book already returned";
        }

        borrowing.setReturnDate(LocalDate.now());
        borrowing.setStatus("RETURNED");

        borrowingRepository.save(borrowing);

        fineService.calculateFine(borrowing);

        Long bookId = borrowing.getBook().getId();
        reservationService.makeNextReservationAvailable(bookId);

        return "Book returned successfully";
    }

}