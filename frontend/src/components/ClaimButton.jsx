import { useState } from "react";
import { Link } from "react-router-dom";
import { useAuth } from "../context/AuthContext";
import api from "../services/api";
import ClaimModal from "./ClaimModal";

function isReturned(item) {
  return ["RETURNED", "RESOLVED", "COMPLETED"].includes(String(item?.status || "").toUpperCase());
}

export default function ClaimButton({ item, onSuccess }) {
  const { user } = useAuth();
  const [open, setOpen] = useState(false);
  const [success, setSuccess] = useState("");
  const ownerId = item?.ownerId ?? item?.owner?.id;
  const isOwner = user && ownerId === user.id;
  const returned = isReturned(item);

  async function submitClaim(message) {
    await api.post("/claims", {
      itemId: item.id,
      proofDescription: message,
      message
    });
    setSuccess("Claim submitted. The owner can review it now.");
    onSuccess?.();
  }

  if (!user) {
    return <Link className="btn mt-6" to="/login">Login to submit a claim</Link>;
  }

  const disabled = isOwner || returned;
  const label = isOwner ? "You own this item" : returned ? "Item already returned" : "Submit Claim";

  return (
    <div className="mt-6">
      <button className="btn" type="button" onClick={() => setOpen(true)} disabled={disabled}>{label}</button>
      {success && <p className="mt-3 rounded-md bg-green-50 px-3 py-2 text-sm text-green-700">{success}</p>}
      {open && <ClaimModal item={item} onClose={() => setOpen(false)} onSubmit={submitClaim} />}
    </div>
  );
}
