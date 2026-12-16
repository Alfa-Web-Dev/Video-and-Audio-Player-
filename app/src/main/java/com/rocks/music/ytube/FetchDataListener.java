package com.rocks.music.ytube;

import com.google.api.services.youtube.model.VideoListResponse;

/* JADX INFO: loaded from: classes6.dex */
public interface FetchDataListener {
    void errorOnDataFetched();

    void onDataFetched(VideoListResponse r3);
}
