package org.jaudiotagger.audio.mp4;

/* JADX INFO: loaded from: classes7.dex */
public final enum EncoderType extends Enum<EncoderType> {
    private static final /* synthetic */ EncoderType[] $VALUES = null;
    public static final EncoderType AAC = null;
    public static final EncoderType APPLE_LOSSLESS = null;
    public static final EncoderType DRM_AAC = null;
    private String description;

    static {
        EncoderType r3 = new EncoderType("AAC", 0, "AAC");
        AAC = r3;
        EncoderType r4 = new EncoderType("DRM_AAC", 1, "DRM AAC");
        DRM_AAC = r4;
        EncoderType r5 = new EncoderType("APPLE_LOSSLESS", 2, "Apple Lossless");
        APPLE_LOSSLESS = r5;
        $VALUES = new EncoderType[]{r3, r4, r5};
    }

    private EncoderType(String r3, int r4, String r5) {
        super(r3, r4);
        this.description = r5;
    }

    public static EncoderType valueOf(String r3) {
        return (EncoderType) Enum.valueOf(EncoderType.class, r3);
    }

    public static EncoderType[] values() {
        return (EncoderType[]) $VALUES.clone();
    }

    public String getDescription() {
        return this.description;
    }
}
