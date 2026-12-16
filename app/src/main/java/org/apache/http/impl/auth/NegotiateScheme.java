package org.apache.http.impl.auth;

import java.io.IOException;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.Credentials;
import org.apache.http.auth.InvalidCredentialsException;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.message.BasicHeader;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.CharArrayBuffer;
import org.ietf.jgss.GSSContext;
import org.ietf.jgss.GSSException;
import org.ietf.jgss.GSSManager;
import org.ietf.jgss.GSSName;
import org.ietf.jgss.Oid;

/* JADX INFO: loaded from: classes7.dex */
public class NegotiateScheme extends AuthSchemeBase {
    private static final String KERBEROS_OID = "1.2.840.113554.1.2.2";
    private static final String SPNEGO_OID = "1.3.6.1.5.5.2";
    private GSSContext gssContext;
    private final Log log;
    private Oid negotiationOid;
    private final SpnegoTokenGenerator spengoGenerator;
    private State state;
    private final boolean stripPort;
    private byte[] token;

    static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State CHALLENGE_RECEIVED = null;
        public static final State FAILED = null;
        public static final State TOKEN_GENERATED = null;
        public static final State UNINITIATED = null;

        static {
            State r3 = new State("UNINITIATED", 0);
            UNINITIATED = r3;
            State r4 = new State("CHALLENGE_RECEIVED", 1);
            CHALLENGE_RECEIVED = r4;
            State r5 = new State("TOKEN_GENERATED", 2);
            TOKEN_GENERATED = r5;
            State r6 = new State("FAILED", 3);
            FAILED = r6;
            $VALUES = new State[]{r3, r4, r5, r6};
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

    public NegotiateScheme(SpnegoTokenGenerator r3, boolean r4) {
        this.log = LogFactory.getLog(getClass());
        this.gssContext = null;
        this.negotiationOid = null;
        this.state = State.UNINITIATED;
        this.spengoGenerator = r3;
        this.stripPort = r4;
    }

    @Override // org.apache.http.auth.AuthScheme
    @Deprecated
    public Header authenticate(Credentials r3, HttpRequest r4) throws AuthenticationException {
        return authenticate(r3, r4, null);
    }

    protected GSSManager getManager() {
        return GSSManager.getInstance();
    }

    @Override // org.apache.http.auth.AuthScheme
    public String getParameter(String r3) {
        if (r3 == null) goto L6;
        return null;
    L6:
        throw new IllegalArgumentException("Parameter name may not be null");
    }

    @Override // org.apache.http.auth.AuthScheme
    public String getRealm() {
        return null;
    }

    @Override // org.apache.http.auth.AuthScheme
    public String getSchemeName() {
        return "Negotiate";
    }

    @Override // org.apache.http.auth.AuthScheme
    public boolean isComplete() {
        State r3 = this.state;
        if (r3 != State.TOKEN_GENERATED) goto L5;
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
        if (this.log.isDebugEnabled() == false) goto L6;
        this.log.debug("Received challenge '" + r6 + "' from the auth server");
    L6:
        if (this.state != State.UNINITIATED) goto L9;
        this.token = new Base64().decode(r6.getBytes());
        this.state = State.CHALLENGE_RECEIVED;
        return;
    L9:
        this.log.debug("Authentication already attempted");
        this.state = State.FAILED;
    }

    @Override // org.apache.http.impl.auth.AuthSchemeBase, org.apache.http.auth.ContextAwareAuthScheme
    public Header authenticate(Credentials r7, HttpRequest r8, HttpContext r9) throws AuthenticationException {
        if (r8 == null) goto L79;
        if (this.state != State.CHALLENGE_RECEIVED) goto L77;
    L9:
        e = move-exception;
        this.state = State.FAILED;
        throw new AuthenticationException(e.getMessage());
    L11:
        e = move-exception;
        this.state = State.FAILED;
        if (e.getMajor() == 9) goto L75;
        if (e.getMajor() == 8) goto L75;
        if (e.getMajor() == 13) goto L73;
        if (e.getMajor() == 10) goto L71;
        if (e.getMajor() == 19) goto L71;
        if (e.getMajor() == 20) goto L71;
        throw new AuthenticationException(e.getMessage());
    L71:
        throw new AuthenticationException(e.getMessage(), e);
    L73:
        throw new InvalidCredentialsException(e.getMessage(), e);
    L75:
        throw new InvalidCredentialsException(e.getMessage(), e);
    L7:
        if (isProxy() == false) goto L13;
        String r10 = "http.proxy_host";
    L14:
        HttpHost r11 = (HttpHost) r9.getAttribute(r10);     // Catch: IOException -> L9 GSSException -> L11
        if (r11 == null) goto L52;
        if (this.stripPort == false) goto L19;
    L21:
        String r12 = r11.getHostName();     // Catch: IOException -> L9 GSSException -> L11
    L23:
        if (this.log.isDebugEnabled() == false) goto L25;
        this.log.debug("init " + r12);     // Catch: IOException -> L9 GSSException -> L11
    L25:
        this.negotiationOid = new Oid(SPNEGO_OID);     // Catch: IOException -> L9 GSSException -> L11
        GSSManager r3 = getManager();     // Catch: IOException -> L9 GSSException -> L29
        GSSContext r4 = r3.createContext(r3.createName("HTTP@" + r12, GSSName.NT_HOSTBASED_SERVICE).canonicalize(this.negotiationOid), this.negotiationOid, null, 0);     // Catch: IOException -> L9 GSSException -> L29
        this.gssContext = r4;     // Catch: IOException -> L9 GSSException -> L29
        r4.requestMutualAuth(true);     // Catch: IOException -> L9 GSSException -> L29
        this.gssContext.requestCredDeleg(true);     // Catch: IOException -> L9 GSSException -> L29
    L34:
        if (this.token != null) goto L36;
        this.token = new byte[0];     // Catch: IOException -> L9 GSSException -> L11
    L36:
        GSSContext r13 = this.gssContext;     // Catch: IOException -> L9 GSSException -> L11
        byte[] r14 = this.token;     // Catch: IOException -> L9 GSSException -> L11
        byte[] r15 = r13.initSecContext(r14, 0, r14.length);     // Catch: IOException -> L9 GSSException -> L11
        this.token = r15;     // Catch: IOException -> L9 GSSException -> L11
        if (r15 != null) goto L39;
        this.state = State.FAILED;     // Catch: IOException -> L9 GSSException -> L11
        throw new AuthenticationException("GSS security context initialization failed");     // Catch: IOException -> L9 GSSException -> L11
    L39:
        if (this.spengoGenerator != null) goto L41;
    L43:
        this.state = State.TOKEN_GENERATED;     // Catch: IOException -> L9 GSSException -> L11
        String r16 = new String(Base64.encodeBase64(this.token, false));     // Catch: IOException -> L9 GSSException -> L11
        if (this.log.isDebugEnabled() == false) goto L47;
        this.log.debug("Sending response '" + r16 + "' back to the auth server");     // Catch: IOException -> L9 GSSException -> L11
    L47:
        return new BasicHeader("Authorization", "Negotiate " + r16);
    L41:
        if (this.negotiationOid.toString().equals(KERBEROS_OID) == false) goto L43;
        this.token = this.spengoGenerator.generateSpnegoDERObject(this.token);     // Catch: IOException -> L9 GSSException -> L11
    L29:
        e = move-exception;
        if (e.getMajor() != 2) goto L50;
        this.log.debug("GSSException BAD_MECH, retry with Kerberos MECH");     // Catch: IOException -> L9 GSSException -> L11
        this.log.debug("Using Kerberos MECH 1.2.840.113554.1.2.2");     // Catch: IOException -> L9 GSSException -> L11
        this.negotiationOid = new Oid(KERBEROS_OID);     // Catch: IOException -> L9 GSSException -> L11
        GSSManager r5 = getManager();     // Catch: IOException -> L9 GSSException -> L11
        GSSContext r17 = r5.createContext(r5.createName("HTTP@" + r12, GSSName.NT_HOSTBASED_SERVICE).canonicalize(this.negotiationOid), this.negotiationOid, null, 0);     // Catch: IOException -> L9 GSSException -> L11
        this.gssContext = r17;     // Catch: IOException -> L9 GSSException -> L11
        r17.requestMutualAuth(true);     // Catch: IOException -> L9 GSSException -> L11
        this.gssContext.requestCredDeleg(true);     // Catch: IOException -> L9 GSSException -> L11
        goto L34
    L50:
        throw e;     // Catch: IOException -> L9 GSSException -> L11
    L19:
        if (r11.getPort() <= 0) goto L21;
        r12 = r11.toHostString();     // Catch: IOException -> L9 GSSException -> L11
        goto L23
    L52:
        throw new AuthenticationException("Authentication host is not set in the execution context");     // Catch: IOException -> L9 GSSException -> L11
    L13:
        r10 = "http.target_host";
        goto L14
    L77:
        throw new IllegalStateException("Negotiation authentication process has not been initiated");
    L79:
        throw new IllegalArgumentException("HTTP request may not be null");
    }

    public NegotiateScheme(SpnegoTokenGenerator r3) {
        this(r3, false);
    }

    public NegotiateScheme() {
        this(null, false);
    }
}
