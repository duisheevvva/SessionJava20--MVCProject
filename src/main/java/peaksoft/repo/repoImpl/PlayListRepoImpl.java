package peaksoft.repo.repoImpl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import peaksoft.entity.PlayList;
import peaksoft.repo.PlayListRepo;

import java.util.List;
@Repository
@Transactional
@RequiredArgsConstructor
public class PlayListRepoImpl implements PlayListRepo {
    @PersistenceContext
    private final EntityManager entityManager;

    @Override
    public void savePlaylist(PlayList playlist) {
        entityManager.persist(playlist);
    }

    @Override
    public List<PlayList> getAllPlaylists() {
        return entityManager.createQuery("select p  from PlayList p", PlayList.class)
                .getResultList();
    }

    @Override
    public PlayList getById(Long id) {
        return entityManager.createQuery("select p from PlayList p left join fetch p.songs where p.id = :id", PlayList.class)
                .setParameter("id", id)
                .getSingleResult();
    }

    @Override
    public void updatePlaylist(Long id, PlayList newPlaylist) {
        PlayList playlist = entityManager.find(PlayList.class, id);
        playlist.setTitle(newPlaylist.getTitle());
        playlist.setDescription(newPlaylist.getDescription());
        playlist.setImageUrl(newPlaylist.getImageUrl());
    }

    @Override
    public void deletePlaylist(Long id) {
        PlayList playlist = entityManager.find(PlayList.class, id);
        entityManager.remove(playlist);
    }
}
