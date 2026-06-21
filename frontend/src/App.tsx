import { Routes, Route, Navigate } from "react-router-dom";
import Dashboard from "./pages/Dashboard";

export default function App() {
  return (
    <div className="min-h-screen">
      <header className="border-b border-slate-700 px-6 py-4">
        <h1 className="text-xl font-semibold text-gold">Aureon</h1>
        <p className="text-xs text-slate-400">Gold Market Intelligence</p>
      </header>
      <main className="p-6">
        <Routes>
          <Route path="/" element={<Dashboard />} />
          <Route path="*" element={<Navigate to="/" replace />} />
        </Routes>
      </main>
    </div>
  );
}
