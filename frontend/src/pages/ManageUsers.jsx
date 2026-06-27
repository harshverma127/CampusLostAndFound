import { useEffect, useMemo, useState } from "react";
import api from "../services/api";

export default function ManageUsers() {
  const [users, setUsers] = useState([]);
  const [search, setSearch] = useState("");
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(true);

  function load() {
    setLoading(true);
    api.get("/admin/users")
      .then((res) => setUsers(res.data))
      .catch(() => setError("Could not load users."))
      .finally(() => setLoading(false));
  }

  useEffect(load, []);

  const filteredUsers = useMemo(() => {
    const term = search.toLowerCase();
    return users.filter((user) =>
      user.name?.toLowerCase().includes(term) ||
      user.email?.toLowerCase().includes(term) ||
      user.department?.toLowerCase().includes(term)
    );
  }, [users, search]);

  async function deleteUser(id) {
    if (!confirm("Delete this user?")) return;
    await api.delete(`/admin/users/${id}`);
    load();
  }

  return (
    <section className="card">
      <div className="flex flex-col gap-3 md:flex-row md:items-center md:justify-between">
        <h1 className="text-2xl font-bold">Manage Users</h1>
        <input className="input md:max-w-xs" placeholder="Search users" value={search} onChange={(e) => setSearch(e.target.value)} />
      </div>
      {error && <p className="mt-4 rounded-md bg-red-50 px-3 py-2 text-sm text-red-700">{error}</p>}
      {loading && <div className="mt-5 rounded-md bg-slate-50 p-3 text-sm text-slate-500">Loading users...</div>}
      {!loading && filteredUsers.length === 0 && <div className="mt-5 rounded-md bg-slate-50 p-3 text-sm text-slate-500">No users available.</div>}
      {!loading && filteredUsers.length > 0 && <div className="mt-5 overflow-x-auto">
        <table className="w-full text-left text-sm">
          <thead><tr className="border-b"><th className="py-2">Name</th><th>Email</th><th>Department</th><th>Role</th><th>Action</th></tr></thead>
          <tbody>
            {filteredUsers.map((user) => (
              <tr key={user.id} className="border-b">
                <td className="py-3">{user.name}</td>
                <td>{user.email}</td>
                <td>{user.department}</td>
                <td>{user.role}</td>
                <td><button className="btn-light" onClick={() => deleteUser(user.id)}>Delete</button></td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>}
    </section>
  );
}
