package com.playtale.playtale_core.domain.profile;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "tb_user_profile")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class UserProfile implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID userProfileId;

    private String userProfileBio;

    private UserWatchlist userWatchlist;

    private UserReputation userReputation;

    private List<UserRating> userRating;

    private FavoriteUserContent favoriteUserContent;

    public UserProfile() {
    }

    public UserProfile(UUID id) {
        this.id = id;
    }

    public UserProfile(UUID id, String bio) {
        this.id = id;
        this.bio = bio;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return false;
        if (!(o instanceof UserProfile that)) return false;
        return id != null && id.equals(that.getId());
    }

    @Override
    public int hashCode() {
        return UserProfile.class.hashCode();
    }

}
