package cz.msebera.android.httpclient.auth;

/* JADX INFO: loaded from: classes6.dex */
public final enum ChallengeState extends Enum<ChallengeState> {
    private static final /* synthetic */ ChallengeState[] $VALUES = null;
    public static final ChallengeState PROXY = null;
    public static final ChallengeState TARGET = null;

    static {
        ChallengeState r3 = new ChallengeState("TARGET", 0);
        TARGET = r3;
        ChallengeState r4 = new ChallengeState("PROXY", 1);
        PROXY = r4;
        $VALUES = new ChallengeState[]{r3, r4};
    }

    private ChallengeState(String r3, int r4) {
        super(r3, r4);
    }

    public static ChallengeState valueOf(String r3) {
        return (ChallengeState) Enum.valueOf(ChallengeState.class, r3);
    }

    public static ChallengeState[] values() {
        return (ChallengeState[]) $VALUES.clone();
    }
}
