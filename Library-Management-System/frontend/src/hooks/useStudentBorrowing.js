
import { useState } from "react";
import { borrowBook } from "../services/studentBorrowingService";

function useStudentBorrowing() {
    const [message, setMessage] = useState("");
    const [loadingBookId, setLoadingBookId] = useState(null);

    const handleBorrow = async (bookId) => {
        try {
            setMessage("");
            setLoadingBookId(bookId);

            const result = await borrowBook(bookId);

            setMessage(result);
            return result;
        } catch (error) {
            setMessage(error.message);
            return error.message;
        } finally {
            setLoadingBookId(null);
        }
    };

    return {
        message,
        loadingBookId,
        handleBorrow,
    };
}

export default useStudentBorrowing;
