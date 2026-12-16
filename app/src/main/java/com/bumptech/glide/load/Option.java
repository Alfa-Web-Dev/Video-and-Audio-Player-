package com.bumptech.glide.load;

import com.bumptech.glide.util.Preconditions;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public final class Option<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final CacheKeyUpdater f24564e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f24565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CacheKeyUpdater f24566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f24567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile byte[] f24568d;

    public interface CacheKeyUpdater<T> {
        void a(byte[] r3, Object r4, MessageDigest r5);
    }

    static {
        f24564e = new AnonymousClass1();
    }

    private Option(String r3, Object r4, CacheKeyUpdater r5) {
        this.f24567c = Preconditions.b(r3);
        this.f24565a = r4;
        this.f24566b = (CacheKeyUpdater) Preconditions.d(r5);
    }

    public static Option a(String r3, Object r4, CacheKeyUpdater r5) {
        return new Option(r3, r4, r5);
    }

    private static CacheKeyUpdater b() {
        return f24564e;
    }

    private byte[] d() {
        if (this.f24568d != null) goto L6;
        this.f24568d = this.f24567c.getBytes(Key.f24562a);
    L6:
        return this.f24568d;
    }

    public static Option e(String r3) {
        return new Option(r3, null, b());
    }

    public static Option f(String r3, Object r4) {
        return new Option(r3, r4, b());
    }

    public Object c() {
        return this.f24565a;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof Option) == true) goto L5;
        return false;
    L5:
        return this.f24567c.equals(((Option) r3).f24567c);
    }

    public void g(Object r3, MessageDigest r4) {
        this.f24566b.a(d(), r3, r4);
    }

    public int hashCode() {
        return this.f24567c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f24567c + "'}";
    }
}
