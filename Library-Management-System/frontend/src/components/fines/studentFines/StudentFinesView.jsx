
import "./StudentFines.css";

function StudentFinesView({ fines, pendingAmount }) {
    return (
        <div className="student-fines-page">
            <div className="student-fines-header">
                <div>
                    <h2>My Fines</h2>
                    <p>Track your overdue book fines and payment status.</p>
                </div>
            </div>

            <div className="student-fines-stats">
                <div className="student-fine-stat-card">
                    <span>Total Fines</span>
                    <h3>{fines.length}</h3>
                </div>

                <div className="student-fine-stat-card pending">
                    <span>Pending Amount</span>
                    <h3>₹{pendingAmount.toFixed(2)}</h3>
                </div>
            </div>

            <div className="student-fines-table-card">
                <h3>Fine History</h3>

                {fines.length === 0 ? (
                    <div className="student-fines-empty">
                        <span>✓</span>
                        <h3>No Fines!</h3>
                        <p>You have no outstanding fines. Happy reading!</p>
                    </div>
                ) : (
                    <div className="student-fines-table-wrapper">
                        <table className="student-fines-table">
                            <thead>
                                <tr>
                                    <th>Fine ID</th>
                                    <th>Book</th>
                                    <th>Late Days</th>
                                    <th>Amount</th>
                                    <th>Fine Date</th>
                                    <th>Status</th>
                                </tr>
                            </thead>

                            <tbody>
                                {fines.map(fine => (
                                    <tr key={fine.id}>
                                        <td>#{fine.id}</td>
                                        <td>
                                            {fine.borrowing?.book?.title || "Book"}
                                        </td>
                                        <td>{fine.lateDays}</td>
                                        <td className="fine-amount">
                                            ₹{Number(fine.amount).toFixed(2)}
                                        </td>
                                        <td>{fine.fineDate}</td>
                                        <td>
                                            <span className={`fine-status ${fine.status?.toLowerCase()}`}>
                                                {fine.status}
                                            </span>
                                        </td>
                                    </tr>
                                ))}
                            </tbody>
                        </table>
                    </div>
                )}
            </div>
        </div>
    );
}

export default StudentFinesView;
