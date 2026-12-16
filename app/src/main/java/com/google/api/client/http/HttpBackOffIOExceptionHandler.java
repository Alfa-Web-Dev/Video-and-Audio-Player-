package com.google.api.client.http;

import com.google.api.client.util.BackOff;
import com.google.api.client.util.BackOffUtils;
import com.google.api.client.util.Beta;
import com.google.api.client.util.Sleeper;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public class HttpBackOffIOExceptionHandler implements HttpIOExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BackOff f35184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Sleeper f35185b;

    @Override // com.google.api.client.http.HttpIOExceptionHandler
    public boolean a(HttpRequest r3, boolean r4) {
        if (r4 == true) goto L8;
        return false;
    L8:
        return BackOffUtils.a(this.f35185b, this.f35184a);
    L10:
        return false;
    }
}
