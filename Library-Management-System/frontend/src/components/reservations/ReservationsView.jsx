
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
                            reservations.map((reservation) => (
                                <tr key={reservation.id}>
                                    <td>{reservation.id}</td>
                                    <td>{reservation.book?.title}</td>
                                    <td>
                                        {reservation.member?.name ||
                                            reservation.member?.memberName ||
                                            reservation.member?.id}
                                    </td>
                                    <td>{reservation.reservationDate}</td>
                                    <td>{reservation.status}</td>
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
            </div>

        </div>
    );
}

export default ReservationsView;
