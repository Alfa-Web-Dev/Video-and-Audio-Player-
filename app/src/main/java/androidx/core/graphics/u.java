package androidx.core.graphics;

import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class u {
    public static /* bridge */ /* synthetic */ Drawable a(ImageDecoder.Source r3, ImageDecoder$OnHeaderDecodedListener r4) {
        return ImageDecoder.decodeDrawable(r3, r4);
    }
}
