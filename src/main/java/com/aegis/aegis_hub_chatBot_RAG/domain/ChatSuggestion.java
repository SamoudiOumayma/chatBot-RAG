package com.aegis.aegis_hub_chatBot_RAG.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;

/**
 * Suggestion de question affichée dans l'interface du chatbot.
 * Permet de guider les utilisateurs vers les fonctionnalités disponibles.
 * Peut être globale (tenantId = null) ou spécifique à un client.
 */
@Entity
@Table(name = "chat_suggestions")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChatSuggestion extends BaseEntity {

    /**
     * Texte de la question suggérée, affiché dans l'UI.
     * Exemple : "Combien de devices sont offline ?"
     */
    @Column(columnDefinition = "TEXT", nullable = false)
    private String question;

    /**
     * Catégorie métier pour regrouper les suggestions.
     * Exemples : "devices", "promotions", "documentation", "workflows"
     */
    private String category;

    /**
     * Identifiant du tenant cible.
     * null = suggestion commune à tous les tenants de la plateforme.
     */
    private String tenantId;

    /**
     * Ordre d'affichage dans la liste (valeur croissante, 0 = premier).
     * @Builder.Default : initialise à 0 même via le builder Lombok.
     */
    @Builder.Default
    private Integer displayOrder = 0;

    /**
     * Indique si la suggestion est visible dans l'interface.
     * false = désactivée sans suppression physique (soft disable).
     * @Builder.Default : active par défaut à la création.
     */
    @Builder.Default
    private boolean active = true;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        ChatSuggestion that = (ChatSuggestion) o;
        return Objects.equals(question, that.question)
                && Objects.equals(tenantId, that.tenantId)
                && Objects.equals(category, that.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), question, tenantId, category);
    }

    @Override
    public String toString() {
        return "ChatSuggestion{" +
                "question='" + question + '\'' +
                ", category='" + category + '\'' +
                ", tenantId='" + tenantId + '\'' +
                ", displayOrder=" + displayOrder +
                ", active=" + active +
                '}';
    }
}
