package com.aegis.aegis_hub_chatBot_RAG.domain.enumeration;

/**
 * Fournisseur de LLM utilisé pour générer la réponse du chatbot.
 */
public enum LlmProvider {
    GROQ,   // Groq API — rapide, utilisé en développement
    GEMINI  // Google Gemini — utilisé en production
}
