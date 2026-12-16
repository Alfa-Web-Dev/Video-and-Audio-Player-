package com.fasterxml.jackson.core.format;

/* JADX INFO: loaded from: classes3.dex */
public final enum MatchStrength extends Enum<MatchStrength> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MatchStrength f31877a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final MatchStrength f31878b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final MatchStrength f31879c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final MatchStrength f31880d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final MatchStrength f31881e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ MatchStrength[] f31882f = null;

    static {
        MatchStrength r3 = new MatchStrength("NO_MATCH", 0);
        f31877a = r3;
        MatchStrength r4 = new MatchStrength("INCONCLUSIVE", 1);
        f31878b = r4;
        MatchStrength r5 = new MatchStrength("WEAK_MATCH", 2);
        f31879c = r5;
        MatchStrength r6 = new MatchStrength("SOLID_MATCH", 3);
        f31880d = r6;
        MatchStrength r7 = new MatchStrength("FULL_MATCH", 4);
        f31881e = r7;
        f31882f = new MatchStrength[]{r3, r4, r5, r6, r7};
    }

    private MatchStrength(String r3, int r4) {
        super(r3, r4);
    }

    public static MatchStrength valueOf(String r3) {
        return (MatchStrength) Enum.valueOf(MatchStrength.class, r3);
    }

    public static MatchStrength[] values() {
        return (MatchStrength[]) f31882f.clone();
    }
}
