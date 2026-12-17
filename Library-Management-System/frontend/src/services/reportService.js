
import { apiRequest } from "./api";

export const getLibrarySummary = async () => {
    const response = await apiRequest("/api/reports/summary");
    return response.json();
};

export const getOverdueBooks = async () => {
    const response = await apiRequest("/api/reports/overdue");
    return response.json();
};

export const getFinesCollected = async () => {
    const response = await apiRequest("/api/reports/fines-collected");
    return response.json();
};

export const getPendingFines = async () => {
    const response = await apiRequest("/api/reports/pending-fines");
    return response.json();
};

export const getMostBorrowedBooks = async () => {
    const response = await apiRequest("/api/reports/most-borrowed");
    return response.json();
};

export const getMemberActivityReport = async () => {
    const response = await apiRequest("/api/reports/member-activity");
    return response.json();
};

export const getMyActivityReport = async () => {
    const response = await apiRequest("/api/reports/my-activity");
    return response.json();
};