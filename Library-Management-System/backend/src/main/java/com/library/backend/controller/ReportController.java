package com.library.backend.controller;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.Map;
import java.util.HashMap;
import com.library.backend.Borrowing;
import java.time.LocalDate;
import java.util.List;
import com.library.backend.Book;
import java.util.ArrayList;
import java.util.Comparator;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.library.backend.repository.BookRepository;
import com.library.backend.repository.MemberRepository;
import com.library.backend.repository.BorrowingRepository;
import com.library.backend.repository.FineRepository;
import com.library.backend.Fine;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "http://localhost:5173")
public class ReportController {
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final BorrowingRepository borrowingRepository;
    private final FineRepository fineRepository;

    public ReportController(
            BookRepository bookRepository,
            MemberRepository memberRepository,
            BorrowingRepository borrowingRepository,
            FineRepository fineRepository) {

        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.borrowingRepository = borrowingRepository;
        this.fineRepository = fineRepository;
    }
    @GetMapping("/summary")
    public Map<String, Long> getLibrarySummary() {

        long totalBooks = bookRepository.count();
        long totalMembers = memberRepository.count();
        long totalBorrowings = borrowingRepository.count();

        Map<String, Long> summary = new HashMap<>();

        summary.put("totalBooks", totalBooks);
        summary.put("totalMembers", totalMembers);
        summary.put("totalBorrowings", totalBorrowings);

        return summary;
    }

    @GetMapping("/overdue")
    public List<Borrowing> getOverdueBooks() {

        return borrowingRepository.findByStatusAndDueDateBefore(
                "BORROWED",
                LocalDate.now()
        );
    }

    @GetMapping("/fines-collected")
    public Map<String, Double> getTotalFinesCollected() {

        List<Fine> paidFines = fineRepository.findByStatus("PAID");
        double totalAmount = 0;
        for (Fine fine : paidFines) {
            totalAmount = totalAmount + fine.getAmount();
        }

        Map<String, Double> result = new HashMap<>();
        result.put("totalFinesCollected", totalAmount);
        return result;
    }

    @GetMapping("/pending-fines")
    public Map<String, Double> getPendingFines() {

        List<Fine> pendingFines = fineRepository.findByStatus("PENDING");
        double totalAmount = 0;
        for (Fine fine : pendingFines) {
            totalAmount = totalAmount + fine.getAmount();
        }

        Map<String, Double> result = new HashMap<>();
        result.put("totalPendingFines", totalAmount);
        return result;
    }

    @GetMapping("/most-borrowed")
    public List<Map<String, Object>> getMostBorrowedBooks() {

        List<Book> books = bookRepository.findAll();

        List<Map<String, Object>> result = new ArrayList<>();

        for (Book book : books) {

            long borrowingCount = borrowingRepository.countByBook_Id(book.getId());

            Map<String, Object> bookReport = new HashMap<>();

            bookReport.put("bookId", book.getId());
            bookReport.put("title", book.getTitle());
            bookReport.put("author", book.getAuthor());
            bookReport.put("borrowingCount", borrowingCount);

            result.add(bookReport);
        }

        result.sort((a, b) ->
                Long.compare(
                        (Long) b.get("borrowingCount"),
                        (Long) a.get("borrowingCount")
                )
        );
        return result;
    }
}