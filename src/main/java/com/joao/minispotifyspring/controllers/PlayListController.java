package com.joao.minispotifyspring.controllers;


import com.joao.minispotifyspring.entities.PlayList;
import com.joao.minispotifyspring.services.PlayListService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/playlists")
public class PlayListController {
    private final PlayListService playListService;

    @PostMapping("/{playListId}/media/{mediaId}")
    public ResponseEntity<PlayList> addMediaToPlayList(@PathVariable Long playListId, @PathVariable Long mediaId) {
        PlayList playList = playListService.addMidiaToPlayList(playListId, mediaId);
        if(playList == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(playList);
    }

    @PostMapping("/user/{userId}")
    public ResponseEntity<PlayList> createPlayList(@PathVariable Long userId, @RequestBody PlayList playList) {
        PlayList createdPlayList = playListService.createPlayList(userId, playList);

        if(createdPlayList == null) return ResponseEntity.notFound().build();

        URI location = URI.create("/playlists/" + createdPlayList.getId());

        return ResponseEntity.created(location).body(createdPlayList);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<PlayList>> getAllPlayLists(@PathVariable Long userId) {
        return ResponseEntity.ok(playListService.listByUser(userId));
    }


}
