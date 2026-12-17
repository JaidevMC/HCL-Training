
import { apiRequest } from "./api";

// Borrow a book for the logged-in student or faculty
export const borrowBook = async (bookId) => {
    const response = await apiRequest(
        `/api/borrowings/student/issue?bookId=${bookId}`,
        {
            method: "POST",
        }
    );

    return response.text();
};

// Get borrowing records of the logged-in user
export const getMyBorrowings = async () => {
    const response = await apiRequest(
        "/api/borrowings/student/my-borrowings"
    );

    return response.json();
};

// Return a book borrowed by the logged-in user
export const returnMyBook = async (borrowingId) => {
    const response = await apiRequest(
        `/api/borrowings/student/return/${borrowingId}`,
        {
            method: "PUT",
        }
    );

    return response.text();
};
