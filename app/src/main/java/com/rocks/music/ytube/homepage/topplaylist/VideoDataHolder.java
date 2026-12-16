package com.rocks.music.ytube.homepage.topplaylist;

/* JADX INFO: loaded from: classes6.dex */
public final enum VideoDataHolder extends Enum<VideoDataHolder> {
    private static final /* synthetic */ VideoDataHolder[] $VALUES = null;
    public static final VideoDataHolder INSTANCE = null;
    private PlaylistVideos mObjectList;

    private static /* synthetic */ VideoDataHolder[] $values() {
        return new VideoDataHolder[]{INSTANCE};
    }

    static {
        INSTANCE = new VideoDataHolder("INSTANCE", 0);
        $VALUES = $values();
    }

    private VideoDataHolder(String r3, int r4) {
        super(r3, r4);
    }

    public static PlaylistVideos getData() {
        return INSTANCE.mObjectList;
    }

    public static boolean hasData() {
        if (INSTANCE.mObjectList == null) goto L6;
        return true;
    L6:
        return false;
    }

    public static void setData(PlaylistVideos r3) {
        INSTANCE.mObjectList = r3;
    }

    public static VideoDataHolder valueOf(String r3) {
        return (VideoDataHolder) Enum.valueOf(VideoDataHolder.class, r3);
    }

    public static VideoDataHolder[] values() {
        return (VideoDataHolder[]) $VALUES.clone();
    }
}
