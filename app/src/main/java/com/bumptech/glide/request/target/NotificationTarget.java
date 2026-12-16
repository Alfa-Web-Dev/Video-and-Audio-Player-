package com.bumptech.glide.request.target;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public class NotificationTarget extends CustomTarget<Bitmap> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RemoteViews f25518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f25519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f25520f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f25521g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Notification f25522h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f25523i;

    private void f(Bitmap r3) {
        this.f25518d.setImageViewBitmap(this.f25523i, r3);
        k();
    }

    private void k() {
        ((NotificationManager) Preconditions.d((NotificationManager) this.f25519e.getSystemService("notification"))).notify(this.f25521g, this.f25520f, this.f25522h);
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
