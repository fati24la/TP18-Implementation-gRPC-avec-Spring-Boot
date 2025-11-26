package com.tp.tp18implementationgrpc.repositories;

import com.tp.tp18implementationgrpc.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte, String> {
}
