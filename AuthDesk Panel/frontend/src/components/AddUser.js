import React, { useState } from "react";
import axiosInstance from "../api/axiosConfig";
import { toast } from "react-toastify";
import { Container, Box, Typography, TextField, Button, Paper } from "@mui/material";

export default function AddUserPage() {
  const [form, setForm] = useState({ username: "", firstName: "", lastName: "", email: "", password: "" });

  const handleChange = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      const res = await axiosInstance.post("/auth/admin/adduser", { ...form, role: "ROLE_USER" });
      toast.success(res.data.message || "User added successfully");
      setForm({ username: "", firstName: "", lastName: "", email: "", password: "" });
    } catch (err) {
      toast.error(err.response?.data?.message || "Failed to add user");
    }
  };

  return (
    <Container maxWidth="sm" sx={{ mt: 5 }}>
      <Paper sx={{ p: 5, borderRadius: 3, boxShadow: 3 }}>
        <Typography variant="h5" gutterBottom sx={{ color: "#1976d2", fontWeight: "bold" }}>
          Add User
        </Typography>
        <form onSubmit={handleSubmit}>
          {["username", "firstName", "lastName", "email", "password"].map((field) => (
            <TextField
              key={field}
              label={field.charAt(0).toUpperCase() + field.slice(1)}
              name={field}
              type={field === "password" ? "password" : "text"}
              fullWidth
              margin="normal"
              value={form[field]}
              onChange={handleChange}
              required
            />
          ))}
          <Button type="submit" variant="contained" fullWidth sx={{ mt: 3, bgcolor: "#1976d2", "&:hover": { bgcolor: "#1565c0" } }}>
            Add User
          </Button>
        </form>
      </Paper>
    </Container>
  );
}
