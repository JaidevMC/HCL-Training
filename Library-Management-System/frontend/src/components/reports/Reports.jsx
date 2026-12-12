import { useEffect, useState } from "react";

import {
    getLibrarySummary,
    getOverdueBooks,
    getFinesCollected,
    getPendingFines,
    getMostBorrowedBooks
} from "../../services/reportService";

import ReportsView from "./ReportsView";
import "./Reports.css";

function Reports() {

    const [summary, setSummary] = useState({});
    const [overdueBooks, setOverdueBooks] = useState([]);
    const [finesCollected, setFinesCollected] = useState(0);
    const [pendingFines, setPendingFines] = useState(0);
    const [mostBorrowedBooks, setMostBorrowedBooks] = useState([]);

    const [loading, setLoading] = useState(true);
    const [message, setMessage] = useState("");

    const fetchReports = async () => {

        try {

            const [
                summaryData,
                overdueData,
                collectedData,
                pendingData,
                borrowedData
            ] = await Promise.all([
                getLibrarySummary(),
                getOverdueBooks(),
                getFinesCollected(),
                getPendingFines(),
                getMostBorrowedBooks()
            ]);

            setSummary(summaryData);
            setOverdueBooks(overdueData);
            setFinesCollected(collectedData.totalFinesCollected);
            setPendingFines(pendingData.totalPendingFines);
            setMostBorrowedBooks(borrowedData);

        } catch (error) {

            setMessage(error.message);

        } finally {

            setLoading(false);

        }
    };

    useEffect(() => {
        fetchReports();
    }, []);

    return (
        <ReportsView
            summary={summary}
            overdueBooks={overdueBooks}
            finesCollected={finesCollected}
            pendingFines={pendingFines}
            mostBorrowedBooks={mostBorrowedBooks}
            loading={loading}
            message={message}
        />
    );
}

export default Reports;