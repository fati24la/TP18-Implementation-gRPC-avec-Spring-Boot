package com.tp.tp18implementationgrpc.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Compte {
    // Getters et Setters
    @Id
    private String id;
    private float solde;
    private String dateCreation;
    private String type;

}
