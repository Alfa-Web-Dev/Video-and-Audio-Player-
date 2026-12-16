package com.rocks.widgets.helper;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\u001a9\u0010\u0007\u001a\u0004\u0018\u00010\u00002\b\b\u0001\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroid/graphics/Bitmap;", "bitmap", "", "topLeftCorner", "topRightCorner", "bottomRightCorner", "bottomLeftCorner", "a", "(Landroid/graphics/Bitmap;FFFF)Landroid/graphics/Bitmap;", "MusicLib_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BitmapKt {
    public static final Bitmap a(Bitmap r9, float r10, float r11, float r12, float r13) {
        Intrinsics.h(r9, "bitmap");
        Bitmap r3 = Bitmap.createBitmap(r9.getWidth(), r9.getHeight(), Bitmap.Config.ARGB_8888);     // Catch: OutOfMemoryError -> L5
        Intrinsics.g(r3, "createBitmap(...)");     // Catch: OutOfMemoryError -> L5
        Canvas r4 = new Canvas(r3);     // Catch: OutOfMemoryError -> L5
        Paint r5 = new Paint();     // Catch: OutOfMemoryError -> L5
        Rect r6 = new Rect(0, 0, r9.getWidth(), r9.getHeight());     // Catch: OutOfMemoryError -> L5
        RectF r7 = new RectF(r6);     // Catch: OutOfMemoryError -> L5
        Path r8 = new Path();     // Catch: OutOfMemoryError -> L5
        r5.setAntiAlias(true);     // Catch: OutOfMemoryError -> L5
        r4.drawARGB(0, 0, 0, 0);     // Catch: OutOfMemoryError -> L5
        r5.setColor(-1);     // Catch: OutOfMemoryError -> L5
        r8.addRoundRect(r7, new float[]{r10, r13, r11, r11, r12, r12, r13, r13}, Path.Direction.CW);     // Catch: OutOfMemoryError -> L5
        r4.drawPath(r8, r5);     // Catch: OutOfMemoryError -> L5
        r5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));     // Catch: OutOfMemoryError -> L5
        r4.drawBitmap(r9, r6, r6, r5);     // Catch: OutOfMemoryError -> L5
        return r3;
    L5:
        return null;
    }
}
