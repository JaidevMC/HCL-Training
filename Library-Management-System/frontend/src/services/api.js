
const API_BASE_URL = "http://localhost:8080";

// Reusable API request function
export const apiRequest = async (endpoint, options = {}) => {

    const token = localStorage.getItem("token");

    const headers = {
        ...options.headers,
    };

    if (token) {
        headers.Authorization = `Bearer ${token}`;
    }

    if (options.body && !headers["Content-Type"]) {
        headers["Content-Type"] = "application/json";
    }

    const response = await fetch(`${API_BASE_URL}${endpoint}`, {
        ...options,
        headers,
    });

    if (!response.ok) {
        const errorMessage = await response.text();
        throw new Error(errorMessage || `API request failed: ${response.status}`);
    }

    return response;
};
