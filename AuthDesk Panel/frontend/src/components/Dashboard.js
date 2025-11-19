import React from "react";
import { useNavigate } from "react-router-dom";
import { getUserRole } from "../utils/auth";
import { Button, Container, Box, Typography, Paper } from "@mui/material";

export default function DashboardPage() {
  const navigate = useNavigate();
  const role = getUserRole();
  const username = localStorage.getItem("username") || "User";

  return (
    <Container maxWidth="sm" sx={{ mt: 10 }}>
      <Paper sx={{ p: 5, borderRadius: 3, boxShadow: 3 }}>
        <Box sx={{ textAlign: "center" }}>
          <Typography variant="h4" gutterBottom sx={{ color: "#1976d2", fontWeight: "bold" }}>
            Hey , Admin
          </Typography>
          {role === "ROLE_ADMIN" && (
            <Box sx={{ mt: 3, display: "flex", justifyContent: "center", gap: 2, flexWrap: "wrap" }}>
              <Button variant="contained" sx={{ bgcolor: "#1976d2", "&:hover": { bgcolor: "#1565c0" } }} onClick={() => navigate("/add")}>
                Add User
              </Button>
              <Button variant="contained" sx={{ bgcolor: "#1976d2", "&:hover": { bgcolor: "#1565c0" } }} onClick={() => navigate("/list")}>
                List Users
              </Button>
            </Box>
          )}
        </Box>
      </Paper>
    </Container>
  );
}
