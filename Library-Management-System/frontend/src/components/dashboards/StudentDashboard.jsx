
import StudentBookCatalogue from "../books/StudentBookCatalogue";
import StudentBorrowing from "../borrowings/studentBorrowing/StudentBorrowing";

function StudentDashboard({
    filteredBooks,
    search,
    setSearch,
    categories,
    category,
    setCategory,
    loading,
}) {
    return (
        <>
            <section className="page-heading">
                <div>
                    <p className="eyebrow">STUDENT PORTAL</p>
                    <h1>Welcome, Student!</h1>
                    <p className="subtitle">
                        Explore books available in your library.
                    </p>
                </div>
            </section>

            <StudentBookCatalogue
                filteredBooks={filteredBooks}
                search={search}
                setSearch={setSearch}
                categories={categories}
                category={category}
                setCategory={setCategory}
                loading={loading}
                borrowingComponent={
                    <StudentBorrowing filteredBooks={filteredBooks} />
                }
            />
        </>
    );
}

export default StudentDashboard;
