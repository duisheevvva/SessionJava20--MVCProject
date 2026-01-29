package peaksoft.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import peaksoft.entity.PlayList;
import peaksoft.repo.PlayListRepo;
import peaksoft.service.PlaylistService;

import java.util.List;
@Service
@RequiredArgsConstructor
public class PlaylistServiceImpl implements PlaylistService {
    private final PlayListRepo playListRepo;

    @Override
    public void savePlaylist(PlayList playlist) {
        playListRepo.savePlaylist(playlist);
    }

    @Override
    public List<PlayList> getAllPlaylists() {
        return playListRepo.getAllPlaylists();
    }

    @Override
    public PlayList getById(Long id) {
        return playListRepo.getById(id);
    }

    @Override
    public void updatePlaylist(Long id, PlayList newPlaylist) {
        playListRepo.updatePlaylist(id,newPlaylist);
    }

    @Override
    public void deletePlaylist(Long id) {
        playListRepo.deletePlaylist(id);
    }
}
