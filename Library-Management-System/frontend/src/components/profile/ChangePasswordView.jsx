
function ChangePasswordView({ onChangePassword }) {

    return (
        <div className="change-password-section">

            <div>
                <h3>Security</h3>
                <p>
                    Keep your BookNest account secure by
                    updating your password regularly.
                </p>
            </div>

            <button onClick={onChangePassword}>
                Change Password
            </button>

        </div>
    );
}

export default ChangePasswordView;
