package org.apache.http.client;

import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.ProtocolException;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
public interface RedirectStrategy {
    HttpUriRequest getRedirect(HttpRequest r3, HttpResponse r4, HttpContext r5) throws ProtocolException;

    boolean isRedirected(HttpRequest r3, HttpResponse r4, HttpContext r5) throws ProtocolException;
}
