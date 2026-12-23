
import "./Sidebar.css";

function Sidebar({ activePage, setActivePage, role, onLogout }) {

    const menuItems = {
        ADMIN: [
            { name: "Dashboard", icon: "▦" },
            { name: "Books", label: "Book Catalogue", icon: "▤" },
            { name: "Members", icon: "♙" },
            { name: "Borrow", label: "Borrow & Return", icon: "↔" },
            { name: "Reservations", icon: "📅" },
            { name: "Fines", icon: "₹" },
            { name: "Reports", icon: "📊" },
            { name: "Profile", icon: "♙" },
        ],

        LIBRARIAN: [
            { name: "Dashboard", icon: "▦" },
            { name: "Books", label: "Book Catalogue", icon: "▤" },
            { name: "Members", icon: "♙" },
            { name: "Borrow", label: "Borrow & Return", icon: "↔" },
            { name: "Reservations", icon: "📅" },
            { name: "Fines", icon: "₹" },
            { name: "Reports", icon: "📊" },
            { name: "Profile", icon: "♙" },
        ],

        STUDENT: [
            { name: "Dashboard", icon: "▦" },
            { name: "Books", label: "Book Catalogue", icon: "▤" },
            { name: "Borrow", label: "Borrow & Return", icon: "↔" },
            { name: "Reservations", icon: "📅" },
            { name: "Fines", icon: "₹" },
            { name: "Reports", icon: "📊" },
            { name: "Profile", icon: "♙" },
        ],

        FACULTY: [
            { name: "Dashboard", icon: "▦" },
            { name: "Books", label: "Book Catalogue", icon: "▤" },
            { name: "Borrow", label: "Borrow & Return", icon: "↔" },
            { name: "Reservations", icon: "📅" },
            { name: "Fines", icon: "₹" },
            { name: "Reports", icon: "📊" },
            { name: "Profile", icon: "♙" },
        ],
    };

    const items = menuItems[role] || [];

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

            {items.map((item) => (
                <button
                    key={item.name}
                    className={`nav-link ${
                        activePage === item.name ? "active" : ""
                    }`}
                    type="button"
                    onClick={() => setActivePage(item.name)}
                >
                    <span>{item.icon}</span>
                    {item.label || item.name}
                </button>
            ))}

            <div className="sidebar-bottom">
                <div className="help-card">
                    <h3>Your library, organized</h3>
                    <p>
                        Manage your collection from one simple dashboard.
                    </p>
                </div>

                <div className="profile">
                    <div className="avatar">
                        {role?.charAt(0) || "U"}
                    </div>
                    <div>
                        <strong>{role || "User"}</strong>
                        <p>{role || "Member"}</p>
                    </div>
                </div>
                <button
                    className="logout-button"
                    type="button"
                    onClick={onLogout}
                >
                    <span>↪</span>
                    Logout
                </button>
            </div>
        </aside>
    );
}

export default Sidebar;
