package com.digitalvortex.authentication_system.service;

import com.digitalvortex.authentication_system.request.AuthRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticateSErviceImpl implements AuthenticateService{

    private final AuthenticationManager authenticationManager;
    @Override
    public void authenticate(AuthRequest authRequest) {

        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authRequest.getEmail(),authRequest.getPassword()));
    }
}
