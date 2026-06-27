import { useEffect, useState } from "react";
import api from "../services/api";

export default function Messages() {
  const [conversations, setConversations] = useState([]);
  const [messages, setMessages] = useState([]);
  const [active, setActive] = useState(null);

  useEffect(() => {
    api.get("/conversations").then((res) => setConversations(res.data));
  }, []);

  function open(conversation) {
    setActive(conversation);
    api.get(`/conversations/${conversation.id}/messages`).then((res) => setMessages(res.data));
  }

  return (
    <div className="grid gap-5 lg:grid-cols-[320px_1fr]">
      <section className="card">
        <h1 className="font-semibold">Conversations</h1>
        {conversations.map((c) => <button key={c.id} className="mt-3 block w-full rounded-md bg-slate-50 p-3 text-left text-sm" onClick={() => open(c)}>{c.item?.title}</button>)}
      </section>
      <section className="card">
        <h2 className="font-semibold">Messages</h2>
        <div className="mt-4 space-y-3">{messages.map((m) => <p key={m.id} className="rounded-md bg-blue-50 p-3 text-sm"><b>{m.senderName}:</b> {m.body}</p>)}</div>
        {!active && <p className="mt-4 text-sm text-slate-500">Open a conversation to view messages.</p>}
      </section>
    </div>
  );
}
