package com.iab.omid.library.inmobi.adsession;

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

    private static /* synthetic */ ImpressionType[] $values() {
        return new ImpressionType[]{DEFINED_BY_JAVASCRIPT, UNSPECIFIED, LOADED, BEGIN_TO_RENDER, ONE_PIXEL, VIEWABLE, AUDIBLE, OTHER};
    }

    static {
        DEFINED_BY_JAVASCRIPT = new ImpressionType("DEFINED_BY_JAVASCRIPT", 0, "definedByJavaScript");
        UNSPECIFIED = new ImpressionType("UNSPECIFIED", 1, "unspecified");
        LOADED = new ImpressionType("LOADED", 2, "loaded");
        BEGIN_TO_RENDER = new ImpressionType("BEGIN_TO_RENDER", 3, "beginToRender");
        ONE_PIXEL = new ImpressionType("ONE_PIXEL", 4, "onePixel");
        VIEWABLE = new ImpressionType("VIEWABLE", 5, "viewable");
        AUDIBLE = new ImpressionType("AUDIBLE", 6, "audible");
        OTHER = new ImpressionType("OTHER", 7, "other");
        $VALUES = $values();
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
