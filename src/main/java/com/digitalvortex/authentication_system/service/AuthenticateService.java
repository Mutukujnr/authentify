package com.digitalvortex.authentication_system.service;

import com.digitalvortex.authentication_system.request.AuthRequest;

public interface AuthenticateService {
    void authenticate(AuthRequest authRequest);
}
