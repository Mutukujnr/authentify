package com.digitalvortex.authentication_system.mapper;

import com.digitalvortex.authentication_system.models.User;
import com.digitalvortex.authentication_system.request.ProfileRequest;
import com.digitalvortex.authentication_system.response.ProfileResponse;
import com.digitalvortex.authentication_system.service.ProfileService;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class MapperClass{
    public static User mapToUser(ProfileRequest request){
       return User.builder()
                .email(request.getEmail())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .password(request.getPassword())
                .userId(UUID.randomUUID().toString())
                .isAccountVerified(false)
                .resetOtp(null)
                .resetOtpExpiredAt(0L)
                .verifyOTP(null)
                .build();
    }


    public static ProfileResponse mapToResponse(User user){
        return ProfileResponse.builder()
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())

                .userId(user.getUserId())
                .isAccountVerified(user.getIsAccountVerified())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .build();
    }
}
