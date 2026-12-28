package com.sonora;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.util.regex.Pattern;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class SonoraApplicationTests {
  @Autowired MockMvc mvc;

  @Test void healthAndCatalogAreAvailable() throws Exception {
    mvc.perform(get("/api/health")).andExpect(status().isOk()).andExpect(jsonPath("$.ok").value(true));
    mvc.perform(get("/api/songs")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").exists());
    mvc.perform(get("/api/songs").param("q", "midnight")).andExpect(status().isOk())
      .andExpect(jsonPath("$[0].title").value("Midnight City"));
  }

  @Test void unknownSongReturnsNotFound() throws Exception {
    mvc.perform(get("/api/songs/not-a-song")).andExpect(status().isNotFound())
      .andExpect(jsonPath("$.error").value("Song not found"));
  }

  @Test void blankPlaylistNameIsRejected() throws Exception {
    mvc.perform(post("/api/playlists").contentType(MediaType.APPLICATION_JSON)
      .content("{\"name\":\"   \"}")).andExpect(status().isBadRequest());
  }

  @Test void playlistCanBeCreatedAndSongAdded() throws Exception {
    String body = mvc.perform(post("/api/playlists").contentType(MediaType.APPLICATION_JSON)
      .content("{\"name\":\"Test Mix\"}"))
      .andExpect(status().isCreated()).andExpect(jsonPath("$.name").value("Test Mix"))
      .andReturn().getResponse().getContentAsString();
    var matcher = Pattern.compile("\"id\"\\s*:\\s*\"([^\"]+)\"").matcher(body);
    assertTrue(matcher.find(), "created playlist should expose an id");
    mvc.perform(post("/api/playlists/" + matcher.group(1) + "/songs/s1"))
      .andExpect(status().isOk()).andExpect(jsonPath("$.songIds[0]").value("s1"));
  }

  @Test void listeningEventForUnknownSongReturnsNotFound() throws Exception {
    mvc.perform(post("/api/events/listen").contentType(MediaType.APPLICATION_JSON)
      .content("{\"songId\":\"nope\",\"userId\":\"u1\",\"durationSeconds\":10}"))
      .andExpect(status().isNotFound());
  }

  @Test void negativeDurationIsRejected() throws Exception {
    mvc.perform(post("/api/events/listen").contentType(MediaType.APPLICATION_JSON)
      .content("{\"songId\":\"s1\",\"userId\":\"u1\",\"durationSeconds\":-1}"))
      .andExpect(status().isBadRequest());
  }
}
