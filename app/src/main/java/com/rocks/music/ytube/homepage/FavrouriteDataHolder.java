package com.rocks.music.ytube.homepage;

import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final enum FavrouriteDataHolder extends Enum<FavrouriteDataHolder> {
    private static final /* synthetic */ FavrouriteDataHolder[] $VALUES = null;
    public static final FavrouriteDataHolder INSTANCE = null;
    HashMap<String, Boolean> myHashMap;

    private static /* synthetic */ FavrouriteDataHolder[] $values() {
        return new FavrouriteDataHolder[]{INSTANCE};
    }

    static {
        INSTANCE = new FavrouriteDataHolder("INSTANCE", 0);
        $VALUES = $values();
    }

    private FavrouriteDataHolder(String r3, int r4) {
        super(r3, r4);
    }

    public static HashMap<String, Boolean> getData() {
        return INSTANCE.myHashMap;
    }

    public static boolean hasData() {
        if (INSTANCE.myHashMap == null) goto L6;
        return true;
    L6:
        return false;
    }

    public static void setData(HashMap<String, Boolean> r3) {
        INSTANCE.myHashMap = r3;
    }

    public static FavrouriteDataHolder valueOf(String r3) {
        return (FavrouriteDataHolder) Enum.valueOf(FavrouriteDataHolder.class, r3);
    }

    public static FavrouriteDataHolder[] values() {
        return (FavrouriteDataHolder[]) $VALUES.clone();
    }
}
