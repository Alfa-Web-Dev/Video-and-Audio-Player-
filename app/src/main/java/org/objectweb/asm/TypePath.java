package org.objectweb.asm;

/* JADX INFO: loaded from: classes4.dex */
public final class TypePath {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f99590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f99591b;

    public int a() {
        return this.f99590a[this.f99591b];
    }

    public int b(int r3) {
        return this.f99590a[(this.f99591b + (r3 * 2)) + 1];
    }

    public int c(int r3) {
        return this.f99590a[(this.f99591b + (r3 * 2)) + 2];
    }

    public String toString() {
        int r3 = a();
        StringBuilder r4 = new StringBuilder(r3 * 2);
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L20;
        int r6 = b(r5);
        if (r6 != 0) goto L7;
        r4.append('[');
    L18:
        r5 = r5 + 1;
        goto L3
    L7:
        if (r6 != 1) goto L9;
        r4.append('.');
        goto L18
    L9:
        if (r6 != 2) goto L11;
        r4.append('*');
        goto L18
    L11:
        if (r6 != 3) goto L14;
        r4.append(c(r5));
        r4.append(';');
        goto L18
    L14:
        throw new AssertionError();
    L20:
        return r4.toString();
    }
}
