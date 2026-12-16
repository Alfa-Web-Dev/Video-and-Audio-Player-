package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public interface GifDecoder {

    public interface BitmapProvider {
        byte[] a(int r3);

        Bitmap b(int r3, int r4, Bitmap.Config r5);

        void c(Bitmap r3);

        int[] d(int r3);

        void e(byte[] r3);

        void f(int[] r3);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface GifDecodeStatus {
    }

    void a(Bitmap.Config r3);

    void b();

    int c();

    void clear();

    int d();

    Bitmap e();

    void f();

    int g();

    ByteBuffer getData();

    int h();
}
