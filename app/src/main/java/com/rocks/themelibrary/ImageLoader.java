package com.rocks.themelibrary;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R%\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0011\u0010&\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/rocks/themelibrary/ImageLoader;", "Lcom/rocks/themelibrary/AsyncTaskCoroutine;", "Landroid/graphics/Bitmap;", "Landroid/net/Uri;", "mUri", "Landroid/view/View;", "view", "Lkotlin/Function1;", "", "callbacks", "<init>", "(Landroid/net/Uri;Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "o", "()Landroid/graphics/Bitmap;", CmcdData.STREAM_TYPE_LIVE, "()V", "result", CampaignEx.JSON_KEY_AD_Q, "(Landroid/graphics/Bitmap;)V", "c", "Landroid/net/Uri;", "d", "Landroid/view/View;", "getView", "()Landroid/view/View;", "e", "Lkotlin/jvm/functions/Function1;", "getCallbacks", "()Lkotlin/jvm/functions/Function1;", "", "f", "I", "mWidth", "g", "mHeight", "Landroid/content/Context;", "p", "()Landroid/content/Context;", "context", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ImageLoader extends AsyncTaskCoroutine<Bitmap> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Uri f74560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final View f74561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Function1 f74562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f74563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f74564g;

    public ImageLoader(Uri r5, View r6, Function1 r7) {
        Intrinsics.h(r6, "view");
        Intrinsics.h(r7, "callbacks");
        super(0, 1, null);
        this.f74560c = r5;
        this.f74561d = r6;
        this.f74562e = r7;
        DisplayMetrics r8 = r6.getResources().getDisplayMetrics();
        float r9 = r8.density;
        if (r9 <= 1.0f) goto L5;
        double r10 = 1 / r9;
    L6:
        this.f74563f = (int) (((double) r8.widthPixels) * r10);
        this.f74564g = (int) (((double) r8.heightPixels) * r10);
        return;
    L5:
        r10 = 1.0d;
        goto L6
    }

    public static /* synthetic */ void m(ImageLoader r3, Bitmap r4) {
        r(r3, r4);
    }

    private static final void r(ImageLoader r3, Bitmap r4) {
        r3.f74562e.invoke(r4);
    }

    @Override // com.rocks.themelibrary.AsyncTaskCoroutine
    public /* bridge */ /* synthetic */ Object f() {
        return o();
    }

    @Override // com.rocks.themelibrary.AsyncTaskCoroutine
    public /* bridge */ /* synthetic */ void k(Object r3) {
        q((Bitmap) r3);
    }

    @Override // com.rocks.themelibrary.AsyncTaskCoroutine
    public void l() {
    }

    public Bitmap o() {
        BitmapUtils.BitmapSampled r3 = BitmapUtils.f(p(), this.f74560c, this.f74563f, this.f74564g);     // Catch: Exception -> L4
        Intrinsics.g(r3, "decodeSampledBitmap(...)");     // Catch: Exception -> L4
        BitmapUtils.RotateBitmapResult r4 = BitmapUtils.h(r3.f74280a, p(), this.f74560c, true);     // Catch: Exception -> L4
        Intrinsics.g(r4, "rotateBitmapByExif(...)");     // Catch: Exception -> L4
        return r4.f74282a;
    L4:
        return null;
    }

    public final Context p() {
        Context r3 = this.f74561d.getContext();
        Intrinsics.g(r3, "getContext(...)");
        return r3;
    }

    public void q(final Bitmap r3) {
        new Handler(Looper.getMainLooper()).post(new g1(this, r3));
    }
}
