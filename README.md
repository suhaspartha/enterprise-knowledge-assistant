# Enterprise Knowledge Assistant

## Problem statement
Enterprises have internal documents (SOPs, manuals, incident logs, ERP documentation) that are hard to search efficiently.

Aim
- secure backend service
- ingests enterprise documents
- store embeddings in a vector database
- uses LLM APIs for answer generation
- track cost and usage
- deployable on Kubernetes

## Core Components
- API Layer (Spring Boot)
- Document Ingestion Service
- Embedding Service
- Vector Database (PostgreSQL + pgvector)
- LLM Provider (API-based)
- RAG Orchestrator
- Cost & Usage Tracker
- Auth Layer (JWT-based)
