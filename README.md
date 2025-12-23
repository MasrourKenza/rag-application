# 📘 Course RAG Application

A complete **Retrieval-Augmented Generation (RAG)** application that allows users to upload **course PDF materials** and interact with them through **question answering and quiz generation**, with all responses **strictly grounded in the document content**.

This project is **fully local**, runs with **lightweight LLMs**, and is designed for **educational use cases** such as courses, lectures, and study materials.

RAG Application/
├── course-rag        (backend)
├── frontend_rag      (frontend)
├── diagrams
├── README.md

---

## Graphical Abstract – RAG Pipeline

![RAG Architecture](diagrams/rag-architecture.png)

---

## What Is This Project?

This system implements a **Retrieval-Augmented Generation (RAG)** pipeline where:

- PDFs are ingested and transformed into vector embeddings  
- Relevant document chunks are retrieved using semantic search  
- A local LLM generates answers and quizzes **only from retrieved content**

❗ The LLM is **not allowed to hallucinate** or answer outside the uploaded documents.

---

## High-Level Architecture

The system is composed of three main layers:

### Frontend Layer (User Interface)
- Built with **React + Vite**
- Allows users to:
  - Upload PDF files
  - Ask questions about course content
  - Generate quizzes
- Communicates with the backend using **REST APIs**

### Backend Layer (RAG Engine)
- Built with **Spring Boot**
- Handles:
  - PDF ingestion and processing
  - Embedding generation
  - Retrieval logic
  - Prompt construction
  - LLM interaction

### AI & Data Layer
- **Embedding Model**: `nomic-embed-text` (via Ollama)
- **Vector Database**: ChromaDB (Docker)
- **LLM**: `phi` (lightweight local model via Ollama)

---

## End-to-End RAG Workflow

###  PDF Ingestion
1. User uploads a PDF
2. Backend extracts text using **Apache PDFBox**
3. Text is split into overlapping chunks
4. Each chunk is converted into embeddings
5. Embeddings are stored in **ChromaDB**, isolated per course

---

###  Question Answering / Quiz Generation
1. User submits a question or quiz request
2. The question is embedded
3. ChromaDB performs **semantic similarity search**
4. Top-K relevant chunks are retrieved
5. Retrieved context is injected into the prompt
6. The LLM generates:
   - An answer **or**
   - A quiz (questions + answers)
7. Response is returned to the frontend

---

##  Tech Stack

### Backend
- Java 15+
- Spring Boot 2.7
- LangChain4j 0.31.0
- Apache PDFBox

### AI & Data
- Ollama (local inference)
- LLM: `phi`
- Embeddings: `nomic-embed-text`
- Vector Database: ChromaDB (Docker)

### Frontend
- React
- Vite
- Axios

---

##  Features

- Upload PDF course materials  
-  Automatic chunking and embedding generation  
-  Semantic search using vector similarity  
-  Chat interface grounded in PDF content  
-  Quiz generation from course materials  
-  Multi-course isolation (one vector collection per course)  
-  Fully local execution (no external APIs)  

---

##  How to Run the Project

### 1️ Start ChromaDB (Vector Database)

```bash
docker run -p 8000:8000 chromadb/chroma:0.4.15
```

### 2 Install Ollama Models

```bash
ollama pull phi
ollama pull nomic-embed-text
```

### 3 Start the Backend (Spring Boot)

```bash
cd backend
mvn spring-boot:run
```

### 4 Start the Frontend (React)

```bash
cd frontend
npm install
npm run dev
```
