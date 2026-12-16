package com.iab.omid.library.inmobi.adsession;

/* JADX INFO: loaded from: classes5.dex */
public final enum FriendlyObstructionPurpose extends Enum<FriendlyObstructionPurpose> {
    private static final /* synthetic */ FriendlyObstructionPurpose[] $VALUES = null;
    public static final FriendlyObstructionPurpose CLOSE_AD = null;
    public static final FriendlyObstructionPurpose NOT_VISIBLE = null;
    public static final FriendlyObstructionPurpose OTHER = null;
    public static final FriendlyObstructionPurpose VIDEO_CONTROLS = null;

    private static /* synthetic */ FriendlyObstructionPurpose[] $values() {
        return new FriendlyObstructionPurpose[]{VIDEO_CONTROLS, CLOSE_AD, NOT_VISIBLE, OTHER};
    }

    static {
        VIDEO_CONTROLS = new FriendlyObstructionPurpose("VIDEO_CONTROLS", 0);
        CLOSE_AD = new FriendlyObstructionPurpose("CLOSE_AD", 1);
        NOT_VISIBLE = new FriendlyObstructionPurpose("NOT_VISIBLE", 2);
        OTHER = new FriendlyObstructionPurpose("OTHER", 3);
        $VALUES = $values();
    }

    private FriendlyObstructionPurpose(String r3, int r4) {
        super(r3, r4);
    }

    public static FriendlyObstructionPurpose valueOf(String r3) {
        return (FriendlyObstructionPurpose) Enum.valueOf(FriendlyObstructionPurpose.class, r3);
    }

    public static FriendlyObstructionPurpose[] values() {
        return (FriendlyObstructionPurpose[]) $VALUES.clone();
    }
}
