import React from "react";
import { Navigate, Route, Routes } from "react-router-dom";
import { useAuth } from "./context/AuthContext";
import AppLayout from "./layouts/AppLayout";
import Admin from "./pages/Admin";
import Activity from "./pages/Activity";
import Bookmarks from "./pages/Bookmarks";
import Claims from "./pages/Claims";
import Dashboard from "./pages/Dashboard";
import FoundItems from "./pages/FoundItems";
import Home from "./pages/Home";
import ItemForm from "./pages/ItemForm";
import ItemDetails from "./pages/ItemDetails";
import LostItems from "./pages/LostItems";
import Login from "./pages/Login";
import ManageCategories from "./pages/ManageCategories";
import ManageItems from "./pages/ManageItems";
import ManageUsers from "./pages/ManageUsers";
import Messages from "./pages/Messages";
import MyClaims from "./pages/MyClaims";
import Notifications from "./pages/Notifications";
import Profile from "./pages/Profile";
import ReceivedClaims from "./pages/ReceivedClaims";
import Register from "./pages/Register";
import Search from "./pages/Search";

function PrivateRoute({ children }) {
  const { user } = useAuth();
  return user ? children : <Navigate to="/login" />;
}

export default function App() {
  return (
    <Routes>
      <Route path="/" element={<Home />} />
      <Route path="/lost-items" element={<LostItems />} />
      <Route path="/found-items" element={<FoundItems />} />
      <Route path="/items/:id" element={<ItemDetails />} />
      <Route path="/login" element={<Login />} />
      <Route path="/register" element={<Register />} />
      <Route path="/app" element={<PrivateRoute><AppLayout /></PrivateRoute>}>
        <Route index element={<Dashboard />} />
        <Route path="search" element={<Search />} />
        <Route path="lost-items" element={<LostItems />} />
        <Route path="found-items" element={<FoundItems />} />
        <Route path="items/new" element={<ItemForm />} />
        <Route path="items/:id" element={<ItemDetails />} />
        <Route path="items/:id/edit" element={<ItemForm />} />
        <Route path="bookmarks" element={<Bookmarks />} />
        <Route path="claims" element={<Claims />} />
        <Route path="my-claims" element={<MyClaims />} />
        <Route path="received-claims" element={<ReceivedClaims />} />
        <Route path="messages" element={<Messages />} />
        <Route path="notifications" element={<Notifications />} />
        <Route path="activity" element={<Activity />} />
        <Route path="profile" element={<Profile />} />
        <Route path="admin" element={<Admin />} />
        <Route path="admin/users" element={<ManageUsers />} />
        <Route path="admin/items" element={<ManageItems />} />
        <Route path="admin/categories" element={<ManageCategories />} />
      </Route>
    </Routes>
  );
}
