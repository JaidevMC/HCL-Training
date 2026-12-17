
import { useEffect, useState } from "react";
import { getMyFines } from "../../../services/fineService";
import StudentFinesView from "./StudentFinesView";  

function StudentFines() {
    const [fines, setFines] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    useEffect(() => {
        const fetchFines = async () => {
            try {
                const data = await getMyFines();
                setFines(data);
            } catch (err) {
                console.error("Error fetching fines:", err);
                setError("Unable to load your fines.");
            } finally {
                setLoading(false);
            }
        };

        fetchFines();
    }, []);

    if (loading) {
        return <p>Loading your fines...</p>;
    }

    if (error) {
        return <p>{error}</p>;
    }

    const pendingAmount = fines
        .filter(fine => fine.status === "PENDING")
        .reduce((total, fine) => total + fine.amount, 0);

    return (
        <StudentFinesView
            fines={fines}
            pendingAmount={pendingAmount}
        />
    );
}

export default StudentFines;
