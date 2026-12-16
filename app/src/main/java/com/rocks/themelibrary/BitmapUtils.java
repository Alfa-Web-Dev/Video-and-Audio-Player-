package com.rocks.themelibrary;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import com.bumptech.glide.load.resource.bitmap.TransformationUtils;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

/* JADX INFO: loaded from: classes6.dex */
public final class BitmapUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Rect f74274a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final RectF f74275b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final RectF f74276c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final float[] f74277d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final float[] f74278e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f74279f;

    public static final class BitmapSampled {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bitmap f74280a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f74281b;

        BitmapSampled(Bitmap r3, int r4) {
            this.f74280a = r3;
            this.f74281b = r4;
        }
    }

    public static final class RotateBitmapResult {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Bitmap f74282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f74283b;

        RotateBitmapResult(Bitmap r3, int r4, boolean r5) {
            if (r5 == true) goto L15;
            this.f74282a = r3;
        L10:
            this.f74283b = r4;
            return;
        L15:
            this.f74282a = TransformationUtils.n(r3, r4);     // Catch: OutOfMemoryError -> L6
        L6:
            System.gc();
            this.f74282a = TransformationUtils.n(r3, r4);     // Catch: Exception -> L12
            goto L10
        }
    }

    static {
        f74274a = new Rect();
        f74275b = new RectF();
        f74276c = new RectF();
        f74277d = new float[6];
        f74278e = new float[6];
    }

    private static int a(int r3, int r4) {
        if (f74279f != 0) goto L5;
        f74279f = g();
    L5:
        int r5 = 1;
        if (f74279f <= 0) goto L14;
    L7:
        int r6 = r4 / r5;
        int r7 = f74279f;
        if (r6 > r7) goto L13;
        if ((r3 / r5) > r7) goto L13;
        return r5;
    L13:
        r5 = r5 * 2;
        goto L7
    L14:
        return 1;
    }

    private static int b(int r3, int r4, int r5, int r6) {
        int r7 = 1;
        if (r4 > r6) goto L8;
        if (r3 > r5) goto L8;
        return 1;
    L8:
        if (((r4 / 2) / r7) <= r6) goto L12;
        if (((r3 / 2) / r7) <= r5) goto L12;
        r7 = r7 * 2;
    L12:
        return r7;
    }

    private static void c(Closeable r3) {
        if (r3 == null) goto L8;
        r3.close();     // Catch: IOException -> L5
        return;
    L9:
        return;
    }

    private static Bitmap d(ContentResolver r3, Uri r4, BitmapFactory.Options r5) {
    L2:
        InputStream r6 = null;
        r6 = r3.openInputStream(r4);     // Catch: Throwable -> L6 OutOfMemoryError -> L8
        Bitmap r7 = BitmapFactory.decodeStream(r6, f74274a, r5);     // Catch: Throwable -> L6 OutOfMemoryError -> L8
    L4:
        c(r6);
        return r7;
    L8:
        r5.inSampleSize *= 2;     // Catch: Throwable -> L6
        c(r6);
        if (r5.inSampleSize <= 512) goto L2;
        throw new RuntimeException("Failed to decode image: " + r4);
    L6:
        th = move-exception;
        c(r6);
        throw th;
    }

    private static BitmapFactory.Options e(ContentResolver r3, Uri r4) {
        InputStream r5 = r3.openInputStream(r4);     // Catch: Throwable -> L8
        BitmapFactory.Options r6 = new BitmapFactory.Options();     // Catch: Throwable -> L6
        r6.inJustDecodeBounds = true;     // Catch: Throwable -> L6
        BitmapFactory.decodeStream(r5, f74274a, r6);     // Catch: Throwable -> L6
        r6.inJustDecodeBounds = false;     // Catch: Throwable -> L6
        c(r5);
        return r6;
    L6:
        th = th;
    L10:
        c(r5);
        throw th;
    L8:
        th = th;
        r5 = null;
        goto L10
    }

    public static BitmapSampled f(Context r4, Uri r5, int r6, int r7) {
        ContentResolver r8 = r4.getContentResolver();     // Catch: Exception -> L9
        BitmapFactory.Options r3 = e(r8, r5);     // Catch: Exception -> L9
        int r9 = r3.outWidth;     // Catch: Exception -> L9
        if (r9 == (-1)) goto L5;
    L11:
        r3.inSampleSize = Math.max(b(r9, r3.outHeight, r6, r7), a(r3.outWidth, r3.outHeight));     // Catch: Exception -> L9
        return new BitmapSampled(d(r8, r5, r3), r3.inSampleSize);
    L5:
        if (r3.outHeight != (-1)) goto L11;
        throw new RuntimeException("File is not a picture");     // Catch: Exception -> L9
    L9:
        e = move-exception;
        throw new RuntimeException("Failed to load sampled bitmap: " + r5 + "\r\n" + e.getMessage(), e);
    }

    private static int g() {
        EGL10 r3 = (EGL10) EGLContext.getEGL();     // Catch: Exception -> L12
        EGLDisplay r4 = r3.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);     // Catch: Exception -> L12
        r3.eglInitialize(r4, new int[2]);     // Catch: Exception -> L12
        int[] r5 = new int[1];     // Catch: Exception -> L12
        r3.eglGetConfigs(r4, null, 0, r5);     // Catch: Exception -> L12
        int r6 = r5[0];     // Catch: Exception -> L12
        EGLConfig[] r7 = new EGLConfig[r6];     // Catch: Exception -> L12
        r3.eglGetConfigs(r4, r7, r6, r5);     // Catch: Exception -> L12
        int[] r8 = new int[1];     // Catch: Exception -> L12
        int r9 = 0;
        int r10 = 0;
    L5:
        if (r9 >= r5[0]) goto L10;
        r3.eglGetConfigAttrib(r4, r7[r9], 12332, r8);     // Catch: Exception -> L12
        int r11 = r8[0];     // Catch: Exception -> L12
        if (r10 >= r11) goto L9;
        r10 = r11;
    L9:
        r9 = r9 + 1;     // Catch: Exception -> L12
        goto L5
    L10:
        r3.eglTerminate(r4);     // Catch: Exception -> L12
        return Math.max(r10, 2048);
    L18:
        return 2048;
    }

    public static RotateBitmapResult h(Bitmap r3, Context r4, Uri r5, boolean r6) {
        ExifInterface r7 = null;
        InputStream r8 = r4.getContentResolver().openInputStream(r5);     // Catch: Exception -> L13
        if (r8 == null) goto L8;
        ExifInterface r9 = new ExifInterface(r8);     // Catch: Exception -> L13
        r8.close();     // Catch: Exception -> L12
    L7:
        r7 = r9;
    L8:
        if (r7 == null) goto L11;
        return i(r3, r7, r6);
    L11:
        return new RotateBitmapResult(r3, 0, r6);
    }

    static RotateBitmapResult i(Bitmap r3, ExifInterface r4, boolean r5) {
        int r6 = r4.getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
        if (r6 != 3) goto L5;
        int r7 = 180;
    L13:
        return new RotateBitmapResult(r3, r7, r5);
    L5:
        if (r6 != 6) goto L7;
        r7 = 90;
        goto L13
    L7:
        if (r6 == 8) goto L9;
        r7 = 0;
        goto L13
    L9:
        r7 = 270;
        goto L13
    }
}
