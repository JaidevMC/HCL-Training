import { useState } from "react";
import Register from "./Register";
import ForgotPassword from "./ForgotPassword";
import ResetPassword from "./ResetPassword";
import "./Login.css";

function Login({ onLogin }) {

    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [error, setError] = useState("");
    const [loading, setLoading] = useState(false);
    const [showRegister, setShowRegister] = useState(false);
    const [showForgotPassword, setShowForgotPassword] = useState(false);
    const [showResetPassword, setShowResetPassword] = useState(
        Boolean(new URLSearchParams(window.location.search).get("token"))
    );

    const clearLoginFields = () => {
        setEmail("");
        setPassword("");
        setError("");
    };

    if (showRegister) {
        return (
            <Register
                onBack={() => {
                    setShowRegister(false);
                    clearLoginFields();
                }}
            />
        );
    }

    if (showForgotPassword) {
        return (
            <ForgotPassword
                onBack={() => {
                    setShowForgotPassword(false);
                    clearLoginFields();
                }}
            />
        );
    }

    if (showResetPassword) {
        return (
            <ResetPassword
                onBack={() => {
                    setShowResetPassword(false);
                    window.history.replaceState(
                        {},
                        document.title,
                        window.location.pathname
                    );
                    clearLoginFields();
                }}
            />
        );
    }

    const handleLogin = async (e) => {
        e.preventDefault();

        setError("");
        setLoading(true);

        try {
            const response = await fetch(
                "http://localhost:8080/api/auth/login",
                {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json",
                    },
                    body: JSON.stringify({
                        email,
                        password,
                    }),
                }
            );

            const data = await response.json();

            if (!response.ok || !data?.token || !data?.role) {
                throw new Error(
                    data?.message || "Invalid email or password. Please try again."
                );
            }
            if (!response.ok) {
                throw new Error(data.message || "Login failed");
            }

            localStorage.setItem("token", data.token);
            localStorage.setItem("role", data.role);
            localStorage.setItem("username", data.username);

            onLogin(data);

        } catch (err) {
            setError(err.message);
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="login-container">

            <div className="login-card">

                <h1>BookNest</h1>
                <p>Library Management System</p>

                <h2>Welcome Back</h2>

                <form onSubmit={handleLogin} autoComplete="off">
                    <div>
                        <label>Email</label>
                        <input
                            type="email"
                            name="login-email"
                            autoComplete="off"
                            value={email}
                            onChange={(e) => setEmail(e.target.value)}
                            placeholder="Enter your email"
                            required
                        />
                    </div>

                    <div>
                        <label>Password</label>
                        <input
                            type="password"
                            name="login-password"
                            autoComplete="new-password"
                            value={password}
                            onChange={(e) => setPassword(e.target.value)}
                            placeholder="Enter your password"
                            required
                        />
                    </div>
                    
                    <p className="forgot-password-row">
                        <button
                            type="button"
                            onClick={() => {
                                clearLoginFields();
                                setShowForgotPassword(true);
                            }}
                        >
                            Forgot Password?
                        </button>
                    </p>

                    {error && <p className="login-error">{error}</p>}

                    <button type="submit" disabled={loading}>
                        {loading ? "Logging in..." : "Login"}
                    </button>

                </form>
                <p>
                    Don't have an account?{" "}
                    <button
                        type="button"
                        onClick={() => {
                            clearLoginFields();
                            setShowRegister(true)
                        }}
                    >
                        Register
                    </button>
                </p>

            </div>

        </div>
    );
}

export default Login;