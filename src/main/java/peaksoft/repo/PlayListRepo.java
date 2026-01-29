package peaksoft.repo;

import org.springframework.stereotype.Repository;
import peaksoft.entity.PlayList;

import java.util.List;

@Repository
public interface PlayListRepo {
    void savePlaylist(PlayList playlist);
    List<PlayList> getAllPlaylists();
    PlayList getById(Long id);
    void updatePlaylist(Long id,PlayList newPlaylist);
    void deletePlaylist(Long id);
}
