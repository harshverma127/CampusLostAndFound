import { NavLink, Outlet, useNavigate } from "react-router-dom";
import { useAuth } from "../context/AuthContext";

const links = [
  ["Dashboard", "/app"],
  ["Search", "/app/search"],
  ["Lost Items", "/app/lost-items"],
  ["Found Items", "/app/found-items"],
  ["Report Item", "/app/items/new"],
  ["Bookmarks", "/app/bookmarks"],
  ["Claims", "/app/claims"],
  ["My Claims", "/app/my-claims"],
  ["Received Claims", "/app/received-claims"],
  ["Messages", "/app/messages"],
  ["Notifications", "/app/notifications"],
  ["Activity", "/app/activity"],
  ["Profile", "/app/profile"]
];

export default function AppLayout() {
  const { user, logout } = useAuth();
  const navigate = useNavigate();
  const adminLinks = [["Admin", "/app/admin"], ["Manage Users", "/app/admin/users"], ["Manage Items", "/app/admin/items"], ["Manage Categories", "/app/admin/categories"]];
  const allLinks = user?.role === "ADMIN" ? [...links, ...adminLinks] : links;

  function signOut() {
    logout();
    navigate("/");
  }

  return (
    <div className="min-h-screen lg:flex">
      <aside className="border-r border-slate-200 bg-white p-4 lg:w-64">
        <div className="mb-6">
          <p className="text-lg font-bold">Campus Exchange</p>
          <p className="text-sm text-slate-500">{user?.name}</p>
        </div>
        <nav className="grid gap-1">
          {allLinks.map(([label, path]) => (
            <NavLink key={path} to={path} end={path === "/app"} className={({ isActive }) => `rounded-md px-3 py-2 text-sm font-medium ${isActive ? "bg-blue-50 text-campus" : "text-slate-700 hover:bg-slate-100"}`}>
              {label}
            </NavLink>
          ))}
        </nav>
        <button className="btn-light mt-6 w-full" onClick={signOut}>Logout</button>
      </aside>
      <main className="flex-1 p-4 lg:p-8">
        <Outlet />
      </main>
    </div>
  );
}
