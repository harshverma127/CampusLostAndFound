import { useEffect, useState } from "react";
import ItemCard from "../components/ItemCard";
import api from "../services/api";

const emptyFilters = {
  keyword: "",
  categoryId: "",
  status: "",
  location: ""
};

export default function ItemList({ type, title }) {
  const [items, setItems] = useState([]);
  const [categories, setCategories] = useState([]);
  const [filters, setFilters] = useState(emptyFilters);
  const [page, setPage] = useState(0);
  const [totalPages, setTotalPages] = useState(0);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    api.get("/categories").then((res) => setCategories(res.data));
  }, []);

  useEffect(() => {
    load(0);
  }, [type]);

  function cleanParams(nextPage) {
    const params = { ...filters, page: nextPage, size: 6, sort: "createdAt,desc" };
    if (type) params.type = type;
    Object.keys(params).forEach((key) => {
      if (params[key] === "") delete params[key];
    });
    return params;
  }

  function load(nextPage = page) {
    setLoading(true);
    setError("");
    api.get("/items", { params: cleanParams(nextPage) })
      .then((res) => {
        setItems(res.data.content || []);
        setPage(res.data.number || 0);
        setTotalPages(res.data.totalPages || 0);
      })
      .catch(() => setError("Could not load items. Please try again."))
      .finally(() => setLoading(false));
  }

  function updateFilter(name, value) {
    setFilters((current) => ({ ...current, [name]: value }));
  }

  function submit(e) {
    e.preventDefault();
    load(0);
  }

  return (
    <div className="mx-auto max-w-6xl">
      <h1 className="text-2xl font-bold">{title}</h1>
      <form onSubmit={submit} className="card mt-5 grid gap-3 md:grid-cols-5">
        <input className="input md:col-span-2" placeholder="Search by title or description" value={filters.keyword} onChange={(e) => updateFilter("keyword", e.target.value)} />
        <select className="input" value={filters.categoryId} onChange={(e) => updateFilter("categoryId", e.target.value)}>
          <option value="">All categories</option>
          {categories.map((category) => <option key={category.id} value={category.id}>{category.name}</option>)}
        </select>
        <select className="input" value={filters.status} onChange={(e) => updateFilter("status", e.target.value)}>
          <option value="">Any status</option>
          <option value="OPEN">Open</option>
          <option value="CLAIMED">Claimed</option>
          <option value="RETURNED">Returned</option>
          <option value="ARCHIVED">Archived</option>
        </select>
        <input className="input" placeholder="Location" value={filters.location} onChange={(e) => updateFilter("location", e.target.value)} />
        <button className="btn md:col-start-5" type="submit">Search</button>
      </form>

      {error && <p className="mt-5 rounded-md bg-red-50 px-3 py-2 text-sm text-red-700">{error}</p>}
      {loading ? (
        <div className="card mt-6 text-sm text-slate-500">Loading items...</div>
      ) : items.length ? (
        <div className="mt-6 grid gap-4 md:grid-cols-2 xl:grid-cols-3">
          {items.map((item) => <ItemCard key={item.id} item={item} />)}
        </div>
      ) : (
        <div className="card mt-6 text-sm text-slate-500">No {type ? type.toLowerCase() : ""} items found.</div>
      )}

      <div className="mt-6 flex items-center justify-between gap-3">
        <button className="btn-light" disabled={page === 0} onClick={() => load(page - 1)}>Previous</button>
        <p className="text-sm text-slate-600">Page {totalPages ? page + 1 : 0} of {totalPages}</p>
        <button className="btn-light" disabled={!totalPages || page + 1 >= totalPages} onClick={() => load(page + 1)}>Next</button>
      </div>
    </div>
  );
}
