
function BookFormModal({
    showForm,
    setShowForm,
    editingBookId,
    form,
    handleChange,
    saveBook,
    saving
}) {
    if (!showForm) {
        return null;
    }

    return (
        <div className="modal-backdrop">
            <section
                className="modal"
                role="dialog"
                aria-modal="true"
                aria-labelledby="form-title"
            >
                <div className="modal-heading">
                    <div>
                        <h2 id="form-title">
                            {editingBookId !== null
                                ? "Edit Book"
                                : "Add New Book"}
                        </h2>

                        <p>Enter the details of the book.</p>
                    </div>

                    <button
                        className="close-button"
                        type="button"
                        onClick={() => setShowForm(false)}
                        aria-label="Close form"
                    >
                        ×
                    </button>
                </div>

                <form onSubmit={saveBook}>
                    <label>
                        Book Title
                        <input
                            name="title"
                            value={form.title}
                            onChange={handleChange}
                            placeholder="Enter book title"
                            required
                        />
                    </label>

                    <label>
                        Author
                        <input
                            name="author"
                            value={form.author}
                            onChange={handleChange}
                            placeholder="Enter author name"
                            required
                        />
                    </label>

                    <label>
                        Category
                        <select
                            name="category"
                            value={form.category}
                            onChange={handleChange}
                        >
                            <option>Programming</option>
                            <option>Computer Science</option>
                            <option>Fiction</option>
                            <option>Personal Development</option>
                            <option>Education</option>
                            <option>Other</option>
                        </select>
                    </label>

                    <label>
                        ISBN
                        <input
                            name="isbn"
                            value={form.isbn}
                            onChange={handleChange}
                            placeholder="Enter ISBN"
                            required
                        />
                    </label>

                    <label>
                        Available Copies
                        <input
                            name="quantity"
                            type="number"
                            min="0"
                            step="1"
                            value={form.quantity}
                            onChange={handleChange}
                            required
                        />
                    </label>

                    <div className="modal-actions">
                        <button
                            className="secondary-button"
                            type="button"
                            onClick={() => setShowForm(false)}
                        >
                            Cancel
                        </button>

                        <button
                            className="primary-button"
                            type="submit"
                            disabled={saving}
                        >
                            {saving
                                ? (editingBookId !== null
                                    ? "Updating..."
                                    : "Saving...")
                                : (editingBookId !== null
                                    ? "Update Book"
                                    : "Save Book")}
                        </button>
                    </div>
                </form>
            </section>
        </div>
    );
}

export default BookFormModal;
