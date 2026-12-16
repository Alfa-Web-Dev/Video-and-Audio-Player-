package com.google.firebase.crashlytics.internal.stacktrace;

import java.util.Stack;

/* JADX INFO: loaded from: classes4.dex */
public class TrimmedThrowableData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f42800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f42801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StackTraceElement[] f42802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TrimmedThrowableData f42803d;

    private TrimmedThrowableData(String r3, String r4, StackTraceElement[] r5, TrimmedThrowableData r6) {
        this.f42800a = r3;
        this.f42801b = r4;
        this.f42802c = r5;
        this.f42803d = r6;
    }

    public static TrimmedThrowableData a(Throwable r5, StackTraceTrimmingStrategy r6) {
        Stack r3 = new Stack();
    L3:
        if (r5 == null) goto L5;
        r3.push(r5);
        r5 = r5.getCause();
        goto L3
    L5:
        TrimmedThrowableData r7 = null;
    L7:
        if (r3.isEmpty() == true) goto L9;
        Throwable r4 = (Throwable) r3.pop();
        r7 = new TrimmedThrowableData(r4.getLocalizedMessage(), r4.getClass().getName(), r6.a(r4.getStackTrace()), r7);
        goto L7
    L9:
        return r7;
    }
}
