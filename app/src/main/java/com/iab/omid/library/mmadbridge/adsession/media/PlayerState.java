package com.iab.omid.library.mmadbridge.adsession.media;

/* JADX INFO: loaded from: classes5.dex */
public final enum PlayerState extends Enum<PlayerState> {
    private static final /* synthetic */ PlayerState[] $VALUES = null;
    public static final PlayerState COLLAPSED = null;
    public static final PlayerState EXPANDED = null;
    public static final PlayerState FULLSCREEN = null;
    public static final PlayerState MINIMIZED = null;
    public static final PlayerState NORMAL = null;
    private final String playerState;

    static {
        PlayerState r3 = new PlayerState("MINIMIZED", 0, "minimized");
        MINIMIZED = r3;
        PlayerState r4 = new PlayerState("COLLAPSED", 1, "collapsed");
        COLLAPSED = r4;
        PlayerState r5 = new PlayerState("NORMAL", 2, "normal");
        NORMAL = r5;
        PlayerState r6 = new PlayerState("EXPANDED", 3, "expanded");
        EXPANDED = r6;
        PlayerState r7 = new PlayerState("FULLSCREEN", 4, "fullscreen");
        FULLSCREEN = r7;
        $VALUES = new PlayerState[]{r3, r4, r5, r6, r7};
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
