package cz.msebera.android.httpclient.auth;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.protocol.HttpContext;

/* JADX INFO: loaded from: classes6.dex */
public interface ContextAwareAuthScheme extends AuthScheme {
    Header authenticate(Credentials r3, HttpRequest r4, HttpContext r5) throws AuthenticationException;
}
