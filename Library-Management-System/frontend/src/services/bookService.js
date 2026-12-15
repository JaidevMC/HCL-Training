const API_URL = "http://localhost:8080/api/books";

// Get JWT token
function getAuthHeaders() {
    const token = localStorage.getItem("token");

    return {
        "Authorization": `Bearer ${token}`,
        "Content-Type": "application/json",
    };
}

// Get all books
export async function getBooks() {
    const response = await fetch(API_URL, {
        headers: getAuthHeaders(),
    });

    if (!response.ok) {
        throw new Error("Failed to fetch books");
    }

    return await response.json();
}

// Add a new book
export async function createBook(book) {
    const response = await fetch(API_URL, {
        method: "POST",
        headers: getAuthHeaders(),
        body: JSON.stringify(book),
    });

    if (!response.ok) {
        throw new Error("Failed to save book");
    }

    return await response.json();
}

// Update an existing book
export async function updateBook(id, book) {
    const response = await fetch(`${API_URL}/${id}`, {
        method: "PUT",
        headers: getAuthHeaders(),
        body: JSON.stringify(book),
    });

    if (!response.ok) {
        throw new Error("Failed to update book");
    }

    return await response.json();
}

// Delete a book
export async function deleteBook(id) {
    const response = await fetch(`${API_URL}/${id}`, {
        method: "DELETE",
        headers: getAuthHeaders(),
    });

    if (!response.ok) {
        throw new Error("Failed to delete book");
    }
}