import { useEffect, useState } from "react";
import { getMyActivityReport } from "../../../services/reportService";
import MyActivityReportView from "./MyActivityReportView";

function MyActivityReport() {
    const [report, setReport] = useState(null);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    useEffect(() => {
        const fetchReport = async () => {
            try {
                const data = await getMyActivityReport();
                setReport(data);
            } catch (err) {
                console.error("Error fetching student report:", err);
                setError("Unable to load your report.");
            } finally {
                setLoading(false);
            }
        };

        fetchReport();
    }, []);

    if (loading) return <p>Loading your report...</p>;
    if (error) return <p>{error}</p>;

    return <MyActivityReportView report={report} />;
}

export default MyActivityReport;