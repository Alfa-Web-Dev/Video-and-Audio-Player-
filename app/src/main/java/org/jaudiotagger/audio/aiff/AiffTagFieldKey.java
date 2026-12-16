package org.jaudiotagger.audio.aiff;

/* JADX INFO: loaded from: classes7.dex */
public final enum AiffTagFieldKey extends Enum<AiffTagFieldKey> {
    private static final /* synthetic */ AiffTagFieldKey[] $VALUES = null;
    public static final AiffTagFieldKey TIMESTAMP = null;
    private String fieldName;

    static {
        AiffTagFieldKey r3 = new AiffTagFieldKey("TIMESTAMP", 0, "TIMESTAMP");
        TIMESTAMP = r3;
        $VALUES = new AiffTagFieldKey[]{r3};
    }

    private AiffTagFieldKey(String r3, int r4, String r5) {
        super(r3, r4);
        this.fieldName = r5;
    }

    public static AiffTagFieldKey valueOf(String r3) {
        return (AiffTagFieldKey) Enum.valueOf(AiffTagFieldKey.class, r3);
    }

    public static AiffTagFieldKey[] values() {
        return (AiffTagFieldKey[]) $VALUES.clone();
    }

    public String getFieldName() {
        return this.fieldName;
    }
}
