package com.rocks.music.ytube;

import com.google.api.services.youtube.YouTubeScopes;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class YTubeConstant implements Serializable {
    public static final String[] SCOPES = null;

    static {
        SCOPES = new String[]{YouTubeScopes.YOUTUBE_READONLY};
    }

    public YTubeConstant() {
    }
}
