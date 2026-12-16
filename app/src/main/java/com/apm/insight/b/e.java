package com.apm.insight.b;

import androidx.annotation.CallSuper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f23853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f23854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f23855c;

    static {
    }

    public e() {
        this.f23855c = false;
    }

    public boolean a() {
        return false;
    }

    @CallSuper
    public void b(String r3) {
        this.f23855c = false;
    }

    @CallSuper
    public void a(String r3) {
        this.f23855c = true;
    }
}
