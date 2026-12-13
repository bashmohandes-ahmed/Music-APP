package com.sonora.model;
import jakarta.persistence.*;
import java.time.Instant;
@Entity
public class ListeningEvent {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String songId; private String songTitle; private String userId;
 private int durationSeconds; private Instant playedAt;
 protected ListeningEvent() {}
 public ListeningEvent(String songId,String songTitle,String userId,int durationSeconds) {
  this.songId=songId; this.songTitle=songTitle; this.userId=userId; this.durationSeconds=durationSeconds; this.playedAt=Instant.now();
 }
 public Long getId(){return id;} public String getSongId(){return songId;} public String getSongTitle(){return songTitle;}
 public String getUserId(){return userId;} public int getDurationSeconds(){return durationSeconds;} public Instant getPlayedAt(){return playedAt;}
}
