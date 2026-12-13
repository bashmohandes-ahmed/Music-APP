# User Stories

1. As a listener, I want to browse tracks so I can discover music.
2. As a listener, I want to search by title or artist so I can find a track quickly.
3. As a listener, I want playback controls so I can control the listening session.
4. As a listener, I want to create playlists so I can organize music.
5. As a product analyst, I want listening events aggregated so I can understand popular tracks.

## Example acceptance criteria — SON-05
- Given an existing playlist and song, when I add the song, then membership is persisted.
- Given an unknown playlist or song ID, when I add the song, then the API returns 404.
- Adding the same song twice does not create duplicate membership.
