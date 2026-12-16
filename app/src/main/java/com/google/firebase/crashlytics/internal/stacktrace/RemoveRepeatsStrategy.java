package com.google.firebase.crashlytics.internal.stacktrace;

import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class RemoveRepeatsStrategy implements StackTraceTrimmingStrategy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f42799a;

    public RemoveRepeatsStrategy(int r3) {
        this.f42799a = r3;
    }

    private static boolean b(StackTraceElement[] r5, int r6, int r7) {
        int r3 = r7 - r6;
        if ((r7 + r3) <= r5.length) goto L5;
        return false;
    L5:
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L11;
        if (r5[r6 + r4].equals(r5[r7 + r4]) == false) goto L9;
        r4 = r4 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    }

    private static StackTraceElement[] c(StackTraceElement[] r10, int r11) {
        HashMap r3 = new HashMap();
        StackTraceElement[] r4 = new StackTraceElement[r10.length];
        int r5 = 0;
        int r6 = 0;
        int r7 = 1;
    L4:
        if (r5 >= r10.length) goto L16;
        StackTraceElement r8 = r10[r5];
        Integer r9 = (Integer) r3.get(r8);
        if (r9 != null) goto L8;
    L14:
        r4[r6] = r10[r5];
        r6 = r6 + 1;
        r7 = 1;
        int r12 = r5;
    L15:
        r3.put(r8, Integer.valueOf(r5));
        r5 = r12 + 1;
        goto L4
    L8:
        if (b(r10, r9.intValue(), r5) == false) goto L14;
        int r13 = r5 - r9.intValue();
        if (r7 >= r11) goto L13;
        System.arraycopy(r10, r5, r4, r6, r13);
        r6 = r6 + r13;
        r7 = r7 + 1;
    L13:
        r12 = (r13 - 1) + r5;
        goto L15
    L16:
        StackTraceElement[] r14 = new StackTraceElement[r6];
        System.arraycopy(r4, 0, r14, 0, r6);
        return r14;
    }

    @Override // com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy
    public StackTraceElement[] a(StackTraceElement[] r4) {
        StackTraceElement[] r3 = c(r4, this.f42799a);
        if (r3.length >= r4.length) goto L5;
        return r3;
    L5:
        return r4;
    }
}
