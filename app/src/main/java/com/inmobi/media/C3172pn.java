package com.inmobi.media;

import android.content.Context;
import android.media.MediaPlayer;
import android.view.Surface;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.inmobi.media.pn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3172pn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f49011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediaPlayer f49012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3108n9 f49013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f49014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f49015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Ud f49016f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Surface f49017g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Ij f49018h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Wm f49019i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C3147on f49020j;

    public C3172pn(CoroutineScope r4, MediaPlayer r5, RelativeLayout r6, Qm r7, C3108n9 r8) {
        Intrinsics.h(r4, "coroutineScope");
        Intrinsics.h(r5, "mediaPlayer");
        Intrinsics.h(r6, "mediaPlayerLayout");
        Intrinsics.h(r7, "config");
        this.f49011a = r4;
        this.f49012b = r5;
        this.f49013c = r8;
        this.f49014d = new AtomicBoolean(false);
        this.f49015e = new ArrayList();
        Context r3 = r6.getContext();
        Intrinsics.g(r3, "getContext(...)");
        C2955h5 r9 = new C2955h5(r3);
        this.f49016f = new Ud(r9, r6, r5, r8);
        this.f49019i = new Wm(r4, r9, r7.f47324e);
        this.f49020j = new C3147on(this);
    }

    public final void a() {
        if (this.f49017g != null) goto L5;
    L9:
        C3339wg r3 = (C3339wg) this.f49019i.f47679d.getValue();
        r3.f49552b.setValue(Mn.f47090a);
        r3.f49556f.set(true);
        H6.a(r3.f49555e);
        r3.f49555e = null;
        return;
    L5:
        if (this.f49014d.get() == false) goto L9;
        C3339wg r4 = (C3339wg) this.f49019i.f47679d.getValue();
        r4.f49556f.set(false);
        r4.a();
    }

    public final void b() {
        P4.a(this.f49015e);
        Ud r3 = this.f49016f;
        r3.f47554e = null;
        r3.f47550a.setSurfaceTextureListener(null);
        r3.f47552c.setOnVideoSizeChangedListener(null);
        C3339wg r4 = (C3339wg) this.f49019i.f47679d.getValue();
        r4.f49556f.set(true);
        H6.a(r4.f49555e);
        r4.f49555e = null;
        Surface r5 = this.f49017g;
        if (r5 == null) goto L5;
        r5.release();
    L5:
        this.f49017g = null;
        this.f49018h = null;
    }
}
