package org.apache.http.impl.auth;

import org.apache.commons.codec.binary.Base64;
import org.apache.http.Header;
import org.apache.http.HttpRequest;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.Credentials;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.auth.params.AuthParams;
import org.apache.http.message.BufferedHeader;
import org.apache.http.util.CharArrayBuffer;
import org.apache.http.util.EncodingUtils;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class BasicScheme extends RFC2617Scheme {
    private boolean complete;

    public BasicScheme() {
        this.complete = false;
    }

    @Override // org.apache.http.auth.AuthScheme
    public Header authenticate(Credentials r3, HttpRequest r4) throws AuthenticationException {
        if (r3 == null) goto L9;
        if (r4 == null) goto L7;
        return authenticate(r3, AuthParams.getCredentialCharset(r4.getParams()), isProxy());
    L7:
        throw new IllegalArgumentException("HTTP request may not be null");
    L9:
        throw new IllegalArgumentException("Credentials may not be null");
    }

    @Override // org.apache.http.auth.AuthScheme
    public String getSchemeName() {
        return "basic";
    }

    @Override // org.apache.http.auth.AuthScheme
    public boolean isComplete() {
        return this.complete;
    }

    @Override // org.apache.http.auth.AuthScheme
    public boolean isConnectionBased() {
        return false;
    }

    @Override // org.apache.http.impl.auth.AuthSchemeBase, org.apache.http.auth.AuthScheme
    public void processChallenge(Header r3) throws MalformedChallengeException {
        super.processChallenge(r3);
        this.complete = true;
    }

    public static Header authenticate(Credentials r3, String r4, boolean r5) {
        if (r3 == null) goto L17;
        if (r4 == null) goto L15;
        StringBuilder r6 = new StringBuilder();
        r6.append(r3.getUserPrincipal().getName());
        r6.append(":");
        if (r3.getPassword() != null) goto L7;
        String r7 = "null";
    L8:
        r6.append(r7);
        byte[] r8 = Base64.encodeBase64(EncodingUtils.getBytes(r6.toString(), r4));
        CharArrayBuffer r9 = new CharArrayBuffer(32);
        if (r5 == false) goto L11;
        r9.append("Proxy-Authorization");
    L12:
        r9.append(": Basic ");
        r9.append(r8, 0, r8.length);
        return new BufferedHeader(r9);
    L11:
        r9.append("Authorization");
        goto L12
    L7:
        r7 = r3.getPassword();
        goto L8
    L15:
        throw new IllegalArgumentException("charset may not be null");
    L17:
        throw new IllegalArgumentException("Credentials may not be null");
    }
}
