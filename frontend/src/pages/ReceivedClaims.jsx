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

export default function ReceivedClaims() {
  const [claims, setClaims] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [updatingId, setUpdatingId] = useState(null);

  function load() {
    setLoading(true);
    api.get("/claims")
      .then((res) => setClaims(res.data))
      .catch((err) => setError(err?.response?.data?.message || "Could not load received claims."))
      .finally(() => setLoading(false));
  }

  useEffect(load, []);

  async function decide(id, status) {
    setUpdatingId(id);
    setError("");
    try {
      await api.put(`/claims/${id}`, null, { params: { status } });
      load();
    } catch (err) {
      setError(err?.response?.data?.message || "Could not update this claim.");
    } finally {
      setUpdatingId(null);
    }
  }

  return (
    <section className="card">
      <h1 className="text-2xl font-bold">Received Claims</h1>
      {loading && <div className="mt-4 rounded-md bg-slate-50 p-3 text-sm text-slate-500">Loading claims...</div>}
      {error && <p className="mt-4 rounded-md bg-red-50 px-3 py-2 text-sm text-red-700">{error}</p>}
      {!loading && !error && claims.length === 0 && <p className="mt-4 rounded-md bg-slate-50 p-3 text-sm text-slate-500">No claims received.</p>}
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
                <p className="mt-2 text-sm text-slate-600"><b>Claimant:</b> {claim.claimantName || claim.userName || claim.claimant?.name || "Not available"}</p>
                <p className="mt-2 text-sm text-slate-600"><b>Message:</b> {claimMessage(claim)}</p>
                <p className="mt-2 text-xs text-slate-500">{createdDate(claim)}</p>
                <div className="mt-4 flex gap-2">
                  <button className="btn-light" onClick={() => decide(claim.id, "APPROVED")} disabled={updatingId === claim.id}>Approve</button>
                  <button className="btn-light" onClick={() => decide(claim.id, "REJECTED")} disabled={updatingId === claim.id}>Reject</button>
                </div>
              </div>
            </div>
          </article>
        ))}
      </div>
    </section>
  );
}
