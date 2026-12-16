package com.bumptech.glide.load.resource.gif;

import android.util.Log;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class GifDrawableEncoder implements ResourceEncoder<GifDrawable> {
    public GifDrawableEncoder() {
    }

    @Override // com.bumptech.glide.load.Encoder
    public /* bridge */ /* synthetic */ boolean a(Object r3, File r4, Options r5) {
        return c((Resource) r3, r4, r5);
    }

    @Override // com.bumptech.glide.load.ResourceEncoder
    public EncodeStrategy b(Options r3) {
        return EncodeStrategy.f24545a;
    }

    public boolean c(Resource r3, File r4, Options r5) {
        ByteBufferUtil.f(((GifDrawable) r3.get()).c(), r4);     // Catch: IOException -> L6
        return true;
    L6:
        e = move-exception;
        if (Log.isLoggable("GifEncoder", 5) == false) goto L14;
        Log.w("GifEncoder", "Failed to encode GIF drawable data", e);
        return false;
    L14:
        return false;
    }
}
