
import { useEffect, useState } from "react";
import {
    borrowBook,
    getMyBorrowings,
    returnMyBook,
} from "../../../services/studentBorrowingService";
import StudentBorrowingView from "./StudentBorrowingView";
import useBooks from "../../../hooks/useBooks";
import "./StudentBorrowing.css";

function StudentBorrowing() {

    const { books } = useBooks();

    const [borrowings, setBorrowings] = useState([]);
    const [loading, setLoading] = useState(true);
    const [message, setMessage] = useState("");
    const [selectedBookId, setSelectedBookId] = useState("");
    const [submitting, setSubmitting] = useState(false);

    const fetchMyBorrowings = async () => {
        try {
            const data = await getMyBorrowings();
            setBorrowings(data);
        } catch (error) {
            console.error("Error fetching my borrowings:", error);
        } finally {
            setLoading(false);
        }
    };

    const handleBorrow = async (e) => {
        e.preventDefault();

        if (!selectedBookId) {
            setMessage("Please select a book.");
            return;
        }

        try {
            setSubmitting(true);
            setMessage("");

            const result = await borrowBook(selectedBookId);
            setMessage(result);

            setSelectedBookId("");
            await fetchMyBorrowings();
        } catch (error) {
            setMessage(error.message);
        } finally {
            setSubmitting(false);
        }
    };

    const handleReturn = async (borrowingId) => {
        try {
            setMessage("");

            const result = await returnMyBook(borrowingId);
            setMessage(result);

            await fetchMyBorrowings();
        } catch (error) {
            setMessage(error.message);
        }
    };

    useEffect(() => {
        fetchMyBorrowings();
    }, []);

    return (
        <StudentBorrowingView
            books={books}
            borrowings={borrowings}
            loading={loading}
            message={message}
            selectedBookId={selectedBookId}
            setSelectedBookId={setSelectedBookId}
            submitting={submitting}
            handleBorrow={handleBorrow}
            handleReturn={handleReturn}
        />
    );
}

export default StudentBorrowing;
