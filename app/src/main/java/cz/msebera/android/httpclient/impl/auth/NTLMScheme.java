package cz.msebera.android.httpclient.impl.auth;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.auth.AuthenticationException;
import cz.msebera.android.httpclient.auth.Credentials;
import cz.msebera.android.httpclient.auth.InvalidCredentialsException;
import cz.msebera.android.httpclient.auth.MalformedChallengeException;
import cz.msebera.android.httpclient.auth.NTCredentials;
import cz.msebera.android.httpclient.message.BufferedHeader;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes6.dex */
public class NTLMScheme extends AuthSchemeBase {
    private String challenge;
    private final NTLMEngine engine;
    private State state;

    static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State CHALLENGE_RECEIVED = null;
        public static final State FAILED = null;
        public static final State MSG_TYPE1_GENERATED = null;
        public static final State MSG_TYPE2_RECEVIED = null;
        public static final State MSG_TYPE3_GENERATED = null;
        public static final State UNINITIATED = null;

        static {
            State r3 = new State("UNINITIATED", 0);
            UNINITIATED = r3;
            State r4 = new State("CHALLENGE_RECEIVED", 1);
            CHALLENGE_RECEIVED = r4;
            State r5 = new State("MSG_TYPE1_GENERATED", 2);
            MSG_TYPE1_GENERATED = r5;
            State r6 = new State("MSG_TYPE2_RECEVIED", 3);
            MSG_TYPE2_RECEVIED = r6;
            State r7 = new State("MSG_TYPE3_GENERATED", 4);
            MSG_TYPE3_GENERATED = r7;
            State r8 = new State("FAILED", 5);
            FAILED = r8;
            $VALUES = new State[]{r3, r4, r5, r6, r7, r8};
        }

        private State(String r3, int r4) {
            super(r3, r4);
        }

        public static State valueOf(String r3) {
            return (State) Enum.valueOf(State.class, r3);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    public NTLMScheme(NTLMEngine r3) {
        Args.notNull(r3, "NTLM engine");
        this.engine = r3;
        this.state = State.UNINITIATED;
        this.challenge = null;
    }

    @Override // cz.msebera.android.httpclient.auth.AuthScheme
    public Header authenticate(Credentials r8, HttpRequest r9) throws AuthenticationException {
        NTCredentials r10 = (NTCredentials) r8;     // Catch: ClassCastException -> L21
        State r11 = this.state;
        if (r11 == State.FAILED) goto L20;
        if (r11 != State.CHALLENGE_RECEIVED) goto L9;
        String r12 = this.engine.generateType1Msg(r10.getDomain(), r10.getWorkstation());
        this.state = State.MSG_TYPE1_GENERATED;
    L11:
        CharArrayBuffer r13 = new CharArrayBuffer(32);
        if (isProxy() == false) goto L14;
        r13.append("Proxy-Authorization");
    L15:
        r13.append(": NTLM ");
        r13.append(r12);
        return new BufferedHeader(r13);
    L14:
        r13.append("Authorization");
        goto L15
    L9:
        if (r11 != State.MSG_TYPE2_RECEVIED) goto L18;
        r12 = this.engine.generateType3Msg(r10.getUserName(), r10.getPassword(), r10.getDomain(), r10.getWorkstation(), this.challenge);
        this.state = State.MSG_TYPE3_GENERATED;
        goto L11
    L18:
        throw new AuthenticationException("Unexpected state: " + this.state);
    L20:
        throw new AuthenticationException("NTLM authentication failed");
    L22:
        throw new InvalidCredentialsException("Credentials cannot be used for NTLM authentication: " + r8.getClass().getName());
    }

    @Override // cz.msebera.android.httpclient.auth.AuthScheme
    public String getParameter(String r3) {
        return null;
    }

    @Override // cz.msebera.android.httpclient.auth.AuthScheme
    public String getRealm() {
        return null;
    }

    @Override // cz.msebera.android.httpclient.auth.AuthScheme
    public String getSchemeName() {
        return "ntlm";
    }

    @Override // cz.msebera.android.httpclient.auth.AuthScheme
    public boolean isComplete() {
        State r3 = this.state;
        if (r3 != State.MSG_TYPE3_GENERATED) goto L5;
        return true;
    L5:
        if (r3 == State.FAILED) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // cz.msebera.android.httpclient.auth.AuthScheme
    public boolean isConnectionBased() {
        return true;
    }

    @Override // cz.msebera.android.httpclient.impl.auth.AuthSchemeBase
    protected void parseChallenge(CharArrayBuffer r3, int r4, int r5) throws MalformedChallengeException {
        String r6 = r3.substringTrimmed(r4, r5);
        this.challenge = r6;
        if (r6.isEmpty() == true) goto L5;
        State r7 = this.state;
        State r8 = State.MSG_TYPE1_GENERATED;
        if (r7.compareTo(r8) >= 0) goto L13;
        this.state = State.FAILED;
        throw new MalformedChallengeException("Out of sequence NTLM response message");
    L13:
        if (this.state != r8) goto L18;
        this.state = State.MSG_TYPE2_RECEVIED;
        return;
    L18:
        return;
    L5:
        if (this.state != State.UNINITIATED) goto L8;
        this.state = State.CHALLENGE_RECEIVED;
        return;
    L8:
        this.state = State.FAILED;
    }

    public NTLMScheme() {
        this(new NTLMEngineImpl());
    }
}
