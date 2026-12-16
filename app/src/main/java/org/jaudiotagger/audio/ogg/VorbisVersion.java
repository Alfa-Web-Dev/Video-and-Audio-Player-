package org.jaudiotagger.audio.ogg;

/* JADX INFO: loaded from: classes7.dex */
public final enum VorbisVersion extends Enum<VorbisVersion> {
    private static final /* synthetic */ VorbisVersion[] $VALUES = null;
    public static final VorbisVersion VERSION_ONE = null;
    private String displayName;

    static {
        VorbisVersion r3 = new VorbisVersion("VERSION_ONE", 0, "Ogg Vorbis v1");
        VERSION_ONE = r3;
        $VALUES = new VorbisVersion[]{r3};
    }

    private VorbisVersion(String r3, int r4, String r5) {
        super(r3, r4);
        this.displayName = r5;
    }

    public static VorbisVersion valueOf(String r3) {
        return (VorbisVersion) Enum.valueOf(VorbisVersion.class, r3);
    }

    public static VorbisVersion[] values() {
        return (VorbisVersion[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.displayName;
    }
}
