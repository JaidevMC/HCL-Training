
import { useState } from "react";

function Register({ onBack }) {

    const [username, setUsername] = useState("");
    const [email, setEmail] = useState("");
    const [phone, setPhone] = useState("");
    const [password, setPassword] = useState("");
    const [confirmPassword, setConfirmPassword] = useState("");
    const [role, setRole] = useState("STUDENT");
    const [message, setMessage] = useState("");
    const [isSuccess, setIsSuccess] = useState(false);
    const [loading, setLoading] = useState(false);

    const handleRegister = async (e) => {
        e.preventDefault();

        setMessage("");
        setIsSuccess(false);

        if (password !== confirmPassword) {
            setMessage("Passwords do not match.");
            return;
        }

        setLoading(true);

        try {
            const response = await fetch(
                "http://localhost:8080/api/auth/register",
                {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json",
                    },
                    body: JSON.stringify({
                        username,
                        email,
                        phone,
                        password,
                        role
                    }),
                }
            );

            const data = await response.text();

            if (!response.ok || data !== "User registered successfully") {
                throw new Error(data || "Registration failed.");
            }

            setMessage("Registration successful! Please login.");
            setIsSuccess(true);

            // Clear registration fields after success
            setUsername("");
            setEmail("");
            setPassword("");
            setPhone("");
            setConfirmPassword("");
            setRole("STUDENT");

        } catch (error) {
            setMessage(error.message);
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="login-container">

            <div className="login-card">

                <h1>BookNest</h1>
                <p>Library Management System</p>

                <h2>Create Account</h2>

                <form onSubmit={handleRegister} autoComplete="off">

                    <div>
                        <label>Username</label>
                        <input
                            type="text"
                            name="register-username"
                            autoComplete="off"
                            value={username}
                            onChange={(e) => setUsername(e.target.value)}
                            placeholder="Enter your username"
                            required
                        />
                    </div>

                    <div>
                        <label>Email</label>
                        <input
                            type="email"
                            name="register-email"
                            autoComplete="off"
                            value={email}
                            onChange={(e) => setEmail(e.target.value)}
                            placeholder="Enter your email"
                            required
                        />
                    </div>

                    <div>
                        <label>Phone Number</label>
                        <input
                            type="tel"
                            name="register-phone"
                            value={phone}
                            onChange={(e) => setPhone(e.target.value)}
                            placeholder="Enter your phone number"
                            maxLength={10}
                            pattern="[0-9]{10}"
                            title="Enter a valid 10-digit phone number"
                            required
                        />
                    </div>

                    <div>
                        <label>Password</label>
                        <input
                            type="password"
                            name="register-password"
                            autoComplete="new-password"
                            value={password}
                            onChange={(e) => setPassword(e.target.value)}
                            placeholder="Create a password"
                            required
                        />
                    </div>

                    <div>
                        <label>Confirm Password</label>
                        <input
                            type="password"
                            name="confirm-password"
                            autoComplete="new-password"
                            value={confirmPassword}
                            onChange={(e) => setConfirmPassword(e.target.value)}
                            placeholder="Confirm your password"
                            required
                        />
                    </div>

                    <div>
                        <label>Register As</label>
                        <select
                            name="register-role"
                            value={role}
                            onChange={(e) => setRole(e.target.value)}
                            required
                        >
                            <option value="STUDENT">Student</option>
                            <option value="FACULTY">Faculty</option>
                        </select>
                    </div>

                    {message && (
                        <p className={isSuccess ? "register-success" : "login-error"}>
                            {message}
                        </p>
                    )}

                    <button type="submit" disabled={loading}>
                        {loading ? "Registering..." : "Create Account"}
                    </button>

                </form>

                <button
                    type="button"
                    onClick={onBack}
                >
                    Back to Login
                </button>

            </div>

        </div>
    );
}

export default Register;
