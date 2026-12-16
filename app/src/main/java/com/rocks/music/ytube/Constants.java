package com.rocks.music.ytube;

/* JADX INFO: loaded from: classes6.dex */
public class Constants {
    public static int playbackQuality = 0;
    private static String strPlaybackQuality = "large";

    static {
    }

    public Constants() {
    }

    public static String getPlaybackQuality() {
        int r3 = playbackQuality;
        if (r3 != 0) goto L6;
        strPlaybackQuality = "auto";
    L22:
        return strPlaybackQuality;
    L6:
        if (r3 != 1) goto L9;
        strPlaybackQuality = "hd1080";
        goto L22
    L9:
        if (r3 != 2) goto L12;
        strPlaybackQuality = "hd720";
        goto L22
    L12:
        if (r3 != 3) goto L15;
        strPlaybackQuality = "large";
        goto L22
    L15:
        if (r3 != 4) goto L18;
        strPlaybackQuality = "medium";
        goto L22
    L18:
        if (r3 != 5) goto L20;
        strPlaybackQuality = "small";
        goto L22
    L20:
        strPlaybackQuality = "tiny";
        goto L22
    }
}
