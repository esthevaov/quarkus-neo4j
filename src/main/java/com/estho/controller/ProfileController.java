package com.estho.controller;

import java.util.Map;
import java.util.Optional;

import org.jboss.logging.Logger;
import org.jboss.resteasy.reactive.RestResponse;
import org.jboss.resteasy.reactive.RestResponse.ResponseBuilder;

import com.estho.domain.Profile;
import com.estho.service.ProfileService;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/profile")
public class ProfileController {

  private static final Logger LOG = Logger.getLogger(ProfileController.class);

    @Inject
    private ProfileService profileService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/{id}")
    public RestResponse<?> getProfile(String id) {
        LOG.info("Received request to fetch profile with id: " + id);
        Optional<Profile> profile = profileService.getProfileById(id);
        if(profile.isPresent()) {
            LOG.info("Profile found: " + profile.get());
            return ResponseBuilder.ok(profile.get(), MediaType.APPLICATION_JSON).build();
        } else {
            Map<String, String> error = Map.of("message", "Profile with id " + id + " not found");
            return ResponseBuilder.create(RestResponse.Status.NOT_FOUND).entity(error).build();
        }
    }

    @POST
    @Produces(MediaType.APPLICATION_JSON)
    public RestResponse<?> addProfile(Profile profile) {
        LOG.info("Received request to add profile: " + profile);
        profileService.addProfile(profile);
        return RestResponse.ok();
    }

}
