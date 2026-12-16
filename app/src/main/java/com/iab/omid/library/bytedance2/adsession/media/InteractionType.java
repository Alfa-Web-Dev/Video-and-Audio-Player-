package com.iab.omid.library.bytedance2.adsession.media;

/* JADX INFO: loaded from: classes5.dex */
public final enum InteractionType extends Enum<InteractionType> {
    private static final /* synthetic */ InteractionType[] $VALUES = null;
    public static final InteractionType CLICK = null;
    public static final InteractionType INVITATION_ACCEPTED = null;
    String interactionType;

    static {
        InteractionType r3 = new InteractionType("CLICK", 0, "click");
        CLICK = r3;
        InteractionType r4 = new InteractionType("INVITATION_ACCEPTED", 1, "invitationAccept");
        INVITATION_ACCEPTED = r4;
        $VALUES = new InteractionType[]{r3, r4};
    }

    private InteractionType(String r3, int r4, String r5) {
        super(r3, r4);
        this.interactionType = r5;
    }

    public static InteractionType valueOf(String r3) {
        return (InteractionType) Enum.valueOf(InteractionType.class, r3);
    }

    public static InteractionType[] values() {
        return (InteractionType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.interactionType;
    }
}
