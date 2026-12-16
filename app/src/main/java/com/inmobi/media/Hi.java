package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.inmobi.media.core.config.models.AdConfig;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Hi extends AbstractC3250t2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f46729b;

    public Hi(View r3, AdConfig.AdQualityConfig r4) {
        Intrinsics.h(r3, "adView");
        Intrinsics.h(r4, "adQualityConfig");
        super(r4);
        this.f46729b = new WeakReference(r3);
    }

    @Override // com.inmobi.media.M0
    public final /* bridge */ /* synthetic */ Object a() {
        return b();
    }

    public final Bitmap b() {
        System.currentTimeMillis();
        View r3 = (View) this.f46729b.get();
        if (r3 == null) goto L13;
        Intrinsics.h(r3, "adView");
        Bitmap r4 = Bitmap.createBitmap(r3.getMeasuredWidth(), r3.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.g(r4, "createBitmap(...)");
        Canvas r5 = new Canvas(r4);
        Drawable r6 = r3.getBackground();
        if (r6 == null) goto L7;
        r6.draw(r5);
    L8:
        r3.draw(r5);
        if (r4 == null) goto L12;
        System.currentTimeMillis();
        return a(r4);
    L12:
        return null;
    L7:
        r5.drawColor(-1);
        goto L8
    L13:
        System.currentTimeMillis();
        return null;
    }
}
