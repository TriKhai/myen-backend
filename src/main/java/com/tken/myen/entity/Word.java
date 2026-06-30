package com.tken.myen.entity;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.tken.myen.entity.enums.AiStatus;

import jakarta.persistence.*;

@Entity
@Table(name = "WORD")
public class Word {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "topic_id", nullable = false)
    private Topic topic;

    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL)
    private List<Example> examples;

    private String word;
    private String phonetic;
    private String partOfSpeech;
    private String definition;
    private String viMeaning;
    private String source;

    @Enumerated(EnumType.STRING)
    private AiStatus aiStatus;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // *==== Contructor
    public Word() {}

    public Word(
        String word,
        String phonetic,
        String partOfSpeech,
        String definition,
        String viMeaning,
        AiStatus aiStatus,
        String source
    ) {
        this.word = word;
        this.phonetic = phonetic;
        this.partOfSpeech = partOfSpeech;
        this.definition = definition;
        this.viMeaning = viMeaning;
        this.aiStatus = aiStatus;
        this.source = source;
    }

    // *==== Getter
    public UUID getId() { return id; }
    public String getWord() { return word; }
    public String getPhonetic() { return phonetic; }
    public String getPartOfSpeech() { return partOfSpeech; }
    public String getDefinition() { return definition; }
    public String getViMeaning() { return viMeaning; }
    public String getSource() { return source; }
    public AiStatus getAiStatus() { return aiStatus; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public Topic getTopic() { return topic; }
    public List<Example> getExamples() { return examples; }

    // *==== Setter
    public void setId(UUID id) { this.id = id; }
    public void setWord(String word) { this.word = word; }
    public void setPhonetic(String phonetic) { this.phonetic = phonetic; }
    public void setPartOfSpeech(String partOfSpeech) { this.partOfSpeech = partOfSpeech; }
    public void setDefinition(String definition) { this.definition = definition; }
    public void setViMeaning(String viMeaning) { this.viMeaning = viMeaning; }
    public void setSource(String source) { this.source = source; }
    public void setAiStatus(AiStatus aiStatus) { this.aiStatus = aiStatus; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    public void setTopic(Topic topic) { this.topic = topic; }
    public void setExamples(List<Example> examples) { this.examples = examples; }

    @PrePersist
    protected void onCreate() { createdAt = LocalDateTime.now(); }

    @PreUpdate
    protected void onUpdate() { updatedAt = LocalDateTime.now(); }

    
}
