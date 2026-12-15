
import { apiRequest } from "./api";

// Get all borrowing records
export const getBorrowings = async () => {
    const response = await apiRequest("/api/borrowings");
    return response.json();
};

// Issue a book
export const issueBook = async (bookId, memberId) => {
    const response = await apiRequest(
        `/api/borrowings/issue?bookId=${bookId}&memberId=${memberId}`,
        {
            method: "POST",
        }
    );

    return response.text();
};

// Return a book
export const returnBook = async (id) => {
    const response = await apiRequest(
        `/api/borrowings/return/${id}`,
        {
            method: "PUT",
        }
    );

    return response.text();
};
