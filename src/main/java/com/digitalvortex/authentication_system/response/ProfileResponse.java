package com.digitalvortex.authentication_system.response;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Timestamp;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProfileResponse {

    private String userId;

    private String firstName;

    private String lastName;

    private  String email;

    private Boolean isAccountVerified;

    private Timestamp createdAt;

    private Timestamp updatedAt;
}
