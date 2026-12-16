package com.iab.omid.library.vungle.adsession.media;

/* JADX INFO: loaded from: classes5.dex */
public final enum Position extends Enum<Position> {
    private static final /* synthetic */ Position[] $VALUES = null;
    public static final Position MIDROLL = null;
    public static final Position POSTROLL = null;
    public static final Position PREROLL = null;
    public static final Position STANDALONE = null;
    private final String position;

    private static /* synthetic */ Position[] $values() {
        return new Position[]{PREROLL, MIDROLL, POSTROLL, STANDALONE};
    }

    static {
        PREROLL = new Position("PREROLL", 0, "preroll");
        MIDROLL = new Position("MIDROLL", 1, "midroll");
        POSTROLL = new Position("POSTROLL", 2, "postroll");
        STANDALONE = new Position("STANDALONE", 3, "standalone");
        $VALUES = $values();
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
