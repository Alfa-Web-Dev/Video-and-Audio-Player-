package com.bumptech.glide.request.target;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import com.bumptech.glide.request.transition.Transition;

/* JADX INFO: loaded from: classes2.dex */
public class AppWidgetTarget extends CustomTarget<Bitmap> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f25486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ComponentName f25487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RemoteViews f25488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f25489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f25490h;

    private void f(Bitmap r3) {
        this.f25488f.setImageViewBitmap(this.f25490h, r3);
        k();
    }

    private void k() {
        AppWidgetManager r3 = AppWidgetManager.getInstance(this.f25489g);
        ComponentName r4 = this.f25487e;
        if (r4 == null) goto L6;
        r3.updateAppWidget(r4, this.f25488f);
        return;
    L6:
        r3.updateAppWidget(this.f25486d, this.f25488f);
    }

    public void a(Bitmap r3, Transition r4) {
        f(r3);
    }

    @Override // com.bumptech.glide.request.target.Target
    public void d(Drawable r3) {
        f(null);
    }

    @Override // com.bumptech.glide.request.target.Target
    public /* bridge */ /* synthetic */ void e(Object r3, Transition r4) {
        a((Bitmap) r3, r4);
    }
}
