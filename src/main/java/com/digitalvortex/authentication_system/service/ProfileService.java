package com.digitalvortex.authentication_system.service;

import com.digitalvortex.authentication_system.request.ProfileRequest;
import com.digitalvortex.authentication_system.response.ProfileResponse;

public interface ProfileService {
    ProfileResponse createProfile(ProfileRequest request);
}
