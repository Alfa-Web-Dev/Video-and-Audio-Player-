package org.apache.http.impl.auth;

import org.apache.http.FormattedHeader;
import org.apache.http.Header;
import org.apache.http.HttpRequest;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.ContextAwareAuthScheme;
import org.apache.http.auth.Credentials;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.protocol.HTTP;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public abstract class AuthSchemeBase implements ContextAwareAuthScheme {
    private boolean proxy;

    public AuthSchemeBase() {
    }

    @Override // org.apache.http.auth.ContextAwareAuthScheme
    public Header authenticate(Credentials r3, HttpRequest r4, HttpContext r5) throws AuthenticationException {
        return authenticate(r3, r4);
    }

    public boolean isProxy() {
        return this.proxy;
    }

    protected abstract void parseChallenge(CharArrayBuffer r3, int r4, int r5) throws MalformedChallengeException;

    @Override // org.apache.http.auth.AuthScheme
    public void processChallenge(Header r4) throws MalformedChallengeException {
        if (r4 == null) goto L37;
        String r3 = r4.getName();
        int r5 = 0;
        if (r3.equalsIgnoreCase("WWW-Authenticate") == false) goto L7;
        this.proxy = false;
    L10:
        if ((r4 instanceof FormattedHeader) == false) goto L12;
        FormattedHeader r6 = (FormattedHeader) r4;
        CharArrayBuffer r7 = r6.getBuffer();
        r5 = r6.getValuePos();
    L16:
        if (r5 >= r7.length()) goto L20;
        if (HTTP.isWhitespace(r7.charAt(r5)) == false) goto L20;
        r5 = r5 + 1;
    L20:
        int r8 = r5;
    L22:
        if (r8 >= r7.length()) goto L26;
        if (HTTP.isWhitespace(r7.charAt(r8)) == true) goto L26;
        r8 = r8 + 1;
    L26:
        String r9 = r7.substring(r5, r8);
        if (r9.equalsIgnoreCase(getSchemeName()) == false) goto L31;
        parseChallenge(r7, r8, r7.length());
        return;
    L31:
        throw new MalformedChallengeException("Invalid scheme identifier: " + r9);
    L12:
        String r10 = r4.getValue();
        if (r10 == null) goto L33;
        r7 = new CharArrayBuffer(r10.length());
        r7.append(r10);
        goto L16
    L33:
        throw new MalformedChallengeException("Header value is null");
    L7:
        if (r3.equalsIgnoreCase("Proxy-Authenticate") == false) goto L35;
        this.proxy = true;
        goto L10
    L35:
        throw new MalformedChallengeException("Unexpected header name: " + r3);
    L37:
        throw new IllegalArgumentException("Header may not be null");
    }

    public String toString() {
        return getSchemeName();
    }
}
