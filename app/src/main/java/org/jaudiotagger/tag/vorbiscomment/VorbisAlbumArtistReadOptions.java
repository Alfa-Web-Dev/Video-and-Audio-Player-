package org.jaudiotagger.tag.vorbiscomment;

/* JADX INFO: loaded from: classes6.dex */
public final enum VorbisAlbumArtistReadOptions extends Enum<VorbisAlbumArtistReadOptions> {
    private static final /* synthetic */ VorbisAlbumArtistReadOptions[] $VALUES = null;
    public static final VorbisAlbumArtistReadOptions READ_ALBUMARTIST = null;
    public static final VorbisAlbumArtistReadOptions READ_ALBUMARTIST_THEN_JRIVER = null;
    public static final VorbisAlbumArtistReadOptions READ_JRIVER_ALBUMARTIST = null;
    public static final VorbisAlbumArtistReadOptions READ_JRIVER_THEN_ALBUMARTIST = null;

    static {
        VorbisAlbumArtistReadOptions r3 = new VorbisAlbumArtistReadOptions("READ_ALBUMARTIST", 0);
        READ_ALBUMARTIST = r3;
        VorbisAlbumArtistReadOptions r4 = new VorbisAlbumArtistReadOptions("READ_JRIVER_ALBUMARTIST", 1);
        READ_JRIVER_ALBUMARTIST = r4;
        VorbisAlbumArtistReadOptions r5 = new VorbisAlbumArtistReadOptions("READ_ALBUMARTIST_THEN_JRIVER", 2);
        READ_ALBUMARTIST_THEN_JRIVER = r5;
        VorbisAlbumArtistReadOptions r6 = new VorbisAlbumArtistReadOptions("READ_JRIVER_THEN_ALBUMARTIST", 3);
        READ_JRIVER_THEN_ALBUMARTIST = r6;
        $VALUES = new VorbisAlbumArtistReadOptions[]{r3, r4, r5, r6};
    }

    private VorbisAlbumArtistReadOptions(String r3, int r4) {
        super(r3, r4);
    }

    public static VorbisAlbumArtistReadOptions valueOf(String r3) {
        return (VorbisAlbumArtistReadOptions) Enum.valueOf(VorbisAlbumArtistReadOptions.class, r3);
    }

    public static VorbisAlbumArtistReadOptions[] values() {
        return (VorbisAlbumArtistReadOptions[]) $VALUES.clone();
    }
}
