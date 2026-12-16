package org.chromium.net.internal;

/* JADX INFO: loaded from: classes7.dex */
public final class zzac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f98566a;

    public zzac(Object r3) {
        this.f98566a = r3;
    }

    private final void f(int r5) {
        int r3 = b();
        if (r5 != r3) goto L6;
        return;
    L6:
        throw new IllegalStateException("Attempted to access flag value as " + r5 + ", but actual type is " + r3);
    }

    public final float a() {
        f(2);
        return ((Float) this.f98566a).floatValue();
    }

    public final int b() {
        Object r3 = this.f98566a;
        if ((r3 instanceof Boolean) == false) goto L7;
        return 0;
    L7:
        if ((r3 instanceof Long) == false) goto L11;
        return 1;
    L11:
        if ((r3 instanceof Float) == false) goto L15;
        return 2;
    L15:
        if ((r3 instanceof String) == false) goto L19;
        return 3;
    L19:
        if ((r3 instanceof org.chromium.net.internal.com.google.protobuf.zzp) == false) goto L23;
        return 4;
    L23:
        throw new IllegalStateException("Unexpected flag value type: ".concat(r3.getClass().getName()));
    }

    public final long c() {
        f(1);
        return ((Long) this.f98566a).longValue();
    }

    public final String d() {
        f(3);
        return (String) this.f98566a;
    }

    public final boolean e() {
        f(0);
        return ((Boolean) this.f98566a).booleanValue();
    }

    public final String toString() {
        return this.f98566a.toString();
    }

    public zzac(float r3) {
        this.f98566a = Float.valueOf(r3);
    }

    public zzac(boolean r3) {
        this.f98566a = Boolean.valueOf(r3);
    }

    public zzac(long r3) {
        this.f98566a = Long.valueOf(r3);
    }
}
