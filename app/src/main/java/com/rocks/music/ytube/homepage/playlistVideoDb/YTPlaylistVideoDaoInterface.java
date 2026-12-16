package com.rocks.music.ytube.homepage.playlistVideoDb;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Dao
public interface YTPlaylistVideoDaoInterface {
    @Query("DELETE FROM YTPlaylistVideoTable WHERE playlistId = :playlistId")
    void deletePlaylistVideo(String r3);

    @Query("SELECT * FROM YTPlaylistVideoTable WHERE playlistId = :playlistId")
    List<YTPlaylistVideoDbModel> getPlaylistVideos(String r3);

    @Insert(onConflict = 1)
    void insert(YTPlaylistVideoDbModel... r3);
}
