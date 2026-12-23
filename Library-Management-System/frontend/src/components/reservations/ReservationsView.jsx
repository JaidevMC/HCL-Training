import { useState } from "react";
function ReservationsView({
    reservations,
    books,
    members,
    selectedBook,
    setSelectedBook,
    selectedMember,
    setSelectedMember,
    handleCreateReservation,
    handleCancel,
    message,
    loading
}) {

    const [currentPage, setCurrentPage] = useState(1);

    const recordsPerPage = 10;

    const totalPages = Math.ceil(reservations.length / recordsPerPage);

    const startIndex = (currentPage - 1) * recordsPerPage;

    const currentReservations = reservations.slice(
        startIndex,
        startIndex + recordsPerPage
    );
    return (
        <div className="reservations-page">

            <div className="reservations-header">
                <div>
                    <h1>Reservations</h1>
                    <p>Manage your library reservations</p>
                </div>
            </div>

            <div className="reservation-form">
                <h3>Create New Reservation</h3>

                <div className="reservation-form-fields">
                    <select
                        value={selectedBook}
                        onChange={(e) => setSelectedBook(e.target.value)}
                    >
                        <option value="">Select Book</option>

                        {books.map((book) => (
                            <option key={book.id} value={book.id}>
                                {book.title}
                            </option>
                        ))}
                    </select>

                    <select
                        value={selectedMember}
                        onChange={(e) => setSelectedMember(e.target.value)}
                    >
                        <option value="">Select Member</option>

                        {members.map((member) => (
                            <option key={member.id} value={member.id}>
                                {member.name || member.memberName || `Member ${member.id}`}
                            </option>
                        ))}
                    </select>

                    <button
                        type="button"
                        onClick={handleCreateReservation}
                    >
                        Create Reservation
                    </button>
                </div>
            </div>

            {message && (
                <p className="reservation-message">{message}</p>
            )}

            <div className="reservations-table-container">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Book</th>
                            <th>Member</th>
                            <th>Reservation Date</th>
                            <th>Status</th>
                            <th>Action</th>
                        </tr>
                    </thead>

                    <tbody>
                        {loading ? (
                            <tr>
                                <td colSpan="6">Loading reservations...</td>
                            </tr>
                        ) : reservations.length === 0 ? (
                            <tr>
                                <td colSpan="6">No reservations found</td>
                            </tr>
                        ) : (
                            currentReservations.map((reservation) => (
                                <tr key={reservation.id}>
                                    <td>{reservation.id}</td>
                                    <td>{reservation.book?.title}</td>
                                    <td>
                                        {reservation.member?.name ||
                                            reservation.member?.memberName ||
                                            reservation.member?.id}
                                    </td>
                                    <td>{reservation.reservationDate}</td>
                                    <td>
                                        <span className={`reservation-status ${reservation.status.toLowerCase()}`}>
                                            {reservation.status}
                                        </span>
                                    </td>
                                    <td>
                                        {["PENDING", "AVAILABLE"].includes(
                                            reservation.status
                                        ) ? (
                                            <button
                                                onClick={() =>
                                                    handleCancel(reservation.id)
                                                }
                                            >
                                                Cancel
                                            </button>
                                        ) : (
                                            "-"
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
                Showing {reservations.length === 0 ? 0 : startIndex + 1}
                {" - "}
                {Math.min(startIndex + recordsPerPage, reservations.length)}
                {" of "}
                {reservations.length} records
            </p>
            </div>

        </div>
    );
}

export default ReservationsView;
