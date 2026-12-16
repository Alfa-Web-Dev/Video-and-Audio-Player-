package com.inmobi.media;

import android.widget.FrameLayout;
import androidx.media3.exoplayer.ExoPlayer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class P7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2955h5 f47224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G1 f47225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ExoPlayer f47226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC3083m9 f47227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Hj f47228e;

    public P7(C2955h5 r3, G1 r4, ExoPlayer r5, InterfaceC3083m9 r6) {
        Intrinsics.h(r3, "textureView");
        Intrinsics.h(r4, "parentView");
        Intrinsics.h(r5, "mediaPlayer");
        this.f47224a = r3;
        this.f47225b = r4;
        this.f47226c = r5;
        this.f47227d = r6;
    }

    public final void a(int r4, int r5) {
        InterfaceC3083m9 r3 = this.f47227d;
        if (r3 == null) goto L5;
        ((C3108n9) r3).a("HtmlPlayerTextureManager", "Video Size Changed: " + r4 + " x " + r5);
    L5:
        int r6 = this.f47226c.getVideoSize().width;
        int r7 = this.f47226c.getVideoSize().height;
        if (r7 != 0) goto L9;
        this.f47224a.setAspectRatio(1.0f);
        return;
    L9:
        this.f47224a.setAspectRatio(r6 / r7);
    }

    public final void a(Hj r3) {
        Intrinsics.h(r3, "surfaceTextureListener");
        this.f47228e = r3;
        this.f47225b.addView(this.f47224a, new FrameLayout.LayoutParams(-1, -1));
        int r4 = this.f47226c.getVideoSize().width;
        int r5 = this.f47226c.getVideoSize().height;
        if (r5 != 0) goto L5;
        this.f47224a.setAspectRatio(1.0f);
    L6:
        this.f47224a.setSurfaceTextureListener(new O7(this));
        return;
    L5:
        this.f47224a.setAspectRatio(r4 / r5);
        goto L6
    }
}
