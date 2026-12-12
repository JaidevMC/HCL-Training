function Sidebar({ activePage, setActivePage }) {
    return (
        <aside className="sidebar">
            <div className="brand">
                <div className="brand-logo">B</div>
                <div>
                    <h2>BookNest</h2>
                    <p>Library Management</p>
                </div>
            </div>

            <p className="nav-heading">MENU</p>

            <button
                className={`nav-link ${activePage === "Dashboard" ? "active" : ""}`}
                type="button"
                onClick={() => setActivePage("Dashboard")}
            >
                <span>▦</span> Dashboard
            </button>

            <button
                className={`nav-link ${activePage === "Books" ? "active" : ""}`}
                type="button"
                onClick={() => setActivePage("Books")}
            >
                <span>▤</span> Book Catalogue
            </button>

            <button
                className={`nav-link ${activePage === "Members" ? "active" : ""}`}
                type="button"
                onClick={() => setActivePage("Members")}
            >
                <span>♙</span> Members
            </button>

            <button
                className={`nav-link ${activePage === "Borrow" ? "active" : ""}`}
                type="button"
                onClick={() => setActivePage("Borrow")}
            >
                <span>↔</span> Borrow & Return
            </button>

            <button
                className={`nav-link ${activePage === "Reservations" ? "active" : ""}`}
                type="button"
                onClick={() => setActivePage("Reservations")}
            >
                <span>📅</span> Reservations
            </button>

            <button
                className={`nav-link ${activePage === "Fines" ? "active" : ""}`}
                type="button"
                onClick={() => setActivePage("Fines")}
            >
                <span>₹</span> Fines
            </button>

            <button
                className={`nav-link ${activePage === "Reports" ? "active" : ""}`}
                type="button"
                onClick={() => setActivePage("Reports")}
            >
                <span>📊</span> Reports
            </button>

            <div className="sidebar-bottom">
                <div className="help-card">
                    <h3>Your library, organized</h3>
                    <p>
                        Manage your collection from one simple dashboard.
                    </p>
                </div>

                <div className="profile">
                    <div className="avatar">A</div>
                    <div>
                        <strong>Library Admin</strong>
                        <p>Administrator</p>
                    </div>
                </div>
            </div>
        </aside>
    );
}

export default Sidebar;
