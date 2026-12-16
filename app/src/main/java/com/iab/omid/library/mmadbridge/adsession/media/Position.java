package com.iab.omid.library.mmadbridge.adsession.media;

/* JADX INFO: loaded from: classes5.dex */
public final enum Position extends Enum<Position> {
    private static final /* synthetic */ Position[] $VALUES = null;
    public static final Position MIDROLL = null;
    public static final Position POSTROLL = null;
    public static final Position PREROLL = null;
    public static final Position STANDALONE = null;
    private final String position;

    static {
        Position r3 = new Position("PREROLL", 0, "preroll");
        PREROLL = r3;
        Position r4 = new Position("MIDROLL", 1, "midroll");
        MIDROLL = r4;
        Position r5 = new Position("POSTROLL", 2, "postroll");
        POSTROLL = r5;
        Position r6 = new Position("STANDALONE", 3, "standalone");
        STANDALONE = r6;
        $VALUES = new Position[]{r3, r4, r5, r6};
    }

    private Position(String r3, int r4, String r5) {
        super(r3, r4);
        this.position = r5;
    }

    public static Position valueOf(String r3) {
        return (Position) Enum.valueOf(Position.class, r3);
    }

    public static Position[] values() {
        return (Position[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.position;
    }
}
