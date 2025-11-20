package org.example.springmusicupload.service;

import org.example.springmusicupload.model.Song;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SongService implements ISongService {

    private final List<Song> songs = new ArrayList<>();

    @Override
    public void saveSong(Song song) {
        songs.add(song);
    }

    @Override
    public List<Song> getAllSongs() {
        return songs;
    }
}