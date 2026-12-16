package org.jaudiotagger.audio.aiff.chunk;

import com.google.android.gms.stats.CodePackage;
import java.util.HashMap;
import java.util.Map;
import org.jaudiotagger.audio.asf.data.ContentDescription;
import org.jaudiotagger.tag.id3.AbstractID3v1Tag;

/* JADX INFO: loaded from: classes7.dex */
public final enum AiffChunkType extends Enum<AiffChunkType> {
    private static final /* synthetic */ AiffChunkType[] $VALUES = null;
    public static final AiffChunkType ANNOTATION = null;
    public static final AiffChunkType APPLICATION = null;
    public static final AiffChunkType AUTHOR = null;
    private static final Map<String, AiffChunkType> CODE_TYPE_MAP = null;
    public static final AiffChunkType COMMENTS = null;
    public static final AiffChunkType COMMON = null;
    public static final AiffChunkType COPYRIGHT = null;
    public static final AiffChunkType CORRUPT_TAG_EARLY = null;
    public static final AiffChunkType CORRUPT_TAG_LATE = null;
    public static final AiffChunkType FORMAT_VERSION = null;
    public static final AiffChunkType NAME = null;
    public static final AiffChunkType SOUND = null;
    public static final AiffChunkType TAG = null;
    private String code;

    static {
        AiffChunkType r3 = new AiffChunkType("FORMAT_VERSION", 0, "FVER");
        FORMAT_VERSION = r3;
        AiffChunkType r4 = new AiffChunkType("APPLICATION", 1, "APPL");
        APPLICATION = r4;
        AiffChunkType r5 = new AiffChunkType("SOUND", 2, "SSND");
        SOUND = r5;
        AiffChunkType r6 = new AiffChunkType(CodePackage.COMMON, 3, "COMM");
        COMMON = r6;
        AiffChunkType r7 = new AiffChunkType("COMMENTS", 4, "COMT");
        COMMENTS = r7;
        AiffChunkType r8 = new AiffChunkType("NAME", 5, "NAME");
        NAME = r8;
        AiffChunkType r9 = new AiffChunkType(ContentDescription.KEY_AUTHOR, 6, "AUTH");
        AUTHOR = r9;
        AiffChunkType r10 = new AiffChunkType(ContentDescription.KEY_COPYRIGHT, 7, "(c) ");
        COPYRIGHT = r10;
        AiffChunkType r11 = new AiffChunkType("ANNOTATION", 8, "ANNO");
        ANNOTATION = r11;
        AiffChunkType r12 = new AiffChunkType(AbstractID3v1Tag.TAG, 9, "ID3 ");
        TAG = r12;
        AiffChunkType r13 = new AiffChunkType("CORRUPT_TAG_LATE", 10, "D3 \u0000");
        CORRUPT_TAG_LATE = r13;
        AiffChunkType r14 = new AiffChunkType("CORRUPT_TAG_EARLY", 11, "\u0000ID3");
        CORRUPT_TAG_EARLY = r14;
        $VALUES = new AiffChunkType[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14};
        CODE_TYPE_MAP = new HashMap();
    }

    private AiffChunkType(String r3, int r4, String r5) {
        super(r3, r4);
        this.code = r5;
    }

    public static synchronized AiffChunkType get(String r7) {
        monitor-enter(AiffChunkType.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (CODE_TYPE_MAP.isEmpty() == false) goto L11;
        AiffChunkType[] r3 = values();     // Catch: Throwable -> L9
        int r4 = r3.length;     // Catch: Throwable -> L9
        int r5 = 0;
    L7:
        if (r5 >= r4) goto L11;
        AiffChunkType r6 = r3[r5];     // Catch: Throwable -> L9
        CODE_TYPE_MAP.put(r6.getCode(), r6);     // Catch: Throwable -> L9
        r5 = r5 + 1;     // Catch: Throwable -> L9
    L11:
        AiffChunkType r8 = CODE_TYPE_MAP.get(r7);     // Catch: Throwable -> L9
        monitor-exit(AiffChunkType.class);
        return r8;
    }

    public static AiffChunkType valueOf(String r3) {
        return (AiffChunkType) Enum.valueOf(AiffChunkType.class, r3);
    }

    public static AiffChunkType[] values() {
        return (AiffChunkType[]) $VALUES.clone();
    }

    public String getCode() {
        return this.code;
    }
}
