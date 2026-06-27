import { useEffect, useMemo, useState } from "react";
import api from "../services/api";

export default function ManageItems() {
  const [items, setItems] = useState([]);
  const [search, setSearch] = useState("");
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(true);

  function load() {
    setLoading(true);
    api.get("/items", { params: { size: 100, sort: "createdAt,desc" } })
      .then((res) => setItems(res.data.content || []))
      .catch(() => setError("Could not load items."))
      .finally(() => setLoading(false));
  }

  useEffect(load, []);

  const filteredItems = useMemo(() => {
    const term = search.toLowerCase();
    return items.filter((item) =>
      item.title?.toLowerCase().includes(term) ||
      item.category?.toLowerCase().includes(term) ||
      item.location?.toLowerCase().includes(term)
    );
  }, [items, search]);

  async function deleteItem(id) {
    if (!confirm("Delete this item?")) return;
    await api.delete(`/admin/items/${id}`);
    load();
  }

  return (
    <section className="card">
      <div className="flex flex-col gap-3 md:flex-row md:items-center md:justify-between">
        <h1 className="text-2xl font-bold">Manage Items</h1>
        <input className="input md:max-w-xs" placeholder="Search items" value={search} onChange={(e) => setSearch(e.target.value)} />
      </div>
      {error && <p className="mt-4 rounded-md bg-red-50 px-3 py-2 text-sm text-red-700">{error}</p>}
      {loading && <div className="mt-5 rounded-md bg-slate-50 p-3 text-sm text-slate-500">Loading items...</div>}
      {!loading && filteredItems.length === 0 && <div className="mt-5 rounded-md bg-slate-50 p-3 text-sm text-slate-500">No items available.</div>}
      {!loading && filteredItems.length > 0 && <div className="mt-5 overflow-x-auto">
        <table className="w-full text-left text-sm">
          <thead><tr className="border-b"><th className="py-2">Title</th><th>Type</th><th>Status</th><th>Category</th><th>Owner</th><th>Action</th></tr></thead>
          <tbody>
            {filteredItems.map((item) => (
              <tr key={item.id} className="border-b">
                <td className="py-3">{item.title}</td>
                <td>{item.type}</td>
                <td>{item.status}</td>
                <td>{item.category}</td>
                <td>{item.ownerName}</td>
                <td><button className="btn-light" onClick={() => deleteItem(item.id)}>Delete</button></td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>}
    </section>
  );
}
