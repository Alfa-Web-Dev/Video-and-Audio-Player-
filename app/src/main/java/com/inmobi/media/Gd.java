package com.inmobi.media;

import android.graphics.Rect;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.inmobi.media.ads.nativeAd.MediaView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Gd implements Nn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Jn f46642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Be f46643b;

    public Gd(Jn r3, Be r4) {
        Intrinsics.h(r3, "viewableConfig");
        Intrinsics.h(r4, "nativeViewabilityViewHolder");
        this.f46642a = r3;
        this.f46643b = r4;
    }

    @Override // com.inmobi.media.Nn
    public final Mn a() {
        ViewGroup r3 = this.f46643b.f46327a;
        Rect r4 = new Rect();
        if (r3.getGlobalVisibleRect(r4) == false) goto L5;
        Be r5 = this.f46643b;
        Fe r6 = r5.f46331e;
        C3346wn r7 = r6.f46551b;
        boolean r8 = true;
        if (r7.f49577a == false) goto L14;
        MediaView r9 = r5.f46329c;
        if (r9 != null) goto L11;
    L22:
        boolean r10 = false;
    L24:
        if (r10 == false) goto L30;
        Jn r11 = this.f46642a;
        if (Un.a(r3, r4, r11.f46877a, r11.f46878b) == false) goto L30;
        if (Un.a(r3, r4, this.f46642a.f46877a, this.f46643b.f46330d) == false) goto L30;
    L31:
        if (r8 == false) goto L35;
        return Mn.f47091b;
    L35:
        return Mn.f47090a;
    L30:
        r8 = false;
        goto L31
    L11:
        if (r7.f49578b == false) goto L22;
        r10 = Un.a(r9, r7.f49579c);
        goto L24
    L14:
        C3346wn r12 = r6.f46550a;
        if (r12.f49577a == false) goto L23;
        ImageView r13 = r5.f46328b;
        if (r13 == null) goto L22;
        if (r12.f49578b == false) goto L22;
        r10 = Un.a(r13, r12.f49579c);
        goto L24
    L23:
        r10 = true;
        goto L24
    L5:
        return Mn.f47090a;
    }
}
