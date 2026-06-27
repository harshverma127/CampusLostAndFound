import { useEffect, useState } from "react";
import api from "../services/api";

export default function Notifications() {
  const [items, setItems] = useState([]);

  function load() {
    api.get("/notifications").then((res) => setItems(res.data));
  }

  useEffect(load, []);

  async function markRead(id) {
    await api.put(`/notifications/${id}/read`);
    load();
  }

  return (
    <section className="card">
      <h1 className="text-2xl font-bold">Notifications</h1>
      <div className="mt-4 space-y-3">
        {items.map((item) => <div key={item.id} className="rounded-md border p-3"><b>{item.title}</b><p className="text-sm text-slate-600">{item.message}</p><button className="btn-light mt-2" onClick={() => markRead(item.id)}>Mark read</button></div>)}
      </div>
    </section>
  );
}
