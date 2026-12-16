package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(api = 28)
public final class ByteBufferBitmapImageDecoderResourceDecoder implements ResourceDecoder<ByteBuffer, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BitmapImageDecoderResourceDecoder f25136a;

    public ByteBufferBitmapImageDecoderResourceDecoder() {
        this.f25136a = new BitmapImageDecoderResourceDecoder();
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public /* bridge */ /* synthetic */ boolean a(Object r3, Options r4) {
        return d((ByteBuffer) r3, r4);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    public /* bridge */ /* synthetic */ Resource b(Object r3, int r4, int r5, Options r6) {
        return c((ByteBuffer) r3, r4, r5, r6);
    }

    public Resource c(ByteBuffer r3, int r4, int r5, Options r6) {
        ImageDecoder.Source r7 = b.a(r3);
        return this.f25136a.c(r7, r4, r5, r6);
    }

    public boolean d(ByteBuffer r3, Options r4) {
        return true;
    }
}
