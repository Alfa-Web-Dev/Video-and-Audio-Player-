package com.inmobi.media;

import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.view.Surface;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.on, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3147on implements Hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3172pn f48925a;

    public C3147on(C3172pn r3) {
        this.f48925a = r3;
    }

    @Override // com.inmobi.media.Hj
    public final void a(SurfaceTexture r3) {
        Intrinsics.h(r3, "surface");
        Surface r4 = new Surface(r3);
        C3172pn r5 = this.f48925a;
        r5.f49017g = r4;
        MediaPlayer r6 = r5.f49012b;
        Intrinsics.h(r6, "<this>");
        r6.setSurface(r4);     // Catch: IllegalStateException -> L8
    L4:
        this.f48925a.a();
        Ij r7 = this.f48925a.f49018h;
        if (r7 == null) goto L11;
        r7.c();
        return;
    }

    @Override // com.inmobi.media.Hj
    public final void a() {
        Surface r3 = this.f48925a.f49017g;
        if (r3 == null) goto L5;
        r3.release();
    L5:
        C3172pn r4 = this.f48925a;
        r4.f49017g = null;
        MediaPlayer r5 = r4.f49012b;
        Intrinsics.h(r5, "<this>");
        r5.setSurface(null);     // Catch: IllegalStateException -> L9
    L7:
        this.f48925a.a();
    }
}
