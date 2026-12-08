const API_URL = "http://localhost:8080/api/borrowings";

// Get all borrowing records
export const getBorrowings = async () => {
    const response = await fetch(API_URL);

    if (!response.ok) {
        throw new Error("Failed to fetch borrowing records");
    }

    return response.json();
};

// Issue a book
export const issueBook = async (bookId, memberId) => {
    const response = await fetch(
        `${API_URL}/issue?bookId=${bookId}&memberId=${memberId}`,
        {
            method: "POST",
        }
    );

    if (!response.ok) {
        throw new Error("Failed to issue book");
    }

    return response.text();
};

// Return a book
export const returnBook = async (id) => {
    const response = await fetch(
        `${API_URL}/return/${id}`,
        {
            method: "PUT",
        }
    );

    if (!response.ok) {
        throw new Error("Failed to return book");
    }

    return response.text();
};
