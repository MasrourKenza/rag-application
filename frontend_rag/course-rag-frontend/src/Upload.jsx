import axios from "axios";

export default function Upload() {

  const upload = async (e) => {
    try {
      const file = e.target.files[0];
      if (!file) return;

      const form = new FormData();
      form.append("file", file);

      await axios.post(
        "http://localhost:8080/api/pdf/upload?courseId=java",
        form
      );

      alert("✅ PDF uploaded & indexed successfully");
    } catch {
      alert("❌ Upload failed");
    }
  };

  return (
    <div className="card">
      <h3>📄 Upload Course PDF</h3>
      <input
        type="file"
        className="file-input"
        accept="application/pdf"
        onChange={upload}
      />
    </div>
  );
}
