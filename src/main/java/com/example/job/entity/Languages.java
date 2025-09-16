package com.example.job.entity;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "languages")
public class Languages {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Column(columnDefinition = "JSON")
    private String languagesJson; // DB me JSON

    @Transient
    private List<String> languages; // Java me List

    public void setLanguages(List<String> languages) {
        this.languages = languages;
        try {
            ObjectMapper mapper = new ObjectMapper();
            this.languagesJson = mapper.writeValueAsString(languages);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error converting list to JSON", e);
        }
    }

    @SuppressWarnings("unchecked")
    public List<String> getLanguages() {
        if (languages == null && languagesJson != null) {
            try {
                ObjectMapper mapper = new ObjectMapper();
                languages = mapper.readValue(languagesJson, List.class);
            } catch (Exception e) {
                throw new RuntimeException("Error converting JSON to list", e);
            }
        }
        return languages;
    }


    // Getters/Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getLanguagesJson() {
        return languagesJson;
    }
    public void setLanguagesJson(String languagesJson) {
        this.languagesJson = languagesJson;
    }

    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }
 
}
