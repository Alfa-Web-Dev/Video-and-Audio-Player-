package com.airbnb.lottie;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class LottieResult<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f22507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f22508b;

    public LottieResult(Object r3) {
        this.f22507a = r3;
        this.f22508b = null;
    }

    public Throwable a() {
        return this.f22508b;
    }

    public Object b() {
        return this.f22507a;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof LottieResult) == true) goto L8;
        return false;
    L8:
        LottieResult r6 = (LottieResult) r5;
        if (b() == null) goto L14;
        if (b().equals(r6.b()) == false) goto L14;
        return true;
    L14:
        if (a() != null) goto L16;
    L19:
        return false;
    L16:
        if (r6.a() == null) goto L19;
        return a().toString().equals(a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{b(), a()});
    }

    public LottieResult(Throwable r3) {
        this.f22508b = r3;
        this.f22507a = null;
    }
}
