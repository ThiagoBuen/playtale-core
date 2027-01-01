package com.playtale.playtale_core.domain.profile;

import com.playtale.playtale_core.domain.content.ContentScore;
import jakarta.persistence.*;

import java.io.Serial;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tb_user_rating")
public class UserRating
{
    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID userRatingId;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "user_profile",
            referencedColumnName = "user_id")
    private UUID userId;

    private UUID contentId;

    private ContentScore contentScore;

    private LocalDateTime reviewAddedAt;
}
