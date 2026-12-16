package com.inmobi.media;

import android.content.Context;
import android.view.View;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.media.core.config.models.AdConfig;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Fn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GestureDetectorOnGestureListenerC2840ci f46596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference f46597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AdConfig f46598c;

    public Fn(GestureDetectorOnGestureListenerC2840ci r3) {
        Intrinsics.h(r3, TtmlNode.RUBY_CONTAINER);
        this.f46596a = r3;
        this.f46598c = r3.getAdConfig();
    }

    public void a() {
        WeakReference r3 = this.f46597b;
        if (r3 == null) goto L6;
        r3.clear();
        return;
    }

    public abstract void a(Context r3, byte r4);

    public abstract void a(View r3);

    public abstract void a(View r3, FriendlyObstructionPurpose r4);

    public abstract void a(Map r3);

    public View b() {
        WeakReference r3 = this.f46597b;
        if (r3 != null) goto L5;
        return null;
    L5:
        return (View) r3.get();
    }

    public abstract View c();

    public abstract void d();
}
