package org.example.ehealth.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Employess extends BaseEntity {
    private String name;
    private String address;

    @OneToOne(cascade = CascadeType.ALL,orphanRemoval = true)
    @JoinColumn(name = "users_id")
    private Users users;

    @OneToOne(mappedBy = "employess", cascade = CascadeType.ALL, orphanRemoval = true)
    private Doctor doctor;
}
