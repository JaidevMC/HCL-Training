import "./StudentReservations.css";

function StudentReservationsView({
    books,
    reservations,
    selectedBook,
    setSelectedBook,
    loading,
    message,
    onCreateReservation,
    onCancelReservation,
}) {

    return (
        <div className="student-reservations">

            <h2>My Reservations</h2>

            {/* Create Reservation */}
            <div className="reservation-form">

                <h3>Reserve a Book</h3>

                <select
                    value={selectedBook}
                    onChange={(e) => setSelectedBook(e.target.value)}
                >
                    <option value="">Select a Book</option>

                    {books?.map((book) => (
                        <option key={book.id} value={book.id}>
                            {book.title}
                        </option>
                    ))}
                </select>

                <button
                    onClick={onCreateReservation}
                    disabled={loading}
                >
                    {loading ? "Reserving..." : "Reserve Book"}
                </button>

            </div>

            {message && <p>{message}</p>}

            {/* Reservation List */}
            <div className="reservation-list">

                <h3>My Reservation History</h3>

                {reservations.length === 0 ? (
                    <p>No reservations found.</p>
                ) : (

                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Book</th>
                                <th>Reservation Date</th>
                                <th>Status</th>
                                <th>Action</th>
                            </tr>
                        </thead>

                        <tbody>
                            {reservations.map((reservation) => (

                                <tr key={reservation.id}>

                                    <td>{reservation.id}</td>

                                    <td>{reservation.book?.title}</td>

                                    <td>{reservation.reservationDate}</td>

                                    <td>
                                        <span className={`reservation-status ${reservation.status.toLowerCase()}`}>
                                            {reservation.status}
                                        </span>
                                    </td>

                                    <td>
                                        {reservation.status !== "CANCELLED" &&
                                         reservation.status !== "FULFILLED" && (

                                            <button
                                                onClick={() =>
                                                    onCancelReservation(reservation.id)
                                                }
                                            >
                                                Cancel
                                            </button>

                                        )}
                                    </td>

                                </tr>

                            ))}
                        </tbody>
                    </table>

                )}

            </div>

        </div>
    );
}

export default StudentReservationsView;
