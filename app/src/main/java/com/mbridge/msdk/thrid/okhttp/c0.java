package com.mbridge.msdk.thrid.okhttp;

import java.net.InetSocketAddress;
import java.net.Proxy;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f56259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Proxy f56260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final InetSocketAddress f56261c;

    public c0(a r3, Proxy r4, InetSocketAddress r5) {
        if (r3 == null) goto L13;
        if (r4 == null) goto L11;
        if (r5 == null) goto L9;
        this.f56259a = r3;
        this.f56260b = r4;
        this.f56261c = r5;
        return;
    L9:
        throw new NullPointerException("inetSocketAddress == null");
    L11:
        throw new NullPointerException("proxy == null");
    L13:
        throw new NullPointerException("address == null");
    }

    public a a() {
        return this.f56259a;
    }

    public Proxy b() {
        return this.f56260b;
    }

    public boolean c() {
        if (this.f56259a.f56204i != null) goto L5;
        return false;
    L5:
        if (this.f56260b.type() != Proxy.Type.HTTP) goto L10;
        return true;
    L10:
        return false;
    }

    public InetSocketAddress d() {
        return this.f56261c;
    }

    public boolean equals(@Nullable Object r3) {
        if ((r3 instanceof c0) == false) goto L12;
        c0 r4 = (c0) r3;
        if (r4.f56259a.equals(this.f56259a) == true) goto L7;
        return false;
    L7:
        if (r4.f56260b.equals(this.f56260b) == true) goto L9;
        return false;
    L9:
        if (r4.f56261c.equals(this.f56261c) == false) goto L16;
        return true;
    L16:
        return false;
    L12:
        return false;
    }

    public int hashCode() {
        return ((((this.f56259a.hashCode() + 527) * 31) + this.f56260b.hashCode()) * 31) + this.f56261c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f56261c + "}";
    }
}
