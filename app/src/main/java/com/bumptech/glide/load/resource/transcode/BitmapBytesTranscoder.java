package com.bumptech.glide.load.resource.transcode;

import android.graphics.Bitmap;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.bytes.BytesResource;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes2.dex */
public class BitmapBytesTranscoder implements ResourceTranscoder<Bitmap, byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap.CompressFormat f25314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f25315b;

    public BitmapBytesTranscoder() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // com.bumptech.glide.load.resource.transcode.ResourceTranscoder
    public Resource a(Resource r4, Options r5) {
        ByteArrayOutputStream r6 = new ByteArrayOutputStream();
        ((Bitmap) r4.get()).compress(this.f25314a, this.f25315b, r6);
        r4.recycle();
        return new BytesResource(r6.toByteArray());
    }

    public BitmapBytesTranscoder(Bitmap.CompressFormat r3, int r4) {
        this.f25314a = r3;
        this.f25315b = r4;
    }
}
