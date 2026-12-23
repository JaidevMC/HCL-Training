
function ChangePassword({
    currentPassword,
    setCurrentPassword,
    newPassword,
    setNewPassword,
    confirmPassword,
    setConfirmPassword,
    onSave,
    onCancel
}) {

    return (
        <form onSubmit={onSave}>

            <div className="password-fields">

                <div>
                    <label>Current Password</label>
                    <input
                        type="password"
                        value={currentPassword}
                        onChange={(e) =>
                            setCurrentPassword(e.target.value)
                        }
                        required
                    />
                </div>

                <div>
                    <label>New Password</label>
                    <input
                        type="password"
                        value={newPassword}
                        onChange={(e) =>
                            setNewPassword(e.target.value)
                        }
                        required
                        minLength="3"
                    />
                </div>

                <div>
                    <label>Confirm New Password</label>
                    <input
                        type="password"
                        value={confirmPassword}
                        onChange={(e) =>
                            setConfirmPassword(e.target.value)
                        }
                        required
                        minLength="3"
                    />
                </div>

            </div>

            <div className="profile-actions">

                <button type="submit">
                    Update Password
                </button>

                <button type="button" onClick={onCancel}>
                    Cancel
                </button>

            </div>

        </form>
    );
}

export default ChangePassword;
