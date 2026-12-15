
import { apiRequest } from "./api";

// Get all reservations
export const getReservations = async () => {
    const response = await apiRequest("/api/reservations");
    return response.json();
};

// Create a reservation
export const createReservation = async (bookId, memberId) => {
    const response = await apiRequest(
        `/api/reservations?bookId=${bookId}&memberId=${memberId}`,
        {
            method: "POST",
        }
    );

    return response.text();
};

// Cancel a reservation
export const cancelReservation = async (id) => {
    const response = await apiRequest(`/api/reservations/cancel/${id}`, {
        method: "PUT",
    });

    return response.text();
};
