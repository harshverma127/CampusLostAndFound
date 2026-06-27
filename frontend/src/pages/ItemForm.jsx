import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import api from "../services/api";

export default function ItemForm() {
  const navigate = useNavigate();
  const { id } = useParams();
  const isEdit = Boolean(id);
  const [categories, setCategories] = useState([]);
  const [form, setForm] = useState({ title: "", description: "", type: "LOST", categoryId: "", brand: "", color: "", location: "", incidentDate: "", reward: 0, imageUrls: [] });
  const [saving, setSaving] = useState(false);
  const [uploading, setUploading] = useState(false);
  const [error, setError] = useState("");

  useEffect(() => {
    api.get("/categories").then((res) => setCategories(res.data));
    if (isEdit) {
      api.get(`/items/${id}`).then((res) => {
        const item = res.data;
        setForm({
          title: item.title || "",
          description: item.description || "",
          type: item.type || "LOST",
          categoryId: item.categoryId || "",
          brand: item.brand || "",
          color: item.color || "",
          location: item.location || "",
          incidentDate: item.incidentDate || "",
          reward: item.reward || 0,
          imageUrls: item.imageUrls || []
        });
      });
    }
  }, [id, isEdit]);

  async function upload(e) {
    const files = Array.from(e.target.files || []);
    if (!files.length) return;
    setUploading(true);
    setError("");
    const uploaded = [];
    try {
      for (const file of files) {
        const data = new FormData();
        data.append("file", file);
        const res = await api.post("/uploads", data);
        uploaded.push(res.data.url);
      }
      setForm((current) => ({ ...current, imageUrls: [...current.imageUrls, ...uploaded] }));
    } catch {
      setError("Could not upload image. Please try a different file.");
    } finally {
      setUploading(false);
      e.target.value = "";
    }
  }

  function removeImage(url) {
    setForm({ ...form, imageUrls: form.imageUrls.filter((imageUrl) => imageUrl !== url) });
  }

  async function submit(e) {
    e.preventDefault();
    if (!form.categoryId) {
      setError("Please choose a category.");
      return;
    }
    setSaving(true);
    setError("");
    try {
      const payload = { ...form, categoryId: Number(form.categoryId), reward: Number(form.reward || 0) };
      const res = isEdit ? await api.put(`/items/${id}`, payload) : await api.post("/items", payload);
      navigate(`/app/items/${res.data.id}`);
    } catch {
      setError("Could not save item. Please check the form and try again.");
    } finally {
      setSaving(false);
    }
  }

  return (
    <form onSubmit={submit} className="card max-w-3xl">
      <h1 className="text-2xl font-bold">{isEdit ? "Edit Item" : "Report Item"}</h1>
      <div className="mt-5 grid gap-3 md:grid-cols-2">
        <input className="input md:col-span-2" required maxLength="140" placeholder="Title" value={form.title} onChange={(e) => setForm({ ...form, title: e.target.value })} />
        <select className="input" required value={form.type} onChange={(e) => setForm({ ...form, type: e.target.value })}><option>LOST</option><option>FOUND</option></select>
        <select className="input" required value={form.categoryId} onChange={(e) => setForm({ ...form, categoryId: e.target.value })}><option value="">Category</option>{categories.map((c) => <option key={c.id} value={c.id}>{c.name}</option>)}</select>
        <input className="input" placeholder="Brand" value={form.brand} onChange={(e) => setForm({ ...form, brand: e.target.value })} />
        <input className="input" placeholder="Color" value={form.color} onChange={(e) => setForm({ ...form, color: e.target.value })} />
        <input className="input" required placeholder="Location" value={form.location} onChange={(e) => setForm({ ...form, location: e.target.value })} />
        <input className="input" required type="date" value={form.incidentDate} onChange={(e) => setForm({ ...form, incidentDate: e.target.value })} />
        <input className="input" type="number" placeholder="Reward" value={form.reward} onChange={(e) => setForm({ ...form, reward: e.target.value })} />
        <input className="input" type="file" multiple accept="image/*" onChange={upload} disabled={uploading} />
        <textarea className="input md:col-span-2" required maxLength="1200" rows="5" placeholder="Description" value={form.description} onChange={(e) => setForm({ ...form, description: e.target.value })} />
      </div>
      {uploading && <p className="mt-3 text-sm text-slate-500">Uploading image...</p>}
      {error && <p className="mt-3 rounded-md bg-red-50 px-3 py-2 text-sm text-red-700">{error}</p>}
      {form.imageUrls.length > 0 && (
        <div className="mt-4 grid gap-3 sm:grid-cols-3">
          {form.imageUrls.map((url) => (
            <div key={url} className="rounded-md border border-slate-200 p-2">
              <img className="h-28 w-full rounded object-cover" src={url.startsWith("/uploads") ? `http://localhost:8080${url}` : url} alt="" />
              <button className="btn-light mt-2 w-full" type="button" onClick={() => removeImage(url)}>Remove</button>
            </div>
          ))}
        </div>
      )}
      <button className="btn mt-5" disabled={saving}>{saving ? "Saving..." : isEdit ? "Save Changes" : "Publish"}</button>
    </form>
  );
}
