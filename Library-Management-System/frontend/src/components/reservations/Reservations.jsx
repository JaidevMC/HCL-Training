import { useEffect, useState } from "react";
import {
    getReservations,
    createReservation,
    cancelReservation
} from "../../services/reservationService";
import ReservationsView from "./ReservationsView";

import { getBooks } from "../../services/bookService";
import { getMembers } from "../../services/memberService";
import "./Reservations.css";

function Reservations() {

    const [reservations, setReservations] = useState([]);
    const [loading, setLoading] = useState(true);
    const [message, setMessage] = useState("");
    const [books, setBooks] = useState([]);
    const [members, setMembers] = useState([]);

    const [selectedBook, setSelectedBook] = useState("");
    const [selectedMember, setSelectedMember] = useState("");

    const fetchReservations = async () => {
        try {
            const data = await getReservations();
            setReservations(data);
        } catch (error) {
            setMessage(error.message);
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        fetchReservations();

        const fetchFormData = async () => {
            try {
                const booksData = await getBooks();
                const membersData = await getMembers();

                console.log("Books Data:", booksData);
                console.log("Members Data:", membersData);

                setBooks(booksData);
                setMembers(membersData);
            } catch (error) {
                setMessage(error.message);
            }
        };

        fetchFormData();
    }, []);

    const handleCancel = async (id) => {
        const confirmCancel = window.confirm(
            "Are you sure you want to cancel this reservation?"
        );

        if (!confirmCancel) {
            return;
        }

        try {
            await cancelReservation(id);
            setMessage("Reservation cancelled successfully!");
            fetchReservations();
        } catch (error) {
            setMessage(error.message);
        }
    };

    const handleCreateReservation = async () => {
        if (!selectedBook || !selectedMember) {
            setMessage("Please select both a book and a member.");
            return;
        }

        try {
            await createReservation(
                selectedBook,
                selectedMember
            );

            setMessage("Reservation created successfully!");

            setSelectedBook("");
            setSelectedMember("");

            fetchReservations();
        } catch (error) {
            setMessage(error.message);
        }
    };

    return (
        <ReservationsView
            reservations={reservations}
            books={books}
            members={members}
            selectedBook={selectedBook}
            setSelectedBook={setSelectedBook}
            selectedMember={selectedMember}
            setSelectedMember={setSelectedMember}
            handleCreateReservation={handleCreateReservation}
            handleCancel={handleCancel}
            message={message}
            loading={loading}
        />
    );
}

export default Reservations;
