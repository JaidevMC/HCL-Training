
package com.library.backend.controller;

import com.library.backend.Borrowing;
import com.library.backend.repository.BorrowingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.library.backend.Book;
import com.library.backend.Member;
import com.library.backend.repository.BookRepository;
import com.library.backend.repository.MemberRepository;

import java.time.LocalDate;
import java.util.Optional;

import java.util.List;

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

        return "Book issued successfully";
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

        return "Book returned successfully";
    }

}