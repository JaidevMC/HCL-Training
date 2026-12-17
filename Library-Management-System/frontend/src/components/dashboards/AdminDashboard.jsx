
import { useEffect, useState } from "react";

import { getMembers } from "../../services/memberService";
import { getBorrowings } from "../../services/borrowingService";
import { getReservations } from "../../services/reservationService";
import { getFines } from "../../services/fineService";
import useBooks from "../../hooks/useBooks";

function AdminDashboard() {
    const [stats, setStats] = useState({
        totalMembers: 0,
        totalBorrowings: 0,
        currentlyBorrowed: 0,
        totalReservations: 0,
        pendingReservations: 0,
        pendingFines: 0,
    });

    const { books } = useBooks();

    useEffect(() => {
        const fetchDashboardStats = async () => {
            try {
                const [members, borrowings, reservations, fines] =
                    await Promise.all([
                        getMembers(),
                        getBorrowings(),
                        getReservations(),
                        getFines(),
                    ]);

                setStats({
                    totalMembers: members.length,

                    totalBorrowings: borrowings.length,

                    currentlyBorrowed: borrowings.filter(
                        (item) => item.status === "BORROWED"
                    ).length,

                    totalReservations: reservations.length,

                    pendingReservations: reservations.filter(
                        (item) => item.status === "PENDING"
                    ).length,

                    pendingFines: fines.filter(
                        (item) => item.status === "PENDING"
                    ).length,
                });
            } catch (error) {
                console.error("Failed to load dashboard statistics:", error);
            }
        };

        fetchDashboardStats();
    }, []);

    return (
        <>
            <section className="page-heading">
                <div>
                    <p className="eyebrow">ADMINISTRATION</p>
                    <h1>Welcome back, Admin!</h1>
                    <p className="subtitle">
                        Manage BookNest users, librarians, and library operations.
                    </p>
                </div>
            </section>

            <section className="stats-grid">
                <div className="stat-card">
                    <span>Total Book Titles</span>
                    <h2>{books.length}</h2>
                    <p>Books in library catalogue</p>
                </div>
                
                <div className="stat-card">
                    <span>Total Members</span>
                    <h2>{stats.totalMembers}</h2>
                    <p>Registered library members</p>
                </div>

                <div className="stat-card">
                    <span>Total Borrowings</span>
                    <h2>{stats.totalBorrowings}</h2>
                    <p>All borrowing records</p>
                </div>

                <div className="stat-card">
                    <span>Currently Borrowed</span>
                    <h2>{stats.currentlyBorrowed}</h2>
                    <p>Books not yet returned</p>
                </div>

                <div className="stat-card">
                    <span>Total Reservations</span>
                    <h2>{stats.totalReservations}</h2>
                    <p>All reservation records</p>
                </div>

                <div className="stat-card">
                    <span>Pending Reservations</span>
                    <h2>{stats.pendingReservations}</h2>
                    <p>Waiting for availability</p>
                </div>

                <div className="stat-card">
                    <span>Pending Fines</span>
                    <h2>{stats.pendingFines}</h2>
                    <p>Unpaid fines</p>
                </div>
            </section>
        </>
    );
}

export default AdminDashboard;
