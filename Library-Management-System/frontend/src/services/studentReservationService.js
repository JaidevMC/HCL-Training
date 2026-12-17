
import { apiRequest } from "./api";

const API_URL = "/api/reservations";

// Get reservations of the logged-in student/faculty
export const getMyReservations = async () => {
    const response = await apiRequest(
        `${API_URL}/student/my-reservations`
    );

    if (!response.ok) {
        throw new Error("Failed to fetch reservations");
    }

    return response.json();
};

// Create reservation for the logged-in student/faculty
export const createMyReservation = async (bookId) => {
    const response = await apiRequest(
        `${API_URL}/student?bookId=${bookId}`,
        {
            method: "POST",
        }
    );

    if (!response.ok) {
        const message = await response.text();
        throw new Error(message);
    }

    return response.json();
};

// Cancel the logged-in user's reservation
export const cancelMyReservation = async (id) => {
    const response = await apiRequest(
        `${API_URL}/student/cancel/${id}`,
        {
            method: "PUT",
        }
    );

    if (!response.ok) {
        const message = await response.text();
        throw new Error(message);
    }

    return response.text();
};
