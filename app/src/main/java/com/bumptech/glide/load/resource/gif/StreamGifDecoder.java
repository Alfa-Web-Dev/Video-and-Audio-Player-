package com.bumptech.glide.load.resource.gif;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class StreamGifDecoder implements ResourceDecoder<InputStream, GifDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f25311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ResourceDecoder f25312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayPool f25313c;

    public StreamGifDecoder(List r3, ResourceDecoder r4, ArrayPool r5) {
        this.f25311a = r3;
        this.f25312b = r4;
        this.f25313c = r5;
    }

    private static byte[] e(InputStream r4) {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream(16384);
        byte[] r5 = new byte[16384];     // Catch: IOException -> L10
    L4:
        int r6 = r4.read(r5);     // Catch: IOException -> L10
        if (r6 == (-1)) goto L7;
        r3.write(r5, 0, r6);     // Catch: IOException -> L10
        goto L4
    L7:
        r3.flush();     // Catch: IOException -> L10
        return r3.toByteArray();
    L10:
        e = move-exception;
        if (Log.isLoggable("StreamGifDecoder", 5) == false) goto L19;
        Log.w("StreamGifDecoder", "Error reading data from stream", e);
        return null;
    L19:
        return null;
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public /* bridge */ /* synthetic */ boolean a(Object r3, Options r4) {
        return d((InputStream) r3, r4);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public /* bridge */ /* synthetic */ Resource b(Object r3, int r4, int r5, Options r6) {
        return c((InputStream) r3, r4, r5, r6);
    }

    public Resource c(InputStream r3, int r4, int r5, Options r6) {
        byte[] r7 = e(r3);
        if (r7 != null) goto L6;
        return null;
    L6:
        ByteBuffer r8 = ByteBuffer.wrap(r7);
        return this.f25312b.b(r8, r4, r5, r6);
    }

    public boolean d(InputStream r3, Options r4) {
        if (((Boolean) r4.c(GifOptions.f25310b)).booleanValue() == false) goto L5;
        return false;
    L5:
        if (ImageHeaderParserUtils.f(this.f25311a, r3, this.f25313c) != ImageHeaderParser.ImageType.GIF) goto L10;
        return true;
    L10:
        return false;
    }
}
