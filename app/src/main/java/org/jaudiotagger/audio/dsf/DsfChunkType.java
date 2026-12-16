package org.jaudiotagger.audio.dsf;

import java.util.HashMap;
import java.util.Map;
import org.jaudiotagger.tag.id3.AbstractID3v2Tag;

/* JADX INFO: loaded from: classes7.dex */
public final enum DsfChunkType extends Enum<DsfChunkType> {
    private static final /* synthetic */ DsfChunkType[] $VALUES = null;
    private static final Map<String, DsfChunkType> CODE_TYPE_MAP = null;
    public static final DsfChunkType DATA = null;
    public static final DsfChunkType DSD = null;
    public static final DsfChunkType FORMAT = null;
    public static final DsfChunkType ID3 = null;
    private String code;

    static {
        DsfChunkType r3 = new DsfChunkType("DSD", 0, "DSD ");
        DSD = r3;
        DsfChunkType r4 = new DsfChunkType("FORMAT", 1, "fmt ");
        FORMAT = r4;
        DsfChunkType r5 = new DsfChunkType("DATA", 2, "data");
        DATA = r5;
        DsfChunkType r6 = new DsfChunkType(AbstractID3v2Tag.TAGID, 3, AbstractID3v2Tag.TAGID);
        ID3 = r6;
        $VALUES = new DsfChunkType[]{r3, r4, r5, r6};
        CODE_TYPE_MAP = new HashMap();
    }

    private DsfChunkType(String r3, int r4, String r5) {
        super(r3, r4);
        this.code = r5;
    }

    public static synchronized DsfChunkType get(String r7) {
        monitor-enter(DsfChunkType.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (CODE_TYPE_MAP.isEmpty() == false) goto L11;
        DsfChunkType[] r3 = values();     // Catch: Throwable -> L9
        int r4 = r3.length;     // Catch: Throwable -> L9
        int r5 = 0;
    L7:
        if (r5 >= r4) goto L11;
        DsfChunkType r6 = r3[r5];     // Catch: Throwable -> L9
        CODE_TYPE_MAP.put(r6.getCode(), r6);     // Catch: Throwable -> L9
        r5 = r5 + 1;     // Catch: Throwable -> L9
    L11:
        DsfChunkType r8 = CODE_TYPE_MAP.get(r7);     // Catch: Throwable -> L9
        monitor-exit(DsfChunkType.class);
        return r8;
    }

    public static DsfChunkType valueOf(String r3) {
        return (DsfChunkType) Enum.valueOf(DsfChunkType.class, r3);
    }

    public static DsfChunkType[] values() {
        return (DsfChunkType[]) $VALUES.clone();
    }

    public String getCode() {
        return this.code;
    }
}
