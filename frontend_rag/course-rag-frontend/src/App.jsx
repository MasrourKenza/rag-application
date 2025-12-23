import Upload from "./Upload";
import Chat from "./Chat";
import Quiz from "./Quiz";
import "./index.css";

export default function App() {
  return (
    <div className="app-container">
      <h2>📘 Course RAG Assistant</h2>

      <Upload />
      <div className="divider" />

      <Chat />
      <div className="divider" />

      <Quiz />
    </div>
  );
}
