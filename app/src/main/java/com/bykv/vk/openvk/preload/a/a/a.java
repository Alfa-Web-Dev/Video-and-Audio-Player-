package com.bykv.vk.openvk.preload.a.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends Exception {
    public a(List<Throwable> r3) {
        if (r3.isEmpty() == false) goto L5;
        return;
    L5:
        ArrayList r4 = new ArrayList();
        Iterator<Throwable> r5 = r3.iterator();
    L7:
        if (r5.hasNext() == false) goto L9;
        a(r5.next(), r4);
        goto L7
    L9:
        setStackTrace((StackTraceElement[]) r4.toArray(new StackTraceElement[r4.size()]));
    }

    private static void a(Throwable r8, List<StackTraceElement> r9) {
    L2:
        if (r8 == null) goto L3;
        StackTraceElement[] r3 = r8.getStackTrace();
        int r4 = r3.length;
        int r5 = 0;
    L5:
        if (r5 >= r4) goto L14;
        StackTraceElement r6 = r3[r5];
        if (r5 != 0) goto L12;
        String r7 = r8.getMessage();
        StringBuilder r10 = new StringBuilder("\b\b\b\nCaused by:");
        if (r7 != null) goto L11;
        r7 = "";
    L11:
        r10.append(r7);
        r10.append("\n\t");
        r10.append(r6.getClassName());
        r9.add(new StackTraceElement(r10.toString(), r6.getMethodName(), r6.getFileName(), r6.getLineNumber()));
    L13:
        r5 = r5 + 1;
        goto L5
    L12:
        r9.add(r6);
        goto L13
    L14:
        r8 = r8.getCause();
        goto L2
    }
}
