package org.example.carsmanagament.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "attachments")
public class Attachment {
    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    @NotNull
    @Column(name = "doc_id", nullable = false)
    private UUID docId;

    @NotNull
    @Column(name = "s3_key", nullable = false, length = Integer.MAX_VALUE)
    private String s3Key;

    @Column(name = "filename", length = Integer.MAX_VALUE)
    private String filename;

    @Column(name = "size")
    private Long size;

    @Column(name = "mime", length = Integer.MAX_VALUE)
    private String mime;

    @ColumnDefault("now()")
    @Column(name = "created_at")
    private OffsetDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doc_id", insertable = false, updatable = false)
    private Document document;

}