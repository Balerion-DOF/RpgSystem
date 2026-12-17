package com.example.RpgSystem;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface playerRepository extends JpaRepository<player,Long> {
    List<player> findByPlayerId(Long id);
}
