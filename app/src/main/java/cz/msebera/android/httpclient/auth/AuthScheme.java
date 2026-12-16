package cz.msebera.android.httpclient.auth;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HttpRequest;

/* JADX INFO: loaded from: classes6.dex */
public interface AuthScheme {
    @Deprecated
    Header authenticate(Credentials r3, HttpRequest r4) throws AuthenticationException;

    String getParameter(String r3);

    String getRealm();

    String getSchemeName();

    boolean isComplete();

    boolean isConnectionBased();

    void processChallenge(Header r3) throws MalformedChallengeException;
}
