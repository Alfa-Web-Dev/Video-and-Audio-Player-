package com.malmstein.fenster.nanohttpd.webserver;

import com.malmstein.fenster.nanohttpd.core.protocols.http.IHTTPSession;
import com.malmstein.fenster.nanohttpd.core.protocols.http.response.Response;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface WebServerPlugin {
    Response a(String r3, Map r4, IHTTPSession r5, File r6, String r7);

    boolean b(String r3, File r4);

    void c(Map r3);
}
