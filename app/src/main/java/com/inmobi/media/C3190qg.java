package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.Window;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.inmobi.media.qg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3190qg extends AbstractC3250t2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Window f49091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f49092c;

    public C3190qg(Window r3, AdConfig.AdQualityConfig r4) {
        Intrinsics.h(r3, "window");
        Intrinsics.h(r4, "config");
        super(r4);
        this.f49091b = r3;
        this.f49092c = new AtomicBoolean(false);
    }

    @Override // com.inmobi.media.M0
    public final /* bridge */ /* synthetic */ Object a() {
        return b();
    }

    public final Bitmap b() {
        System.currentTimeMillis();
        int r3 = this.f49091b.getDecorView().getWidth();
        int r4 = this.f49091b.getDecorView().getHeight();
        Bitmap r5 = Bitmap.createBitmap(r3, r4, Bitmap.Config.ARGB_8888);
        Intrinsics.g(r5, "createBitmap(...)");
        Rect r6 = new Rect(0, 0, r3, r4);
        final Ref.BooleanRef r7 = new Ref.BooleanRef();
        int r8 = this.f49091b.getDecorView().getLayerType();
        this.f49091b.getDecorView().setLayerType(0, null);
        androidx.test.core.view.m.a(this.f49091b, r6, r5, new i0.la(r7, this), new Handler(Looper.getMainLooper()));
    L4:
        if (this.f49092c.get() == true) goto L6;
        Thread.sleep(500);
        goto L4
    L6:
        System.currentTimeMillis();
        this.f49091b.getDecorView().setLayerType(r8, null);
        if (r7.f86623a == true) goto L9;
        return null;
    L9:
        return a(r5);
    }

    public static final void a(Ref.BooleanRef r3, C3190qg r4, int r5) {
        if (r5 != 0) goto L5;
        r3.f86623a = true;
    L5:
        boolean r6 = r3.f86623a;
        r4.f49092c.set(true);
    }
}
