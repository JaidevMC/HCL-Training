function Sidebar({ setMessage }) {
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

            <button className="nav-link active" type="button">
                <span>▦</span> Dashboard
            </button>

            <button
                className="nav-link"
                type="button"
                onClick={() =>
                    document
                        .getElementById("catalogue")
                        ?.scrollIntoView({ behavior: "smooth" })
                }
            >
                <span>▤</span> Book Catalogue
            </button>

            <button
                className="nav-link"
                type="button"
                onClick={() =>
                    setMessage("Member management will be added later.")
                }
            >
                <span>♙</span> Members
            </button>

            <button
                className="nav-link"
                type="button"
                onClick={() =>
                    setMessage("Borrowing and returns will be added later.")
                }
            >
                <span>↔</span> Borrow & Return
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
