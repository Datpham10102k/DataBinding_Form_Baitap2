package org.example.springmusicupload.service;

import org.example.springmusicupload.model.Song;
import java.util.List;

public interface ISongService {
    void saveSong(Song song);
    List<Song> getAllSongs();
}