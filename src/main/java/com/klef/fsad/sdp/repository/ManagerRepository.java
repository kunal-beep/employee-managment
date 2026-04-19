package com.klef.fsad.sdp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klef.fsad.sdp.model.Manager;


@Repository
public interface ManagerRepository extends JpaRepository<Manager, Long> {

    Manager findByUsernameAndPassword(String username, String password);

    Manager findByUsername(String username);

    Optional<Manager> findByEmail(String email); // ONLY THIS
}
