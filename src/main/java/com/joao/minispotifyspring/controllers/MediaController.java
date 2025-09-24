package com.joao.minispotifyspring.controllers;

import com.joao.minispotifyspring.entities.Media;
import com.joao.minispotifyspring.services.MediaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/media")
@RequiredArgsConstructor
public class MediaController {

    private final MediaService mediaService;

    @GetMapping
    public ResponseEntity<List<Media>> findAll() {
        return ResponseEntity.ok(mediaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Media> findById(@PathVariable Long id) {
        return ResponseEntity.ok(mediaService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Media> create(@Valid @RequestBody Media media) {
        Media createdMedia = mediaService.create(media);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest().path("/{id}")
                .buildAndExpand(createdMedia.getId()).toUri();

        return ResponseEntity.created(location).body(createdMedia);
    }

}