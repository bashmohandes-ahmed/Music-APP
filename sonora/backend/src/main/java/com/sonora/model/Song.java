package com.sonora.model;
import jakarta.persistence.*;
@Entity
public class Song {
 @Id private String id;
 private String title;
 private String artist;
 private String album;
 private String artwork;
 private int durationSeconds;
 protected Song() {}
 public Song(String id,String title,String artist,String album,String artwork,int durationSeconds) {
  this.id=id; this.title=title; this.artist=artist; this.album=album; this.artwork=artwork; this.durationSeconds=durationSeconds;
 }
 public String getId(){return id;} public String getTitle(){return title;} public String getArtist(){return artist;}
 public String getAlbum(){return album;} public String getArtwork(){return artwork;} public int getDurationSeconds(){return durationSeconds;}
}
