package com.joao.minispotifyspring.repositories;

import com.joao.minispotifyspring.entities.Media;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MediaRepository extends JpaRepository<Media, Long> {
    List<Media> findByNameContainingIgnoreCase(String name);
}
