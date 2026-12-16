package org.jaudiotagger.audio.wav.chunk;

import java.util.HashMap;
import java.util.Map;
import org.jaudiotagger.audio.asf.data.ContentDescription;
import org.jaudiotagger.tag.FieldKey;

/* JADX INFO: loaded from: classes7.dex */
public final enum WavInfoIdentifier extends Enum<WavInfoIdentifier> {
    private static final /* synthetic */ WavInfoIdentifier[] $VALUES = null;
    public static final WavInfoIdentifier ALBUM = null;
    public static final WavInfoIdentifier ALBUM_ARTIST = null;
    public static final WavInfoIdentifier ALBUM_GAIN = null;
    public static final WavInfoIdentifier ARTIST = null;
    private static final Map<String, WavInfoIdentifier> CODE_TYPE_MAP = null;
    public static final WavInfoIdentifier COMMENTS = null;
    public static final WavInfoIdentifier COMPOSER = null;
    public static final WavInfoIdentifier CONDUCTOR = null;
    public static final WavInfoIdentifier COPYRIGHT = null;
    public static final WavInfoIdentifier ENCODER = null;
    private static final Map<FieldKey, WavInfoIdentifier> FIELDKEY_TYPE_MAP = null;
    public static final WavInfoIdentifier GENRE = null;
    public static final WavInfoIdentifier ISRC = null;
    public static final WavInfoIdentifier LABEL = null;
    public static final WavInfoIdentifier LYRICIST = null;
    public static final WavInfoIdentifier RATING = null;
    public static final WavInfoIdentifier TITLE = null;
    public static final WavInfoIdentifier TRACKNO = null;
    public static final WavInfoIdentifier TRACK_GAIN = null;
    public static final WavInfoIdentifier TWONKY_TRACKNO = null;
    public static final WavInfoIdentifier YEAR = null;
    private String code;
    private FieldKey fieldKey;
    private int preferredWriteOrder;

    static {
        WavInfoIdentifier r3 = new WavInfoIdentifier("ARTIST", 0, "IART", FieldKey.ARTIST, 1);
        ARTIST = r3;
        WavInfoIdentifier r4 = new WavInfoIdentifier("ALBUM", 1, "IPRD", FieldKey.ALBUM, 2);
        ALBUM = r4;
        WavInfoIdentifier r5 = new WavInfoIdentifier(ContentDescription.KEY_TITLE, 2, "INAM", FieldKey.TITLE, 3);
        TITLE = r5;
        WavInfoIdentifier r6 = new WavInfoIdentifier("TRACKNO", 3, "ITRK", FieldKey.TRACK, 4);
        TRACKNO = r6;
        WavInfoIdentifier r7 = new WavInfoIdentifier("YEAR", 4, "ICRD", FieldKey.YEAR, 5);
        YEAR = r7;
        WavInfoIdentifier r8 = new WavInfoIdentifier("GENRE", 5, "IGNR", FieldKey.GENRE, 6);
        GENRE = r8;
        WavInfoIdentifier r9 = new WavInfoIdentifier("ALBUM_ARTIST", 6, "iaar", FieldKey.ALBUM_ARTIST, 7);
        ALBUM_ARTIST = r9;
        WavInfoIdentifier r10 = new WavInfoIdentifier("COMMENTS", 7, "ICMT", FieldKey.COMMENT, 8);
        COMMENTS = r10;
        WavInfoIdentifier r11 = new WavInfoIdentifier("COMPOSER", 8, "IMUS", FieldKey.COMPOSER, 9);
        COMPOSER = r11;
        WavInfoIdentifier r12 = new WavInfoIdentifier("CONDUCTOR", 9, "ITCH", FieldKey.CONDUCTOR, 10);
        CONDUCTOR = r12;
        WavInfoIdentifier r13 = new WavInfoIdentifier("LYRICIST", 10, "IWRI", FieldKey.LYRICIST, 11);
        LYRICIST = r13;
        WavInfoIdentifier r14 = new WavInfoIdentifier("ENCODER", 11, "ISFT", FieldKey.ENCODER, 12);
        ENCODER = r14;
        WavInfoIdentifier r15 = new WavInfoIdentifier(ContentDescription.KEY_RATING, 12, "IRTD", FieldKey.RATING, 13);
        RATING = r15;
        WavInfoIdentifier r16 = new WavInfoIdentifier("ISRC", 13, "ISRC", FieldKey.ISRC, 14);
        ISRC = r16;
        WavInfoIdentifier r17 = new WavInfoIdentifier("LABEL", 14, "ICMS", FieldKey.RECORD_LABEL, 15);
        LABEL = r17;
        WavInfoIdentifier r18 = new WavInfoIdentifier("TRACK_GAIN", 15, "ITGL", null, 16);
        TRACK_GAIN = r18;
        WavInfoIdentifier r19 = new WavInfoIdentifier("ALBUM_GAIN", 16, "IAGL", null, 17);
        ALBUM_GAIN = r19;
        WavInfoIdentifier r110 = new WavInfoIdentifier(ContentDescription.KEY_COPYRIGHT, 17, "ICOP", null, 18);
        COPYRIGHT = r110;
        WavInfoIdentifier r111 = new WavInfoIdentifier("TWONKY_TRACKNO", 18, "itrk", null, 1);
        TWONKY_TRACKNO = r111;
        $VALUES = new WavInfoIdentifier[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r110, r111};
        CODE_TYPE_MAP = new HashMap();
        FIELDKEY_TYPE_MAP = new HashMap();
    }

