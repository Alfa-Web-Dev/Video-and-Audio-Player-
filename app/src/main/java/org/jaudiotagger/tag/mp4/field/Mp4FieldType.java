package org.jaudiotagger.tag.mp4.field;

import java.util.EnumSet;
import java.util.HashMap;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes6.dex */
public final enum Mp4FieldType extends Enum<Mp4FieldType> {
    private static final /* synthetic */ Mp4FieldType[] $VALUES = null;
    public static final Mp4FieldType COVERART_BMP = null;
    public static final Mp4FieldType COVERART_GIF = null;
    public static final Mp4FieldType COVERART_JPEG = null;
    public static final Mp4FieldType COVERART_PNG = null;
    public static final Mp4FieldType DATETIME = null;
    public static final Mp4FieldType DURATION = null;
    public static final Mp4FieldType GENRES = null;
    public static final Mp4FieldType GUID = null;
    public static final Mp4FieldType HTML = null;
    public static final Mp4FieldType IMPLICIT = null;
    public static final Mp4FieldType INTEGER = null;
    public static final Mp4FieldType ISRC = null;
    public static final Mp4FieldType MI3P = null;
    public static final Mp4FieldType RIAAPA = null;
    public static final Mp4FieldType TEXT = null;
    public static final Mp4FieldType TEXT_JAPANESE = null;
    public static final Mp4FieldType TEXT_UTF16BE = null;
    public static final Mp4FieldType UPC = null;
    public static final Mp4FieldType URL = null;
    public static final Mp4FieldType XML = null;
    private static EnumSet<Mp4FieldType> coverArtTypes;
    private static final HashMap<Integer, Mp4FieldType> fileClassIdFiedTypeMap = null;
    private int fileClassId;

    static {
        Mp4FieldType r3 = new Mp4FieldType("IMPLICIT", 0, 0);
        IMPLICIT = r3;
        Mp4FieldType r4 = new Mp4FieldType("TEXT", 1, 1);
        TEXT = r4;
        Mp4FieldType r5 = new Mp4FieldType("TEXT_UTF16BE", 2, 2);
        TEXT_UTF16BE = r5;
        Mp4FieldType r6 = new Mp4FieldType("TEXT_JAPANESE", 3, 3);
        TEXT_JAPANESE = r6;
        Mp4FieldType r7 = new Mp4FieldType("HTML", 4, 6);
        HTML = r7;
        Mp4FieldType r8 = new Mp4FieldType("XML", 5, 7);
        XML = r8;
        Mp4FieldType r9 = new Mp4FieldType("GUID", 6, 8);
        GUID = r9;
        Mp4FieldType r10 = new Mp4FieldType("ISRC", 7, 9);
        ISRC = r10;
        Mp4FieldType r11 = new Mp4FieldType("MI3P", 8, 10);
        MI3P = r11;
        Mp4FieldType r12 = new Mp4FieldType("COVERART_GIF", 9, 12);
        COVERART_GIF = r12;
        Mp4FieldType r13 = new Mp4FieldType("COVERART_JPEG", 10, 13);
        COVERART_JPEG = r13;
        Mp4FieldType r14 = new Mp4FieldType("COVERART_PNG", 11, 14);
        COVERART_PNG = r14;
        Mp4FieldType r15 = new Mp4FieldType(DataTypes.OBJ_URL, 12, 15);
        URL = r15;
        Mp4FieldType r16 = new Mp4FieldType("DURATION", 13, 16);
        DURATION = r16;
        Mp4FieldType r17 = new Mp4FieldType("DATETIME", 14, 17);
        DATETIME = r17;
        Mp4FieldType r18 = new Mp4FieldType("GENRES", 15, 18);
        GENRES = r18;
        Mp4FieldType r19 = new Mp4FieldType("INTEGER", 16, 21);
        INTEGER = r19;
        Mp4FieldType r20 = new Mp4FieldType("RIAAPA", 17, 24);
        RIAAPA = r20;
        Mp4FieldType r21 = new Mp4FieldType("UPC", 18, 25);
        UPC = r21;
        Mp4FieldType r22 = new Mp4FieldType("COVERART_BMP", 19, 27);
        COVERART_BMP = r22;
        int r23 = 0;
        $VALUES = new Mp4FieldType[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22};
        fileClassIdFiedTypeMap = new HashMap(values().length);
        Mp4FieldType[] r24 = values();
        int r25 = r24.length;
    L3:
        if (r23 >= r25) goto L5;
        Mp4FieldType r26 = r24[r23];
        fileClassIdFiedTypeMap.put(Integer.valueOf(r26.fileClassId), r26);
        r23 = r23 + 1;
        goto L3
    L5:
        coverArtTypes = EnumSet.of(COVERART_GIF, COVERART_JPEG, COVERART_PNG, COVERART_BMP);
    }

    private Mp4FieldType(String r3, int r4, int r5) {
        super(r3, r4);
        this.fileClassId = r5;
    }

    public static Mp4FieldType getFieldType(int r3) {
        return fileClassIdFiedTypeMap.get(Integer.valueOf(r3));
    }

    public static boolean isCoverArtType(Mp4FieldType r3) {
        return coverArtTypes.contains(r3);
    }

    public static Mp4FieldType valueOf(String r3) {
        return (Mp4FieldType) Enum.valueOf(Mp4FieldType.class, r3);
    }

    public static Mp4FieldType[] values() {
        return (Mp4FieldType[]) $VALUES.clone();
    }

    public int getFileClassId() {
        return this.fileClassId;
    }
}
