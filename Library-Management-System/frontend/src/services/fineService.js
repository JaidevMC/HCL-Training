
const API_URL = "http://localhost:8080/api/fines";

// Get all fines
export const getFines = async () => {
    const response = await fetch(API_URL);

    if (!response.ok) {
        throw new Error("Failed to fetch fines");
    }

    return response.json();
};

// Get pending fines
export const getPendingFines = async () => {
    const response = await fetch(`${API_URL}/pending`);

    if (!response.ok) {
        throw new Error("Failed to fetch pending fines");
    }

    return response.json();
};

// Get fines by member
export const getFinesByMember = async (memberId) => {
    const response = await fetch(`${API_URL}/member/${memberId}`);

    if (!response.ok) {
        throw new Error("Failed to fetch member fines");
    }

    return response.json();
};

// Pay a fine
export const payFine = async (id) => {
    const response = await fetch(`${API_URL}/pay/${id}`, {
        method: "PUT"
    });

    const data = await response.text();

    if (!response.ok) {
        throw new Error(data);
    }

    return data;
};
