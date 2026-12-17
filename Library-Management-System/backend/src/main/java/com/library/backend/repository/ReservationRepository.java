
package com.library.backend.repository;

import com.library.backend.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    boolean existsByBook_IdAndMember_IdAndStatusIn(
            Long bookId,
            Long memberId,
            List<String> statuses
    );
    List<Reservation> findByBook_IdAndStatusOrderByReservationDateAscIdAsc(
            Long bookId,
            String status
    );
    Optional<Reservation> findByBook_IdAndMember_IdAndStatus(
            Long bookId,
            Long memberId,
            String status
    );

    List<Reservation> findByMember_Id(Long memberId);

}
