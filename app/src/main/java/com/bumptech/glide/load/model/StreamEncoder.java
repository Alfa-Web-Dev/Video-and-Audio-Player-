package com.bumptech.glide.load.model;

import android.util.Log;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class StreamEncoder implements Encoder<InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayPool f25074a;

    public StreamEncoder(ArrayPool r3) {
        this.f25074a = r3;
    }

    @Override // com.bumptech.glide.load.Encoder
    public /* bridge */ /* synthetic */ boolean a(Object r3, File r4, Options r5) {
        return c((InputStream) r3, r4, r5);
    }

    public boolean c(InputStream r5, File r6, Options r7) {
        byte[] r3 = (byte[]) this.f25074a.c(65536, byte[].class);
        FileOutputStream r4 = null;
        FileOutputStream r8 = new FileOutputStream(r6);     // Catch: Throwable -> L14 IOException -> L16
    L40:
        int r9 = r5.read(r3);     // Catch: Throwable -> L7 IOException -> L9
        if (r9 == (-1)) goto L11;
        r8.write(r3, 0, r9);     // Catch: Throwable -> L7 IOException -> L9
        goto L40
    L11:
        r8.close();     // Catch: Throwable -> L7 IOException -> L9
        r8.close();     // Catch: IOException -> L29
    L13:
        this.f25074a.put(r3);
        return true;
    L9:
        e = e;
        r4 = r8;
    L19:
        if (Log.isLoggable("StreamEncoder", 3) == false) goto L21;
        Log.d("StreamEncoder", "Failed to encode data onto the OutputStream", e);     // Catch: Throwable -> L14
    L21:
        if (r4 != null) goto L32;
    L23:
        this.f25074a.put(r3);
        return false;
    L32:
        r4.close();     // Catch: IOException -> L31
    L7:
        th = th;
        r4 = r8;
    L25:
        if (r4 != null) goto L36;
    L27:
        this.f25074a.put(r3);
        throw th;
    L36:
        r4.close();     // Catch: IOException -> L30
    L14:
        th = th;
    L16:
        e = e;
        goto L19
    }
}
