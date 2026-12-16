package com.malmstein.fenster.nanohttpd.core.protocols.http;

import com.malmstein.fenster.nanohttpd.core.protocols.http.request.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface IHTTPSession {
    Map a();

    Map b();

    Method getMethod();

    String getUri();
}
