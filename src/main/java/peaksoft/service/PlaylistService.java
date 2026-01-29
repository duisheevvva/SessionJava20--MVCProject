package peaksoft.service;

import peaksoft.entity.PlayList;

import java.util.List;

public interface PlaylistService {
    void savePlaylist(PlayList playlist);
    List<PlayList> getAllPlaylists();
    PlayList getById(Long id);
    void updatePlaylist(Long id,PlayList newPlaylist);
    void deletePlaylist(Long id);
}
