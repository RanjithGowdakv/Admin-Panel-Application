// utils/auth.js
export const isAuthenticated = () => !!localStorage.getItem("token");

export const getUserRole = () => localStorage.getItem("role"); // <- must match key stored

export const logout = () => {
  localStorage.removeItem("token");
  localStorage.removeItem("username");
  localStorage.removeItem("role");
};
