package com.rocks.music.ytube.homepage.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Dao
public interface YTVideoDaoInterface {
    @Query("SELECT count(*)!=0 FROM youTubeVideoHistoryTable WHERE videoId = :videoId ")
    boolean containsVideoId(String r3);

    @Query("UPDATE youTubeVideoHistoryTable SET recentPlayed='0' WHERE videoId=:videoId")
    void deleteFromRecent(String r3);

    @Query("SELECT * FROM youTubeVideoHistoryTable WHERE isFavorite='1' ORDER BY favTimestamp DESC")
    List<YTVideoDbModel> getFavVideoDetails();

    @Query("SELECT * FROM youTubeVideoHistoryTable WHERE recentPlayed!='0'ORDER BY recentPlayed DESC  ")
    List<YTVideoDbModel> getRecentVideoDetails();

    @Insert(onConflict = 5)
    void insert(YTVideoDbModel... r3);

    @Query("UPDATE youTubeVideoHistoryTable SET isFavorite =:isFavorite,favTimeStamp=:favTimeStamp WHERE videoId = :videoId")
    void updateIsFav(String r3, Boolean r4, Long r5);

    @Query("UPDATE youTubeVideoHistoryTable SET recentPlayed= :recentPlayed WHERE videoId=:videoId")
    void updateRecentlyPlayed(String r3, long r4);
}
