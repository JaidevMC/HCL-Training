import { useState } from "react";

function BorrowingsView({
    borrowings,
    loading,
    books,
    members,
    showForm,
    setShowForm,
    selectedBookId,
    setSelectedBookId,
    selectedMemberId,
    setSelectedMemberId,
    handleIssue,
    handleReturn
}) {
    const [currentPage, setCurrentPage] = useState(1);

    const recordsPerPage = 10;

    const totalPages = Math.ceil(borrowings.length / recordsPerPage);

    const startIndex = (currentPage - 1) * recordsPerPage;

    const currentBorrowings = borrowings.slice(
        startIndex,
        startIndex + recordsPerPage
    );

    return (
        <div className="borrowings-page">

            <div className="borrowings-header">
                <div>
                    <h1>Borrow & Return</h1>
                    <p>Manage borrowed and returned books</p>
                </div>

                <button onClick={() => setShowForm(true)}>
                    + Issue Book
                </button>
            </div>
            {showForm && (
                <div className="borrowings-form">
                    <h2>Issue a Book</h2>

                    <form onSubmit={handleIssue}>

                        <div>
                            <label>Select Book</label>

                            <select
                                value={selectedBookId}
                                onChange={(e) => setSelectedBookId(e.target.value)}
                                required
                            >
                                <option value="">Choose a book</option>

                                {books.map((book) => (
                                    <option key={book.id} value={book.id}>
                                        {book.title}
                                    </option>
                                ))}
                            </select>
                        </div>

                        <div>
                            <label>Select Member</label>

                            <select
                                value={selectedMemberId}
                                onChange={(e) => setSelectedMemberId(e.target.value)}
                                required
                            >
                                <option value="">Choose a member</option>

                                {members.map((member) => (
                                    <option key={member.id} value={member.id}>
                                        {member.name}
                                    </option>
                                ))}
                            </select>
                        </div>

                        <button type="submit">Issue Book</button>

                        <button
                            type="button"
                            onClick={() => setShowForm(false)}
                        >
                            Cancel
                        </button>

                    </form>
                </div>
            )}

            <div className="borrowings-table-container">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Book</th>
                            <th>Member</th>
                            <th>Issue Date</th>
                            <th>Due Date</th>
                            <th>Return Date</th>
                            <th>Status</th>
                            <th>Action</th>
                        </tr>
                    </thead>

                    <tbody>
                        {loading ? (
                            <tr>
                                <td colSpan="8">Loading records...</td>
                            </tr>
                        ) : borrowings.length === 0 ? (
                            <tr>
                                <td colSpan="8">No borrowing records found</td>
                            </tr>
                        ) : (
                            currentBorrowings.map((borrowing) => (
                                <tr key={borrowing.id}>
                                    <td>{borrowing.id}</td>
                                    <td>{borrowing.book?.title}</td>
                                    <td>{borrowing.member?.name}</td>
                                    <td>{borrowing.issueDate}</td>
                                    <td>{borrowing.dueDate}</td>
                                    <td>
                                        {borrowing.returnDate || "-"}
                                    </td>
                                    <td>
                                        {borrowing.status === "RETURNED" ? (
                                            <span className="status-returned">Returned</span>
                                        ) : new Date(borrowing.dueDate) < new Date(new Date().toDateString()) ? (
                                            <span className="status-overdue">Overdue</span>
                                        ) : (
                                            <span className="status-borrowed">Borrowed</span>
                                        )}
                                    </td>
                                    <td>
                                        {borrowing.status === "BORROWED" && (
                                            <button
                                                className="return-book-btn"
                                                onClick={() => handleReturn(borrowing.id)}>
                                                Return Book
                                            </button>
                                        )}

                                        {borrowing.status === "RETURNED" && (
                                            <span>Completed</span>
                                        )}
                                    </td>
                                </tr>
                            ))
                        )}
                    </tbody>
                </table>
                <div className="pagination">

                    <button
                        onClick={() => setCurrentPage(currentPage - 1)}
                        disabled={currentPage === 1}
                    >
                        Previous
                    </button>

                    <span>
                        Page {currentPage} of {totalPages || 1}
                    </span>

                    <button
                        onClick={() => setCurrentPage(currentPage + 1)}
                        disabled={currentPage === totalPages || totalPages === 0}
                    >
                        Next
                    </button>

                </div>
                <p>
                    Showing {borrowings.length === 0 ? 0 : startIndex + 1}
                    {" - "}
                    {Math.min(startIndex + recordsPerPage, borrowings.length)}
                    {" of "}
                    {borrowings.length} records
                </p>
            </div>
        </div>
    );
}

export default BorrowingsView;