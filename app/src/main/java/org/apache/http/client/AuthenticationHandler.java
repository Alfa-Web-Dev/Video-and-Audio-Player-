package org.apache.http.client;

import java.util.Map;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
public interface AuthenticationHandler {
    Map<String, Header> getChallenges(HttpResponse r3, HttpContext r4) throws MalformedChallengeException;

    boolean isAuthenticationRequested(HttpResponse r3, HttpContext r4);

    AuthScheme selectScheme(Map<String, Header> r3, HttpResponse r4, HttpContext r5) throws AuthenticationException;
}
