import { useState } from "react";

function getErrorMessage(error) {
  return error?.response?.data?.message || error?.response?.data?.error || error?.message || "Could not submit your claim. Please try again.";
}

export default function ClaimModal({ item, onClose, onSubmit }) {
  const [message, setMessage] = useState("");
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);

  async function submit(e) {
    e.preventDefault();
    const value = message.trim();
    if (value.length < 10) {
      setError("Please add a little more detail so the owner can verify your claim.");
      return;
    }

    setLoading(true);
    setError("");
    try {
      await onSubmit(value);
      onClose();
    } catch (err) {
      setError(getErrorMessage(err));
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="fixed inset-0 z-50 grid place-items-center bg-slate-900/50 p-4">
      <form onSubmit={submit} className="w-full max-w-lg rounded-lg border border-slate-200 bg-white p-5 shadow-xl">
        <div className="flex items-start justify-between gap-4">
          <div>
            <h2 className="text-xl font-bold">Submit Claim</h2>
            <p className="mt-1 text-sm text-slate-500">{item?.title}</p>
          </div>
          <button type="button" className="btn-light px-3" onClick={onClose} disabled={loading}>Cancel</button>
        </div>

        <label className="mt-5 block text-sm font-semibold text-slate-700" htmlFor="claim-message">Claim message</label>
        <textarea
          id="claim-message"
          className="input mt-2 min-h-32"
          placeholder="Describe why this item belongs to you."
          value={message}
          onChange={(e) => setMessage(e.target.value)}
          disabled={loading}
        />

        {error && <p className="mt-3 rounded-md bg-red-50 px-3 py-2 text-sm text-red-700">{error}</p>}

        <div className="mt-5 flex justify-end gap-2">
          <button type="button" className="btn-light" onClick={onClose} disabled={loading}>Cancel</button>
          <button type="submit" className="btn" disabled={loading}>{loading ? "Submitting..." : "Submit Claim"}</button>
        </div>
      </form>
    </div>
  );
}
