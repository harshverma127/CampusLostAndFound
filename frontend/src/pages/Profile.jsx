import { useState } from "react";
import { useAuth } from "../context/AuthContext";
import api from "../services/api";

export default function Profile() {
  const { user } = useAuth();
  const [form, setForm] = useState(user);
  const [message, setMessage] = useState("");
  const [error, setError] = useState("");
  const [saving, setSaving] = useState(false);

  async function save(e) {
    e.preventDefault();
    setSaving(true);
    setMessage("");
    setError("");
    try {
      await api.put("/users/me", form);
      setMessage("Profile saved successfully.");
    } catch {
      setError("Could not save profile. Please try again.");
    } finally {
      setSaving(false);
    }
  }

  return (
    <form onSubmit={save} className="card max-w-xl">
      <h1 className="text-2xl font-bold">Profile</h1>
      <div className="mt-5 flex items-center gap-3">
        {form.profilePhotoUrl ? <img className="h-14 w-14 rounded-full object-cover" src={form.profilePhotoUrl} alt="" /> : <div className="grid h-14 w-14 place-items-center rounded-full bg-blue-50 font-semibold text-campus">{form.name?.[0] || "U"}</div>}
        <p className="text-sm text-slate-500">{form.email}</p>
      </div>
      <input className="input mt-5" required placeholder="Name" value={form.name || ""} onChange={(e) => setForm({ ...form, name: e.target.value })} />
      <input className="input mt-3" required placeholder="Phone" value={form.phone || ""} onChange={(e) => setForm({ ...form, phone: e.target.value })} />
      <input className="input mt-3" required placeholder="Department" value={form.department || ""} onChange={(e) => setForm({ ...form, department: e.target.value })} />
      <input className="input mt-3" placeholder="Profile photo URL" value={form.profilePhotoUrl || ""} onChange={(e) => setForm({ ...form, profilePhotoUrl: e.target.value })} />
      {message && <p className="mt-3 rounded-md bg-green-50 px-3 py-2 text-sm text-green-700">{message}</p>}
      {error && <p className="mt-3 rounded-md bg-red-50 px-3 py-2 text-sm text-red-700">{error}</p>}
      <button className="btn mt-5" disabled={saving}>{saving ? "Saving..." : "Save"}</button>
    </form>
  );
}
