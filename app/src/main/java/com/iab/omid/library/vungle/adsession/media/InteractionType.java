package com.iab.omid.library.vungle.adsession.media;

/* JADX INFO: loaded from: classes5.dex */
public final enum InteractionType extends Enum<InteractionType> {
    private static final /* synthetic */ InteractionType[] $VALUES = null;
    public static final InteractionType CLICK = null;
    public static final InteractionType INVITATION_ACCEPTED = null;
    public String interactionType;

    private static /* synthetic */ InteractionType[] $values() {
        return new InteractionType[]{CLICK, INVITATION_ACCEPTED};
    }

    static {
        CLICK = new InteractionType("CLICK", 0, "click");
        INVITATION_ACCEPTED = new InteractionType("INVITATION_ACCEPTED", 1, "invitationAccept");
        $VALUES = $values();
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
