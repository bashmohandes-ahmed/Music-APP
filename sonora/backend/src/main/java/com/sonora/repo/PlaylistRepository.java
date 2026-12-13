package com.sonora.repo;
import com.sonora.model.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PlaylistRepository extends JpaRepository<Playlist,String> {}
