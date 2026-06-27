import { useEffect, useState } from "react";
import StatCard from "../components/StatCard";
import api from "../services/api";

export default function AdminDashboard() {
  const [dashboard, setDashboard] = useState(null);
  const [error, setError] = useState("");

  useEffect(() => {
    api.get("/dashboard/admin")
      .then((res) => setDashboard(res.data))
      .catch(() => setError("Could not load admin dashboard."));
  }, []);

  if (error) return <p className="rounded-md bg-red-50 px-3 py-2 text-sm text-red-700">{error}</p>;
  if (!dashboard) return <div className="card text-sm text-slate-500">Loading admin dashboard...</div>;

  return (
    <div>
      <h1 className="text-2xl font-bold">Admin Dashboard</h1>
      <div className="mt-6 grid gap-4 md:grid-cols-2 xl:grid-cols-3">
        <StatCard label="Total Users" value={dashboard.totalUsers} />
        <StatCard label="Total Items" value={dashboard.totalItems} />
        <StatCard label="Total Lost Items" value={dashboard.totalLostItems} />
        <StatCard label="Total Found Items" value={dashboard.totalFoundItems} />
        <StatCard label="Total Claims" value={dashboard.totalClaims} />
        <StatCard label="Total Returned Items" value={dashboard.totalReturnedItems} />
      </div>
    </div>
  );
}
