
package com.library.backend.repository;

import com.library.backend.Borrowing;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BorrowingRepository extends JpaRepository<Borrowing, Long> {
    long countByBook_IdAndStatus(Long bookId, String status);

    boolean existsByBook_IdAndMember_IdAndStatus(
            Long bookId,
            Long memberId,
            String status
    );

    long countByMember_IdAndStatus(Long memberId, String status);
}
