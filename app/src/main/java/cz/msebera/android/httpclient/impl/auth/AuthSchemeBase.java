package cz.msebera.android.httpclient.impl.auth;

import cz.msebera.android.httpclient.FormattedHeader;
import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.auth.AuthenticationException;
import cz.msebera.android.httpclient.auth.ChallengeState;
import cz.msebera.android.httpclient.auth.ContextAwareAuthScheme;
import cz.msebera.android.httpclient.auth.Credentials;
import cz.msebera.android.httpclient.auth.MalformedChallengeException;
import cz.msebera.android.httpclient.protocol.HTTP;
import cz.msebera.android.httpclient.protocol.HttpContext;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.CharArrayBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AuthSchemeBase implements ContextAwareAuthScheme {
    protected ChallengeState challengeState;

    @Deprecated
    public AuthSchemeBase(ChallengeState r3) {
        this.challengeState = r3;
    }

    @Override // cz.msebera.android.httpclient.auth.ContextAwareAuthScheme
    public Header authenticate(Credentials r3, HttpRequest r4, HttpContext r5) throws AuthenticationException {
        return authenticate(r3, r4);
    }

    public ChallengeState getChallengeState() {
        return this.challengeState;
    }

    public boolean isProxy() {
        ChallengeState r3 = this.challengeState;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3 != ChallengeState.PROXY) goto L10;
        return true;
    L10:
        return false;
    }

    protected abstract void parseChallenge(CharArrayBuffer r3, int r4, int r5) throws MalformedChallengeException;

    @Override // cz.msebera.android.httpclient.auth.AuthScheme
    public void processChallenge(Header r4) throws MalformedChallengeException {
        Args.notNull(r4, "Header");
        String r3 = r4.getName();
        if (r3.equalsIgnoreCase("WWW-Authenticate") == false) goto L6;
        this.challengeState = ChallengeState.TARGET;
    L9:
        if ((r4 instanceof FormattedHeader) == false) goto L11;
        FormattedHeader r5 = (FormattedHeader) r4;
        CharArrayBuffer r6 = r5.getBuffer();
        int r7 = r5.getValuePos();
    L15:
        if (r7 >= r6.length()) goto L19;
        if (HTTP.isWhitespace(r6.charAt(r7)) == false) goto L19;
        r7 = r7 + 1;
    L19:
        int r8 = r7;
    L21:
        if (r8 >= r6.length()) goto L25;
        if (HTTP.isWhitespace(r6.charAt(r8)) == true) goto L25;
        r8 = r8 + 1;
    L25:
        String r9 = r6.substring(r7, r8);
        if (r9.equalsIgnoreCase(getSchemeName()) == false) goto L30;
        parseChallenge(r6, r8, r6.length());
        return;
    L30:
        throw new MalformedChallengeException("Invalid scheme identifier: " + r9);
    L11:
        String r10 = r4.getValue();
        if (r10 == null) goto L32;
        r6 = new CharArrayBuffer(r10.length());
        r6.append(r10);
        r7 = 0;
        goto L15
    L32:
        throw new MalformedChallengeException("Header value is null");
    L6:
        if (r3.equalsIgnoreCase("Proxy-Authenticate") == false) goto L34;
        this.challengeState = ChallengeState.PROXY;
        goto L9
    L34:
        throw new MalformedChallengeException("Unexpected header name: " + r3);
    }

    public String toString() {
        String r3 = getSchemeName();
        if (r3 == null) goto L7;
        return r3.toUpperCase(Locale.ROOT);
    L7:
        return super.toString();
    }

    public AuthSchemeBase() {
    }
}
