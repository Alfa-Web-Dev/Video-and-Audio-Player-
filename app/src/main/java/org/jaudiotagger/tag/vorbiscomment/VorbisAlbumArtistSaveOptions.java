package org.jaudiotagger.tag.vorbiscomment;

/* JADX INFO: loaded from: classes6.dex */
public final enum VorbisAlbumArtistSaveOptions extends Enum<VorbisAlbumArtistSaveOptions> {
    private static final /* synthetic */ VorbisAlbumArtistSaveOptions[] $VALUES = null;
    public static final VorbisAlbumArtistSaveOptions WRITE_ALBUMARTIST = null;
    public static final VorbisAlbumArtistSaveOptions WRITE_BOTH = null;
    public static final VorbisAlbumArtistSaveOptions WRITE_JRIVER_ALBUMARTIST = null;

    static {
        VorbisAlbumArtistSaveOptions r3 = new VorbisAlbumArtistSaveOptions("WRITE_ALBUMARTIST", 0);
        WRITE_ALBUMARTIST = r3;
        VorbisAlbumArtistSaveOptions r4 = new VorbisAlbumArtistSaveOptions("WRITE_JRIVER_ALBUMARTIST", 1);
        WRITE_JRIVER_ALBUMARTIST = r4;
        VorbisAlbumArtistSaveOptions r5 = new VorbisAlbumArtistSaveOptions("WRITE_BOTH", 2);
        WRITE_BOTH = r5;
        $VALUES = new VorbisAlbumArtistSaveOptions[]{r3, r4, r5};
    }

    private VorbisAlbumArtistSaveOptions(String r3, int r4) {
        super(r3, r4);
    }

    public static VorbisAlbumArtistSaveOptions valueOf(String r3) {
        return (VorbisAlbumArtistSaveOptions) Enum.valueOf(VorbisAlbumArtistSaveOptions.class, r3);
    }

    public static VorbisAlbumArtistSaveOptions[] values() {
        return (VorbisAlbumArtistSaveOptions[]) $VALUES.clone();
    }
}
