package com.sonora.repo;
import com.sonora.model.Song;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface SongRepository extends JpaRepository<Song,String> {
 List<Song> findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCase(String title,String artist);
}
