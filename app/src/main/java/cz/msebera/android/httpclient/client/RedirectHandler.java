package cz.msebera.android.httpclient.client;

import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.ProtocolException;
import cz.msebera.android.httpclient.protocol.HttpContext;
import java.net.URI;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public interface RedirectHandler {
    URI getLocationURI(HttpResponse r3, HttpContext r4) throws ProtocolException;

    boolean isRedirectRequested(HttpResponse r3, HttpContext r4);
}
