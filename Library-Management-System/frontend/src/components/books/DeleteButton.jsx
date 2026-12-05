function DeleteButton({ bookId, deleteBook }) {
    return (
        <button
            className="delete-button"
            type="button"
            onClick={() => deleteBook(bookId)}
        >
            Delete
        </button>
    );
}

export default DeleteButton;