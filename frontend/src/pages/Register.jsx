import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { useAuth } from "../context/AuthContext";

export default function Register() {
  const { register } = useAuth();
  const navigate = useNavigate();
  const [form, setForm] = useState({ name: "", email: "", password: "", phone: "", department: "" });
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);

  async function submit(e) {
    e.preventDefault();
    if (form.password.length < 6) {
      setError("Password must be at least 6 characters.");
      return;
    }
    setLoading(true);
    setError("");
    try {
      await register(form);
      navigate("/app");
    } catch {
      setError("Could not create account. Please check your details.");
    } finally {
      setLoading(false);
    }
  }

  return (
    <main className="grid min-h-screen place-items-center px-4">
      <form onSubmit={submit} className="card w-full max-w-md">
        <h1 className="text-2xl font-bold">Create account</h1>
        {error && <p className="mt-3 rounded-md bg-red-50 p-3 text-sm text-red-700">{error}</p>}
        {Object.keys(form).map((key) => (
          <input key={key} className="input mt-3" required type={key === "password" ? "password" : key === "email" ? "email" : "text"} placeholder={key[0].toUpperCase() + key.slice(1)} value={form[key]} onChange={(e) => setForm({ ...form, [key]: e.target.value })} />
        ))}
        <button className="btn mt-5 w-full" disabled={loading}>{loading ? "Creating account..." : "Register"}</button>
        <p className="mt-4 text-sm text-slate-600">Already registered? <Link className="text-campus" to="/login">Login</Link></p>
      </form>
    </main>
  );
}
