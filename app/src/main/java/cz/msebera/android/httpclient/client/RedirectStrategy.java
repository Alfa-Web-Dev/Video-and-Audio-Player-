package cz.msebera.android.httpclient.client;

import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.ProtocolException;
import cz.msebera.android.httpclient.client.methods.HttpUriRequest;
import cz.msebera.android.httpclient.protocol.HttpContext;

/* JADX INFO: loaded from: classes6.dex */
public interface RedirectStrategy {
    HttpUriRequest getRedirect(HttpRequest r3, HttpResponse r4, HttpContext r5) throws ProtocolException;

    boolean isRedirected(HttpRequest r3, HttpResponse r4, HttpContext r5) throws ProtocolException;
}
