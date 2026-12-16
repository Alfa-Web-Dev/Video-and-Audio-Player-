package com.loopj.android.http;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.auth.AuthScheme;
import cz.msebera.android.httpclient.auth.AuthSchemeFactory;
import cz.msebera.android.httpclient.auth.AuthenticationException;
import cz.msebera.android.httpclient.auth.ContextAwareAuthScheme;
import cz.msebera.android.httpclient.auth.Credentials;
import cz.msebera.android.httpclient.auth.MalformedChallengeException;
import cz.msebera.android.httpclient.message.BufferedHeader;
import cz.msebera.android.httpclient.params.HttpParams;
import cz.msebera.android.httpclient.protocol.HttpContext;
import cz.msebera.android.httpclient.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class BearerAuthSchemeFactory implements AuthSchemeFactory {

    public static class BearerAuthScheme implements ContextAwareAuthScheme {
        private boolean complete;

        public BearerAuthScheme() {
            this.complete = false;
        }

        @Override // cz.msebera.android.httpclient.auth.AuthScheme
        public Header authenticate(Credentials r3, HttpRequest r4) throws AuthenticationException {
            return authenticate(r3, r4, null);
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
            return "Bearer";
        }

        @Override // cz.msebera.android.httpclient.auth.AuthScheme
        public boolean isComplete() {
            return this.complete;
        }

        @Override // cz.msebera.android.httpclient.auth.AuthScheme
        public boolean isConnectionBased() {
            return false;
        }

        @Override // cz.msebera.android.httpclient.auth.AuthScheme
        public void processChallenge(Header r3) throws MalformedChallengeException {
            this.complete = true;
        }

        @Override // cz.msebera.android.httpclient.auth.ContextAwareAuthScheme
        public Header authenticate(Credentials r3, HttpRequest r4, HttpContext r5) throws AuthenticationException {
            CharArrayBuffer r6 = new CharArrayBuffer(32);
            r6.append("Authorization");
            r6.append(": Bearer ");
            r6.append(r3.getUserPrincipal().getName());
            return new BufferedHeader(r6);
        }
    }

    public BearerAuthSchemeFactory() {
    }

    @Override // cz.msebera.android.httpclient.auth.AuthSchemeFactory
    public AuthScheme newInstance(HttpParams r3) {
        return new BearerAuthScheme();
    }
}
