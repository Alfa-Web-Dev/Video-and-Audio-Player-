package com.bumptech.glide.load.model;

import android.util.Log;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class ByteBufferEncoder implements Encoder<ByteBuffer> {
    public ByteBufferEncoder() {
    }

    @Override // com.bumptech.glide.load.Encoder
    public /* bridge */ /* synthetic */ boolean a(Object r3, File r4, Options r5) {
        return c((ByteBuffer) r3, r4, r5);
    }

    public boolean c(ByteBuffer r3, File r4, Options r5) {
        ByteBufferUtil.f(r3, r4);     // Catch: IOException -> L5
        return true;
    L5:
        e = move-exception;
        if (Log.isLoggable("ByteBufferEncoder", 3) == false) goto L13;
        Log.d("ByteBufferEncoder", "Failed to write data", e);
        return false;
    L13:
        return false;
    }
}
