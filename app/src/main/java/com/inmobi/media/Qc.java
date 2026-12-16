package com.inmobi.media;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Qc {
    public static final List a(Rc r4) {
        Intrinsics.h(r4, "<this>");
        C3070ll r5 = r4.f47358a;
        if (r5 == null) goto L14;
        ArrayList r6 = r5.f48695b;
        ArrayList r3 = new ArrayList();
        Iterator r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L10;
        Object r8 = r7.next();
        if (Intrinsics.c(((C3312ve) r8).f49476b, "click") == false) goto L6;
        r3.add(r8);
        goto L6
    L10:
        ArrayList r9 = new ArrayList(CollectionsKt.y(r3, 10));
        Iterator r10 = r3.iterator();
    L12:
        if (r10.hasNext() == false) goto L15;
        r9.add(((C3312ve) r10.next()).f49475a);
    L15:
        if (r9 == null) goto L17;
        return r9;
    L17:
        return CollectionsKt.n();
    L14:
        r9 = null;
        goto L15
    }
}
