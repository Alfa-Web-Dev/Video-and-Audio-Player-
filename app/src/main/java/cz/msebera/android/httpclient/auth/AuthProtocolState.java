package cz.msebera.android.httpclient.auth;

/* JADX INFO: loaded from: classes6.dex */
public final enum AuthProtocolState extends Enum<AuthProtocolState> {
    private static final /* synthetic */ AuthProtocolState[] $VALUES = null;
    public static final AuthProtocolState CHALLENGED = null;
    public static final AuthProtocolState FAILURE = null;
    public static final AuthProtocolState HANDSHAKE = null;
    public static final AuthProtocolState SUCCESS = null;
    public static final AuthProtocolState UNCHALLENGED = null;

    static {
        AuthProtocolState r3 = new AuthProtocolState("UNCHALLENGED", 0);
        UNCHALLENGED = r3;
        AuthProtocolState r4 = new AuthProtocolState("CHALLENGED", 1);
        CHALLENGED = r4;
        AuthProtocolState r5 = new AuthProtocolState("HANDSHAKE", 2);
        HANDSHAKE = r5;
        AuthProtocolState r6 = new AuthProtocolState("FAILURE", 3);
        FAILURE = r6;
        AuthProtocolState r7 = new AuthProtocolState("SUCCESS", 4);
        SUCCESS = r7;
        $VALUES = new AuthProtocolState[]{r3, r4, r5, r6, r7};
    }

    private AuthProtocolState(String r3, int r4) {
        super(r3, r4);
    }

    public static AuthProtocolState valueOf(String r3) {
        return (AuthProtocolState) Enum.valueOf(AuthProtocolState.class, r3);
    }

    public static AuthProtocolState[] values() {
        return (AuthProtocolState[]) $VALUES.clone();
    }
}
