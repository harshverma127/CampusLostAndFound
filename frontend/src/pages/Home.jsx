import { Link } from "react-router-dom";

export default function Home() {
  return (
    <main className="min-h-screen bg-white">
      <section className="mx-auto grid max-w-6xl gap-8 px-6 py-16 lg:grid-cols-[1fr_420px] lg:items-center">
        <div>
          <p className="mb-3 text-sm font-semibold uppercase tracking-wide text-campus">Campus Lost & Found Exchange</p>
          <h1 className="text-4xl font-bold text-ink lg:text-6xl">Recover campus items without messy notice boards.</h1>
          <p className="mt-5 max-w-2xl text-lg text-slate-600">Students can report lost or found items, search listings, submit claims, and message each other from one clean web app.</p>
          <div className="mt-8 flex flex-wrap gap-3">
            <Link className="btn" to="/register">Create Account</Link>
            <Link className="btn-light" to="/login">Login</Link>
            <Link className="btn-light" to="/lost-items">Browse Lost</Link>
            <Link className="btn-light" to="/found-items">Browse Found</Link>
          </div>
        </div>
        <img className="h-[440px] rounded-lg object-cover shadow-md" src="https://images.unsplash.com/photo-1523240795612-9a054b0db644?q=80&w=1200&auto=format&fit=crop" alt="Students on campus" />
      </section>
    </main>
  );
}
