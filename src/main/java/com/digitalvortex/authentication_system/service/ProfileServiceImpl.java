package com.digitalvortex.authentication_system.service;

import com.digitalvortex.authentication_system.mapper.MapperClass;
import com.digitalvortex.authentication_system.models.User;
import com.digitalvortex.authentication_system.repositories.UserRepository;
import com.digitalvortex.authentication_system.request.ProfileRequest;
import com.digitalvortex.authentication_system.response.ProfileResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProfileServiceImpl implements ProfileService{

    private final UserRepository userRepository;

    @Override
    public ProfileResponse createProfile(ProfileRequest request) {
        User user = MapperClass.mapToUser(request);

        Optional<User> byEmail = userRepository.findByEmail(request.getEmail());
        if(byEmail.isEmpty()){
            return MapperClass.mapToResponse(userRepository.save(user));
        }else {
            throw new ResponseStatusException(HttpStatus.CONFLICT," email already exists");
        }

    }
}
