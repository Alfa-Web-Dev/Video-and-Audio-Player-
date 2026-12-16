package org.apache.http.impl.client;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.FormattedHeader;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.annotation.Immutable;
import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthSchemeRegistry;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.client.AuthenticationHandler;
import org.apache.http.client.params.AuthPolicy;
import org.apache.http.protocol.HTTP;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public abstract class AbstractAuthenticationHandler implements AuthenticationHandler {
    private static final List<String> DEFAULT_SCHEME_PRIORITY = null;
    private final Log log;

    static {
        DEFAULT_SCHEME_PRIORITY = Collections.unmodifiableList(Arrays.asList(new String[]{AuthPolicy.SPNEGO, "NTLM", "Digest", "Basic"}));
    }

    public AbstractAuthenticationHandler() {
        this.log = LogFactory.getLog(getClass());
    }

    protected List<String> getAuthPreferences() {
        return DEFAULT_SCHEME_PRIORITY;
    }

    protected Map<String, Header> parseChallenges(Header[] r10) throws MalformedChallengeException {
        HashMap r3 = new HashMap(r10.length);
        int r4 = r10.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L24;
        Header r6 = r10[r5];
        if ((r6 instanceof FormattedHeader) == false) goto L7;
        FormattedHeader r7 = (FormattedHeader) r6;
        CharArrayBuffer r8 = r7.getBuffer();
        int r9 = r7.getValuePos();
    L11:
        if (r9 >= r8.length()) goto L15;
        if (HTTP.isWhitespace(r8.charAt(r9)) == false) goto L15;
        r9 = r9 + 1;
    L15:
        int r11 = r9;
    L17:
        if (r11 >= r8.length()) goto L21;
        if (HTTP.isWhitespace(r8.charAt(r11)) == true) goto L21;
        r11 = r11 + 1;
    L21:
        r3.put(r8.substring(r9, r11).toLowerCase(Locale.ENGLISH), r6);
        r5 = r5 + 1;
        goto L3
    L7:
        String r12 = r6.getValue();
        if (r12 == null) goto L23;
        r8 = new CharArrayBuffer(r12.length());
        r8.append(r12);
        r9 = 0;
        goto L11
    L23:
        throw new MalformedChallengeException("Header value is null");
    L24:
        return r3;
    }

    @Override // org.apache.http.client.AuthenticationHandler
    public AuthScheme selectScheme(Map<String, Header> r6, HttpResponse r7, HttpContext r8) throws AuthenticationException {
        AuthSchemeRegistry r3 = (AuthSchemeRegistry) r8.getAttribute("http.authscheme-registry");
        if (r3 == null) goto L32;
        List<String> r9 = getAuthPreferences(r7, r8);
        if (r9 != null) goto L8;
        r9 = DEFAULT_SCHEME_PRIORITY;
    L8:
        if (this.log.isDebugEnabled() == false) goto L10;
        this.log.debug("Authentication schemes in the order of preference: " + r9);
    L10:
        Iterator<String> r10 = r9.iterator();
    L12:
        if (r10.hasNext() == false) goto L26;
        String r4 = r10.next();
        if (r6.get(r4.toLowerCase(Locale.ENGLISH)) != null) goto L16;
        if (this.log.isDebugEnabled() == false) goto L12;
        this.log.debug("Challenge for " + r4 + " authentication scheme not available");
        goto L12
    L16:
        if (this.log.isDebugEnabled() == false) goto L33;
        this.log.debug(r4 + " authentication scheme selected");
    L33:
        AuthScheme r11 = r3.getAuthScheme(r4, r7.getParams());     // Catch: IllegalStateException -> L20
    L27:
        if (r11 == null) goto L30;
        return r11;
    L30:
        throw new AuthenticationException("Unable to respond to any of these challenges: " + r6);
    L21:
        if (this.log.isWarnEnabled() == false) goto L12;
        this.log.warn("Authentication scheme " + r4 + " not supported");
        goto L12
    L26:
        r11 = null;
        goto L27
    L32:
        throw new IllegalStateException("AuthScheme registry not set in HTTP context");
    }

    protected List<String> getAuthPreferences(HttpResponse r3, HttpContext r4) {
        return getAuthPreferences();
    }
}
