package com.aegis.aegis_hub_chatBot_RAG.domain;

import com.aegis.aegis_hub_chatBot_RAG.domain.enumeration.SourceType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;

/**
 * Représente un fragment (chunk) de document textuel indexé dans le vector store pgvector.
 * Chaque chunk est une portion d'un document source découpé pour correspondre
 * à la fenêtre de contexte du modèle d'embedding.
 *
 * Note : le champ embedding (vector 768) est géré nativement par Spring AI VectorStore
 * et pgvector — il n'est pas déclaré ici pour éviter les conflits de mapping.
 */
@Entity
@Table(name = "document_chunks")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DocumentChunk extends BaseEntity {

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    /**
     * Nom ou chemin de la source d'origine.
     * Exemple : "AegisHub_Description.txt", "swagger-source-management.json"
     */
    @Column(nullable = false)
    private String source;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SourceType sourceType;

    /**
     * Identifiant du tenant propriétaire de ce chunk.
     * null = document commun à tous les tenants (documentation générale, OpenAPI).
     */
    private String tenantId;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        DocumentChunk that = (DocumentChunk) o;
        return Objects.equals(source, that.source)
                && sourceType == that.sourceType
                && Objects.equals(tenantId, that.tenantId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), source, sourceType, tenantId);
    }

    @Override
    public String toString() {
        return "DocumentChunk{" +
                "source='" + source + '\'' +
                ", sourceType=" + sourceType +
                ", tenantId='" + tenantId + '\'' +
                '}';
    }
}
