package cz.msebera.android.httpclient.impl.auth;

import cz.msebera.android.httpclient.Consts;
import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.auth.AuthenticationException;
import cz.msebera.android.httpclient.auth.ChallengeState;
import cz.msebera.android.httpclient.auth.Credentials;
import cz.msebera.android.httpclient.auth.MalformedChallengeException;
import cz.msebera.android.httpclient.extras.Base64;
import cz.msebera.android.httpclient.message.BufferedHeader;
import cz.msebera.android.httpclient.protocol.BasicHttpContext;
import cz.msebera.android.httpclient.protocol.HttpContext;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.CharArrayBuffer;
import cz.msebera.android.httpclient.util.EncodingUtils;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
public class BasicScheme extends RFC2617Scheme {
    private static final long serialVersionUID = -1931571557597830536L;
    private boolean complete;

    public BasicScheme(Charset r3) {
        super(r3);
        this.complete = false;
    }

    @Override // cz.msebera.android.httpclient.auth.AuthScheme
    @Deprecated
    public Header authenticate(Credentials r3, HttpRequest r4) throws AuthenticationException {
        return authenticate(r3, r4, new BasicHttpContext());
    }

    @Override // cz.msebera.android.httpclient.auth.AuthScheme
    public String getSchemeName() {
        return "basic";
    }

    @Override // cz.msebera.android.httpclient.auth.AuthScheme
    public boolean isComplete() {
        return this.complete;
    }

    @Override // cz.msebera.android.httpclient.auth.AuthScheme
    public boolean isConnectionBased() {
        return false;
    }

    @Override // cz.msebera.android.httpclient.impl.auth.AuthSchemeBase, cz.msebera.android.httpclient.auth.AuthScheme
    public void processChallenge(Header r3) throws MalformedChallengeException {
        super.processChallenge(r3);
        this.complete = true;
    }

    @Override // cz.msebera.android.httpclient.impl.auth.AuthSchemeBase
    public String toString() {
        return "BASIC [complete=" + this.complete + "]";
    }

    @Override // cz.msebera.android.httpclient.impl.auth.AuthSchemeBase, cz.msebera.android.httpclient.auth.ContextAwareAuthScheme
    public Header authenticate(Credentials r3, HttpRequest r4, HttpContext r5) throws AuthenticationException {
        Args.notNull(r3, "Credentials");
        Args.notNull(r4, "HTTP request");
        StringBuilder r6 = new StringBuilder();
        r6.append(r3.getUserPrincipal().getName());
        r6.append(":");
        if (r3.getPassword() != null) goto L5;
        String r7 = "null";
    L6:
        r6.append(r7);
        byte[] r8 = Base64.encode(EncodingUtils.getBytes(r6.toString(), getCredentialsCharset(r4)), 2);
        CharArrayBuffer r9 = new CharArrayBuffer(32);
        if (isProxy() == false) goto L9;
        r9.append("Proxy-Authorization");
    L10:
        r9.append(": Basic ");
        r9.append(r8, 0, r8.length);
        return new BufferedHeader(r9);
    L9:
        r9.append("Authorization");
        goto L10
    L5:
        r7 = r3.getPassword();
        goto L6
    }

    @Deprecated
    public BasicScheme(ChallengeState r3) {
        super(r3);
    }

    public BasicScheme() {
        this(Consts.ASCII);
    }

    @Deprecated
    public static Header authenticate(Credentials r3, String r4, boolean r5) {
        Args.notNull(r3, "Credentials");
        Args.notNull(r4, "charset");
        StringBuilder r6 = new StringBuilder();
        r6.append(r3.getUserPrincipal().getName());
        r6.append(":");
        if (r3.getPassword() != null) goto L5;
        String r7 = "null";
    L6:
        r6.append(r7);
        byte[] r8 = Base64.encode(EncodingUtils.getBytes(r6.toString(), r4), 2);
        CharArrayBuffer r9 = new CharArrayBuffer(32);
        if (r5 == false) goto L9;
        r9.append("Proxy-Authorization");
    L10:
        r9.append(": Basic ");
        r9.append(r8, 0, r8.length);
        return new BufferedHeader(r9);
    L9:
        r9.append("Authorization");
        goto L10
    L5:
        r7 = r3.getPassword();
        goto L6
    }
}
