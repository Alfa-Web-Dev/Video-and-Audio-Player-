package com.iab.omid.library.bytedance2.adsession;

/* JADX INFO: loaded from: classes5.dex */
public final enum ImpressionType extends Enum<ImpressionType> {
    private static final /* synthetic */ ImpressionType[] $VALUES = null;
    public static final ImpressionType AUDIBLE = null;
    public static final ImpressionType BEGIN_TO_RENDER = null;
    public static final ImpressionType DEFINED_BY_JAVASCRIPT = null;
    public static final ImpressionType LOADED = null;
    public static final ImpressionType ONE_PIXEL = null;
    public static final ImpressionType OTHER = null;
    public static final ImpressionType UNSPECIFIED = null;
    public static final ImpressionType VIEWABLE = null;
    private final String impressionType;

    static {
        ImpressionType r3 = new ImpressionType("DEFINED_BY_JAVASCRIPT", 0, "definedByJavaScript");
        DEFINED_BY_JAVASCRIPT = r3;
        ImpressionType r4 = new ImpressionType("UNSPECIFIED", 1, "unspecified");
        UNSPECIFIED = r4;
        ImpressionType r5 = new ImpressionType("LOADED", 2, "loaded");
        LOADED = r5;
        ImpressionType r6 = new ImpressionType("BEGIN_TO_RENDER", 3, "beginToRender");
        BEGIN_TO_RENDER = r6;
        ImpressionType r7 = new ImpressionType("ONE_PIXEL", 4, "onePixel");
        ONE_PIXEL = r7;
        ImpressionType r8 = new ImpressionType("VIEWABLE", 5, "viewable");
        VIEWABLE = r8;
        ImpressionType r9 = new ImpressionType("AUDIBLE", 6, "audible");
        AUDIBLE = r9;
        ImpressionType r10 = new ImpressionType("OTHER", 7, "other");
        OTHER = r10;
        $VALUES = new ImpressionType[]{r3, r4, r5, r6, r7, r8, r9, r10};
    }

    private ImpressionType(String r3, int r4, String r5) {
        super(r3, r4);
        this.impressionType = r5;
    }

    public static ImpressionType valueOf(String r3) {
        return (ImpressionType) Enum.valueOf(ImpressionType.class, r3);
    }

    public static ImpressionType[] values() {
        return (ImpressionType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.impressionType;
    }
}
