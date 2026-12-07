import { useEffect, useState } from "react";
import {
    getMembers,
    createMember,
    updateMember,
    deleteMember,
} from "../../services/memberService";
import MembersView from "./MembersView";

function Members() {

    const [members, setMembers] = useState([]);
    const [loading, setLoading] = useState(true);
    const [search, setSearch] = useState("");

    const [showForm, setShowForm] = useState(false);
    const [editingMemberId, setEditingMemberId] = useState(null);

    const [newMember, setNewMember] = useState({
        name: "",
        email: "",
        phone: "",
        membershipType: "Student",
        joinDate: new Date().toISOString().split("T")[0],
    });

    // Fetch members from backend
    const fetchMembers = async () => {
        try {
            const data = await getMembers();
            setMembers(data);
        } catch (error) {
            console.error("Error fetching members:", error);
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        fetchMembers();
    }, []);

    // Handle input changes
    const handleChange = (e) => {
        const { name, value } = e.target;

        setNewMember((previous) => ({
            ...previous,
            [name]: value,
        }));
    };

    // Open add form
    const handleAdd = () => {
        setEditingMemberId(null);

        setNewMember({
            name: "",
            email: "",
            phone: "",
            membershipType: "Student",
            joinDate: new Date().toISOString().split("T")[0],
        });

        setShowForm(true);
    };

    // Open edit form
    const handleEdit = (member) => {
        setEditingMemberId(member.id);

        setNewMember({
            name: member.name,
            email: member.email,
            phone: member.phone,
            membershipType: member.membershipType,
            joinDate: member.joinDate,
        });

        setShowForm(true);
    };

    // Save member
    const handleSubmit = async (e) => {
        e.preventDefault();

        try {
            if (editingMemberId !== null) {
                await updateMember(editingMemberId, newMember);
            } else {
                await createMember(newMember);
            }

            setShowForm(false);
            setEditingMemberId(null);

            await fetchMembers();

        } catch (error) {
            console.error("Error saving member:", error);
            alert("Failed to save member");
        }
    };

    // Delete member
    const handleDelete = async (id) => {
        if (!window.confirm("Are you sure you want to delete this member?")) {
            return;
        }

        try {
            await deleteMember(id);
            await fetchMembers();
        } catch (error) {
            console.error("Error deleting member:", error);
            alert("Failed to delete member");
        }
    };

    // Search members
    const filteredMembers = members.filter((member) =>
        member.name.toLowerCase().includes(search.toLowerCase()) ||
        member.email.toLowerCase().includes(search.toLowerCase())
    );

    return (
        <MembersView
            search={search}
            setSearch={setSearch}
            loading={loading}
            filteredMembers={filteredMembers}
            handleAdd={handleAdd}
            handleEdit={handleEdit}
            handleDelete={handleDelete}
            showForm={showForm}
            editingMemberId={editingMemberId}
            newMember={newMember}
            handleChange={handleChange}
            handleSubmit={handleSubmit}
            setShowForm={setShowForm}
        />
    );
}

export default Members;
