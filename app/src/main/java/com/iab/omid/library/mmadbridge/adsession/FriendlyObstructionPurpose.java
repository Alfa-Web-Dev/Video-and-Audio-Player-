package com.iab.omid.library.mmadbridge.adsession;

/* JADX INFO: loaded from: classes5.dex */
public final enum FriendlyObstructionPurpose extends Enum<FriendlyObstructionPurpose> {
    private static final /* synthetic */ FriendlyObstructionPurpose[] $VALUES = null;
    public static final FriendlyObstructionPurpose CLOSE_AD = null;
    public static final FriendlyObstructionPurpose NOT_VISIBLE = null;
    public static final FriendlyObstructionPurpose OTHER = null;
    public static final FriendlyObstructionPurpose VIDEO_CONTROLS = null;

    static {
        FriendlyObstructionPurpose r3 = new FriendlyObstructionPurpose("VIDEO_CONTROLS", 0);
        VIDEO_CONTROLS = r3;
        FriendlyObstructionPurpose r4 = new FriendlyObstructionPurpose("CLOSE_AD", 1);
        CLOSE_AD = r4;
        FriendlyObstructionPurpose r5 = new FriendlyObstructionPurpose("NOT_VISIBLE", 2);
        NOT_VISIBLE = r5;
        FriendlyObstructionPurpose r6 = new FriendlyObstructionPurpose("OTHER", 3);
        OTHER = r6;
        $VALUES = new FriendlyObstructionPurpose[]{r3, r4, r5, r6};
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
