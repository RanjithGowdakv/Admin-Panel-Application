import React, { useEffect, useState } from "react";
import { Routes, Route, Navigate, useNavigate, useLocation } from "react-router-dom";
import { ToastContainer } from "react-toastify";
import "react-toastify/dist/ReactToastify.css";
import LoginPage from "./components/LoginPage";
import AddUserPage from "./components/AddUser";
import ListUserPage from "./components/SearchUser";
import DashboardPage from "./components/Dashboard";
import { isAuthenticated, logout } from "./utils/auth";
import { Button, AppBar, Toolbar, Typography } from "@mui/material";

function ProtectedRoute({ element, role }) {
  if (!isAuthenticated()) return <Navigate to="/login" replace />;
  if (role && localStorage.getItem("role") !== role) return <Navigate to="/login" replace />;
  return element;
}

function App() {
  const navigate = useNavigate();
  const location = useLocation();
  const [auth, setAuth] = useState(isAuthenticated());

  useEffect(() => setAuth(isAuthenticated()), [location]);

  // Set global background image
  useEffect(() => {
    document.body.style.backgroundImage = "url('https://images.unsplash.com/photo-1503264116251-35a269479413?auto=format&fit=crop&w=1950&q=80')";
    document.body.style.backgroundSize = "cover";
    document.body.style.backgroundRepeat = "no-repeat";
    document.body.style.backgroundAttachment = "fixed";
    document.body.style.backgroundPosition = "center";
    document.body.style.color = "#333";

    // Optional overlay using pseudo-element
    const overlay = document.createElement("div");
    overlay.style.position = "fixed";
    overlay.style.top = 0;
    overlay.style.left = 0;
    overlay.style.width = "100%";
    overlay.style.height = "100%";
    overlay.style.backgroundColor = "rgba(255,255,255,0.8)";
    overlay.style.zIndex = "-1";
    document.body.appendChild(overlay);

    return () => {
      document.body.style.backgroundImage = "";
      document.body.style.color = "";
      document.body.removeChild(overlay);
    };
  }, []);

  const handleLogout = () => {
    logout();
    setAuth(false);
    navigate("/login");
  };

  return (
    <>
      <ToastContainer
        position="top-right"
        autoClose={2500}
        hideProgressBar={false}
        newestOnTop={false}
        closeOnClick
        pauseOnHover
        draggable
        theme="colored"
        toastStyle={{
          backgroundColor: "#1976d2",
          color: "#fff",
          fontWeight: "bold",
          borderRadius: "8px",
          boxShadow: "0 4px 12px rgba(0,0,0,0.1)",
        }}
      />

      <AppBar position="static" sx={{ backgroundColor: "#ffffff", color: "#1976d2", boxShadow: "0 2px 8px rgba(0,0,0,0.1)" }}>
  <Toolbar sx={{ justifyContent: "center", position: "relative", minHeight: 80 }}>
    <Typography
      variant="h5" // Slightly larger than default h6
      sx={{
        fontWeight: "bold",
        fontFamily: "'Segoe UI', Tahoma, Geneva, Verdana, sans-serif", // Stylish professional font
        position: "absolute",
        left: "50%",
        transform: "translateX(-50%)",
        letterSpacing: 1, // small spacing for elegance
      }}
    >
      AuthDesk Panel
    </Typography>

    {auth && (
      <Button
        sx={{
          position: "absolute",
          right: 16,
          backgroundColor: "#1976d2",
          color: "#fff",
          "&:hover": { backgroundColor: "#1565c0" },
          fontWeight: "bold",
        }}
        onClick={handleLogout}
      >
        Logout
      </Button>
    )}
  </Toolbar>
</AppBar>

      <Routes>
        <Route path="/login" element={<LoginPage />} />
        <Route path="/dashboard" element={<ProtectedRoute element={<DashboardPage />} />} />
        <Route path="/add" element={<ProtectedRoute element={<AddUserPage />} role="ROLE_ADMIN" />} />
        <Route path="/list" element={<ProtectedRoute element={<ListUserPage />} role="ROLE_ADMIN" />} />
        <Route path="*" element={<Navigate to="/dashboard" replace />} />
      </Routes>
    </>
  );
}

export default App;
