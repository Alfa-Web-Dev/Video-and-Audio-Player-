package cz.msebera.android.httpclient.auth;

import cz.msebera.android.httpclient.protocol.HttpContext;

/* JADX INFO: loaded from: classes6.dex */
public interface AuthSchemeProvider {
    AuthScheme create(HttpContext r3);
}
