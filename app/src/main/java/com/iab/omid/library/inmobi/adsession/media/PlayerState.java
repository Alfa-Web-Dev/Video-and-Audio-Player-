package com.iab.omid.library.inmobi.adsession.media;

/* JADX INFO: loaded from: classes5.dex */
public final enum PlayerState extends Enum<PlayerState> {
    private static final /* synthetic */ PlayerState[] $VALUES = null;
    public static final PlayerState COLLAPSED = null;
    public static final PlayerState EXPANDED = null;
    public static final PlayerState FULLSCREEN = null;
    public static final PlayerState MINIMIZED = null;
    public static final PlayerState NORMAL = null;
    private final String playerState;

    private static /* synthetic */ PlayerState[] $values() {
        return new PlayerState[]{MINIMIZED, COLLAPSED, NORMAL, EXPANDED, FULLSCREEN};
    }

    static {
        MINIMIZED = new PlayerState("MINIMIZED", 0, "minimized");
        COLLAPSED = new PlayerState("COLLAPSED", 1, "collapsed");
        NORMAL = new PlayerState("NORMAL", 2, "normal");
        EXPANDED = new PlayerState("EXPANDED", 3, "expanded");
        FULLSCREEN = new PlayerState("FULLSCREEN", 4, "fullscreen");
        $VALUES = $values();
    }

    private PlayerState(String r3, int r4, String r5) {
        super(r3, r4);
        this.playerState = r5;
    }

    public static PlayerState valueOf(String r3) {
        return (PlayerState) Enum.valueOf(PlayerState.class, r3);
    }

    public static PlayerState[] values() {
        return (PlayerState[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.playerState;
    }
}
