
function StudentBorrowingView({
    books,
    borrowings,
    loading,
    message,
    selectedBookId,
    setSelectedBookId,
    submitting,
    handleBorrow,
    handleReturn,
}) {
    return (
        <div className="student-borrowing-page">

            <div className="student-borrowing-header">
                <div>
                    <h1>Borrow & Return</h1>
                    <p>Borrow books and manage your borrowing records.</p>
                </div>
            </div>

            {message && (
                <p className="borrow-message">{message}</p>
            )}

            {/* Borrow Book Form */}
            <div className="student-borrowing-form">
                <h2>Borrow a Book</h2>

                <form onSubmit={handleBorrow}>

                    <div>
                        <label>Select Book</label>

                        <select
                            value={selectedBookId}
                            onChange={(e) => setSelectedBookId(e.target.value)}
                            required
                        >
                            <option value="">Choose a book</option>

                            {books
                                .filter((book) => book.quantity > 0)
                                .map((book) => (
                                    <option key={book.id} value={book.id}>
                                        {book.title} ({book.quantity} copies available)
                                    </option>
                                ))}
                        </select>
                    </div>

                    <button
                        type="submit"
                        className="borrow-book-btn"
                        disabled={submitting}
                    >
                        {submitting ? "Borrowing..." : "Borrow Book"}
                    </button>

                </form>
            </div>

            {/* My Borrowings */}
            <div className="my-borrowings-section">
                <h2>My Borrowings</h2>

                <div className="borrowings-table-container">
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Book</th>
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
                                    <td colSpan="7">Loading records...</td>
                                </tr>
                            ) : borrowings.length === 0 ? (
                                <tr>
                                    <td colSpan="7">
                                        No borrowing records found.
                                    </td>
                                </tr>
                            ) : (
                                borrowings.map((borrowing) => (
                                    <tr key={borrowing.id}>
                                        <td>{borrowing.id}</td>
                                        <td>{borrowing.book?.title}</td>
                                        <td>{borrowing.issueDate}</td>
                                        <td>{borrowing.dueDate}</td>
                                        <td>{borrowing.returnDate || "-"}</td>
                                        <td>
                                        <span
                                            className={`status-badge ${
                                                borrowing.status === "BORROWED" &&
                                                borrowing.dueDate < new Date().toISOString().split("T")[0]
                                                    ? "overdue"
                                                    : borrowing.status.toLowerCase()
                                            }`}
                                        >
                                            {borrowing.status === "BORROWED" &&
                                            borrowing.dueDate < new Date().toISOString().split("T")[0]
                                                ? "OVERDUE"
                                                : borrowing.status}
                                        </span>
                                        </td>
                                                                            <td>
                                        {borrowing.status === "BORROWED" ? (
                                            <button onClick={() => handleReturn(borrowing.id)}>
                                                Return Book
                                            </button>
                                        ) : (
                                            <span className="status-badge completed">
                                                Completed
                                            </span>
                                        )}
                                    </td>
                                    </tr>
                                ))
                            )}
                        </tbody>
                    </table>
                </div>
            </div>

        </div>
    );
}

export default StudentBorrowingView;
