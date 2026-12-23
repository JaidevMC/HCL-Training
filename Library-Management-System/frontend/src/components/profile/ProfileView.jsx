
function ProfileView({ profile, onEdit, message }) {

    return (
        <div className="profile-card">

            <div className="profile-avatar">
                {profile.username.charAt(0).toUpperCase()}
            </div>

            <h2>{profile.username}</h2>
            <p className="profile-role">{profile.role}</p>

            {message && (
                <p className="profile-message">{message}</p>
            )}

            <div className="profile-details">

                <div>
                    <span>Username</span>
                    <strong>{profile.username}</strong>
                </div>

                <div>
                    <span>Email Address</span>
                    <strong>{profile.email}</strong>
                </div>

                <div>
                    <span>Phone Number</span>
                    <strong>{profile.phone || "Not provided"}</strong>
                </div>
                
                <div>
                    <span>Account Role</span>
                    <strong>{profile.role}</strong>
                </div>

            </div>

            <div className="profile-actions">
                <button onClick={onEdit}>
                    Edit Profile
                </button>
            </div>

        </div>
    );
}

export default ProfileView;
