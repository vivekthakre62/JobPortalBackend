package com.example.job.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.util.List;

@Entity
public class Preference {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String lookingFor;
    private String workTime;

    // store as JSON string in DB
    @Lob
    private String locationsJson;

    @Transient
    private List<String> locations;

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;

    // 🔹 Default constructor
    public Preference() {}

    // 🔹 All args constructor
    public Preference(Long id, String lookingFor, String workTime, List<String> locations, User user) throws IOException {
        this.id = id;
        this.lookingFor = lookingFor;
        this.workTime = workTime;
        this.setLocations(locations); // converts list to JSON
        this.user = user;
    }

    // ✅ Convert List -> JSON and store in DB
    public void setLocations(List<String> locations) throws IOException {
        this.locations = locations;
        ObjectMapper mapper = new ObjectMapper();
        this.locationsJson = (locations != null) ? mapper.writeValueAsString(locations) : null;
    }

    // ✅ Convert JSON -> List when reading from DB
    public List<String> getLocations() {
        if (this.locations == null && this.locationsJson != null) {
            try {
                ObjectMapper mapper = new ObjectMapper();
                this.locations = mapper.readValue(this.locationsJson, new TypeReference<List<String>>() {});
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return this.locations;
    }

    // Other getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLookingFor() { return lookingFor; }
    public void setLookingFor(String lookingFor) { this.lookingFor = lookingFor; }

    public String getWorkTime() { return workTime; }
    public void setWorkTime(String workTime) { this.workTime = workTime; }

    public User getUser() { return user; }
    public void setUser(User user2) { this.user = user2; }
}
