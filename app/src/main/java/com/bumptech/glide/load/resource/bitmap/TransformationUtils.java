package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.util.Log;
import androidx.media3.effect.x2;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Preconditions;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public final class TransformationUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Paint f25223a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Paint f25224b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Paint f25225c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f25226d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Lock f25227e = null;

    private interface DrawRoundedCornerFn {
        void a(Canvas r3, Paint r4, RectF r5);
    }

    private static final class NoLock implements Lock {
        NoLock() {
        }

        @Override // java.util.concurrent.locks.Lock
        public void lock() {
        }

        @Override // java.util.concurrent.locks.Lock
        public void lockInterruptibly() {
        }

        @Override // java.util.concurrent.locks.Lock
        public Condition newCondition() {
            throw new UnsupportedOperationException("Should not be called");
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock() {
            return true;
        }

        @Override // java.util.concurrent.locks.Lock
        public void unlock() {
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock(long r3, TimeUnit r4) {
            return true;
        }
    }

    static {
        f25223a = new Paint(6);
        f25224b = new Paint(7);
        HashSet r3 = new HashSet(Arrays.asList(new String[]{"XT1085", "XT1092", "XT1093", "XT1094", "XT1095", "XT1096", "XT1097", "XT1098", "XT1031", "XT1028", "XT937C", "XT1032", "XT1008", "XT1033", "XT1035", "XT1034", "XT939G", "XT1039", "XT1040", "XT1042", "XT1045", "XT1063", "XT1064", "XT1068", "XT1069", "XT1072", "XT1077", "XT1078", "XT1079"}));
        f25226d = r3;
        if (r3.contains(Build.MODEL) == false) goto L5;
        Lock r4 = new ReentrantLock();
    L6:
        f25227e = r4;
        Paint r5 = new Paint(7);
        f25225c = r5;
        r5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        return;
    L5:
        r4 = new NoLock();
        goto L6
    }

    private static void a(Bitmap r3, Bitmap r4, Matrix r5) {
        Lock r6 = f25227e;
        r6.lock();
        Canvas r7 = new Canvas(r4);     // Catch: Throwable -> L6
        r7.drawBitmap(r3, r5, f25223a);     // Catch: Throwable -> L6
        e(r7);     // Catch: Throwable -> L6
        r6.unlock();
        return;
    L6:
        th = move-exception;
        f25227e.unlock();
        throw th;
    }

    public static Bitmap b(BitmapPool r7, Bitmap r8, int r9, int r10) {
        if (r8.getWidth() == r9) goto L5;
    L7:
        Matrix r3 = new Matrix();
        float r4 = 0.0f;
        if ((r8.getWidth() * r10) <= (r8.getHeight() * r9)) goto L10;
        float r5 = r10 / r8.getHeight();
        r4 = (r9 - (r8.getWidth() * r5)) * 0.5f;
        float r6 = 0.0f;
    L11:
        r3.setScale(r5, r5);
        r3.postTranslate((int) (r4 + 0.5f), (int) (r6 + 0.5f));
        Bitmap r11 = r7.d(r9, r10, k(r8));
        s(r8, r11);
        a(r8, r11, r3);
        return r11;
    L10:
        r5 = r9 / r8.getWidth();
        r6 = (r10 - (r8.getHeight() * r5)) * 0.5f;
        goto L11
    L5:
        if (r8.getHeight() != r10) goto L7;
        return r8;
    }

    public static Bitmap c(BitmapPool r3, Bitmap r4, int r5, int r6) {
        if (r4.getWidth() > r5) goto L11;
        if (r4.getHeight() > r6) goto L11;
        if (Log.isLoggable("TransformationUtils", 2) == false) goto L9;
        Log.v("TransformationUtils", "requested target size larger or equal to input, returning input");
    L9:
        return r4;
    L11:
        if (Log.isLoggable("TransformationUtils", 2) == false) goto L14;
        Log.v("TransformationUtils", "requested target size too big for input, fit centering instead");
    L14:
        return f(r3, r4, r5, r6);
    }

    public static Bitmap d(BitmapPool r6, Bitmap r7, int r8, int r9) {
        int r10 = Math.min(r8, r9);
        float r11 = r10;
        float r3 = r11 / 2.0f;
        float r4 = r7.getWidth();
        float r5 = r7.getHeight();
        float r12 = Math.max(r11 / r4, r11 / r5);
        float r13 = r4 * r12;
        float r14 = r12 * r5;
        float r15 = (r11 - r13) / 2.0f;
        float r16 = (r11 - r14) / 2.0f;
        RectF r17 = new RectF(r15, r16, r13 + r15, r14 + r16);
        Bitmap r18 = g(r6, r7);
        Bitmap r19 = r6.d(r10, r10, h(r7));
        r19.setHasAlpha(true);
        Lock r20 = f25227e;
        r20.lock();
        Canvas r21 = new Canvas(r19);     // Catch: Throwable -> L8
        r21.drawCircle(r3, r3, r3, f25224b);     // Catch: Throwable -> L8
        r21.drawBitmap(r18, null, r17, f25225c);     // Catch: Throwable -> L8
        e(r21);     // Catch: Throwable -> L8
        r20.unlock();
        if (r18.equals(r7) == true) goto L7;
        r6.c(r18);
    L7:
        return r19;
    L8:
        th = move-exception;
        f25227e.unlock();
        throw th;
    }

    private static void e(Canvas r3) {
        r3.setBitmap(null);
    }

    public static Bitmap f(BitmapPool r6, Bitmap r7, int r8, int r9) {
        if (r7.getWidth() == r8) goto L5;
    L10:
        float r3 = Math.min(r8 / r7.getWidth(), r9 / r7.getHeight());
        int r4 = Math.round(r7.getWidth() * r3);
        int r5 = Math.round(r7.getHeight() * r3);
        if (r7.getWidth() == r4) goto L13;
    L18:
        Bitmap r10 = r6.d((int) (r7.getWidth() * r3), (int) (r7.getHeight() * r3), k(r7));
        s(r7, r10);
        if (Log.isLoggable("TransformationUtils", 2) == false) goto L21;
        Log.v("TransformationUtils", "request: " + r8 + "x" + r9);
        Log.v("TransformationUtils", "toFit:   " + r7.getWidth() + "x" + r7.getHeight());
        Log.v("TransformationUtils", "toReuse: " + r10.getWidth() + "x" + r10.getHeight());
        StringBuilder r11 = new StringBuilder();
        r11.append("minPct:   ");
        r11.append(r3);
        Log.v("TransformationUtils", r11.toString());
    L21:
        Matrix r12 = new Matrix();
        r12.setScale(r3, r3);
        a(r7, r10, r12);
        return r10;
    L13:
        if (r7.getHeight() != r5) goto L18;
        if (Log.isLoggable("TransformationUtils", 2) == false) goto L17;
        Log.v("TransformationUtils", "adjusted target size matches input, returning input");
    L17:
        return r7;
    L5:
        if (r7.getHeight() != r9) goto L10;
        if (Log.isLoggable("TransformationUtils", 2) == false) goto L17;
        Log.v("TransformationUtils", "requested target size matches input, returning input");
        return r7;
    }

    private static Bitmap g(BitmapPool r3, Bitmap r4) {
        Bitmap.Config r5 = h(r4);
        if (r5.equals(r4.getConfig()) == false) goto L5;
        return r4;
    L5:
        Bitmap r6 = r3.d(r4.getWidth(), r4.getHeight(), r5);
        new Canvas(r6).drawBitmap(r4, 0.0f, 0.0f, null);
        return r6;
    }

    private static Bitmap.Config h(Bitmap r3) {
        if (Build.VERSION.SDK_INT < 26) goto L9;
        if (x2.a().equals(r3.getConfig()) == false) goto L9;
        return x2.a();
    L9:
        return Bitmap.Config.ARGB_8888;
    }

    public static Lock i() {
        return f25227e;
    }

    public static int j(int r3) {
        switch(r3) {
            case 3: goto L9;
            case 4: goto L9;
            case 5: goto L7;
            case 6: goto L7;
            case 7: goto L5;
            case 8: goto L5;
            default: goto L3;
        };
    L3:
        return 0;
    L5:
        return 270;
    L7:
        return 90;
    L9:
        return 180;
    }

    private static Bitmap.Config k(Bitmap r3) {
        if (r3.getConfig() == null) goto L7;
        return r3.getConfig();
    L7:
        return Bitmap.Config.ARGB_8888;
    }

    static void l(int r5, Matrix r6) {
        switch(r5) {
            case 2: goto L17;
            case 3: goto L15;
            case 4: goto L13;
            case 5: goto L11;
            case 6: goto L9;
            case 7: goto L7;
            case 8: goto L5;
            default: goto L4;
        };
    L4:
        return;
    L5:
        r6.setRotate(-90.0f);
        return;
    L7:
        r6.setRotate(-90.0f);
        r6.postScale(-1.0f, 1.0f);
        return;
    L9:
        r6.setRotate(90.0f);
        return;
    L11:
        r6.setRotate(90.0f);
        r6.postScale(-1.0f, 1.0f);
        return;
    L13:
        r6.setRotate(180.0f);
        r6.postScale(-1.0f, 1.0f);
        return;
    L15:
        r6.setRotate(180.0f);
        return;
    L17:
        r6.setScale(-1.0f, 1.0f);
    }

    public static boolean m(int r3) {
        switch(r3) {
            case 2: goto L5;
            case 3: goto L5;
            case 4: goto L5;
            case 5: goto L5;
            case 6: goto L5;
            case 7: goto L5;
            case 8: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        return true;
    }

    public static Bitmap n(Bitmap r8, int r9) {
        if (r9 == 0) goto L15;
        Matrix r6 = new Matrix();     // Catch: Exception -> L9
        r6.setRotate(r9);     // Catch: Exception -> L9
        Bitmap r3 = r8;
        return Bitmap.createBitmap(r3, 0, 0, r8.getWidth(), r8.getHeight(), r6, true);
    L7:
        e = e;
    L8:
        Exception r10 = e;
        if (Log.isLoggable("TransformationUtils", 6) == false) goto L20;
        Log.e("TransformationUtils", "Exception when trying to orient image", r10);
        return r3;
    L20:
        return r3;
    L9:
        e = e;
        r3 = r8;
        goto L8
    L15:
        return r8;
    }

    public static Bitmap o(BitmapPool r4, Bitmap r5, int r6) {
        if (m(r6) == true) goto L5;
        return r5;
    L5:
        Matrix r3 = new Matrix();
        l(r6, r3);
        RectF r7 = new RectF(0.0f, 0.0f, r5.getWidth(), r5.getHeight());
        r3.mapRect(r7);
        Bitmap r8 = r4.d(Math.round(r7.width()), Math.round(r7.height()), k(r5));
        r3.postTranslate(-r7.left, -r7.top);
        r8.setHasAlpha(r5.hasAlpha());
        a(r5, r8, r3);
        return r8;
    }

    public static Bitmap p(BitmapPool r3, Bitmap r4, final float r5, final float r6, final float r7, final float r8) {
        return r(r3, r4, new AnonymousClass2(r5, r6, r7, r8));
    }

    public static Bitmap q(BitmapPool r3, Bitmap r4, final int r5) {
        if (r5 <= 0) goto L4;
        boolean r6 = true;
    L5:
        Preconditions.a(r6, "roundingRadius must be greater than 0.");
        return r(r3, r4, new AnonymousClass1(r5));
    L4:
        r6 = false;
        goto L5
    }

    private static Bitmap r(BitmapPool r8, Bitmap r9, DrawRoundedCornerFn r10) {
        Bitmap.Config r3 = h(r9);
        Bitmap r4 = g(r8, r9);
        Bitmap r5 = r8.d(r4.getWidth(), r4.getHeight(), r3);
        r5.setHasAlpha(true);
        Shader.TileMode r6 = Shader.TileMode.CLAMP;
        BitmapShader r7 = new BitmapShader(r4, r6, r6);
        Paint r11 = new Paint();
        r11.setAntiAlias(true);
        r11.setShader(r7);
        RectF r12 = new RectF(0.0f, 0.0f, r5.getWidth(), r5.getHeight());
        Lock r13 = f25227e;
        r13.lock();
        Canvas r14 = new Canvas(r5);     // Catch: Throwable -> L8
        r14.drawColor(0, PorterDuff.Mode.CLEAR);     // Catch: Throwable -> L8
        r10.a(r14, r11, r12);     // Catch: Throwable -> L8
        e(r14);     // Catch: Throwable -> L8
        r13.unlock();
        if (r4.equals(r9) == true) goto L7;
        r8.c(r4);
    L7:
        return r5;
    L8:
        th = move-exception;
        f25227e.unlock();
        throw th;
    }

    public static void s(Bitmap r3, Bitmap r4) {
        r4.setHasAlpha(r3.hasAlpha());
    }
}
