import { useEffect, useState } from "react";
import DeleteButton from "./DeleteButton";
import "./BookCatalogue.css";

function BookCatalogue({
    filteredBooks,
    categories,
    search,
    setSearch,
    category,
    setCategory,
    loading,
    deleteBook,
    handleEdit,
    books
}) {

    const [currentPage, setCurrentPage] = useState(1);

    const recordsPerPage = 10;

    const totalPages = Math.ceil(filteredBooks.length / recordsPerPage);

    const startIndex = (currentPage - 1) * recordsPerPage;

    const currentBooks = filteredBooks.slice(
        startIndex,
        startIndex + recordsPerPage
    );

    useEffect(() => {
        setCurrentPage(1);
    }, [search, category]);

    return (
        <section className="catalogue" id="catalogue">

            <div className="catalogue-heading">
                <div>
                    <h2>Book Catalogue</h2>
                    <p>Search and manage your books.</p>
                </div>

                <span className="book-count">
                    {filteredBooks.length} books
                </span>
            </div>

            <div className="toolbar">
                <input
                    className="search-input"
                    type="search"
                    placeholder="Search title, author or ISBN..."
                    value={search}
                    onChange={(event) =>
                        setSearch(event.target.value)
                    }
                    aria-label="Search books"
                />

                <select
                    value={category}
                    onChange={(event) =>
                        setCategory(event.target.value)
                    }
                    aria-label="Filter category"
                >
                    {categories.map((item) => (
                        <option key={item} value={item}>
                            {item === "All"
                                ? "All Categories"
                                : item}
                        </option>
                    ))}
                </select>
            </div>

            <div className="table-container">
                <table>
                    <thead>
                        <tr>
                            <th>BOOK DETAILS</th>
                            <th>CATEGORY</th>
                            <th>ISBN</th>
                            <th>QUANTITY</th>
                            <th>STATUS</th>
                            <th>ACTION</th>
                        </tr>
                    </thead>

                    <tbody>
                        {loading ? (
                            <tr>
                                <td colSpan="6" className="empty-state">
                                    Loading books...
                                </td>
                            </tr>
                        ) : (
                            <>
                                {currentBooks.map((book) => (
                                    <tr key={book.id}>
                                        <td>
                                            <div className="book-details">
                                                <div className="book-icon">
                                                    ▤
                                                </div>
                                                <div>
                                                    <strong>{book.title}</strong>
                                                    <span>{book.author}</span>
                                                </div>
                                            </div>
                                        </td>

                                        <td>{book.category}</td>

                                        <td className="isbn">
                                            {book.isbn}
                                        </td>

                                        <td>{book.quantity}</td>

                                        <td>
                                            <span
                                                className={
                                                    book.quantity > 0
                                                        ? "status available"
                                                        : "status unavailable"
                                                }
                                            >
                                                {book.quantity > 0
                                                    ? "Available"
                                                    : "Out of stock"}
                                            </span>
                                        </td>

                                        <td>
                                            <DeleteButton 
                                            bookId={book.id} 
                                            deleteBook={deleteBook} />

                                            <button
                                                type="button"
                                                onClick={() =>
                                                    handleEdit(book)
                                                }
                                            >
                                                Edit
                                            </button>
                                        </td>
                                    </tr>
                                ))}

                                {filteredBooks.length === 0 && (
                                    <tr>
                                        <td
                                            colSpan="6"
                                            className="empty-state"
                                        >
                                            No books found.
                                        </td>
                                    </tr>
                                )}
                            </>
                        )}
                    </tbody>
                </table>
            </div>

            <div className="catalogue-footer">
                Showing {filteredBooks.length} of {books.length} books
                <span>Connected to MySQL</span>
            </div>
            <div className="pagination">

            <button
                onClick={() => setCurrentPage(currentPage - 1)}
                disabled={currentPage === 1}
            >
                Previous
            </button>

            <span>
                Page {currentPage} of {totalPages || 1}
            </span>

            <button
                onClick={() => setCurrentPage(currentPage + 1)}
                disabled={currentPage === totalPages || totalPages === 0}
            >
                Next
            </button>

        </div>

        <p>
            Showing {filteredBooks.length === 0 ? 0 : startIndex + 1}
            {" - "}
            {Math.min(startIndex + recordsPerPage, filteredBooks.length)}
            {" of "}
            {filteredBooks.length} books
        </p>

        </section>
    );
}

export default BookCatalogue;