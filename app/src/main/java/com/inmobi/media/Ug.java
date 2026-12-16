package com.inmobi.media;

import android.view.View;
import android.widget.ImageView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Ug {
    public Ug() {
    }

    public static void a(Sg r3, final Function1 r4) {
        Intrinsics.h(r3, "publisherNativeViewData");
        Intrinsics.h(r4, "onClick");
        r3.f47432a.getParentView$media_release().setOnClickListener(new i0.t4(r4));
        View r5 = r3.f47432a.getTitleView$media_release();
        if (r5 == null) goto L5;
        r5.setOnClickListener(new i0.u4(r4));
    L5:
        View r6 = r3.f47432a.getDescriptionView$media_release();
        if (r6 == null) goto L8;
        r6.setOnClickListener(new i0.v4(r4));
    L8:
        ImageView r7 = r3.f47432a.getIconView$media_release();
        if (r7 == null) goto L11;
        r7.setOnClickListener(new i0.w4(r4));
    L11:
        View r8 = r3.f47432a.getCtaView$media_release();
        if (r8 == null) goto L14;
        r8.setOnClickListener(new i0.x4(r4));
    L14:
        View r9 = r3.f47432a.getAdvertiserView$media_release();
        if (r9 == null) goto L17;
        r9.setOnClickListener(new i0.y4(r4));
    L17:
        View r10 = r3.f47432a.getRatingView$media_release();
        if (r10 == null) goto L20;
        r10.setOnClickListener(new i0.z4(r4));
    L20:
        View r11 = r3.f47434c;
        if (r11 == null) goto L24;
        r11.setOnClickListener(new i0.a5(r4));
        return;
    }

    public static final void b(Function1 r3, View r4) {
        r3.invoke((short) 3);
    }

    public static final void c(Function1 r3, View r4) {
        r3.invoke((short) 4);
    }

    public static final void d(Function1 r3, View r4) {
        r3.invoke((short) 5);
    }

    public static final void e(Function1 r3, View r4) {
        r3.invoke((short) 6);
    }

    public static final void f(Function1 r3, View r4) {
        r3.invoke((short) 9);
    }

    public static final void g(Function1 r3, View r4) {
        r3.invoke((short) 8);
    }

    public static final void h(Function1 r3, View r4) {
        r3.invoke((short) 7);
    }

    public static final void a(Function1 r3, View r4) {
        r3.invoke((short) 2);
    }
}
