package com.rocks.music.ytube.homepage.topplaylist;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* JADX INFO: loaded from: classes6.dex */
@Entity(tableName = ApiKey.TABLE_NAME)
public class PlaylistModel {
    String thumbnail;
    long timeStamp;
    String title;
    long videoCount;

    @NonNull
    @PrimaryKey
    String youtubePlaylistIds;

    public PlaylistModel(String r3, String r4, String r5, long r6, long r7) {
        this.youtubePlaylistIds = r3;
        this.thumbnail = r4;
        this.title = r5;
        this.timeStamp = r6;
        this.videoCount = r7;
    }

    public String getThumbnail() {
        return this.thumbnail;
    }

    public long getTimeStamp() {
        return this.timeStamp;
    }

    public String getTitle() {
        return this.title;
    }

    public long getVideoCount() {
        return this.videoCount;
    }

    public String getYoutubePlaylistIds() {
        return this.youtubePlaylistIds;
    }

    public void setThumbnail(String r3) {
        this.thumbnail = r3;
    }

    public void setTimeStamp(long r3) {
        this.timeStamp = r3;
    }

    public void setTitle(String r3) {
        this.title = r3;
    }

    public void setVideoCount(long r3) {
        this.videoCount = r3;
    }

    public void setYoutubePlaylistIds(String r3) {
        this.youtubePlaylistIds = r3;
    }
}
