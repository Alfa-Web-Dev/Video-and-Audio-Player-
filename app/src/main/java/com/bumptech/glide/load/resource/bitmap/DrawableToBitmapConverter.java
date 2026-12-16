package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes2.dex */
final class DrawableToBitmapConverter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final BitmapPool f25171a = null;

    static {
        f25171a = new AnonymousClass1();
    }

    static Resource a(BitmapPool r3, Drawable r4, int r5, int r6) {
        Drawable r7 = r4.getCurrent();
        boolean r8 = false;
        if ((r7 instanceof BitmapDrawable) == false) goto L6;
        Bitmap r9 = ((BitmapDrawable) r7).getBitmap();
    L9:
        if (r8 == true) goto L13;
        r3 = f25171a;
    L13:
        return BitmapResource.c(r9, r3);
    L6:
        if ((r7 instanceof Animatable) == true) goto L8;
        r9 = b(r3, r7, r5, r6);
        r8 = true;
        goto L9
    L8:
        r9 = null;
        goto L9
    }

    private static Bitmap b(BitmapPool r6, Drawable r7, int r8, int r9) {
        if (r8 == Integer.MIN_VALUE) goto L5;
    L10:
        if (r9 != Integer.MIN_VALUE) goto L18;
        if (r7.getIntrinsicHeight() > 0) goto L18;
        if (Log.isLoggable("DrawableToBitmap", 5) == false) goto L16;
        Log.w("DrawableToBitmap", "Unable to draw " + r7 + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height");
    L16:
        return null;
    L18:
        if (r7.getIntrinsicWidth() <= 0) goto L21;
        r8 = r7.getIntrinsicWidth();
    L21:
        if (r7.getIntrinsicHeight() <= 0) goto L23;
        r9 = r7.getIntrinsicHeight();
    L23:
        Lock r3 = TransformationUtils.i();
        r3.lock();
        Bitmap r10 = r6.d(r8, r9, Bitmap.Config.ARGB_8888);
        Canvas r4 = new Canvas(r10);     // Catch: Throwable -> L27
        r7.setBounds(0, 0, r8, r9);     // Catch: Throwable -> L27
        r7.draw(r4);     // Catch: Throwable -> L27
        r4.setBitmap(null);     // Catch: Throwable -> L27
        r3.unlock();
        return r10;
    L27:
        th = move-exception;
        r3.unlock();
        throw th;
    L5:
        if (r7.getIntrinsicWidth() > 0) goto L10;
        if (Log.isLoggable("DrawableToBitmap", 5) == false) goto L9;
        Log.w("DrawableToBitmap", "Unable to draw " + r7 + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width");
    L9:
        return null;
    }
}
