package com.google.firebase.installations.time;

/* JADX INFO: loaded from: classes4.dex */
public class SystemClock implements Clock {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SystemClock f44169a;

    private SystemClock() {
    }

    public static SystemClock a() {
        if (f44169a != null) goto L6;
        f44169a = new SystemClock();
    L6:
        return f44169a;
    }

    @Override // com.google.firebase.installations.time.Clock
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}
