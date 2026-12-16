package com.vungle.ads.internal.ui.view;

import android.media.MediaPlayer;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f81366a;

    public a(d r3) {
        Intrinsics.h(r3, "adVideoView");
        this.f81366a = new WeakReference(r3);
    }

    @Override // java.lang.Runnable
    public final void run() {
        d r3 = (d) this.f81366a.get();
        if (r3 == null) goto L19;
        r3.b();
        if (r3.f81376i.get() == false) goto L15;
        MediaPlayer r4 = r3.f81374g;
        if (r4 != null) goto L10;
        return;
    L10:
        if (r4.isPlaying() == true) goto L12;
        return;
    L12:
        if (r3.f81384q == true) goto L18;
        r3.f81390w.postDelayed(this, 1000);
        return;
    L18:
        return;
    L15:
        return;
    }
}
