package dev.t1m3.qplayer.bridge;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class DownloadNameTest {
    @Test
    public void sanitizesPathCharacters() {
        assertEquals("a b.mp3", PlayerController.sanitizeDownloadName("a/b.mp3"));
        assertEquals("audio", PlayerController.sanitizeDownloadName(".."));
        assertEquals("audio", PlayerController.sanitizeDownloadName(""));
    }

    @Test
    public void suggestedNameUsesTitleArtistAndExtension() {
        assertEquals("海阔天空 - Beyond.mp3",
                PlayerController.suggestedAudioName("海阔天空", "Beyond",
                        "https://cdn.example/x.mp3?token=1", "audio/mpeg"));
        assertEquals("audio.flac",
                PlayerController.suggestedAudioName("", "", "https://cdn.example/x.flac", ""));
        assertEquals("song.m4a",
                PlayerController.suggestedAudioName("song", "", "https://cdn.example/a", "audio/mp4"));
    }
}
