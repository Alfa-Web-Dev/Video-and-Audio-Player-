package org.jacoco.agent.rt.internal_8ff85ea.asm;

/* JADX INFO: loaded from: classes7.dex */
public class TypePath {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    byte[] f98774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f98775b;

    public int a() {
        return this.f98774a[this.f98775b];
    }

    public int b(int r3) {
        return this.f98774a[(this.f98775b + (r3 * 2)) + 1];
    }

    public int c(int r3) {
        return this.f98774a[(this.f98775b + (r3 * 2)) + 2];
    }

    public String toString() {
        int r3 = a();
        StringBuilder r4 = new StringBuilder(r3 * 2);
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L19;
        int r6 = b(r5);
        if (r6 != 0) goto L7;
        r4.append('[');
    L17:
        r5 = r5 + 1;
        goto L3
    L7:
        if (r6 != 1) goto L9;
        r4.append('.');
        goto L17
    L9:
        if (r6 != 2) goto L11;
        r4.append('*');
        goto L17
    L11:
        if (r6 == 3) goto L13;
        r4.append('_');
        goto L17
    L13:
        r4.append(c(r5));
        r4.append(';');
        goto L17
    L19:
        return r4.toString();
    }
}
