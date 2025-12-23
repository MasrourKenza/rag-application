import { useState } from "react";
import axios from "axios";

export default function Quiz() {

  const [quiz, setQuiz] = useState("");
  const [loading, setLoading] = useState(false);

  const generate = async () => {
    try {
      setLoading(true);
      setQuiz("⏳ Generating quiz...");

      const res = await axios.post(
        "http://localhost:8080/api/chat/quiz?courseId=java",
        "MapReduce",
        { headers: { "Content-Type": "text/plain" } }
      );

      setQuiz(res.data);
    } catch {
      setQuiz("❌ Quiz generation failed");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="card">
      <h3>🧠 Generate Quiz</h3>

      <button onClick={generate} disabled={loading}>
        {loading ? "Generating..." : "Generate Quiz"}
      </button>

      {quiz && <div className="output">{quiz}</div>}
    </div>
  );
}
