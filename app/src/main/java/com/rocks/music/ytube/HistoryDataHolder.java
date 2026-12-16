package com.rocks.music.ytube;

import com.rocks.music.ytube.homepage.database.YTVideoDbModel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final enum HistoryDataHolder extends Enum<HistoryDataHolder> {
    private static final /* synthetic */ HistoryDataHolder[] $VALUES = null;
    public static final HistoryDataHolder INSTANCE = null;
    private ArrayList<YTVideoDbModel> mObjectList;

    private static /* synthetic */ HistoryDataHolder[] $values() {
        return new HistoryDataHolder[]{INSTANCE};
    }

    static {
        INSTANCE = new HistoryDataHolder("INSTANCE", 0);
        $VALUES = $values();
    }

    private HistoryDataHolder(String r3, int r4) {
        super(r3, r4);
    }

    public static ArrayList<YTVideoDbModel> getData() {
        return INSTANCE.mObjectList;
    }

    public static boolean hasData() {
        if (INSTANCE.mObjectList == null) goto L6;
        return true;
    L6:
        return false;
    }

    public static void setData(ArrayList<YTVideoDbModel> r3) {
        INSTANCE.mObjectList = r3;
    }

    public static HistoryDataHolder valueOf(String r3) {
        return (HistoryDataHolder) Enum.valueOf(HistoryDataHolder.class, r3);
    }

    public static HistoryDataHolder[] values() {
        return (HistoryDataHolder[]) $VALUES.clone();
    }
}
