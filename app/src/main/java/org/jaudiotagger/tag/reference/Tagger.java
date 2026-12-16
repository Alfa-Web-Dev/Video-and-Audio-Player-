package org.jaudiotagger.tag.reference;

/* JADX INFO: loaded from: classes6.dex */
public final enum Tagger extends Enum<Tagger> {
    private static final /* synthetic */ Tagger[] $VALUES = null;
    public static final Tagger BEATUNES = null;
    public static final Tagger FOOBAR2000 = null;
    public static final Tagger GODFATHER = null;
    public static final Tagger ITUNES = null;
    public static final Tagger JAIKOZ = null;
    public static final Tagger JRIVER = null;
    public static final Tagger MEDIAPLAYER = null;
    public static final Tagger MEDIA_MONKEY = null;
    public static final Tagger MP3TAG = null;
    public static final Tagger MUSICHI = null;
    public static final Tagger PICARD = null;
    public static final Tagger SONGBIRD = null;
    public static final Tagger TAGSCANNER = null;
    public static final Tagger TAG_AND_RENAME = null;
    public static final Tagger WINAMP = null;
    public static final Tagger XIPH = null;
    private int compatability;
    private String desc;

    static {
        Tagger r3 = new Tagger("ITUNES", 0, 0, "iTunes");
        ITUNES = r3;
        Tagger r4 = new Tagger("MEDIAPLAYER", 1, 1, "Windows Media Player");
        MEDIAPLAYER = r4;
        Tagger r5 = new Tagger("WINAMP", 2, 2, "Winamp");
        WINAMP = r5;
        Tagger r6 = new Tagger("MP3TAG", 3, 3, "Mp3 Tag");
        MP3TAG = r6;
        Tagger r7 = new Tagger("MEDIA_MONKEY", 4, 4, "Media Monkey");
        MEDIA_MONKEY = r7;
        Tagger r8 = new Tagger("TAG_AND_RENAME", 5, 5, "Tag and Rename");
        TAG_AND_RENAME = r8;
        Tagger r9 = new Tagger("PICARD", 6, 6, "Picard");
        PICARD = r9;
        Tagger r10 = new Tagger("JAIKOZ", 7, 7, "Jaikoz");
        JAIKOZ = r10;
        Tagger r11 = new Tagger("TAGSCANNER", 8, 8, "Tagscanner");
        TAGSCANNER = r11;
        Tagger r12 = new Tagger("XIPH", 9, 9, "Xiph");
        XIPH = r12;
        Tagger r13 = new Tagger("FOOBAR2000", 10, 10, "Foobar2000");
        FOOBAR2000 = r13;
        Tagger r14 = new Tagger("BEATUNES", 11, 11, "Beatunes");
        BEATUNES = r14;
        Tagger r15 = new Tagger("SONGBIRD", 12, 12, "Songbird");
        SONGBIRD = r15;
        Tagger r16 = new Tagger("JRIVER", 13, 13, "JRiver");
        JRIVER = r16;
        Tagger r17 = new Tagger("GODFATHER", 14, 14, "The Godfather");
        GODFATHER = r17;
        Tagger r18 = new Tagger("MUSICHI", 15, 15, "Musichi");
        MUSICHI = r18;
        $VALUES = new Tagger[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18};
    }

    private Tagger(String r3, int r4, int r5, String r6) {
        super(r3, r4);
        this.compatability = r5;
        this.desc = r6;
    }

    public static Tagger valueOf(String r3) {
        return (Tagger) Enum.valueOf(Tagger.class, r3);
    }

    public static Tagger[] values() {
        return (Tagger[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.desc;
    }
}
