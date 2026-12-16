package com.rocks.music.ytube.homepage.topplaylist;

import com.google.api.services.youtube.model.Video;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class PlaylistVideos {
    private String mNextPageToken;
    public final String playlistId;
    private List<Video> videoArrayList;

    public PlaylistVideos(String r3) {
        this.playlistId = r3;
    }

    public String getNextPageToken() {
        return this.mNextPageToken;
    }

    public List<Video> getVideoArrayList() {
        if (this.videoArrayList != null) goto L6;
        this.videoArrayList = new ArrayList();
    L6:
        return this.videoArrayList;
    }

    public void setNextPageToken(String r3) {
        this.mNextPageToken = r3;
    }

    public void setVideoArrayList(List<Video> r3) {
        this.videoArrayList = r3;
    }
}
