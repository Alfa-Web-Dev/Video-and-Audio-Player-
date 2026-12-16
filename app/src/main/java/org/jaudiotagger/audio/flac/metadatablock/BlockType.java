package org.jaudiotagger.audio.flac.metadatablock;

/* JADX INFO: loaded from: classes7.dex */
public final enum BlockType extends Enum<BlockType> {
    private static final /* synthetic */ BlockType[] $VALUES = null;
    public static final BlockType APPLICATION = null;
    public static final BlockType CUESHEET = null;
    public static final BlockType PADDING = null;
    public static final BlockType PICTURE = null;
    public static final BlockType SEEKTABLE = null;
    public static final BlockType STREAMINFO = null;
    public static final BlockType VORBIS_COMMENT = null;
    private int id;

    static {
        BlockType r3 = new BlockType("STREAMINFO", 0, 0);
        STREAMINFO = r3;
        BlockType r4 = new BlockType("PADDING", 1, 1);
        PADDING = r4;
        BlockType r5 = new BlockType("APPLICATION", 2, 2);
        APPLICATION = r5;
        BlockType r6 = new BlockType("SEEKTABLE", 3, 3);
        SEEKTABLE = r6;
        BlockType r7 = new BlockType("VORBIS_COMMENT", 4, 4);
        VORBIS_COMMENT = r7;
        BlockType r8 = new BlockType("CUESHEET", 5, 5);
        CUESHEET = r8;
        BlockType r9 = new BlockType("PICTURE", 6, 6);
        PICTURE = r9;
        $VALUES = new BlockType[]{r3, r4, r5, r6, r7, r8, r9};
    }

    private BlockType(String r3, int r4, int r5) {
        super(r3, r4);
        this.id = r5;
    }

    public static BlockType valueOf(String r3) {
        return (BlockType) Enum.valueOf(BlockType.class, r3);
    }

    public static BlockType[] values() {
        return (BlockType[]) $VALUES.clone();
    }

    public int getId() {
        return this.id;
    }
}
