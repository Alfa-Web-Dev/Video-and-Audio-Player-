package com.rocks.music.ytube;

import com.rocks.music.ytube.homepage.playlistVideoDb.YTPlaylistVideoDbModel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final enum YtCachingDataHolder extends Enum<YtCachingDataHolder> {
    private static final /* synthetic */ YtCachingDataHolder[] $VALUES = null;
    public static final YtCachingDataHolder INSTANCE = null;
    private ArrayList<YTPlaylistVideoDbModel> mObjectList;

    private static /* synthetic */ YtCachingDataHolder[] $values() {
        return new YtCachingDataHolder[]{INSTANCE};
    }

    static {
        INSTANCE = new YtCachingDataHolder("INSTANCE", 0);
        $VALUES = $values();
    }

    private YtCachingDataHolder(String r3, int r4) {
        super(r3, r4);
    }

    public static ArrayList<YTPlaylistVideoDbModel> getData() {
        return INSTANCE.mObjectList;
    }

    public static boolean hasData() {
        if (INSTANCE.mObjectList == null) goto L6;
        return true;
    L6:
        return false;
    }

    public static void setData(ArrayList<YTPlaylistVideoDbModel> r3) {
        INSTANCE.mObjectList = r3;
    }

    public static YtCachingDataHolder valueOf(String r3) {
        return (YtCachingDataHolder) Enum.valueOf(YtCachingDataHolder.class, r3);
    }

    public static YtCachingDataHolder[] values() {
        return (YtCachingDataHolder[]) $VALUES.clone();
    }
}
