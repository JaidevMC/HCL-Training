const API_URL = "http://localhost:8080/api/reports";

export const getLibrarySummary = async () => {

    const response = await fetch(`${API_URL}/summary`);

    if (!response.ok) {
        throw new Error("Failed to fetch library summary");
    }

    return response.json();
};

export const getOverdueBooks = async () => {

    const response = await fetch(`${API_URL}/overdue`);

    if (!response.ok) {
        throw new Error("Failed to fetch overdue books");
    }

    return response.json();
};

export const getFinesCollected = async () => {

    const response = await fetch(`${API_URL}/fines-collected`);

    if (!response.ok) {
        throw new Error("Failed to fetch collected fines");
    }
    
    return response.json();
};

export const getPendingFines = async () => {

    const response = await fetch(`${API_URL}/pending-fines`);

    if (!response.ok) {
        throw new Error("Failed to fetch pending fines");
    }

    return response.json();
};

export const getMostBorrowedBooks = async () => {

    const response = await fetch(`${API_URL}/most-borrowed`);

    if (!response.ok) {
        throw new Error("Failed to fetch most borrowed books");
    }

    return response.json();
};