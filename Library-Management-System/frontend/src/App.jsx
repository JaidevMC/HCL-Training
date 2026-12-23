import {useMemo, useState, useEffect } from "react";
import "./App.css";
import Sidebar from "./components/layout/Sidebar";
import BookCatalogue from "./components/books/BookCatalogue";
import BookFormModal from "./components/books/BookFormModal";
import useBooks from "./hooks/useBooks";
import Members from "./components/members/Members";
import Borrowings from "./components/borrowings/Borrowings";
import Reservations from "./components/reservations/Reservations";
import Fines from "./components/fines/Fines";
import Reports from "./components/reports/Reports";
import Login from "./components/auth/Login";

import AdminDashboard from "./components/dashboards/AdminDashboard";
import LibrarianDashboard from "./components/dashboards/LibrarianDashboard";
import StudentDashboard from "./components/dashboards/StudentDashboard";
import FacultyDashboard from "./components/dashboards/FacultyDashboard";

import StudentBookCatalogue from "./components/books/StudentBookCatalogue";
import StudentBorrowing from "./components/borrowings/studentBorrowing/StudentBorrowing";

import StudentReservations from "./components/reservations/studentReservations/StudentReservations";
import StudentFines from "./components/fines/studentFines/StudentFines";
import MemberActivityReport from "./components/reports/studentReports/MemberActivityReport";
import MyActivityReport from "./components/reports/studentReports/MyActivityReport";
import Profile from "./components/profile/Profile";

const emptyForm = {
  title: "",
  author: "",
  category: "Programming",
  isbn: "",
  quantity: "1",
};

function App() {
  const [search, setSearch] = useState("");
  const [activePage, setActivePage] = useState("Dashboard");
  const [editingBookId, setEditingBookId] = useState(null);
  const [category, setCategory] = useState("All");
  const [showForm, setShowForm] = useState(false);
  const [form, setForm] = useState(emptyForm);
  const [message, setMessage] = useState("");

  const [loggedIn, setLoggedIn] = useState(
      !!localStorage.getItem("token")
  );
  const [role, setRole] = useState(
    localStorage.getItem("role")
  );
  
  const {
    books,
    loading,
    saving,
    saveBook: saveBookAPI,
    removeBook,
    refreshBooks
} = useBooks(setMessage, loggedIn);

  useEffect(() => {
    if (
        activePage === "Books" &&
        (role === "STUDENT" || role === "FACULTY")
    ) {
        refreshBooks();
    }
  }, [activePage, role]);

  const handleLogin = () => {
    setRole(localStorage.getItem("role"));
    setLoggedIn(true);
};

  const handleLogout = () => {
      localStorage.removeItem("token");
      localStorage.removeItem("role");

      setRole(null);
      setLoggedIn(false);
      setActivePage("Dashboard");
      setMessage("");
  };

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

    const isEditing = editingBookId !== null;

    try {
        await saveBookAPI(newBook, editingBookId);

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
    }
}

  // Delete book from MySQL
  async function deleteBook(id) {
    const confirmed = window.confirm(
        "Are you sure you want to delete this book?"
    );

    if (!confirmed) return;

    try {
        await removeBook(id);
        setMessage("Book deleted successfully!");
    } catch (error) {
        console.error(error);
        setMessage("Unable to delete book.");
    }
}

if (!loggedIn) {
    return <Login onLogin={handleLogin} />;
}

  return (
    <div className="app">
      {/* Sidebar */}
      <Sidebar
        activePage={activePage}
        setActivePage={setActivePage}
        role={role}
        onLogout={handleLogout}
      />

      
{/* Main Content */}
<main className="main-content">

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

  {/* Dashboard Page */}
  {/* Role-Based Dashboards */}

{activePage === "Dashboard" && (
    <>
        {role === "ADMIN" && (
            <AdminDashboard />
        )}

        {role === "LIBRARIAN" && (
            <LibrarianDashboard
                books={books}
                availableTitles={availableTitles}
                outOfStock={outOfStock}
                totalCopies={totalCopies}
                filteredBooks={filteredBooks}
                categories={categories}
                search={search}
                setSearch={setSearch}
                category={category}
                setCategory={setCategory}
                loading={loading}
                deleteBook={deleteBook}
                handleEdit={handleEdit}
                setActivePage={setActivePage}
                setEditingBookId={setEditingBookId}
                setForm={setForm}
                emptyForm={emptyForm}
                setShowForm={setShowForm}
                setMessage={setMessage}
            />
        )}

        {role === "STUDENT" && (
            <StudentDashboard 
            filteredBooks={filteredBooks}
            search={search}
            setSearch={setSearch}
            categories={categories}
            category={category}
            setCategory={setCategory}
            loading={loading}
        />
        )}

        {role === "FACULTY" && (
            <FacultyDashboard />
        )}
    </>
)}

  {/* Book Catalogue Page */}
{activePage === "Books" && (
    <>
        {(role === "STUDENT" || role === "FACULTY") ? (
            <StudentBookCatalogue
                filteredBooks={filteredBooks}
                search={search}
                setSearch={setSearch}
                categories={categories}
                category={category}
                setCategory={setCategory}
                loading={loading}
            />
        ) : (
            <>
                <section className="page-heading">
                    <div>
                        <p className="eyebrow">BOOK MANAGEMENT</p>
                        <h1>Book Catalogue</h1>
                        <p className="subtitle">
                            Manage your library books.
                        </p>
                    </div>

                    <button
                        className="primary-button"
                        type="button"
                        onClick={() => {
                            setEditingBookId(null);
                            setForm(emptyForm);
                            setShowForm(true);
                        }}
                    >
                        + Add Book
                    </button>
                </section>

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
            </>
        )}
    </>
)}

  {activePage === "Members" && <Members />}

  {/* Borrow & Return Page */}
    {activePage === "Borrow" && (
        <>
            {(role === "STUDENT" || role === "FACULTY") ? (
                <StudentBorrowing />
            ) : role === "LIBRARIAN" ? (
                <Borrowings />
            ) : null}
        </>
    )}

      {activePage === "Reservations" && (
        role === "LIBRARIAN" ? (
            <Reservations />
        ) : (role === "STUDENT" || role === "FACULTY") ? (
            <StudentReservations />
        ) : null
    )}

  {activePage === "Fines" && (
      role === "STUDENT" ? (
          <StudentFines />
      ) : (
          <Fines />
      )
  )}  

  {activePage === "Reports" && (
    role === "STUDENT" ? (
        <MyActivityReport />
    ) : (
        <>
            <Reports />
            <MemberActivityReport />
        </>
    )
)}

    {activePage === "Profile" && <Profile />}

  <footer className="footer">
    Library Management System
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