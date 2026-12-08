
import { useEffect, useState } from "react";
import { getBorrowings, issueBook, returnBook } from "../../services/borrowingService";
import BorrowingsView from "./BorrowingsView";
import useBooks from "../../hooks/useBooks";
import { getMembers } from "../../services/memberService";
import "./Borrowings.css";

function Borrowings() {

    const [borrowings, setBorrowings] = useState([]);
    const [loading, setLoading] = useState(true);
    const { books } = useBooks();
    const [members, setMembers] = useState([]);
    const [showForm, setShowForm] = useState(false);
    const [selectedBookId, setSelectedBookId] = useState("");
    const [selectedMemberId, setSelectedMemberId] = useState("");

    const fetchBorrowings = async () => {
        try {
            const data = await getBorrowings();
            setBorrowings(data);
        } catch (error) {
            console.error("Error fetching borrowings:", error);
        } finally {
            setLoading(false);
        }
    };
    const fetchMembers = async () => {
        try {
            const data = await getMembers();
            setMembers(data);
        } catch (error) {
            console.error("Error fetching members:", error);
        }
    };
    const handleIssue = async (e) => {
    e.preventDefault();

        try {
            const message = await issueBook(
                selectedBookId,
                selectedMemberId
            );

            alert(message);

            setShowForm(false);
            setSelectedBookId("");
            setSelectedMemberId("");

            await fetchBorrowings();

        } catch (error) {
            console.error("Error issuing book:", error);
            alert("Failed to issue book");
        }
    };
    const handleReturn = async (id) => {
        try {
            const message = await returnBook(id);

            alert(message);

            await fetchBorrowings();
        } catch (error) {
            console.error("Error returning book:", error);
            alert("Failed to return book");
        }
    };

    useEffect(() => {
        fetchBorrowings();
        fetchMembers();
    }, []);

    return (
        <BorrowingsView
            borrowings={borrowings}
            loading={loading}
            books={books}
            members={members}
            showForm={showForm}
            setShowForm={setShowForm}
            selectedBookId={selectedBookId}
            setSelectedBookId={setSelectedBookId}
            selectedMemberId={selectedMemberId}
            setSelectedMemberId={setSelectedMemberId}
            handleIssue={handleIssue}
            handleReturn={handleReturn}
        />
    );
}

export default Borrowings;
