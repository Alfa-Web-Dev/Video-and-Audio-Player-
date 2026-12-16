package com.mbridge.msdk.foundation.tools;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
class z0 implements FastKV.b<Set<String>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final z0 f54269a = null;

    static {
        f54269a = new z0();
    }

    private z0() {
    }

    @Override // com.mbridge.msdk.foundation.tools.FastKV.b
    public /* bridge */ /* synthetic */ Set<String> a(byte[] r3, int r4, int r5) {
        return b(r3, r4, r5);
    }

    public Set<String> b(byte[] r3, int r4, int r5) {
        LinkedHashSet r6 = new LinkedHashSet();
        if (r5 <= 0) goto L12;
        b0 r7 = new b0(r3, r4);
        int r8 = r4 + r5;
    L5:
        int r9 = r7.f54111b;
        if (r9 >= r8) goto L8;
        r6.add(r7.e(r7.g()));
        goto L5
    L8:
        if (r9 == r8) goto L12;
        throw new IllegalArgumentException("Invalid String set");
    L12:
        return r6;
    }

    @Override // com.mbridge.msdk.foundation.tools.FastKV.b
    public /* bridge */ /* synthetic */ byte[] a(Set<String> r3) {
        return a2(r3);
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    public byte[] a2(Set<String> r9) {
        int r3 = 0;
        if (r9.isEmpty() == true) goto L5;
        int r4 = r9.size();
        int[] r5 = new int[r4];
        String[] r6 = new String[r4];
        Iterator<String> r10 = r9.iterator();
        int r7 = 0;
        int r8 = 0;
    L8:
        if (r10.hasNext() == false) goto L14;
        String r11 = r10.next();
        if (r11 != null) goto L12;
        r7 = r7 + 5;
        r5[r8] = -1;
    L13:
        r8 = r8 + 1;
        goto L8
    L12:
        int r12 = b0.b(r11);
        r6[r8] = r11;
        r5[r8] = r12;
        r7 = r7 + (b0.f(r12) + r12);
        goto L13
    L14:
        b0 r13 = new b0(r7);
    L15:
        if (r3 >= r4) goto L21;
        int r14 = r5[r3];
        r13.h(r14);
        if (r14 < 0) goto L19;
        r13.c(r6[r3]);
    L19:
        r3 = r3 + 1;
        goto L15
    L21:
        return r13.f54110a;
    L5:
        return new byte[0];
    }

    @Override // com.mbridge.msdk.foundation.tools.FastKV.b
    public String a() {
        return "StringSet";
    }
}
