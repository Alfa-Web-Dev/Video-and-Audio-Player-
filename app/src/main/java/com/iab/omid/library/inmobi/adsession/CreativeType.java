package com.iab.omid.library.inmobi.adsession;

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

    private static /* synthetic */ CreativeType[] $values() {
        return new CreativeType[]{DEFINED_BY_JAVASCRIPT, HTML_DISPLAY, NATIVE_DISPLAY, VIDEO, AUDIO};
    }

    static {
        DEFINED_BY_JAVASCRIPT = new CreativeType("DEFINED_BY_JAVASCRIPT", 0, "definedByJavaScript");
        HTML_DISPLAY = new CreativeType("HTML_DISPLAY", 1, "htmlDisplay");
        NATIVE_DISPLAY = new CreativeType("NATIVE_DISPLAY", 2, "nativeDisplay");
        VIDEO = new CreativeType(SmartPlaylistEntity.FIXED_TYPE_VIDEO, 3, "video");
        AUDIO = new CreativeType("AUDIO", 4, "audio");
        $VALUES = $values();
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
