package org.apache.http.client;

import java.net.URI;
import org.apache.http.HttpResponse;
import org.apache.http.ProtocolException;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public interface RedirectHandler {
    URI getLocationURI(HttpResponse r3, HttpContext r4) throws ProtocolException;

    boolean isRedirectRequested(HttpResponse r3, HttpContext r4);
}
