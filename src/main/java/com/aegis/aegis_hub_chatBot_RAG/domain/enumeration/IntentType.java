package com.aegis.aegis_hub_chatBot_RAG.domain.enumeration;

/**
 * Type d'intention détectée dans la question de l'utilisateur.
 * Chaque valeur correspond à un domaine fonctionnel d'AegisHub.
 */
public enum IntentType {
    DEVICE_QUERY,       // question sur les devices ESL (étiquettes)
    USER_QUERY,         // question sur les utilisateurs de la plateforme
    SOURCE_QUERY,       // question sur les sources FTP ou connecteurs
    WORKFLOW_QUERY,     // question sur les workflows d'automatisation
    PUBLICATION_QUERY,  // question sur les publications de prix/promotions
    TENANT_QUERY,       // question sur les tenants (clients) de la plateforme
    TEMPLATE_QUERY,     // question sur les templates graphiques ESL
    DOC_QUERY,          // question sur la documentation AegisHub
    UNKNOWN             // intention non reconnue — fallback générique
}
