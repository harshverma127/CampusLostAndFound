import { Link } from "react-router-dom";

export default function ItemCard({ item }) {
  const image = item.imageUrls?.[0] || "https://images.unsplash.com/photo-1523580846011-d3a5bc25702b?q=80&w=900&auto=format&fit=crop";

  return (
    <div className="card flex flex-col gap-3">
      <img src={image.startsWith("/uploads") ? `http://localhost:8080${image}` : image} alt="" className="h-40 rounded-md object-cover" />
      <div className="flex items-center justify-between gap-3">
        <h3 className="font-semibold">{item.title}</h3>
        <span className="rounded-full bg-slate-100 px-2 py-1 text-xs">{item.type}</span>
      </div>
      <p className="line-clamp-2 text-sm text-slate-600">{item.description}</p>
      <p className="text-sm text-slate-500">{item.category} - {item.location}</p>
      <Link className="btn-light" to={`/items/${item.id}`}>View Details</Link>
    </div>
  );
}
