
function ProfileEdit({
    username,
    setUsername,
    email,
    setEmail,
    phone,
    setPhone,
    onSave,
    onCancel
}) {

    return (
        <form onSubmit={onSave}>

            <div className="profile-details">

                <div>
                    <label>Username</label>
                    <input
                        type="text"
                        value={username}
                        onChange={(e) => setUsername(e.target.value)}
                        required
                    />
                </div>

                <div>
                    <label>Email Address</label>
                    <input
                        type="email"
                        value={email}
                        onChange={(e) => setEmail(e.target.value)}
                        required
                    />
                </div>

                <div>
                    <label>Phone Number</label>
                    <input
                        type="tel"
                        value={phone}
                        onChange={(e) => setPhone(e.target.value)}
                        placeholder="Enter your phone number"
                        maxLength={10}
                        pattern="[0-9]{10}"
                        title="Enter a valid 10-digit phone number"
                        required
                    />
                </div>

            </div>

            <div className="profile-actions">

                <button type="submit">
                    Save Changes
                </button>

                <button type="button" onClick={onCancel}>
                    Cancel
                </button>

            </div>

        </form>
    );
}

export default ProfileEdit;
