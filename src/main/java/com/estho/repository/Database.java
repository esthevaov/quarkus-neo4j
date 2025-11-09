package com.estho.repository;

import java.util.Optional;

import com.estho.domain.Profile;

public interface Database {
    
    Optional<Profile> getProfile(String id);

    void addProfile(Profile profile);

}
