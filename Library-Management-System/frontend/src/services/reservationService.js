
const API_URL = "http://localhost:8080/api/reservations";

// Get all reservations
export const getReservations = async () => {
    const response = await fetch(API_URL);

    if (!response.ok) {
        throw new Error("Failed to fetch reservations");
    }

    return response.json();
};

// Create a reservation
export const createReservation = async (bookId, memberId) => {
    const response = await fetch(
        `${API_URL}?bookId=${bookId}&memberId=${memberId}`,
        {
            method: "POST"
        }
    );

    const data = await response.text();

    if (!response.ok) {
        throw new Error(data);
    }

    return data;
};

// Cancel a reservation
export const cancelReservation = async (id) => {
    const response = await fetch(`${API_URL}/cancel/${id}`, {
        method: "PUT"
    });

    const data = await response.text();

    if (!response.ok) {
        throw new Error(data);
    }

    return data;
};
