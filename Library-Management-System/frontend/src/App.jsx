import { useEffect, useMemo, useState } from "react";
import "./App.css";
import Sidebar from "./components/layout/Sidebar";
import Topbar from "./components/layout/Topbar";
import StatsCards from "./components/dashboard/StatsCards";
import BookCatalogue from "./components/books/BookCatalogue";
import BookFormModal from "./components/books/BookFormModal";

const API_URL = "http://localhost:8080/api/books";

const emptyForm = {
  title: "",
  author: "",
  category: "Programming",
  isbn: "",
  quantity: "1",
};

function App() {
  const [books, setBooks] = useState([]);
  const [search, setSearch] = useState("");
  const [editingBookId, setEditingBookId] = useState(null);
  const [category, setCategory] = useState("All");
  const [showForm, setShowForm] = useState(false);
  const [form, setForm] = useState(emptyForm);
  const [message, setMessage] = useState("");
  const [loading, setLoading] = useState(true);
  const [saving, setSaving] = useState(false);

  // Fetch books from Spring Boot
  useEffect(() => {
    async function fetchBooks() {
      try {
        const response = await fetch(API_URL);

        if (!response.ok) {
          throw new Error("Failed to fetch books");
        }

        const data = await response.json();
        setBooks(data);
      } catch (error) {
        console.error(error);
        setMessage("Unable to load books from backend.");
      } finally {
        setLoading(false);
      }
    }

    fetchBooks();
  }, []);

  // Search and filter
  const filteredBooks = useMemo(() => {
    const term = search.toLowerCase().trim();

    return books.filter((book) => {
      const matchesSearch =
        book.title.toLowerCase().includes(term) ||
        book.author.toLowerCase().includes(term) ||
        book.isbn.toLowerCase().includes(term);

      const matchesCategory =
        category === "All" || book.category === category;

      return matchesSearch && matchesCategory;
    });
  }, [books, search, category]);

  // Dashboard statistics
  const totalCopies = books.reduce(
    (total, book) => total + book.quantity,
    0
  );

  const availableTitles = books.filter(
    (book) => book.quantity > 0
  ).length;

  const outOfStock = books.filter(
    (book) => book.quantity === 0
  ).length;

  const categories = [
    "All",
    ...new Set(books.map((book) => book.category)),
  ];

  // Handle form inputs
  function handleChange(event) {
    setForm({
      ...form,
      [event.target.name]: event.target.value,
    });
  }
  // Handle editing a book
    function handleEdit(book) {
        setEditingBookId(book.id);

        setForm({
            title: book.title,
            author: book.author,
            category: book.category,
            isbn: book.isbn,
            quantity: String(book.quantity),
        });

        setShowForm(true);
    }

  // Save book to MySQL
  async function saveBook(event) {
    event.preventDefault();

    const quantity = Number(form.quantity);

    if (
      !form.title.trim() ||
      !form.author.trim() ||
      !form.isbn.trim() ||
      !Number.isInteger(quantity) ||
      quantity < 0
    ) {
      setMessage("Please enter valid book details.");
      return;
    }

    const newBook = {
      title: form.title.trim(),
      author: form.author.trim(),
      category: form.category,
      isbn: form.isbn.trim(),
      quantity,
    };

    setSaving(true);

    try {
    const isEditing = editingBookId !== null;

    const response = await fetch(
        isEditing ? `${API_URL}/${editingBookId}` : API_URL,
        {
            method: isEditing ? "PUT" : "POST",
            headers: {
                "Content-Type": "application/json",
            },
            body: JSON.stringify(newBook),
        }
    );

    if (!response.ok) {
        throw new Error("Failed to save book");
    }

    const savedBook = await response.json();

    if (isEditing) {
        setBooks((previousBooks) =>
            previousBooks.map((book) =>
                book.id === editingBookId ? savedBook : book
            )
        );
    } else {
        setBooks((previousBooks) => [
            savedBook,
            ...previousBooks,
        ]);
    }

    setEditingBookId(null);
    setForm(emptyForm);
    setShowForm(false);

    setMessage(
        isEditing
            ? "Book updated successfully!"
            : "Book saved successfully!"
    );
    } catch (error) {
      console.error(error);
      setMessage("Unable to save book.");
    } finally {
      setSaving(false);
    }
  }

  // Delete book from MySQL
  async function deleteBook(id) {
    const confirmed = window.confirm(
      "Are you sure you want to delete this book?"
    );

    if (!confirmed) return;

    try {
      const response = await fetch(`${API_URL}/${id}`, {
        method: "DELETE",
      });

      if (!response.ok) {
        throw new Error("Failed to delete book");
      }

      setBooks((previousBooks) =>
        previousBooks.filter((book) => book.id !== id)
      );

      setMessage("Book deleted successfully!");
    } catch (error) {
      console.error(error);
      setMessage("Unable to delete book.");
    }
  }

  return (
    <div className="app">
      {/* Sidebar */}
      <Sidebar setMessage={setMessage} />

      {/* Main Content */}
      <main className="main-content">
        <Topbar />

        <section className="page-heading">
          <div>
            <p className="eyebrow">LIBRARY OVERVIEW</p>
            <h1>Welcome back, Admin!</h1>
            <p className="subtitle">
              Here's what's happening in your library today.
            </p>
          </div>

          <button
            className="primary-button"
            type="button"
            onClick={() => {
            setEditingBookId(null);
            setForm(emptyForm);
            setShowForm(true);
            setMessage("");
            }}
          >
            + Add Book
          </button>
        </section>

        {/* Messages */}
        {message && (
          <div className="notice" role="status">
            {message}
            <button
              type="button"
              onClick={() => setMessage("")}
              aria-label="Close message"
            >
              ×
            </button>
          </div>
        )}

        {/* Statistics */}
        <StatsCards 
        books={books}
        availableTitles={availableTitles}
        outOfStock={outOfStock}
        totalCopies={totalCopies}
        />

        {/* Book Catalogue */}
        <BookCatalogue
            filteredBooks={filteredBooks}
            categories={categories}
            search={search}
            setSearch={setSearch}
            category={category}
            setCategory={setCategory}
            loading={loading}
            deleteBook={deleteBook}
            handleEdit={handleEdit}
            books={books}
        />  

        <footer className="footer">
          Library Management System
          <span>React + Spring Boot + MySQL</span>
        </footer>
      </main>

      {/* Add Book Modal */}
      <BookFormModal
        showForm={showForm}
        setShowForm={setShowForm}
        editingBookId={editingBookId}
        form={form}
        handleChange={handleChange}
        saveBook={saveBook}
        saving={saving}
      />

    </div>
  );
}

export default App;