
import { apiRequest } from "./api";

// Get all fines
export const getFines = async () => {
    const response = await apiRequest("/api/fines");
    return response.json();
};

// Get pending fines
export const getPendingFines = async () => {
    const response = await apiRequest("/api/fines/pending");
    return response.json();
};

// Get fines by member
export const getFinesByMember = async (memberId) => {
    const response = await apiRequest(`/api/fines/member/${memberId}`);
    return response.json();
};

// Pay a fine
export const payFine = async (id) => {
    const response = await apiRequest(`/api/fines/pay/${id}`, {
        method: "PUT",
    });

    return response.text();
};

// Get fines belonging to the logged-in student
export const getMyFines = async () => {
    const response = await apiRequest("/api/fines/my-fines");
    return response.json();
};
