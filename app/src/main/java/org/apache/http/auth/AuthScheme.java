package org.apache.http.auth;

import org.apache.http.Header;
import org.apache.http.HttpRequest;

/* JADX INFO: loaded from: classes7.dex */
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
