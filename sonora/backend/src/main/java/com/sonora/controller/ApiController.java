package com.sonora.controller;

import com.sonora.model.*;
import com.sonora.repo.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins={"http://localhost:4173","http://127.0.0.1:4173"})
public class ApiController {
 private final SongRepository songs; private final PlaylistRepository playlists; private final ListeningEventRepository events;
 public ApiController(SongRepository s,PlaylistRepository p,ListeningEventRepository e){songs=s;playlists=p;events=e;}

 @GetMapping("/health") public Map<String,Object> health(){return Map.of("ok",true,"service","sonora-api","version","1.0.0");}
 @GetMapping("/songs") public List<Song> allSongs(@RequestParam(required=false) String q){
  return q==null||q.isBlank()?songs.findAll():songs.findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCase(q,q);
 }
 @GetMapping("/songs/{id}") public Song song(@PathVariable String id){return songs.findById(id).orElseThrow(()->new NoSuchElementException("Song not found"));}
 @GetMapping("/playlists") public List<Playlist> allPlaylists(){return playlists.findAll();}
 record CreatePlaylist(@NotBlank @Size(max=60) String name){}
 @PostMapping("/playlists") public ResponseEntity<Playlist> create(@Valid @RequestBody CreatePlaylist body){
  return ResponseEntity.status(HttpStatus.CREATED).body(playlists.save(new Playlist(body.name().trim())));
 }
 @PostMapping("/playlists/{id}/songs/{songId}") public Playlist addSong(@PathVariable String id,@PathVariable String songId){
  Playlist p=playlists.findById(id).orElseThrow(()->new NoSuchElementException("Playlist not found"));
  if(!songs.existsById(songId)) throw new NoSuchElementException("Song not found");
  p.addSong(songId); return playlists.save(p);
 }
 record ListenRequest(@NotBlank @Size(max=64) String songId,@NotBlank @Size(max=64) String userId,@Min(0) @Max(86400) int durationSeconds){}
 @PostMapping("/events/listen") public ResponseEntity<ListeningEvent> listen(@Valid @RequestBody ListenRequest body){
  Song s=songs.findById(body.songId()).orElseThrow(()->new NoSuchElementException("Song not found"));
  return ResponseEntity.status(HttpStatus.CREATED).body(events.save(new ListeningEvent(s.getId(),s.getTitle(),body.userId().trim(),body.durationSeconds())));
 }
 @GetMapping("/analytics/summary") public Map<String,Object> summary(){
  var all=events.findAll();
  var top=all.stream().collect(Collectors.groupingBy(ListeningEvent::getSongTitle,Collectors.counting()))
   .entrySet().stream().sorted(Map.Entry.<String,Long>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey())).limit(5)
   .map(e->Map.of("title",e.getKey(),"plays",e.getValue())).toList();
  return Map.of("totalPlays",all.size(),"uniqueListeners",all.stream().map(ListeningEvent::getUserId).distinct().count(),"topSongs",top);
 }
 @ExceptionHandler(NoSuchElementException.class) public ResponseEntity<Map<String,String>> notFound(NoSuchElementException ex){
  return ResponseEntity.status(404).body(Map.of("error",ex.getMessage()));
 }
}
