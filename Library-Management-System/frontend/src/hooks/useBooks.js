
import { useEffect, useState } from "react";

import {
    getBooks,
    createBook,
    updateBook,
    deleteBook as deleteBookAPI
} from "../services/bookService";

function useBooks(setMessage, loggedIn) {
    const [books, setBooks] = useState([]);
    const [loading, setLoading] = useState(true);
    const [saving, setSaving] = useState(false);

    async function refreshBooks() {
        try {
            const data = await getBooks();
            setBooks(data);
        } catch (error) {
            console.error(error);
            setMessage("Unable to load books from backend.");
        }
    }

    // Fetch books when the user logs in
    useEffect(() => {
    const token = localStorage.getItem("token");

        if (!token) {
            setLoading(false);
            return;
        }

        async function fetchBooks() {
            try {
                const data = await getBooks();
                setBooks(data);
            } catch (error) {
                console.error(error);
                setMessage("Unable to load books from backend.");
            } finally {
                setLoading(false);
            }   
            }

        fetchBooks();
    }, [loggedIn]);

    // Add or update a book
    async function saveBook(book, editingBookId) {
        setSaving(true);

        try {
            const isEditing = editingBookId !== null;

            const savedBook = isEditing
                ? await updateBook(editingBookId, book)
                : await createBook(book);

            if (isEditing) {
                setBooks((previousBooks) =>
                    previousBooks.map((item) =>
                        item.id === editingBookId ? savedBook : item
                    )
                );
            } else {
                setBooks((previousBooks) => [
                    savedBook,
                    ...previousBooks
                ]);
            }

            return true;
        } catch (error) {
            console.error(error);
            throw error;
        } finally {
            setSaving(false);
        }
    }

    // Delete a book
    async function removeBook(id) {
        try {
            await deleteBookAPI(id);

            setBooks((previousBooks) =>
                previousBooks.filter((book) => book.id !== id)
            );

            return true;
        } catch (error) {
            console.error(error);
            throw error;
        }
    }

    return {
        books,
        loading,
        saving,
        saveBook,
        removeBook,
        refreshBooks
    };
}

export default useBooks;
