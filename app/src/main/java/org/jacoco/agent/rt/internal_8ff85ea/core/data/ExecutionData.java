package org.jacoco.agent.rt.internal_8ff85ea.core.data;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class ExecutionData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f98798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f98799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean[] f98800c;

    public ExecutionData(long r3, String r4, boolean[] r5) {
        this.f98798a = r3;
        this.f98799b = r4;
        this.f98800c = r5;
    }

    public void a(long r3, String r5, int r6) {
        if (this.f98798a != r3) goto L14;
        if (this.f98799b.equals(r5) == false) goto L12;
        if (this.f98800c.length != r6) goto L10;
        return;
    L10:
        throw new IllegalStateException(String.format("Incompatible execution data for class %s with id %016x.", new Object[]{r5, Long.valueOf(r3)}));
    L12:
        throw new IllegalStateException(String.format("Different class names %s and %s for id %016x.", new Object[]{this.f98799b, r5, Long.valueOf(r3)}));
    L14:
        throw new IllegalStateException(String.format("Different ids (%016x and %016x).", new Object[]{Long.valueOf(this.f98798a), Long.valueOf(r3)}));
    }

    public long b() {
        return this.f98798a;
    }

    public String c() {
        return this.f98799b;
    }

    public boolean[] d() {
        return this.f98800c;
    }

    public boolean e() {
        boolean[] r3 = this.f98800c;
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L9;
        if (r3[r5] == true) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public void f(ExecutionData r3) {
        g(r3, true);
    }

    public void g(ExecutionData r5, boolean r6) {
        a(r5.b(), r5.c(), r5.d().length);
        boolean[] r7 = r5.d();
        int r3 = 0;
    L3:
        boolean[] r4 = this.f98800c;
        if (r3 >= r4.length) goto L9;
        if (r7[r3] == false) goto L8;
        r4[r3] = r6;
    L8:
        r3 = r3 + 1;
        goto L3
    }

    public void h() {
        Arrays.fill(this.f98800c, false);
    }

    public String toString() {
        return String.format("ExecutionData[name=%s, id=%016x]", new Object[]{this.f98799b, Long.valueOf(this.f98798a)});
    }

    public ExecutionData(long r3, String r4, int r5) {
        this.f98798a = r3;
        this.f98799b = r4;
        this.f98800c = new boolean[r5];
    }
}
