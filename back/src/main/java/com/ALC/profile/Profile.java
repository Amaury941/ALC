package com.ALC.profile;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table
public class Profile {
    @Id
    private String name;
    private String tag;
    private String Bio;
    private LocalDate birthDate;
    private String location;
    private String website;
}
