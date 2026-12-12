
import { useEffect, useState } from "react";
import { getFines, payFine } from "../../services/fineService";
import FinesView from "./FinesView";
import "./Fines.css";

function Fines() {

    const [fines, setFines] = useState([]);
    const [loading, setLoading] = useState(true);
    const [message, setMessage] = useState("");

    const fetchFines = async () => {
        try {
            const data = await getFines();
            setFines(data);
        } catch (error) {
            setMessage(error.message);
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        fetchFines();
    }, []);

    const handlePayFine = async (id) => {

        const confirmPayment = window.confirm(
            "Are you sure you want to mark this fine as paid?"
        );

        if (!confirmPayment) {
            return;
        }

        try {
            const response = await payFine(id);

            setMessage(response);

            fetchFines();

        } catch (error) {
            setMessage(error.message);
        }
    };

    return (
        <FinesView
            fines={fines}
            loading={loading}
            message={message}
            handlePayFine={handlePayFine}
        />
    );
}

export default Fines;