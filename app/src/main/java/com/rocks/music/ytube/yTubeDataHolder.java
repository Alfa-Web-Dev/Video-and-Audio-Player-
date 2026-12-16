package com.rocks.music.ytube;

import com.google.api.services.youtube.model.Video;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final enum yTubeDataHolder extends Enum<yTubeDataHolder> {
    private static final /* synthetic */ yTubeDataHolder[] $VALUES = null;
    public static final yTubeDataHolder INSTANCE = null;
    private List<Video> mObjectList;

    private static /* synthetic */ yTubeDataHolder[] $values() {
        return new yTubeDataHolder[]{INSTANCE};
    }

    static {
        INSTANCE = new yTubeDataHolder("INSTANCE", 0);
        $VALUES = $values();
    }

    private yTubeDataHolder(String r3, int r4) {
        super(r3, r4);
    }

    public static List<Video> getData() {
        yTubeDataHolder r3 = INSTANCE;
        List<Video> r4 = r3.mObjectList;
        r3.mObjectList = null;
        return r4;
    }

    public static boolean hasData() {
        if (INSTANCE.mObjectList == null) goto L6;
        return true;
    L6:
        return false;
    }

    public static void setData(List<Video> r3) {
        INSTANCE.mObjectList = r3;
    }

    public static yTubeDataHolder valueOf(String r3) {
        return (yTubeDataHolder) Enum.valueOf(yTubeDataHolder.class, r3);
    }

    public static yTubeDataHolder[] values() {
        return (yTubeDataHolder[]) $VALUES.clone();
    }
}
