package com.library.backend.service;

import com.library.backend.Reservation;
import com.library.backend.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import com.library.backend.repository.BorrowingRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final BorrowingRepository borrowingRepository;

    public ReservationService(
            ReservationRepository reservationRepository,
            BorrowingRepository borrowingRepository) {

        this.reservationRepository = reservationRepository;
        this.borrowingRepository = borrowingRepository;
    }

    public void makeNextReservationAvailable(Long bookId) {

        List<Reservation> pendingReservations =
                reservationRepository
                        .findByBook_IdAndStatusOrderByReservationDateAscIdAsc(
                                bookId,
                                "PENDING"
                        );

        if (pendingReservations.isEmpty()) {
            return;
        }

        Reservation nextReservation = pendingReservations.get(0);

        nextReservation.setStatus("AVAILABLE");

        reservationRepository.save(nextReservation);
    }

    public void fulfillReservation(Long bookId, Long memberId) {

        Optional<Reservation> reservationOptional =
                reservationRepository.findByBook_IdAndMember_IdAndStatus(
                        bookId, memberId, "AVAILABLE"
                );

        if (reservationOptional.isPresent()) {

            Reservation reservation = reservationOptional.get();

            reservation.setStatus("FULFILLED");

            reservationRepository.save(reservation);
        }
    }
    public boolean isReservedForAnotherMember(Long bookId, Long memberId) {

        List<Reservation> availableReservations =
                reservationRepository
                        .findByBook_IdAndStatusOrderByReservationDateAscIdAsc(
                                bookId, "AVAILABLE"
                        );

        for (Reservation reservation : availableReservations) {

            if (!reservation.getMember().getId().equals(memberId)) {
                return true;
            }
        }

        return false;
    }

    public boolean hasActiveBorrowing(Long bookId, Long memberId) {

        return borrowingRepository.existsByBook_IdAndMember_IdAndStatus(
                bookId,
                memberId,
                "BORROWED"
        );
    }
}