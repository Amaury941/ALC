package com.ALC.user;

import org.hibernate.validator.constraints.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name="\"user\"")
public class User {
    @Id
    @Size(min=4, max=15, message = "usertag must be between 4 and 15 characters")
    
    private String tag;

    @Size(max = 50, message = "username must have at most 50 characters")
    private String name;

    @Email
    private String email;

    @NotBlank
    private String password;
}
