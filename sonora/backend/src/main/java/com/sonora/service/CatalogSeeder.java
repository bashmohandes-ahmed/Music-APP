package com.sonora.service;
import com.sonora.model.Song;
import com.sonora.repo.SongRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.List;
@Component
public class CatalogSeeder implements CommandLineRunner {
 private final SongRepository songs;
 public CatalogSeeder(SongRepository songs){this.songs=songs;}
 @Override public void run(String... args){
  if(songs.count()==0) songs.saveAll(List.of(
   new Song("s1","Midnight City","M83","Hurry Up, We're Dreaming","https://images.unsplash.com/photo-1519608487953-e999c86e7455?w=600",244),
   new Song("s2","Sunset Lover","Petit Biscuit","Presence","https://images.unsplash.com/photo-1500530855697-b586d89ba3ee?w=600",210),
   new Song("s3","Intro","The xx","xx","https://images.unsplash.com/photo-1470225620780-dba8ba36b745?w=600",126),
   new Song("s4","A Moment Apart","ODESZA","A Moment Apart","https://images.unsplash.com/photo-1470252649378-9c29740c9fa8?w=600",238),
   new Song("s5","Awake","Tycho","Awake","https://images.unsplash.com/photo-1470770841072-f978cf4d019e?w=600",296)
  ));
 }
}
