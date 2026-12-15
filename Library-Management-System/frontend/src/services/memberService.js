import { apiRequest } from "./api";

const API_URL = "http://localhost:8080/api/members";

// Get all members
export const getMembers = async () => {
    const response = await apiRequest("/api/members");

    return response.json();
};

// Add a new member
export const createMember = async (member) => {
    const response = await apiRequest("/api/members", {
        method: "POST",
        body: JSON.stringify(member),
    });

    return response.json();
};

// Update an existing member
export const updateMember = async (id, member) => {
    const response = await apiRequest(`/api/members/${id}`, {
        method: "PUT",
        body: JSON.stringify(member),
    });

    return response.json();
};

// Delete a member
export const deleteMember = async (id) => {
    const response = await apiRequest(`/api/members/${id}`, {
        method: "DELETE",
    });

    return response.text();
};
