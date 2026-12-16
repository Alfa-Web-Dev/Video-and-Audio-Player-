package com.google.api.services.youtube;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class YouTubeScopes {
    public static final String YOUTUBE = "https://www.googleapis.com/auth/youtube";
    public static final String YOUTUBEPARTNER = "https://www.googleapis.com/auth/youtubepartner";
    public static final String YOUTUBEPARTNER_CHANNEL_AUDIT = "https://www.googleapis.com/auth/youtubepartner-channel-audit";
    public static final String YOUTUBE_FORCE_SSL = "https://www.googleapis.com/auth/youtube.force-ssl";
    public static final String YOUTUBE_READONLY = "https://www.googleapis.com/auth/youtube.readonly";
    public static final String YOUTUBE_UPLOAD = "https://www.googleapis.com/auth/youtube.upload";

    private YouTubeScopes() {
    }

    public static Set<String> all() {
        HashSet r3 = new HashSet();
        r3.add(YOUTUBE);
        r3.add(YOUTUBE_FORCE_SSL);
        r3.add(YOUTUBE_READONLY);
        r3.add(YOUTUBE_UPLOAD);
        r3.add(YOUTUBEPARTNER);
        r3.add(YOUTUBEPARTNER_CHANNEL_AUDIT);
        return Collections.unmodifiableSet(r3);
    }
}
