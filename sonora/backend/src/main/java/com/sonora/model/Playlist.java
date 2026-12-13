package com.sonora.model;
import jakarta.persistence.*;
import java.util.*;
@Entity
public class Playlist {
 @Id @GeneratedValue(strategy=GenerationType.UUID) private String id;
 private String name;
 @ElementCollection(fetch=FetchType.EAGER) private Set<String> songIds = new LinkedHashSet<>();
 protected Playlist() {}
 public Playlist(String name){this.name=name;}
 public String getId(){return id;} public String getName(){return name;} public Set<String> getSongIds(){return songIds;}
 public void addSong(String id){songIds.add(id);}
}
