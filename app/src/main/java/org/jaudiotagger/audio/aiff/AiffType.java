package org.jaudiotagger.audio.aiff;

/* JADX INFO: loaded from: classes7.dex */
public final enum AiffType extends Enum<AiffType> {
    private static final /* synthetic */ AiffType[] $VALUES = null;
    public static final AiffType AIFC = null;
    public static final AiffType AIFF = null;
    String code;

    static {
        AiffType r3 = new AiffType("AIFF", 0, "AIFF");
        AIFF = r3;
        AiffType r4 = new AiffType("AIFC", 1, "AIFC");
        AIFC = r4;
        $VALUES = new AiffType[]{r3, r4};
    }

    private AiffType(String r3, int r4, String r5) {
        super(r3, r4);
        this.code = r5;
    }

    public static AiffType valueOf(String r3) {
        return (AiffType) Enum.valueOf(AiffType.class, r3);
    }

    public static AiffType[] values() {
        return (AiffType[]) $VALUES.clone();
    }

    public String getCode() {
        return this.code;
    }
}
