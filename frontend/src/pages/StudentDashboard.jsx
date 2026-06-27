import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import StatCard from "../components/StatCard";
import api from "../services/api";

const fallbackImage = "https://images.unsplash.com/photo-1523580846011-d3a5bc25702b?q=80&w=900&auto=format&fit=crop";

function getImage(item) {
  const url = item?.imageUrls?.[0] || fallbackImage;
  return url.startsWith("/uploads") ? `http://localhost:8080${url}` : url;
}

function ItemList({ title, items }) {
  return (
    <section className="card">
      <h2 className="font-semibold">{title}</h2>
      <div className="mt-4 space-y-3">
        {items?.length ? items.map((item) => (
          <Link key={item.id} to={`/app/items/${item.id}`} className="flex gap-3 rounded-md border border-slate-200 p-3 hover:bg-slate-50">
            <img className="h-16 w-20 rounded-md object-cover" src={getImage(item)} alt="" />
            <div className="min-w-0">
              <p className="truncate text-sm font-semibold">{item.title}</p>
              <p className="text-xs text-slate-500">{item.category} - {item.location}</p>
              <p className="mt-1 text-xs text-slate-500">{new Date(item.createdAt).toLocaleDateString()}</p>
            </div>
          </Link>
        )) : <p className="rounded-md bg-slate-50 p-3 text-sm text-slate-500">No {title.toLowerCase()} found.</p>}
      </div>
    </section>
  );
}

function ClaimActivity({ claims }) {
  return (
    <section className="card">
      <h2 className="font-semibold">Recent Claim Activity</h2>
      <div className="mt-4 space-y-3">
        {claims?.length ? claims.map((claim) => (
          <div key={claim.id} className="rounded-md border border-slate-200 p-3">
            <div className="flex items-start justify-between gap-3">
              <p className="text-sm font-semibold">{claim.itemTitle}</p>
              <span className="rounded-full bg-slate-100 px-2 py-1 text-xs font-semibold">{claim.status}</span>
            </div>
            <p className="mt-2 line-clamp-2 text-sm text-slate-600">{claim.message}</p>
            <p className="mt-2 text-xs text-slate-500">{new Date(claim.createdAt).toLocaleString()}</p>
          </div>
        )) : <p className="rounded-md bg-slate-50 p-3 text-sm text-slate-500">No claims submitted.</p>}
      </div>
    </section>
  );
}

export default function StudentDashboard() {
  const [data, setData] = useState(null);
  const [error, setError] = useState("");

  useEffect(() => {
    api.get("/dashboard/student")
      .then((res) => setData(res.data))
      .catch(() => setError("Could not load dashboard."));
  }, []);

  if (error) return <p className="rounded-md bg-red-50 px-3 py-2 text-sm text-red-700">{error}</p>;
  if (!data) return <div className="card text-sm text-slate-500">Loading dashboard...</div>;

  return (
    <div>
      <h1 className="text-2xl font-bold">Student Dashboard</h1>

      <div className="mt-6 grid gap-4 md:grid-cols-2 xl:grid-cols-4">
        <StatCard label="Lost Items Posted" value={data.lostItems} />
        <StatCard label="Found Items Posted" value={data.foundItems} />
        <StatCard label="Claims Submitted" value={data.claimsSubmitted} />
        <StatCard label="Claims Approved" value={data.claimsApproved} />
      </div>

      <div className="mt-6 grid gap-5 xl:grid-cols-3">
        <ItemList title="Recent Lost Items" items={data.recentLostItems} />
        <ItemList title="Recent Found Items" items={data.recentFoundItems} />
        <ClaimActivity claims={data.recentClaims} />
      </div>
    </div>
  );
}
