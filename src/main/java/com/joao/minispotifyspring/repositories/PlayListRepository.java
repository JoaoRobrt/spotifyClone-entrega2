package com.joao.minispotifyspring.repositories;

import com.joao.minispotifyspring.entities.PlayList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlayListRepository extends JpaRepository<PlayList, Long> {
    List<PlayList> findByUserId(Long userId);
}
