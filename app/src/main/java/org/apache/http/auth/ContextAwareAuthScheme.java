package org.apache.http.auth;

import org.apache.http.Header;
import org.apache.http.HttpRequest;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
public interface ContextAwareAuthScheme extends AuthScheme {
    Header authenticate(Credentials r3, HttpRequest r4, HttpContext r5) throws AuthenticationException;
}
