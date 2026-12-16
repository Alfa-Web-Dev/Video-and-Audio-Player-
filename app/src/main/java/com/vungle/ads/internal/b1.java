package com.vungle.ads.internal;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f80400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f80401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c1 f80402c;

    public b1(c1 r3) {
        this.f80402c = r3;
        this.f80400a = new ArrayList();
        this.f80401b = new ArrayList();
    }

    @Override // java.lang.Runnable
    public final void run() {
        c1.c(this.f80402c);
        Iterator r3 = c1.a(this.f80402c).entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        Map.Entry r4 = (Map.Entry) r3.next();
        View r5 = (View) r4.getKey();
        int r6 = ((a1) r4.getValue()).c();
        if (c1.a(this.f80402c, r5, r6) == true) goto L7;
        this.f80401b.add(r5);
        goto L4
    L7:
        this.f80400a.add(r5);
        goto L4
    L9:
        Iterator r7 = this.f80400a.iterator();
    L11:
        if (r7.hasNext() == false) goto L18;
        View r8 = (View) r7.next();
        a1 r9 = (a1) c1.a(this.f80402c).get(r8);
        if (r9 == null) goto L17;
        z0 r10 = r9.b();
        if (r10 == null) goto L17;
        r10.onImpression(r8);
    L17:
        c1 r11 = this.f80402c;
        Intrinsics.g(r8, "view");
        r11.a(r8);
        goto L11
    L18:
        this.f80400a.clear();
        Iterator r12 = this.f80401b.iterator();
    L20:
        if (r12.hasNext() == false) goto L26;
        View r13 = (View) r12.next();
        a1 r14 = (a1) c1.a(this.f80402c).get(r13);
        if (r14 == null) goto L20;
        z0 r15 = r14.b();
        if (r15 == null) goto L20;
        r15.onViewInvisible(r13);
        goto L20
    L26:
        this.f80401b.clear();
        Map r16 = c1.a(this.f80402c);
        if (r16.isEmpty() == true) goto L61;
        Iterator r17 = r16.entrySet().iterator();
    L31:
        if (r17.hasNext() == false) goto L62;
        Map.Entry r18 = (Map.Entry) r17.next();
        View r19 = (View) r18.getKey();
        if (((a1) r18.getValue()).d() != null) goto L31;
        if (r19.isAttachedToWindow() == false) goto L31;
        c1.b(this.f80402c);
        return;
    L62:
        return;
    }
}
