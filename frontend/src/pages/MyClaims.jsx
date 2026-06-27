import { useEffect, useState } from "react";
import api from "../services/api";

const fallbackImage = "https://images.unsplash.com/photo-1523580846011-d3a5bc25702b?q=80&w=900&auto=format&fit=crop";

function imageUrl(claim) {
  const url = claim.itemImageUrl || claim.imageUrl || claim.item?.imageUrls?.[0] || claim.item?.imageUrl || fallbackImage;
  return url.startsWith?.("/uploads") ? `http://localhost:8080${url}` : url;
}

function claimMessage(claim) {
  return claim.claimMessage || claim.message || claim.proofDescription || claim.description || "No message provided.";
}

function createdDate(claim) {
  const value = claim.createdAt || claim.createdDate || claim.submittedAt;
  return value ? new Date(value).toLocaleString() : "Not available";
}

export default function MyClaims() {
  const [claims, setClaims] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    api.get("/claims/my")
      .then((res) => setClaims(res.data))
      .catch((err) => setError(err?.response?.data?.message || "Could not load your claims."))
      .finally(() => setLoading(false));
  }, []);

  return (
    <section className="card">
      <h1 className="text-2xl font-bold">My Claims</h1>
      {loading && <div className="mt-4 rounded-md bg-slate-50 p-3 text-sm text-slate-500">Loading claims...</div>}
      {error && <p className="mt-4 rounded-md bg-red-50 px-3 py-2 text-sm text-red-700">{error}</p>}
      {!loading && !error && claims.length === 0 && <p className="mt-4 rounded-md bg-slate-50 p-3 text-sm text-slate-500">No claims submitted.</p>}
      <div className="mt-5 grid gap-4">
        {claims.map((claim) => (
          <article key={claim.id} className="rounded-md border border-slate-200 p-4">
            <div className="flex flex-col gap-4 md:flex-row">
              <img className="h-32 w-full rounded-md object-cover md:w-44" src={imageUrl(claim)} alt="" />
              <div className="flex-1">
                <div className="flex flex-wrap items-start justify-between gap-2">
                  <h2 className="font-semibold">{claim.itemTitle || claim.item?.title || "Item"}</h2>
                  <span className="rounded-full bg-slate-100 px-2 py-1 text-xs font-semibold">{claim.status}</span>
                </div>
                <p className="mt-2 text-sm text-slate-600"><b>Owner:</b> {claim.ownerName || claim.itemOwnerName || claim.item?.ownerName || "Not available"}</p>
                <p className="mt-2 text-sm text-slate-600"><b>Message:</b> {claimMessage(claim)}</p>
                <p className="mt-2 text-xs text-slate-500">{createdDate(claim)}</p>
              </div>
            </div>
          </article>
        ))}
      </div>
    </section>
  );
}
