
function FinesView({ fines, loading, message, handlePayFine }) {

    return (
        <div className="fines-page">

            <div className="fines-header">
                <div>
                    <h1>Fine Management</h1>
                    <p>Manage library fines and payments</p>
                </div>
            </div>

            {message && (
                <p className="fine-message">{message}</p>
            )}

            <div className="fines-table-container">
                <table>
                    <thead>
                        <tr>
                            <th>Fine ID</th>
                            <th>Book</th>
                            <th>Member ID</th>
                            <th>Member</th>
                            <th>Member Type</th>
                            <th>Late Days</th>
                            <th>Fine Amount</th>
                            <th>Fine Date</th>
                            <th>Status</th>
                            <th>Action</th>
                        </tr>
                    </thead>

                    <tbody>
                        {loading ? (
                            <tr>
                                <td colSpan="9">Loading fines...</td>
                            </tr>
                        ) : fines.length === 0 ? (
                            <tr>
                                <td colSpan="9">No fines found</td>
                            </tr>
                        ) : (
                            fines.map((fine) => (
                                <tr key={fine.id}>
                                    <td>{fine.id}</td>
                                    <td>{fine.borrowing?.book?.title || "-"}</td>
                                    <td>{fine.member?.id || "-"}</td>
                                    <td>{fine.member?.name || "-"}</td>
                                    <td>{fine.member?.membershipType || "-"}</td>
                                    <td>{fine.lateDays}</td>
                                    <td>₹{fine.amount}</td>
                                    <td>{fine.fineDate}</td>
                                    <td>
                                        <span className={`fine-status ${fine.status.toLowerCase()}`}>
                                            {fine.status}
                                        </span>
                                    </td>
                                    <td>
                                        {fine.status === "PENDING" ? (
                                            <button
                                                type="button"
                                                onClick={() => handlePayFine(fine.id)}
                                            >
                                                Mark as Paid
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

export default FinesView;