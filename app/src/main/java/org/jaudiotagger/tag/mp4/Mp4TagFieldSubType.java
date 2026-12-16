package org.jaudiotagger.tag.mp4;

/* JADX INFO: loaded from: classes6.dex */
public final enum Mp4TagFieldSubType extends Enum<Mp4TagFieldSubType> {
    private static final /* synthetic */ Mp4TagFieldSubType[] $VALUES = null;
    public static final Mp4TagFieldSubType ARTWORK = null;
    public static final Mp4TagFieldSubType BYTE = null;
    public static final Mp4TagFieldSubType DISC_NO = null;
    public static final Mp4TagFieldSubType GENRE = null;
    public static final Mp4TagFieldSubType NUMBER = null;
    public static final Mp4TagFieldSubType REVERSE_DNS = null;
    public static final Mp4TagFieldSubType TEXT = null;
    public static final Mp4TagFieldSubType TRACK_NO = null;
    public static final Mp4TagFieldSubType UNKNOWN = null;

    static {
        Mp4TagFieldSubType r3 = new Mp4TagFieldSubType("TEXT", 0);
        TEXT = r3;
        Mp4TagFieldSubType r4 = new Mp4TagFieldSubType("BYTE", 1);
        BYTE = r4;
        Mp4TagFieldSubType r5 = new Mp4TagFieldSubType("NUMBER", 2);
        NUMBER = r5;
        Mp4TagFieldSubType r6 = new Mp4TagFieldSubType("REVERSE_DNS", 3);
        REVERSE_DNS = r6;
        Mp4TagFieldSubType r7 = new Mp4TagFieldSubType("GENRE", 4);
        GENRE = r7;
        Mp4TagFieldSubType r8 = new Mp4TagFieldSubType("DISC_NO", 5);
        DISC_NO = r8;
        Mp4TagFieldSubType r9 = new Mp4TagFieldSubType("TRACK_NO", 6);
        TRACK_NO = r9;
        Mp4TagFieldSubType r10 = new Mp4TagFieldSubType("ARTWORK", 7);
        ARTWORK = r10;
        Mp4TagFieldSubType r11 = new Mp4TagFieldSubType("UNKNOWN", 8);
        UNKNOWN = r11;
        $VALUES = new Mp4TagFieldSubType[]{r3, r4, r5, r6, r7, r8, r9, r10, r11};
    }

    private Mp4TagFieldSubType(String r3, int r4) {
        super(r3, r4);
    }

    public static Mp4TagFieldSubType valueOf(String r3) {
        return (Mp4TagFieldSubType) Enum.valueOf(Mp4TagFieldSubType.class, r3);
    }

    public static Mp4TagFieldSubType[] values() {
        return (Mp4TagFieldSubType[]) $VALUES.clone();
    }
}
