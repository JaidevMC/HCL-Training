import "./StudentBookCatalogue.css";

function StudentBookCatalogue({
    filteredBooks,
    search,
    setSearch,
    categories,
    category,
    setCategory,
    loading,
}) {
    return (
        <section className="catalogue-section">
            <div className="catalogue-header">
                <div>
                    <h2>Explore Books</h2>
                    <p>Browse books available in your library.</p>
                </div>
            </div>

            <div className="catalogue-filters">
                <input
                    type="text"
                    placeholder="Search by title, author or ISBN..."
                    value={search}
                    onChange={(event) => setSearch(event.target.value)}
                />

                <select
                    value={category}
                    onChange={(event) => setCategory(event.target.value)}
                >
                    {categories.map((item) => (
                        <option key={item} value={item}>
                            {item}
                        </option>
                    ))}
                </select>
            </div>

            {loading ? (
                <p>Loading books...</p>
            ) : filteredBooks.length === 0 ? (
                <p>No books found.</p>
            ) : (
                <div className="book-grid">
                    {filteredBooks.map((book) => (
                        <div className="book-card" key={book.id}>
                            <h3>{book.title}</h3>
                            <p>Author: {book.author}</p>
                            <p>Category: {book.category}</p>
                            <p>ISBN: {book.isbn}</p>

                            <p>
                                <span className={book.availableCopies > 0 ? "available-text" : "unavailable-text"}>
                                    {book.availableCopies > 0
                                    ? `${book.availableCopies} copies available`
                                    : "Currently unavailable"}
                                </span>
                            </p>
                        </div>
                    ))}
                </div>
            )}
        </section>
    );
}

export default StudentBookCatalogue;