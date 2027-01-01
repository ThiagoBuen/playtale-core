package com.playtale.playtale_core.domain.user;

import com.playtale.playtale_core.domain.profile.UserProfile;
import com.playtale.playtale_core.domain.profile.UserType;
import jakarta.persistence.*;

import java.io.Serial;
import java.io.Serializable;
import java.util.UUID;

@Entity
@Table(name = "tb_user")
public class User implements Serializable
{
    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID userId;
    private String userName;
    private String userEmail;
    private String documentNumber;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "user_profile",
                referencedColumnName = "id")
    private UserProfile userProfile;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserType userType;

    public User() {
    }

    public User(UUID id, String userName, String userEmail, String documentNumber) {
        super();
        this.id = id;
        this.userName = userName;
        this.userEmail = userEmail;
        this.documentNumber = documentNumber;
        this.userProfile = new UserProfile(null, "Test bio");
        this.userType = UserType.ACTIVE;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getDocumentNumber() {
        return documentNumber;
    }

    public void setDocumentNumber(String documentNumber) {
        this.documentNumber = documentNumber;
    }

    public UserProfile getUserProfile() {
        return userProfile;
    }

    public void setUserProfile(UserProfile userProfile) {
        this.userProfile = userProfile;
    }

    public UserType getUserType() {
        return userType;
    }

    public void setUserType(UserType userType) {
        this.userType = userType;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return false;
        if (!(o instanceof User that)) return false;
        return id != null && id.equals(that.getId());
    }

    @Override
    public int hashCode() {
        return User.class.hashCode();
    }


}
