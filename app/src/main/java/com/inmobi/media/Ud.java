package com.inmobi.media;

import android.media.MediaPlayer;
import android.widget.RelativeLayout;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Ud {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2955h5 f47550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RelativeLayout f47551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MediaPlayer f47552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3108n9 f47553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Hj f47554e;

    public Ud(C2955h5 r3, RelativeLayout r4, MediaPlayer r5, C3108n9 r6) {
        Intrinsics.h(r3, "textureView");
        Intrinsics.h(r4, "parentView");
        Intrinsics.h(r5, "mediaPlayer");
        this.f47550a = r3;
        this.f47551b = r4;
        this.f47552c = r5;
        this.f47553d = r6;
    }

    public final void a(Hj r3) {
        Intrinsics.h(r3, "surfaceTextureListener");
        this.f47554e = r3;
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-2, -2);
        r4.addRule(13, -1);
        this.f47551b.addView(this.f47550a, r4);
        a();
        int r5 = this.f47552c.getVideoWidth();
        int r6 = this.f47552c.getVideoHeight();
        if (r6 != 0) goto L5;
        this.f47550a.setAspectRatio(1.0f);
    L6:
        this.f47550a.setSurfaceTextureListener(new Td(this));
        return;
    L5:
        this.f47550a.setAspectRatio(r5 / r6);
        goto L6
    }

    public final void a() {
        this.f47552c.setOnVideoSizeChangedListener(new i0.s4(this));
    }

    public static final void a(Ud r3, MediaPlayer r4, int r5, int r6) {
        C3108n9 r7 = r3.f47553d;
        if (r7 == null) goto L5;
        r7.a("NativePlayerTextureManager", "Video Size Changed: " + r5 + " x " + r6);
    L5:
        int r8 = r3.f47552c.getVideoWidth();
        int r9 = r3.f47552c.getVideoHeight();
        if (r9 != 0) goto L9;
        r3.f47550a.setAspectRatio(1.0f);
        return;
    L9:
        r3.f47550a.setAspectRatio(r8 / r9);
    }
}