    private WavInfoIdentifier(String r3, int r4, String r5, FieldKey r6, int r7) {
        super(r3, r4);
        this.code = r5;
        this.fieldKey = r6;
        this.preferredWriteOrder = r7;
    }

    public static synchronized WavInfoIdentifier getByByFieldKey(FieldKey r7) {
        monitor-enter(WavInfoIdentifier.class);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (FIELDKEY_TYPE_MAP.isEmpty() == false) goto L14;
        WavInfoIdentifier[] r3 = values();     // Catch: Throwable -> L11
        int r4 = r3.length;     // Catch: Throwable -> L11
        int r5 = 0;
    L7:
        if (r5 >= r4) goto L14;
        WavInfoIdentifier r6 = r3[r5];     // Catch: Throwable -> L11
        if (r6.getFieldKey() == null) goto L13;
        FIELDKEY_TYPE_MAP.put(r6.getFieldKey(), r6);     // Catch: Throwable -> L11
    L13:
        r5 = r5 + 1;     // Catch: Throwable -> L11
    L14:
        WavInfoIdentifier r8 = FIELDKEY_TYPE_MAP.get(r7);     // Catch: Throwable -> L11
        monitor-exit(WavInfoIdentifier.class);
        return r8;
    }

    public static synchronized WavInfoIdentifier getByCode(String r7) {
        monitor-enter(WavInfoIdentifier.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (CODE_TYPE_MAP.isEmpty() == false) goto L11;
        WavInfoIdentifier[] r3 = values();     // Catch: Throwable -> L9
        int r4 = r3.length;     // Catch: Throwable -> L9
        int r5 = 0;
    L7:
        if (r5 >= r4) goto L11;
        WavInfoIdentifier r6 = r3[r5];     // Catch: Throwable -> L9
        CODE_TYPE_MAP.put(r6.getCode(), r6);     // Catch: Throwable -> L9
        r5 = r5 + 1;     // Catch: Throwable -> L9
    L11:
        WavInfoIdentifier r8 = CODE_TYPE_MAP.get(r7);     // Catch: Throwable -> L9
        monitor-exit(WavInfoIdentifier.class);
        return r8;
    }

    public static WavInfoIdentifier valueOf(String r3) {
        return (WavInfoIdentifier) Enum.valueOf(WavInfoIdentifier.class, r3);
    }

    public static WavInfoIdentifier[] values() {
        return (WavInfoIdentifier[]) $VALUES.clone();
    }

    public String getCode() {
        return this.code;
    }

    public FieldKey getFieldKey() {
        return this.fieldKey;
    }

    public int getPreferredWriteOrder() {
        return this.preferredWriteOrder;
    }
}
