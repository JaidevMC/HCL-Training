
import { useEffect, useState } from "react";
import { getMemberActivityReport } from "../../../services/reportService";
import MemberActivityReportView from "./MemberActivityReportView";
import "./MemberActivityReport.css";

function MemberActivityReport() {
    const [members, setMembers] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    useEffect(() => {
        const fetchReport = async () => {
            try {
                const data = await getMemberActivityReport();
                setMembers(data);
            } catch (error) {
                console.error("Error fetching member activity:", error);
                setError("Unable to load member activity report.");
            } finally {
                setLoading(false);
            }
        };

        fetchReport();
    }, []);

    if (loading) return <p>Loading Member Activity Report...</p>;
    if (error) return <p>{error}</p>;

    return <MemberActivityReportView members={members} />;
}

export default MemberActivityReport;
