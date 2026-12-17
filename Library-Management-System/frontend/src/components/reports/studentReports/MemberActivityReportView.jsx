
import "./MemberActivityReport.css";

function MemberActivityReportView({ members }) {
    return (
        <div className="member-activity-page">

            <div className="member-activity-header">
                <div>
                    <h2>Member Activity Report</h2>
                    <p>Track borrowing activity across library members.</p>
                </div>
            </div>

            <div className="member-activity-summary">
                <div className="member-activity-card">
                    <span>Total Members</span>
                    <h3>{members.length}</h3>
                </div>

                <div className="member-activity-card">
                    <span>Total Borrowings</span>
                    <h3>
                        {members.reduce(
                            (total, member) => total + member.totalBorrowed, 0
                        )}
                    </h3>
                </div>

                <div className="member-activity-card">
                    <span>Currently Borrowed</span>
                    <h3>
                        {members.reduce(
                            (total, member) => total + member.currentlyBorrowed, 0
                        )}
                    </h3>
                </div>

                <div className="member-activity-card">
                    <span>Returned Books</span>
                    <h3>
                        {members.reduce(
                            (total, member) => total + member.returnedBooks, 0
                        )}
                    </h3>
                </div>
            </div>

            <div className="member-activity-table-card">
                <h3>Member Borrowing Details</h3>

                {members.length === 0 ? (
                    <div className="member-activity-empty">
                        No member activity found.
                    </div>
                ) : (
                    <div className="member-activity-table-wrapper">
                        <table className="member-activity-table">
                            <thead>
                                <tr>
                                    <th>Member ID</th>
                                    <th>Member Name</th>
                                    <th>Member Type</th>
                                    <th>Total Borrowed</th>
                                    <th>Currently Borrowed</th>
                                    <th>Returned Books</th>
                                </tr>
                            </thead>

                            <tbody>
                                {members.map(member => (
                                    <tr key={member.memberId}>
                                        <td>#{member.memberId}</td>
                                        <td className="member-name">
                                            {member.memberName}
                                        </td>
                                        <td>
                                            <span className="member-type">
                                                {member.memberType}
                                            </span>
                                        </td>
                                        <td>{member.totalBorrowed}</td>
                                        <td>
                                            <span className="borrowed-count">
                                                {member.currentlyBorrowed}
                                            </span>
                                        </td>
                                        <td>
                                            <span className="returned-count">
                                                {member.returnedBooks}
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

export default MemberActivityReportView;
