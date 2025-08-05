package com.digitalvortex.authentication_system.controller;

import com.digitalvortex.authentication_system.request.AuthRequest;
import com.digitalvortex.authentication_system.service.AuthenticateService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticateService authenticateService;

    public ResponseEntity<?> login(@RequestBody AuthRequest request){

        try{
            authenticateService.authenticate(request);
            
        } catch (BadCredentialsException ex) {
            Map<String, Object> error = new HashMap<>();
            error.put("error",true);
            error.put("message","email or password is incorrect");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);

        }catch (DisabledException ex) {
            Map<String, Object> error = new HashMap<>();
            error.put("error",true);
            error.put("message","user account is disabled");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
        }catch (Exception ex) {
            Map<String, Object> error = new HashMap<>();
            error.put("error",true);
            error.put("message","authentication failed");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);

        }

        return null;
    }
}
