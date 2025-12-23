import { useState } from "react";
import axios from "axios";

export default function Chat() {

  const [question, setQuestion] = useState("");
  const [answer, setAnswer] = useState("");
  const [loading, setLoading] = useState(false);

  const ask = async () => {
    if (!question.trim()) {
      setAnswer("⚠️ Please enter a question.");
      return;
    }

    try {
      setLoading(true);
      setAnswer("⏳ Thinking...");

      const res = await axios.post(
        "http://localhost:8080/api/chat?courseId=java&sessionId=1",
        question,
        { headers: { "Content-Type": "text/plain" } }
      );

      setAnswer(res.data);
    } catch (error) {
      console.error(error);
      setAnswer(
        "❌ Error: " +
        (error.response?.data || error.message)
      );
    } finally {
      setLoading(false);
    }
  };

  return (
    <div>
      <h3>💬 Ask the Course</h3>

      <textarea
        rows="4"
        style={{ width: "100%" }}
        value={question}
        onChange={e => setQuestion(e.target.value)}
        placeholder="Ask a question from the PDF..."
      />

      <br /><br />

      <button onClick={ask} disabled={loading}>
        {loading ? "Thinking..." : "Ask"}
      </button>

      <pre style={{ whiteSpace: "pre-wrap", marginTop: "15px" }}>
        {answer}
      </pre>
    </div>
  );
}
