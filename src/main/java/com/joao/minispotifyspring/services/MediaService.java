package com.joao.minispotifyspring.services;

import com.joao.minispotifyspring.entities.Media;
import com.joao.minispotifyspring.repositories.MediaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MediaService {

    private final MediaRepository mediaRepository;

    public List<Media> findAll() {
        return mediaRepository.findAll();
    }

    public Media findById(Long id) {
        return mediaRepository.findById(id).orElse(null);
    }


    public Media create(Media media) {
        return mediaRepository.save(media);
    }

    public Media update(Long id, Media updatedMedia) {
        Media media = mediaRepository.findById(id).orElse(null);
        if(media == null) return null;

        if(updatedMedia.getName() != null) media.setName(updatedMedia.getName());
        if(updatedMedia.getGenero() != null) media.setGenero(updatedMedia.getGenero());
        if(updatedMedia.getDurationInSeconds() != null) media.setDurationInSeconds(updatedMedia.getDurationInSeconds());
        if(updatedMedia.getType() != null) media.setType(updatedMedia.getType());

        return media;
    }

    public Media delete(Long id) {
        return mediaRepository.findById(id).orElse(null);
    }
}
