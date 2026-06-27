import { useEffect, useState } from "react";
import { Link, useNavigate, useParams } from "react-router-dom";
import { useAuth } from "../context/AuthContext";
import ClaimButton from "../components/ClaimButton";
import api from "../services/api";

export default function ItemDetails() {
  const { id } = useParams();
  const navigate = useNavigate();
  const { user } = useAuth();
  const [item, setItem] = useState(null);
  const [matches, setMatches] = useState([]);
  const isOwner = user && item?.ownerId === user.id;

  useEffect(() => {
    api.get(`/items/${id}`).then((res) => setItem(res.data));
    api.get(`/items/${id}/matches`).then((res) => setMatches(res.data));
  }, [id]);

  async function deleteItem() {
    if (!confirm("Delete this item?")) return;
    await api.delete(`/items/${item.id}`);
    navigate("/app/search");
  }

  if (!item) return <div className="card text-sm text-slate-500">Loading item details...</div>;

  return (
    <div className="grid gap-5 lg:grid-cols-[1fr_340px]">
      <section className="card">
        <div className="flex flex-wrap items-start justify-between gap-3">
          <h1 className="text-2xl font-bold">{item.title}</h1>
          {isOwner && (
            <div className="flex gap-2">
              <Link className="btn-light" to={`/app/items/${item.id}/edit`}>Edit</Link>
              <button className="btn-light" onClick={deleteItem}>Delete</button>
            </div>
          )}
        </div>
        {item.imageUrls?.length > 0 && (
          <div className="mt-5 grid gap-3 sm:grid-cols-2">
            {item.imageUrls.map((url) => (
              <img key={url} className="h-56 w-full rounded-md object-cover" src={url.startsWith("/uploads") ? `http://localhost:8080${url}` : url} alt="" />
            ))}
          </div>
        )}
        <p className="mt-2 text-slate-600">{item.description}</p>
        <div className="mt-5 grid gap-3 text-sm md:grid-cols-2">
          <p><b>Type:</b> {item.type}</p><p><b>Status:</b> {item.status}</p>
          <p><b>Category:</b> {item.category}</p><p><b>Location:</b> {item.location}</p>
          <p><b>Brand:</b> {item.brand || "Not specified"}</p><p><b>Color:</b> {item.color || "Not specified"}</p>
          <p><b>Date:</b> {item.incidentDate}</p><p><b>Posted by:</b> {item.ownerName}</p>
        </div>
        <ClaimButton item={item} />
      </section>
      <section className="card">
        <h2 className="font-semibold">Possible Matches</h2>
        <div className="mt-3 space-y-3">
          {matches.length ? matches.map((match) => <p key={match.itemId} className="rounded-md bg-slate-50 p-3 text-sm">{match.title}<br /><b>{match.label}</b></p>) : <p className="rounded-md bg-slate-50 p-3 text-sm text-slate-500">No possible matches found.</p>}
        </div>
      </section>
    </div>
  );
}
