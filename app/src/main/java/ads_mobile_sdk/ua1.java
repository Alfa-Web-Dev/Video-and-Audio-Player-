package ads_mobile_sdk;

import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ua1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final URL f15925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f15927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f15928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final uu0 f15929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t9 f15930f;

    public ua1(URL r3, String r4, Map r5, byte[] r6, uu0 r7, t9 r8) {
        this.f15925a = r3;
        this.f15926b = r4;
        this.f15927c = r5;
        this.f15928d = r6;
        this.f15929e = r7;
        this.f15930f = r8;
    }

    public final byte[] a() {
        return this.f15928d;
    }

    public final uu0 b() {
        return this.f15929e;
    }

    public final Map c() {
        return this.f15927c;
    }

    public final t9 d() {
        return this.f15930f;
    }

    public final String e() {
        return this.f15926b;
    }

    public final URL f() {
        return this.f15925a;
    }

    public final ta1 g() {
        return new ta1(this);
    }

    public final String toString() {
        return "HttpRequest{method=" + this.f15926b + ", url=" + this.f15925a + ", headers=" + this.f15927c + "}";
    }
}
