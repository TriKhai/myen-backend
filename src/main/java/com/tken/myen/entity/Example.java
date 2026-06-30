package com.tken.myen.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.*;

@Entity
@Table(name = "EXAMPLE")
public class Example {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "word_id", nullable = false)
    private Word word;

    private String sentence;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // *==== Contructor
    public Example() {}

    public Example(String sentence) { this.sentence = sentence; }

    // *==== Getter
    public UUID getId() { return id; }
    public String getSentence() { return sentence; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public Word getWord() { return word; }

    // *==== Setter
    public void setId(UUID id) { this.id = id; }
    public void setSentence(String sentence) { this.sentence = sentence; }
    public void setWord(Word word) { this.word = word; }

    @PrePersist
    protected void onCreate() { createdAt = LocalDateTime.now(); }

    @PreUpdate
    protected void onUpdate() { updatedAt = LocalDateTime.now(); }

}
