package com.rocks.music.ytube.homepage.topplaylist;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Dao
public interface YoutubePlaylistDaoInterface {
    @Insert(onConflict = 1)
    void addYoutubePlaylist(PlaylistModel r3);

    @Query("DELETE FROM youtubePlaylistId")
    void delete();

    @Query("SELECT * FROM youtubePlaylistId")
    List<PlaylistModel> getYoutubePlaylistIds();
}
