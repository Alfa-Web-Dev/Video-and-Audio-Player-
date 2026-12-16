package com.isseiaoki.simplecropview;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroid/graphics/Bitmap;", "", "degrees", "a", "(Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;", "cropLibrary_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class BitmapHolderKt {
    public static final Bitmap a(Bitmap r7, float r8) {
        Matrix r5 = new Matrix();
        r5.postRotate(r8);
        if (r7 == null) goto L20;
        Bitmap r3 = r7;
        return Bitmap.createBitmap(r3, 0, 0, r7.getWidth(), r7.getHeight(), r5, true);
    L9:
        System.gc();
        return Bitmap.createBitmap(r3, 0, 0, r3.getWidth(), r3.getHeight(), r5, true);
    L21:
        return null;
    L8:
        r3 = r7;
        goto L9
    L20:
        return null;
    }
}
