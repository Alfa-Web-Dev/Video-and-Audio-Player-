package com.iab.omid.library.bytedance2.adsession;

import com.rocks.smartplaylist.data.SmartPlaylistEntity;

/* JADX INFO: loaded from: classes5.dex */
public final enum CreativeType extends Enum<CreativeType> {
    private static final /* synthetic */ CreativeType[] $VALUES = null;
    public static final CreativeType AUDIO = null;
    public static final CreativeType DEFINED_BY_JAVASCRIPT = null;
    public static final CreativeType HTML_DISPLAY = null;
    public static final CreativeType NATIVE_DISPLAY = null;
    public static final CreativeType VIDEO = null;
    private final String creativeType;

    static {
        CreativeType r3 = new CreativeType("DEFINED_BY_JAVASCRIPT", 0, "definedByJavaScript");
        DEFINED_BY_JAVASCRIPT = r3;
        CreativeType r4 = new CreativeType("HTML_DISPLAY", 1, "htmlDisplay");
        HTML_DISPLAY = r4;
        CreativeType r5 = new CreativeType("NATIVE_DISPLAY", 2, "nativeDisplay");
        NATIVE_DISPLAY = r5;
        CreativeType r6 = new CreativeType(SmartPlaylistEntity.FIXED_TYPE_VIDEO, 3, "video");
        VIDEO = r6;
        CreativeType r7 = new CreativeType("AUDIO", 4, "audio");
        AUDIO = r7;
        $VALUES = new CreativeType[]{r3, r4, r5, r6, r7};
    }

    private CreativeType(String r3, int r4, String r5) {
        super(r3, r4);
        this.creativeType = r5;
    }

    public static CreativeType valueOf(String r3) {
        return (CreativeType) Enum.valueOf(CreativeType.class, r3);
    }

    public static CreativeType[] values() {
        return (CreativeType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.creativeType;
    }
}
