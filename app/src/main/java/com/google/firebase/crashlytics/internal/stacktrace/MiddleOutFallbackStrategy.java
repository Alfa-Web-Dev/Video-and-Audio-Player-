package com.google.firebase.crashlytics.internal.stacktrace;

/* JADX INFO: loaded from: classes4.dex */
public class MiddleOutFallbackStrategy implements StackTraceTrimmingStrategy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f42795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StackTraceTrimmingStrategy[] f42796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MiddleOutStrategy f42797c;

    public MiddleOutFallbackStrategy(int r3, StackTraceTrimmingStrategy... r4) {
        this.f42795a = r3;
        this.f42796b = r4;
        this.f42797c = new MiddleOutStrategy(r3);
    }

    @Override // com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy
    public StackTraceElement[] a(StackTraceElement[] r8) {
        if (r8.length > this.f42795a) goto L5;
        return r8;
    L5:
        StackTraceTrimmingStrategy[] r3 = this.f42796b;
        int r4 = r3.length;
        int r5 = 0;
        StackTraceElement[] r6 = r8;
    L6:
        if (r5 >= r4) goto L12;
        StackTraceTrimmingStrategy r7 = r3[r5];
        if (r6.length <= this.f42795a) goto L12;
        r6 = r7.a(r8);
        r5 = r5 + 1;
    L12:
        if (r6.length > this.f42795a) goto L14;
        return r6;
    L14:
        return this.f42797c.a(r6);
    }
}
