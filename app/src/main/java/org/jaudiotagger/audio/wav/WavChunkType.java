package org.jaudiotagger.audio.wav;

import java.util.HashMap;
import java.util.Map;
import org.jaudiotagger.tag.id3.AbstractID3v2Tag;

/* JADX INFO: loaded from: classes7.dex */
public final enum WavChunkType extends Enum<WavChunkType> {
    private static final /* synthetic */ WavChunkType[] $VALUES = null;
    private static final Map<String, WavChunkType> CODE_TYPE_MAP = null;
    public static final WavChunkType CORRUPT_ID3_EARLY = null;
    public static final WavChunkType CORRUPT_ID3_LATE = null;
    public static final WavChunkType CORRUPT_LIST = null;
    public static final WavChunkType DATA = null;
    public static final WavChunkType FACT = null;
    public static final WavChunkType FORMAT = null;
    public static final WavChunkType ID3 = null;
    public static final WavChunkType INFO = null;
    public static final WavChunkType LIST = null;
    private String code;
    private String description;

    static {
        WavChunkType r3 = new WavChunkType("FORMAT", 0, "fmt ", "Basic Audio Information");
        FORMAT = r3;
        WavChunkType r4 = new WavChunkType("FACT", 1, "fact", "Only strictly required for Non-PCM or compressed data");
        FACT = r4;
        WavChunkType r5 = new WavChunkType("DATA", 2, "data", "Stores the actual audio data");
        DATA = r5;
        WavChunkType r6 = new WavChunkType("LIST", 3, "LIST", "List chunk, wraps round other chunks");
        LIST = r6;
        WavChunkType r7 = new WavChunkType("INFO", 4, "INFO", "Original metadata implementation");
        INFO = r7;
        WavChunkType r8 = new WavChunkType(AbstractID3v2Tag.TAGID, 5, "id3 ", "Stores metadata in ID3 chunk");
        ID3 = r8;
        WavChunkType r9 = new WavChunkType("CORRUPT_LIST", 6, "iLIS", "List chunk, wraps round other chunks");
        CORRUPT_LIST = r9;
        WavChunkType r10 = new WavChunkType("CORRUPT_ID3_LATE", 7, "d3 \u0000", "Stores metadata in ID3 chunk");
        CORRUPT_ID3_LATE = r10;
        WavChunkType r11 = new WavChunkType("CORRUPT_ID3_EARLY", 8, "\u0000id3", "Stores metadata in ID3 chunk");
        CORRUPT_ID3_EARLY = r11;
        $VALUES = new WavChunkType[]{r3, r4, r5, r6, r7, r8, r9, r10, r11};
        CODE_TYPE_MAP = new HashMap();
    }

    private WavChunkType(String r3, int r4, String r5, String r6) {
        super(r3, r4);
        this.code = r5;
        this.description = r6;
    }

    public static synchronized WavChunkType get(String r7) {
        monitor-enter(WavChunkType.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (CODE_TYPE_MAP.isEmpty() == false) goto L11;
        WavChunkType[] r3 = values();     // Catch: Throwable -> L9
        int r4 = r3.length;     // Catch: Throwable -> L9
        int r5 = 0;
    L7:
        if (r5 >= r4) goto L11;
        WavChunkType r6 = r3[r5];     // Catch: Throwable -> L9
        CODE_TYPE_MAP.put(r6.getCode(), r6);     // Catch: Throwable -> L9
        r5 = r5 + 1;     // Catch: Throwable -> L9
    L11:
        WavChunkType r8 = CODE_TYPE_MAP.get(r7);     // Catch: Throwable -> L9
        monitor-exit(WavChunkType.class);
        return r8;
    }

    public static WavChunkType valueOf(String r3) {
        return (WavChunkType) Enum.valueOf(WavChunkType.class, r3);
    }

    public static WavChunkType[] values() {
        return (WavChunkType[]) $VALUES.clone();
    }

    public String getCode() {
        return this.code;
    }
}
