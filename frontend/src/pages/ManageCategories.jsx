import { useEffect, useState } from "react";
import api from "../services/api";

const emptyForm = { name: "", description: "", active: true };

export default function ManageCategories() {
  const [categories, setCategories] = useState([]);
  const [form, setForm] = useState(emptyForm);
  const [editingId, setEditingId] = useState(null);
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(true);

  function load() {
    setLoading(true);
    api.get("/categories")
      .then((res) => setCategories(res.data))
      .catch(() => setError("Could not load categories."))
      .finally(() => setLoading(false));
  }

  useEffect(load, []);

  async function submit(e) {
    e.preventDefault();
    if (!form.name.trim()) {
      setError("Category name is required.");
      return;
    }
    try {
      if (editingId) {
        await api.put(`/categories/${editingId}`, form);
      } else {
        await api.post("/categories", form);
      }
      setForm(emptyForm);
      setEditingId(null);
      setError("");
      load();
    } catch {
      setError("Could not save category.");
    }
  }

  function edit(category) {
    setEditingId(category.id);
    setForm({ name: category.name || "", description: category.description || "", active: category.active ?? true });
  }

  async function deleteCategory(id) {
    if (!confirm("Delete this category?")) return;
    await api.delete(`/categories/${id}`);
    load();
  }

  return (
    <div className="grid gap-5 lg:grid-cols-[360px_1fr]">
      <section className="card">
        <h1 className="text-2xl font-bold">{editingId ? "Edit Category" : "Add Category"}</h1>
        <form className="mt-5 space-y-3" onSubmit={submit}>
          <input className="input" placeholder="Name" value={form.name} onChange={(e) => setForm({ ...form, name: e.target.value })} />
          <textarea className="input" rows="4" placeholder="Description" value={form.description} onChange={(e) => setForm({ ...form, description: e.target.value })} />
          <label className="flex items-center gap-2 text-sm text-slate-700">
            <input type="checkbox" checked={form.active} onChange={(e) => setForm({ ...form, active: e.target.checked })} />
            Active
          </label>
          {error && <p className="rounded-md bg-red-50 px-3 py-2 text-sm text-red-700">{error}</p>}
          <div className="flex gap-2">
            <button className="btn" type="submit">{editingId ? "Update" : "Add"}</button>
            {editingId && <button className="btn-light" type="button" onClick={() => { setEditingId(null); setForm(emptyForm); }}>Cancel</button>}
          </div>
        </form>
      </section>

      <section className="card">
        <h2 className="font-semibold">Categories</h2>
        {loading && <div className="mt-4 rounded-md bg-slate-50 p-3 text-sm text-slate-500">Loading categories...</div>}
        {!loading && categories.length === 0 && <div className="mt-4 rounded-md bg-slate-50 p-3 text-sm text-slate-500">No categories available.</div>}
        {!loading && categories.length > 0 && <div className="mt-4 overflow-x-auto">
          <table className="w-full text-left text-sm">
            <thead><tr className="border-b"><th className="py-2">Name</th><th>Description</th><th>Status</th><th>Action</th></tr></thead>
            <tbody>
              {categories.map((category) => (
                <tr key={category.id} className="border-b">
                  <td className="py-3">{category.name}</td>
                  <td>{category.description}</td>
                  <td>{category.active ? "Active" : "Inactive"}</td>
                  <td className="flex gap-2 py-2">
                    <button className="btn-light" onClick={() => edit(category)}>Edit</button>
                    <button className="btn-light" onClick={() => deleteCategory(category.id)}>Delete</button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>}
      </section>
    </div>
  );
}
