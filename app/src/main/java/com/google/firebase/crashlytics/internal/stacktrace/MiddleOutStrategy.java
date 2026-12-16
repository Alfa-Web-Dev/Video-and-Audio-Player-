package com.google.firebase.crashlytics.internal.stacktrace;

/* JADX INFO: loaded from: classes4.dex */
public class MiddleOutStrategy implements StackTraceTrimmingStrategy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f42798a;

    public MiddleOutStrategy(int r3) {
        this.f42798a = r3;
    }

    @Override // com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy
    public StackTraceElement[] a(StackTraceElement[] r5) {
        int r3 = r5.length;
        int r4 = this.f42798a;
        if (r3 > r4) goto L5;
        return r5;
    L5:
        int r6 = r4 / 2;
        int r7 = r4 - r6;
        StackTraceElement[] r8 = new StackTraceElement[r4];
        System.arraycopy(r5, 0, r8, 0, r7);
        System.arraycopy(r5, r5.length - r6, r8, r7, r6);
        return r8;
    }
}
