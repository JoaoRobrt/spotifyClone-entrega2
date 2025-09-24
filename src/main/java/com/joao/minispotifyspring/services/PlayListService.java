package com.joao.minispotifyspring.services;

import com.joao.minispotifyspring.entities.Media;
import com.joao.minispotifyspring.entities.PlayList;
import com.joao.minispotifyspring.entities.UserEntity;
import com.joao.minispotifyspring.repositories.MediaRepository;
import com.joao.minispotifyspring.repositories.PlayListRepository;
import com.joao.minispotifyspring.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlayListService {
    private final PlayListRepository playListRepository;
    private final UserRepository userRepository;
    private final MediaRepository mediaRepository;

    public PlayList createPlayList(Long userId, PlayList playlist) {

        UserEntity user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            return null;
        }
        playlist.setUser(user);

        return playListRepository.save(playlist);
    }

    public PlayList addMidiaToPlayList(Long playListId, Long mediaId) {
        PlayList playList = playListRepository.findById(playListId).orElse(null);
        if (playList == null) return null;

        Media media = mediaRepository.findById(mediaId).orElse(null);
        if (media == null) return null;

        playList.getMedias().add(media);
        return playListRepository.save(playList);
    }

    public List<PlayList> listByUser(Long userId) {
        UserEntity user = userRepository.findById(userId).orElse(null);
        if (user == null) return null;

        return playListRepository.findByUserId(userId);
    }

}
