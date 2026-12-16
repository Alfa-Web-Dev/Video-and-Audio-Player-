package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.data.BufferedOutputStream;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Util;
import com.bumptech.glide.util.pool.GlideTrace;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public class BitmapEncoder implements ResourceEncoder<Bitmap> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Option f25129b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Option f25130c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayPool f25131a;

    static {
        f25129b = Option.f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);
        f25130c = Option.e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");
    }

    public BitmapEncoder(ArrayPool r3) {
        this.f25131a = r3;
    }

    private Bitmap.CompressFormat d(Bitmap r3, Options r4) {
        Bitmap.CompressFormat r5 = (Bitmap.CompressFormat) r4.c(f25130c);
        if (r5 == null) goto L6;
        return r5;
    L6:
        if (r3.hasAlpha() == false) goto L10;
        return Bitmap.CompressFormat.PNG;
    L10:
        return Bitmap.CompressFormat.JPEG;
    }

    @Override // com.bumptech.glide.load.Encoder
    public /* bridge */ /* synthetic */ boolean a(Object r3, File r4, Options r5) {
        return c((Resource) r3, r4, r5);
    }

    @Override // com.bumptech.glide.load.ResourceEncoder
    public EncodeStrategy b(Options r3) {
        return EncodeStrategy.f24546b;
    }

    public boolean c(Resource r8, File r9, Options r10) {
        Bitmap r11 = (Bitmap) r8.get();
        Bitmap.CompressFormat r3 = d(r11, r10);
        GlideTrace.d("encode: [%dx%d] %s", Integer.valueOf(r11.getWidth()), Integer.valueOf(r11.getHeight()), r3);
        long r4 = LogTime.b();     // Catch: Throwable -> L18
        int r5 = ((Integer) r10.c(f25129b)).intValue();     // Catch: Throwable -> L18
        OutputStream r6 = null;
        FileOutputStream r7 = new FileOutputStream(r9);     // Catch: Throwable -> L21 IOException -> L23
    L12:
        e = e;
        r6 = r7;
    L26:
        if (Log.isLoggable("BitmapEncoder", 3) == false) goto L28;
        Log.d("BitmapEncoder", "Failed to encode Bitmap", e);     // Catch: Throwable -> L21
    L28:
        if (r6 != null) goto L51;
    L30:
        boolean r12 = false;
    L33:
        if (Log.isLoggable("BitmapEncoder", 2) == false) goto L35;
        Log.v("BitmapEncoder", "Compressed with type: " + r3 + " of size " + Util.i(r11) + " in " + LogTime.a(r4) + ", options format: " + r10.c(f25130c) + ", hasAlpha: " + r11.hasAlpha());     // Catch: Throwable -> L18
    L35:
        GlideTrace.e();
        return r12;
    L51:
        r6.close();     // Catch: Throwable -> L18 IOException -> L44
    L10:
        th = th;
        r6 = r7;
    L37:
        if (r6 != null) goto L47;
    L39:
        throw th;     // Catch: Throwable -> L18
    L47:
        r6.close();     // Catch: Throwable -> L18 IOException -> L43
        goto L39
    L7:
        if (this.f25131a == null) goto L14;
        r6 = new BufferedOutputStream(r7, this.f25131a);     // Catch: Throwable -> L10 IOException -> L12
    L15:
        r11.compress(r3, r5, r6);     // Catch: Throwable -> L21 IOException -> L23
        r6.close();     // Catch: Throwable -> L21 IOException -> L23
        r6.close();     // Catch: Throwable -> L18 IOException -> L42
    L20:
        r12 = true;
        goto L33
    L14:
        r6 = r7;
    L21:
        th = th;
    L23:
        e = e;
    L18:
        th = move-exception;
        GlideTrace.e();
        throw th;
    }
}
