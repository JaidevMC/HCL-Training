import "./MyActivityReport.css";

function MyActivityReportView({ report }) {
    return (
        <div className="my-activity-container">
            <h2>My Activity Report</h2>

            <div className="my-activity-profile">
                <h3>{report.memberName}</h3>
                <p>{report.memberType}</p>
            </div>

            <div className="my-activity-cards">
                <div className="my-activity-card">
                    <h4>Total Borrowed</h4>
                    <p>{report.totalBorrowed}</p>
                </div>

                <div className="my-activity-card">
                    <h4>Currently Borrowed</h4>
                    <p>{report.currentlyBorrowed}</p>
                </div>

                <div className="my-activity-card">
                    <h4>Returned Books</h4>
                    <p>{report.returnedBooks}</p>
                </div>

                <div className="my-activity-card">
                    <h4>Pending Fine</h4>
                    <p>₹{Number(report.pendingFine).toFixed(2)}</p>
                </div>
            </div>
        </div>
    );
}

export default MyActivityReportView;