const API_URL = "http://localhost:8080/api/members";

// Get all members
export const getMembers = async () => {
    const response = await fetch(API_URL);

    if (!response.ok) {
        throw new Error("Failed to fetch members");
    }

    return response.json();
};

// Add a new member
export const createMember = async (member) => {
    const response = await fetch(API_URL, {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
        },
        body: JSON.stringify(member),
    });

    if (!response.ok) {
        throw new Error("Failed to add member");
    }

    return response.json();
};

// Update an existing member
export const updateMember = async (id, member) => {
    const response = await fetch(`${API_URL}/${id}`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json",
        },
        body: JSON.stringify(member),
    });

    if (!response.ok) {
        throw new Error("Failed to update member");
    }

    return response.json();
};

// Delete a member
export const deleteMember = async (id) => {
    const response = await fetch(`${API_URL}/${id}`, {
        method: "DELETE",
    });

    if (!response.ok) {
        throw new Error("Failed to delete member");
    }

    return response.text();
};
