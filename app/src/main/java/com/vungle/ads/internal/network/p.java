package com.vungle.ads.internal.network;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f81019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f81020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f81021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f81022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f81023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f81024g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f81025h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f81026i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.vungle.ads.internal.util.t f81027j;

    public p(String r3) {
        Intrinsics.h(r3, "url");
        this.f81018a = r3;
        this.f81019b = g.f81003a;
        this.f81023f = 3;
        this.f81024g = true;
        this.f81025h = 5;
    }

    public final p a(g r3) {
        Intrinsics.h(r3, "method");
        this.f81019b = r3;
        return this;
    }

    public final void b() {
        this.f81019b = g.f81003a;
    }

    public final void c() {
        this.f81019b = g.f81004b;
    }

    public final p d() {
        this.f81022e = Boolean.TRUE;
        return this;
    }

    public final p a(Map r3) {
        this.f81020c = r3;
        return this;
    }

    public final p b(String r3) {
        this.f81026i = r3;
        return this;
    }

    public final p a(String r3) {
        this.f81021d = r3;
        return this;
    }

    public final p a(boolean r3) {
        this.f81024g = r3;
        return this;
    }

    public final p a(com.vungle.ads.internal.util.t r3) {
        this.f81027j = r3;
        return this;
    }

    public final q a() {
        return new q(this.f81018a, this.f81019b, this.f81020c, this.f81021d, this.f81022e, this.f81023f, this.f81024g, this.f81025h, this.f81026i, this.f81027j);
    }
}
