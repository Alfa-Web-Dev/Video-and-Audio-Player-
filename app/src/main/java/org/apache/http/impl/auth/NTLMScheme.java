package org.apache.http.impl.auth;

import org.apache.http.Header;
import org.apache.http.HttpRequest;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.Credentials;
import org.apache.http.auth.InvalidCredentialsException;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.auth.NTCredentials;
import org.apache.http.message.BufferedHeader;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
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

        public static final State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    public NTLMScheme(NTLMEngine r3) {
        if (r3 == null) goto L7;
        this.engine = r3;
        this.state = State.UNINITIATED;
        this.challenge = null;
        return;
    L7:
        throw new IllegalArgumentException("NTLM engine may not be null");
    }

    @Override // org.apache.http.auth.AuthScheme
    public Header authenticate(Credentials r8, HttpRequest r9) throws AuthenticationException {
        NTCredentials r10 = (NTCredentials) r8;     // Catch: ClassCastException -> L20
        State r11 = this.state;
        if (r11 != State.CHALLENGE_RECEIVED) goto L6;
    L13:
        String r12 = this.engine.generateType1Msg(r10.getDomain(), r10.getWorkstation());
        this.state = State.MSG_TYPE1_GENERATED;
    L14:
        CharArrayBuffer r13 = new CharArrayBuffer(32);
        if (isProxy() == false) goto L17;
        r13.append("Proxy-Authorization");
    L18:
        r13.append(": NTLM ");
        r13.append(r12);
        return new BufferedHeader(r13);
    L17:
        r13.append("Authorization");
        goto L18
    L6:
        if (r11 == State.FAILED) goto L13;
        if (r11 != State.MSG_TYPE2_RECEVIED) goto L12;
        r12 = this.engine.generateType3Msg(r10.getUserName(), r10.getPassword(), r10.getDomain(), r10.getWorkstation(), this.challenge);
        this.state = State.MSG_TYPE3_GENERATED;
        goto L14
    L12:
        throw new AuthenticationException("Unexpected state: " + this.state);
    L21:
        throw new InvalidCredentialsException("Credentials cannot be used for NTLM authentication: " + r8.getClass().getName());
    }

    @Override // org.apache.http.auth.AuthScheme
    public String getParameter(String r3) {
        return null;
    }

    @Override // org.apache.http.auth.AuthScheme
    public String getRealm() {
        return null;
    }

    @Override // org.apache.http.auth.AuthScheme
    public String getSchemeName() {
        return "ntlm";
    }

    @Override // org.apache.http.auth.AuthScheme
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

    @Override // org.apache.http.auth.AuthScheme
    public boolean isConnectionBased() {
        return true;
    }

    @Override // org.apache.http.impl.auth.AuthSchemeBase
    protected void parseChallenge(CharArrayBuffer r3, int r4, int r5) throws MalformedChallengeException {
        String r6 = r3.substringTrimmed(r4, r5);
        if (r6.length() == 0) goto L5;
        this.state = State.MSG_TYPE2_RECEVIED;
        this.challenge = r6;
        return;
    L5:
        if (this.state != State.UNINITIATED) goto L7;
        this.state = State.CHALLENGE_RECEIVED;
    L8:
        this.challenge = null;
        return;
    L7:
        this.state = State.FAILED;
        goto L8
    }
}
