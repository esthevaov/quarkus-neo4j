package com.estho.service;

import java.util.Optional;

import com.estho.domain.Profile;
import com.estho.repository.Database;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProfileService {

    @Inject
    private Database database;

    public Optional<Profile> getProfileById(String id) {
        return database.getProfile(id);
    }
    

    public void addProfile(Profile profile) {
        database.addProfile(profile);
    }
    
}
