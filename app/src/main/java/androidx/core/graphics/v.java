package androidx.core.graphics;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class v {
    public static /* bridge */ /* synthetic */ Bitmap a(ImageDecoder.Source r3, ImageDecoder$OnHeaderDecodedListener r4) {
        return ImageDecoder.decodeBitmap(r3, r4);
    }
}
