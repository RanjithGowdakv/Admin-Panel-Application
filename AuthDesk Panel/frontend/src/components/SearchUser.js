import { useState, useEffect } from "react";
import axiosInstance from "../api/axiosConfig";
import { toast } from "react-toastify";
import { Container, Box, Typography, TextField, MenuItem, Table, TableHead, TableRow, TableCell, TableBody, Paper } from "@mui/material";

export default function ListUserPage() {
  const [users, setUsers] = useState([]);
  const [searchField, setSearchField] = useState("id");
  const [searchValue, setSearchValue] = useState("");
  const [debounceTimeout, setDebounceTimeout] = useState(null);

  const fetchUsers = async () => {
    try {
      if (!searchValue.trim()) {
        setUsers([]);
        return;
      }
      const payload = {};
      payload[searchField] = searchField === "id" ? Number(searchValue) : searchValue;
      const res = await axiosInstance.post("/auth/admin/searchuser", payload);
      setUsers(Array.isArray(res.data.data) ? res.data.data : []);
    } catch (err) {
      toast.error(err.response?.data?.message || "Failed to fetch users");
      setUsers([]);
    }
  };

  useEffect(() => {
    if (debounceTimeout) clearTimeout(debounceTimeout);
    const timeout = setTimeout(fetchUsers, 400);
    setDebounceTimeout(timeout);
    return () => clearTimeout(timeout);
  }, [searchValue, searchField]);

  return (
    <Container maxWidth="lg" sx={{ mt: 5 }}>
      <Typography variant="h5" gutterBottom sx={{ color: "#1976d2", fontWeight: "bold" }}>
        Users List
      </Typography>
      <Box sx={{ display: "flex", gap: 4 }}>
        <Paper sx={{ flex: 1, p: 3, borderRadius: 3, boxShadow: 3 }}>
          <Typography variant="h6" gutterBottom>Search User</Typography>
          <TextField select label="Search By" value={searchField} onChange={(e) => setSearchField(e.target.value)} fullWidth margin="normal">
            <MenuItem value="id">User ID</MenuItem>
            <MenuItem value="firstName">First Name</MenuItem>
            <MenuItem value="lastName">Last Name</MenuItem>
            <MenuItem value="email">Email</MenuItem>
            <MenuItem value="username">Username</MenuItem>
          </TextField>
          <TextField label="Search Value" value={searchValue} onChange={(e) => setSearchValue(e.target.value)} fullWidth margin="normal" />
        </Paper>

        <Paper sx={{ flex: 2, p: 3, borderRadius: 3, boxShadow: 3 }}>
          <Table>
            <TableHead>
  <TableRow>
    <TableCell sx={{ fontWeight: "bold", color: "#1976d2" }}>First Name</TableCell>
    <TableCell sx={{ fontWeight: "bold", color: "#1976d2" }}>Last Name</TableCell>
    <TableCell sx={{ fontWeight: "bold", color: "#1976d2" }}>Email</TableCell>
    <TableCell sx={{ fontWeight: "bold", color: "#1976d2" }}>Username</TableCell>
  </TableRow>
</TableHead>

            <TableBody>
              {users.length === 0 ? (
                <TableRow>
                  <TableCell colSpan={4} align="center" sx={{ color: "gray" }}>
                    No users found
                  </TableCell>
                </TableRow>
              ) : (
                users.map((user) => (
                  <TableRow key={user.id}>
                    <TableCell>{user.firstName}</TableCell>
                    <TableCell>{user.lastName}</TableCell>
                    <TableCell>{user.email}</TableCell>
                    <TableCell>{user.username}</TableCell>
                  </TableRow>
                ))
              )}
            </TableBody>
          </Table>
        </Paper>
      </Box>
    </Container>
  );
}
