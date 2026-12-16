package org.apache.http.impl.client;

import java.util.List;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.annotation.Immutable;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class DefaultTargetAuthenticationHandler extends AbstractAuthenticationHandler {
    public DefaultTargetAuthenticationHandler() {
    }

    @Override // org.apache.http.impl.client.AbstractAuthenticationHandler
    protected List<String> getAuthPreferences(HttpResponse r3, HttpContext r4) {
        List<String> r5 = (List) r3.getParams().getParameter("http.auth.target-scheme-pref");
        if (r5 == null) goto L6;
        return r5;
    L6:
        return super.getAuthPreferences(r3, r4);
    }

    @Override // org.apache.http.client.AuthenticationHandler
    public Map<String, Header> getChallenges(HttpResponse r3, HttpContext r4) throws MalformedChallengeException {
        if (r3 == null) goto L6;
        return parseChallenges(r3.getHeaders("WWW-Authenticate"));
    L6:
        throw new IllegalArgumentException("HTTP response may not be null");
    }

    @Override // org.apache.http.client.AuthenticationHandler
    public boolean isAuthenticationRequested(HttpResponse r3, HttpContext r4) {
        if (r3 == null) goto L10;
        if (r3.getStatusLine().getStatusCode() != 401) goto L7;
        return true;
    L7:
        return false;
    L10:
        throw new IllegalArgumentException("HTTP response may not be null");
    }
}
