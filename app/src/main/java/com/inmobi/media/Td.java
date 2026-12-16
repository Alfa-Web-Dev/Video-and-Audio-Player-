package com.inmobi.media;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Td implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ud f47468a;

    public Td(Ud r3) {
        this.f47468a = r3;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture r3, int r4, int r5) {
        Intrinsics.h(r3, "surface");
        Hj r6 = this.f47468a.f47554e;
        if (r6 == null) goto L6;
        r6.a(r3);
        return;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture r3) {
        Intrinsics.h(r3, "surface");
        Hj r4 = this.f47468a.f47554e;
        if (r4 == null) goto L7;
        r4.a();
        return true;
    L7:
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture r3, int r4, int r5) {
        Intrinsics.h(r3, "surface");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture r3) {
        Intrinsics.h(r3, "surface");
    }
}
