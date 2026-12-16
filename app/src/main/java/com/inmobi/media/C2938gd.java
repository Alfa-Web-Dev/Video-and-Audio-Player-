package com.inmobi.media;

import android.graphics.Rect;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.inmobi.media.ads.nativeAd.MediaView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.gd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2938gd implements Nn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Jn f48329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Be f48330b;

    public C2938gd(Jn r3, Be r4) {
        Intrinsics.h(r3, "viewableConfig");
        Intrinsics.h(r4, "nativeViewabilityViewHolder");
        this.f48329a = r3;
        this.f48330b = r4;
    }

    @Override // com.inmobi.media.Nn
    public final Mn a() {
        ViewGroup r3 = this.f48330b.f46327a;
        Rect r4 = new Rect();
        if (r3.getGlobalVisibleRect(r4) == false) goto L5;
        Be r5 = this.f48330b;
        Fe r6 = r5.f46331e;
        if (r6.f46551b.f49577a == false) goto L9;
    L11:
        C3346wn r7 = r6.f46550a;
        ImageView r8 = r5.f46328b;
        boolean r9 = true;
        if (r7.f49577a == false) goto L21;
        if (r8 != null) goto L15;
    L18:
        boolean r10 = false;
    L19:
        if (r10 == false) goto L21;
        boolean r11 = true;
    L22:
        if (r11 == true) goto L35;
        C3346wn r12 = r6.f46551b;
        MediaView r13 = this.f48330b.f46329c;
        if (r12.f49577a == false) goto L33;
        if (r13 != null) goto L27;
    L30:
        boolean r14 = false;
    L31:
        if (r14 == false) goto L33;
    L34:
        if (r9 == true) goto L35;
    L42:
        return Mn.f47090a;
    L27:
        if (r12.f49578b == false) goto L30;
        r14 = Un.a(r13, r12.f49579c);
    L33:
        r9 = false;
    L35:
        Jn r15 = this.f48329a;
        if (Un.a(r3, r4, r15.f46877a, r15.f46878b) == false) goto L42;
        if (Un.a(r3, r4, this.f48329a.f46877a, this.f48330b.f46330d) == false) goto L42;
        return Mn.f47091b;
    L15:
        if (r7.f49578b == false) goto L18;
        r10 = Un.a(r8, r7.f49579c);
    L21:
        r11 = false;
        goto L22
    L9:
        if (r6.f46550a.f49577a == true) goto L11;
    L5:
        return Mn.f47090a;
    }
}
