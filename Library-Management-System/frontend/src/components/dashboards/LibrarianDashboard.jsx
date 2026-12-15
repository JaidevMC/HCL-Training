
import StatsCards from "./StatsCards";
import BookCatalogue from "../books/BookCatalogue";

function LibrarianDashboard({
    books,
    availableTitles,
    outOfStock,
    totalCopies,
    filteredBooks,
    categories,
    search,
    setSearch,
    category,
    setCategory,
    loading,
    deleteBook,
    handleEdit,
    setActivePage,
    setEditingBookId,
    setForm,
    emptyForm,
    setShowForm,
    setMessage,
}) {
    return (
        <>
            <section className="page-heading">
                <div>
                    <p className="eyebrow">LIBRARIAN OVERVIEW</p>
                    <h1>Welcome back, Librarian!</h1>
                    <p className="subtitle">
                        Manage books and daily library activities.
                    </p>
                </div>

                <button
                    className="primary-button"
                    type="button"
                    onClick={() => {
                        setActivePage("Books");
                        setEditingBookId(null);
                        setForm(emptyForm);
                        setShowForm(true);
                        setMessage("");
                    }}
                >
                    + Add Book
                </button>
            </section>

            <StatsCards
                books={books}
                availableTitles={availableTitles}
                outOfStock={outOfStock}
                totalCopies={totalCopies}
            />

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
    );
}

export default LibrarianDashboard;
