package com.inmobi.media;

import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class G8 implements Pn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J8 f46630a;

    public G8(J8 r3) {
        this.f46630a = r3;
    }

    @Override // com.inmobi.media.Pn
    public final void a(ArrayList r5, ArrayList r6) {
        Intrinsics.h(r5, "visibleViews");
        Intrinsics.h(r6, "invisibleViews");
        Iterator r7 = r5.iterator();
    L4:
        if (r7.hasNext() == false) goto L16;
        View r3 = (View) r7.next();
        H8 r4 = (H8) this.f46630a.f46813a.get(r3);
        if (r4 == null) goto L7;
        H8 r8 = (H8) this.f46630a.f46814b.get(r3);
        View r9 = r4.f46697a;
        if (r8 == null) goto L11;
        View r10 = r8.f46697a;
    L13:
        if (Intrinsics.c(r9, r10) == true) goto L4;
        r4.f46700d = SystemClock.uptimeMillis();
        this.f46630a.f46814b.put(r3, r4);
        goto L4
    L11:
        r10 = null;
        goto L13
    L7:
        this.f46630a.a(r3);
        goto L4
    L16:
        Iterator r11 = r6.iterator();
    L18:
        if (r11.hasNext() == false) goto L20;
        View r12 = (View) r11.next();
        this.f46630a.f46814b.remove(r12);
        goto L18
    L20:
        J8 r13 = this.f46630a;
        if (r13.f46817e.hasMessages(0) == false) goto L23;
        return;
    L23:
        r13.f46817e.postDelayed(r13.f46818f, r13.f46819g);
    }
}
