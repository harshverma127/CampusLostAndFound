import { useEffect, useState } from "react";
import api from "../services/api";

export default function Activity() {
  const [items, setItems] = useState([]);

  useEffect(() => {
    api.get("/activity/me").then((res) => setItems(res.data));
  }, []);

  return (
    <section className="card">
      <h1 className="text-2xl font-bold">Activity History</h1>
      <div className="mt-4 space-y-3">
        {items.length ? items.map((item) => (
          <div key={item.id} className="rounded-md border border-slate-200 p-3">
            <div className="flex flex-wrap items-center justify-between gap-2">
              <p className="font-semibold">{item.action.replaceAll("_", " ")}</p>
              <p className="text-xs text-slate-500">{new Date(item.createdAt).toLocaleString()}</p>
            </div>
            <p className="mt-1 text-sm text-slate-600">{item.details}</p>
          </div>
        )) : <p className="text-sm text-slate-600">No activity recorded yet.</p>}
      </div>
    </section>
  );
}
