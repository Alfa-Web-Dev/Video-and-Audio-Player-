package org.jaudiotagger.tag.mp4.atom;

/* JADX INFO: loaded from: classes6.dex */
public final enum Mp4ContentTypeValue extends Enum<Mp4ContentTypeValue> {
    private static final /* synthetic */ Mp4ContentTypeValue[] $VALUES = null;
    public static final Mp4ContentTypeValue AUDIO_BOOK = null;
    public static final Mp4ContentTypeValue BOOKLET = null;
    public static final Mp4ContentTypeValue BOOKMARK = null;
    public static final Mp4ContentTypeValue MOVIE = null;
    public static final Mp4ContentTypeValue MUSIC_VIDEO = null;
    public static final Mp4ContentTypeValue NORMAL = null;
    public static final Mp4ContentTypeValue SHORT_FILM = null;
    public static final Mp4ContentTypeValue TV_SHOW = null;
    private String description;
    private int id;

    static {
        Mp4ContentTypeValue r3 = new Mp4ContentTypeValue("MOVIE", 0, "Movie", 0);
        MOVIE = r3;
        Mp4ContentTypeValue r4 = new Mp4ContentTypeValue("NORMAL", 1, "Normal", 1);
        NORMAL = r4;
        Mp4ContentTypeValue r5 = new Mp4ContentTypeValue("AUDIO_BOOK", 2, "AudioBook", 2);
        AUDIO_BOOK = r5;
        Mp4ContentTypeValue r6 = new Mp4ContentTypeValue("BOOKMARK", 3, "Whacked Bookmark", 5);
        BOOKMARK = r6;
        Mp4ContentTypeValue r7 = new Mp4ContentTypeValue("MUSIC_VIDEO", 4, "Music Video", 6);
        MUSIC_VIDEO = r7;
        Mp4ContentTypeValue r8 = new Mp4ContentTypeValue("SHORT_FILM", 5, "Short Film", 9);
        SHORT_FILM = r8;
        Mp4ContentTypeValue r9 = new Mp4ContentTypeValue("TV_SHOW", 6, "TV Show", 10);
        TV_SHOW = r9;
        Mp4ContentTypeValue r10 = new Mp4ContentTypeValue("BOOKLET", 7, "Booklet", 11);
        BOOKLET = r10;
        $VALUES = new Mp4ContentTypeValue[]{r3, r4, r5, r6, r7, r8, r9, r10};
    }

    private Mp4ContentTypeValue(String r3, int r4, String r5, int r6) {
        super(r3, r4);
        this.description = r5;
        this.id = r6;
    }

    public static Mp4ContentTypeValue valueOf(String r3) {
        return (Mp4ContentTypeValue) Enum.valueOf(Mp4ContentTypeValue.class, r3);
    }

    public static Mp4ContentTypeValue[] values() {
        return (Mp4ContentTypeValue[]) $VALUES.clone();
    }

    public String getDescription() {
        return this.description;
    }

    public int getId() {
        return this.id;
    }

    public String getIdAsString() {
        return String.valueOf(this.id);
    }
}
