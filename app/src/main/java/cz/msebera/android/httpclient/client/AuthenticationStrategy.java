package cz.msebera.android.httpclient.client;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.auth.AuthOption;
import cz.msebera.android.httpclient.auth.AuthScheme;
import cz.msebera.android.httpclient.auth.MalformedChallengeException;
import cz.msebera.android.httpclient.protocol.HttpContext;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: loaded from: classes6.dex */
public interface AuthenticationStrategy {
    void authFailed(HttpHost r3, AuthScheme r4, HttpContext r5);

    void authSucceeded(HttpHost r3, AuthScheme r4, HttpContext r5);

    Map<String, Header> getChallenges(HttpHost r3, HttpResponse r4, HttpContext r5) throws MalformedChallengeException;

    boolean isAuthenticationRequested(HttpHost r3, HttpResponse r4, HttpContext r5);

    Queue<AuthOption> select(Map<String, Header> r3, HttpHost r4, HttpResponse r5, HttpContext r6) throws MalformedChallengeException;
}
