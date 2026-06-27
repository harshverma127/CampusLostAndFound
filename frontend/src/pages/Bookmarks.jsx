import { useEffect, useState } from "react";
import api from "../services/api";

export default function Bookmarks() {
  const [bookmarks, setBookmarks] = useState([]);

  useEffect(() => {
    api.get("/bookmarks").then((res) => setBookmarks(res.data));
  }, []);

  return (
    <section className="card">
      <h1 className="text-2xl font-bold">Bookmarks</h1>
      <div className="mt-4 space-y-3">
        {bookmarks.map((bookmark) => <p key={bookmark.id} className="rounded-md bg-slate-50 p-3">{bookmark.item?.title}</p>)}
        {!bookmarks.length && <p className="text-sm text-slate-500">No bookmarks yet.</p>}
      </div>
    </section>
  );
}
