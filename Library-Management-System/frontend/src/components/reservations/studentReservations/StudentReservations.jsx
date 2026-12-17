
import { useEffect, useState } from "react";
import {
    getMyReservations,
    createMyReservation,
    cancelMyReservation,
} from "../../../services/studentReservationService";

import useBooks from "../../../hooks/useBooks";

import StudentReservationsView from "./StudentReservationsView";

function StudentReservations() {

    const { books } = useBooks();

    const [reservations, setReservations] = useState([]);
    const [selectedBook, setSelectedBook] = useState("");
    const [loading, setLoading] = useState(false);
    const [message, setMessage] = useState("");

    const loadReservations = async () => {
        try {
            const data = await getMyReservations();
            setReservations(data);
        } catch (error) {
            setMessage(error.message);
        }
    };

    useEffect(() => {
        loadReservations();
    }, []);

    const handleCreateReservation = async () => {
        if (!selectedBook) {
            setMessage("Please select a book");
            return;
        }

        try {
            setLoading(true);
            setMessage("");

            await createMyReservation(selectedBook);

            setMessage("Reservation created successfully");
            setSelectedBook("");

            await loadReservations();

        } catch (error) {
            setMessage(error.message);
        } finally {
            setLoading(false);
        }
    };

    const handleCancelReservation = async (id) => {
        try {
            setMessage("");

            await cancelMyReservation(id);

            setMessage("Reservation cancelled successfully");

            await loadReservations();

        } catch (error) {
            setMessage(error.message);
        }
    };

    return (
        <StudentReservationsView
            books={books}
            reservations={reservations}
            selectedBook={selectedBook}
            setSelectedBook={setSelectedBook}
            loading={loading}
            message={message}
            onCreateReservation={handleCreateReservation}
            onCancelReservation={handleCancelReservation}
        />
    );
}

export default StudentReservations;
