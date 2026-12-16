package org.jaudiotagger.audio.ogg.util;

/* JADX INFO: loaded from: classes7.dex */
public final enum VorbisPacketType extends Enum<VorbisPacketType> {
    private static final /* synthetic */ VorbisPacketType[] $VALUES = null;
    public static final VorbisPacketType AUDIO = null;
    public static final VorbisPacketType COMMENT_HEADER = null;
    public static final VorbisPacketType IDENTIFICATION_HEADER = null;
    public static final VorbisPacketType SETUP_HEADER = null;
    int type;

    static {
        VorbisPacketType r3 = new VorbisPacketType("AUDIO", 0, 0);
        AUDIO = r3;
        VorbisPacketType r4 = new VorbisPacketType("IDENTIFICATION_HEADER", 1, 1);
        IDENTIFICATION_HEADER = r4;
        VorbisPacketType r5 = new VorbisPacketType("COMMENT_HEADER", 2, 3);
        COMMENT_HEADER = r5;
        VorbisPacketType r6 = new VorbisPacketType("SETUP_HEADER", 3, 5);
        SETUP_HEADER = r6;
        $VALUES = new VorbisPacketType[]{r3, r4, r5, r6};
    }

    private VorbisPacketType(String r3, int r4, int r5) {
        super(r3, r4);
        this.type = r5;
    }

    public static VorbisPacketType valueOf(String r3) {
        return (VorbisPacketType) Enum.valueOf(VorbisPacketType.class, r3);
    }

    public static VorbisPacketType[] values() {
        return (VorbisPacketType[]) $VALUES.clone();
    }

    public int getType() {
        return this.type;
    }
}
