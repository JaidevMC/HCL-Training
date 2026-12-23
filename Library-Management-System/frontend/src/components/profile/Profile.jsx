
import { useEffect, useState } from "react";
import ProfileView from "./ProfileView";
import ProfileEdit from "./ProfileEdit";
import ChangePasswordView from "./ChangePasswordView";
import ChangePassword from "./ChangePassword";
import "./Profile.css";

function Profile() {

    const [profile, setProfile] = useState(null);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    const [isEditing, setIsEditing] = useState(false);
    const [isChangingPassword, setIsChangingPassword] = useState(false);

    const [username, setUsername] = useState("");
    const [email, setEmail] = useState("");
    const [phone, setPhone] = useState("");

    const [currentPassword, setCurrentPassword] = useState("");
    const [newPassword, setNewPassword] = useState("");
    const [confirmPassword, setConfirmPassword] = useState("");

    const [message, setMessage] = useState("");

    useEffect(() => {

        const fetchProfile = async () => {
            try {
                const token = localStorage.getItem("token");

                const response = await fetch(
                    "http://localhost:8080/api/auth/profile",
                    {
                        headers: {
                            Authorization: `Bearer ${token}`,
                        },
                    }
                );

                if (!response.ok) {
                    throw new Error("Unable to load profile.");
                }

                const data = await response.json();

                setProfile(data);
                setUsername(data.username);
                setEmail(data.email);
                setPhone(data.phone || "");

            } catch (err) {
                setError(err.message);
            } finally {
                setLoading(false);
            }
        };

        fetchProfile();

    }, []);

    const handleEdit = () => {
        setUsername(profile.username);
        setEmail(profile.email);
        setPhone(profile.phone || "");
        setMessage("");
        setIsEditing(true);
        setIsChangingPassword(false);
    };

    const handleCancel = () => {
        setUsername(profile.username);
        setEmail(profile.email);
        setPhone(profile.phone || "");
        setMessage("");
        setIsEditing(false);
    };

    const handleSave = async (e) => {
        e.preventDefault();
        setMessage("");

        const originalEmail = profile.email;

        try {
            const token = localStorage.getItem("token");

            const response = await fetch(
                "http://localhost:8080/api/auth/profile",
                {
                    method: "PUT",
                    headers: {
                        "Content-Type": "application/json",
                        Authorization: `Bearer ${token}`,
                    },
                    body: JSON.stringify({
                        username,
                        email,
                        phone,
                    }),
                }
            );

            const data = await response.json();

            if (!response.ok) {
                throw new Error(
                    data.message || "Unable to update profile."
                );
            }

            setProfile(data);
            setIsEditing(false);

            if (originalEmail !== data.email) {
                setMessage(
                    "Email updated successfully. Please log in again with your new email."
                );

                localStorage.removeItem("token");
            } else {
                setMessage("Profile updated successfully!");
            }

        } catch (err) {
            setMessage(err.message);
        }
    };

    const handleOpenChangePassword = () => {
        setCurrentPassword("");
        setNewPassword("");
        setConfirmPassword("");
        setMessage("");
        setIsChangingPassword(true);
    };

    const handleCancelPassword = () => {
        setCurrentPassword("");
        setNewPassword("");
        setConfirmPassword("");
        setMessage("");
        setIsChangingPassword(false);
    };

    const handleChangePassword = async (e) => {
        e.preventDefault();
        setMessage("");

        if (newPassword !== confirmPassword) {
            setMessage("New passwords do not match.");
            return;
        }

        try {
            const token = localStorage.getItem("token");

            const response = await fetch(
                "http://localhost:8080/api/auth/change-password",
                {
                    method: "PUT",
                    headers: {
                        "Content-Type": "application/json",
                        Authorization: `Bearer ${token}`,
                    },
                    body: JSON.stringify({
                        currentPassword,
                        newPassword,
                        confirmPassword,
                    }),
                }
            );

            const data = await response.text();

            if (!response.ok) {
                throw new Error(
                    data || "Unable to change password."
                );
            }

            setMessage("Password changed successfully!");

            setCurrentPassword("");
            setNewPassword("");
            setConfirmPassword("");
            setIsChangingPassword(false);

        } catch (err) {
            setMessage(err.message);
        }
    };

    if (loading) {
        return <p>Loading profile...</p>;
    }

    if (error) {
        return <p className="profile-error">{error}</p>;
    }

    return (
        <section className="profile-page">

            <div className="page-heading">
                <div>
                    <p className="eyebrow">ACCOUNT MANAGEMENT</p>
                    <h1>My Profile</h1>
                    <p className="subtitle">
                        View and manage your BookNest account details.
                    </p>
                </div>
            </div>

            {profile && (
                <>
                    {isEditing ? (

                        <div className="profile-card">

                            <h2>Edit Profile</h2>

                            <ProfileEdit
                                username={username}
                                setUsername={setUsername}
                                email={email}
                                setEmail={setEmail}
                                onSave={handleSave}
                                onCancel={handleCancel}
                                phone={phone}
                                setPhone={setPhone}
                            />

                        </div>

                    ) : isChangingPassword ? (

                        <div className="profile-card">

                            <h2>Change Password</h2>

                            <p className="subtitle">
                                Update your account password.
                            </p>

                            {message && (
                                <p className="profile-message">
                                    {message}
                                </p>
                            )}

                            <ChangePassword
                                currentPassword={currentPassword}
                                setCurrentPassword={setCurrentPassword}
                                newPassword={newPassword}
                                setNewPassword={setNewPassword}
                                confirmPassword={confirmPassword}
                                setConfirmPassword={setConfirmPassword}
                                onSave={handleChangePassword}
                                onCancel={handleCancelPassword}
                            />

                        </div>

                    ) : (

                        <>
                            <ProfileView
                                profile={profile}
                                onEdit={handleEdit}
                                message={message}
                            />

                            <ChangePasswordView
                                onChangePassword={handleOpenChangePassword}
                            />
                        </>

                    )}
                </>
            )}

        </section>
    );
}

export default Profile;
