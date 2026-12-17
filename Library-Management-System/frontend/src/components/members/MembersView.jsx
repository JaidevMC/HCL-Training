import { useEffect, useState } from "react";
import "./Members.css";function MembersView({
    search,
    setSearch,
    loading,
    filteredMembers,
    handleAdd,
    handleEdit,
    handleDelete,
    showForm,
    editingMemberId,
    newMember,
    handleChange,
    handleSubmit,
    setShowForm
}) {

    const [currentPage, setCurrentPage] = useState(1);

    const recordsPerPage = 10;

    const totalPages = Math.ceil(filteredMembers.length / recordsPerPage);

    const startIndex = (currentPage - 1) * recordsPerPage;

    const currentMembers = filteredMembers.slice(
        startIndex,
        startIndex + recordsPerPage
    );

    useEffect(() => {
        setCurrentPage(1);
    }, [search]);
    return (
        <div className="members-page">

            <div className="members-header">
                <div>
                    <h1>Members</h1>
                    <p>Manage your library members</p>
                </div>

                <button onClick={handleAdd}>
                    + Add Member
                </button>
            </div>

            <input
                type="text"
                placeholder="Search members..."
                value={search}
                onChange={(e) => setSearch(e.target.value)}
            />

            {loading ? (
                <p>Loading members...</p>
            ) : (
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Email</th>
                            <th>Phone</th>
                            <th>Membership</th>
                            <th>Join Date</th>
                            <th>Actions</th>
                        </tr>
                    </thead>

                    <tbody>
                        {filteredMembers.length > 0 ? (
                            currentMembers.map((member) => (
                                <tr key={member.id}>
                                    <td>{member.id}</td>
                                    <td>{member.name}</td>
                                    <td>{member.email}</td>
                                    <td>{member.phone}</td>
                                    <td>{member.membershipType}</td>
                                    <td>{member.joinDate}</td>

                                    <td>
                                        <button onClick={() => handleEdit(member)}>
                                            Edit
                                        </button>

                                        <button onClick={() => handleDelete(member.id)}>
                                            Delete
                                        </button>
                                    </td>
                                </tr>
                            ))
                        ) : (
                            <tr>
                                <td colSpan="7">No members found</td>
                            </tr>
                        )}
                    </tbody>
                    <div className="pagination">

                    <button
                        onClick={() => setCurrentPage(currentPage - 1)}
                        disabled={currentPage === 1}
                    >
                        Previous
                    </button>

                    <span>
                        Page {currentPage} of {totalPages || 1}
                    </span>

                    <button
                        onClick={() => setCurrentPage(currentPage + 1)}
                        disabled={currentPage === totalPages || totalPages === 0}
                    >
                        Next
                    </button>

                </div>

                <p>
                    Showing {filteredMembers.length === 0 ? 0 : startIndex + 1}
                    {" - "}
                    {Math.min(startIndex + recordsPerPage, filteredMembers.length)}
                    {" of "}
                    {filteredMembers.length} members
                </p>
                </table>
            )}

            {showForm && (
                <div className="member-form">

                    <h2>
                        {editingMemberId !== null
                            ? "Edit Member"
                            : "Add New Member"}
                    </h2>

                    <form onSubmit={handleSubmit}>

                        <input
                            type="text"
                            name="name"
                            placeholder="Member Name"
                            value={newMember.name}
                            onChange={handleChange}
                            required
                        />

                        <input
                            type="email"
                            name="email"
                            placeholder="Email"
                            value={newMember.email}
                            onChange={handleChange}
                            required
                        />

                        <input
                            type="tel"
                            name="phone"
                            placeholder="Phone Number"
                            value={newMember.phone}
                            onChange={handleChange}
                            required
                        />

                        <select
                            name="membershipType"
                            value={newMember.membershipType}
                            onChange={handleChange}
                        >
                            <option value="Student">Student</option>
                            <option value="Faculty">Faculty</option>
                            <option value="General">General</option>
                        </select>

                        <input
                            type="date"
                            name="joinDate"
                            value={newMember.joinDate}
                            onChange={handleChange}
                            required
                        />

                        <button type="submit">
                            {editingMemberId !== null ? "Update Member" : "Add Member"}
                        </button>

                        <button
                            type="button"
                            onClick={() => setShowForm(false)}
                        >
                            Cancel
                        </button>

                    </form>
                </div>
            )}

        </div>
    );
}

export default MembersView;
