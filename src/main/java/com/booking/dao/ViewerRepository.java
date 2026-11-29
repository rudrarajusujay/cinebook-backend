package com.booking.dao;

import com.booking.model.Viewer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ViewerRepository extends JpaRepository<Viewer, Long> {

    Optional<Viewer> findByUsername(String username);

    boolean existsByUsername(String username);
    boolean existsByEmail(String email);

}
