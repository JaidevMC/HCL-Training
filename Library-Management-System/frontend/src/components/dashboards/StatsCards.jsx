function StatsCards({ books, availableTitles, outOfStock, totalCopies }) {
    return (
    <section className="stats-grid">
            <div className="stat-card">
                <span>Total Book Titles</span>
                <h2>{books.length}</h2>
                <p>Books in catalogue</p>
            </div>

            <div className="stat-card">
                <span>Available Titles</span>
                <h2>{availableTitles}</h2>
                <p>Ready to borrow</p>
            </div>

            <div className="stat-card">
                <span>Out of Stock</span>
                <h2>{outOfStock}</h2>
                <p>Currently unavailable</p>
            </div>

            <div className="stat-card">
                <span>Available Copies</span>
                <h2>{totalCopies}</h2>
                <p>Total copies in stock</p>
            </div>
            </section>
        );
    }
export default StatsCards;