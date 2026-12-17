
package com.library.backend.repository;

import com.library.backend.Borrowing;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BorrowingRepository extends JpaRepository<Borrowing, Long> {
    long countByBook_IdAndStatus(Long bookId, String status);

    long countByBook_Id(Long bookId);

    boolean existsByBook_IdAndMember_IdAndStatus(
            Long bookId,
            Long memberId,
            String status
    );

    long countByMember_IdAndStatus(Long memberId, String status);

    List<Borrowing> findByStatusAndDueDateBefore(
            String status,
            LocalDate dueDate
    );

    List<Borrowing> findByMember_Id(Long memberId);
    long countByMember_Id(Long memberId);

}
