package com.malmstein.fenster.nanohttpd.core.protocols.http.content;

/* JADX INFO: loaded from: classes5.dex */
public class Cookie {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f50668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f50669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f50670c;

    public String a() {
        return String.format("%s=%s; expires=%s", new Object[]{this.f50668a, this.f50669b, this.f50670c});
    }
}
