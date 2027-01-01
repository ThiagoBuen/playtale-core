package com.playtale.playtale_core.domain.profile;

import com.playtale.playtale_core.domain.rating.UserReputationLevel;

import java.util.UUID;

public class UserReputation {


    private UUID userReputationId;

    private UUID userId;

    private int userScore;

    private UserReputationLevel reputationLevel;


}
