package com.mbridge.msdk.config.component.load.downloader;

import com.mbridge.msdk.foundation.tools.q0;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private T f52089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f52090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f52091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, Object> f52092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f52093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f52094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f52095g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f52096h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f52097i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f52098j;

    public b(T r3, String r4, String r5, int r6) {
        this.f52093e = 0;
        this.f52094f = "";
        this.f52089a = r3;
        this.f52095g = r5;
        this.f52090b = r6;
        URL r7 = new URL(r4);     // Catch: MalformedURLException -> L5
        this.f52091c = r7.getProtocol() + "://" + r7.getHost() + r7.getPath();     // Catch: MalformedURLException -> L5
        StringBuilder r8 = new StringBuilder();     // Catch: MalformedURLException -> L5
        r8.append("resourceUrl: ");     // Catch: MalformedURLException -> L5
        r8.append(this.f52091c);     // Catch: MalformedURLException -> L5
        q0.a("DownloadMessage", r8.toString());     // Catch: MalformedURLException -> L5
        return;
    L5:
        e = move-exception;
        q0.b("DownloadMessage", e.getMessage(), e);
    }

    public void a(String r3, Object r4) {
        if (this.f52092d != null) goto L5;
        this.f52092d = new HashMap(4);
    L5:
        this.f52092d.put(r3, r4);
    }

    public float b() {
        return this.f52098j;
    }

    public int c() {
        return this.f52090b;
    }

    public String d() {
        return this.f52091c;
    }

    public String e() {
        return this.f52095g;
    }

    public String f() {
        return this.f52094f;
    }

    public boolean g() {
        return this.f52096h;
    }

    public void a(String r3) {
        this.f52094f = r3;
    }

    public void a(boolean r3) {
        this.f52096h = r3;
    }

    public long a() {
        return this.f52097i;
    }

    public void a(long r3) {
        this.f52097i = r3;
    }

    public void a(float r3) {
        this.f52098j = r3;
    }
}
