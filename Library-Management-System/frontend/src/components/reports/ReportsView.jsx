function ReportsView({
    summary,
    overdueBooks,
    finesCollected,
    pendingFines,
    mostBorrowedBooks,
    loading,
    message
}) {

    if (loading) {
        return <p>Loading reports...</p>;
    }

    return (
        <div className="reports-page">

            <div className="reports-header">
                <div>
                    <h1>Reports</h1>
                    <p>Library performance and activity overview</p>
                </div>
            </div>

            {message && (
                <p className="report-message">{message}</p>
            )}

            {/* Summary Cards */}
            <div className="report-cards">

                <div className="report-card">
                    <h3>Total Books</h3>
                    <h2>{summary.totalBooks ?? 0}</h2>
                </div>

                <div className="report-card">
                    <h3>Total Members</h3>
                    <h2>{summary.totalMembers ?? 0}</h2>
                </div>

                <div className="report-card">
                    <h3>Total Borrowings</h3>
                    <h2>{summary.totalBorrowings ?? 0}</h2>
                </div>

                <div className="report-card">
                    <h3>Overdue Books</h3>
                    <h2>{overdueBooks.length}</h2>
                </div>

                <div className="report-card">
                    <h3>Fines Collected</h3>
                    <h2>₹{finesCollected ?? 0}</h2>
                </div>

                <div className="report-card">
                    <h3>Pending Fines</h3>
                    <h2>₹{pendingFines ?? 0}</h2>
                </div>

            </div>

            {/* Most Borrowed Books */}
            <div className="report-section">
                <h2>Most Borrowed Books</h2>

                <div className="report-table-container">
                    <table>
                        <thead>
                            <tr>
                                <th>Book ID</th>
                                <th>Title</th>
                                <th>Author</th>
                                <th>Borrowing Count</th>
                            </tr>
                        </thead>

                        <tbody>
                            {mostBorrowedBooks.length === 0 ? (
                                <tr>
                                    <td colSpan="4">No borrowing records found</td>
                                </tr>
                            ) : (
                                mostBorrowedBooks.map((book) => (
                                    <tr key={book.bookId}>
                                        <td>{book.bookId}</td>
                                        <td>{book.title}</td>
                                        <td>{book.author}</td>
                                        <td>{book.borrowingCount}</td>
                                    </tr>
                                ))
                            )}
                        </tbody>
                    </table>
                </div>
            </div>

            {/* Overdue Books */}
            <div className="report-section">
                <h2>Overdue Books</h2>

                <div className="report-table-container">
                    <table>
                        <thead>
                            <tr>
                                <th>Borrowing ID</th>
                                <th>Book</th>
                                <th>Member</th>
                                <th>Issue Date</th>
                                <th>Due Date</th>
                                <th>Status</th>
                            </tr>
                        </thead>

                        <tbody>
                            {overdueBooks.length === 0 ? (
                                <tr>
                                    <td colSpan="6">No overdue books</td>
                                </tr>
                            ) : (
                                overdueBooks.map((borrowing) => (
                                    <tr key={borrowing.id}>
                                        <td>{borrowing.id}</td>
                                        <td>{borrowing.book?.title}</td>
                                        <td>{borrowing.member?.name}</td>
                                        <td>{borrowing.issueDate}</td>
                                        <td>{borrowing.dueDate}</td>
                                        <td>{borrowing.status}</td>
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

export default ReportsView;