package com.airbnb.lottie.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.provider.Settings;
import com.airbnb.lottie.L;
import com.airbnb.lottie.animation.content.TrimPathContent;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes2.dex */
public final class Utils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Matrix f23300a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f23301b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadLocal f23302c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal f23303d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ThreadLocal f23304e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f23305f = 0.0f;

    static {
        f23300a = new Matrix();
        f23301b = new AnonymousClass1();
        f23302c = new AnonymousClass2();
        f23303d = new AnonymousClass3();
        f23304e = new AnonymousClass4();
        f23305f = (float) (Math.sqrt(2.0d) / 2.0d);
    }

    public static void a(Path r10, float r11, float r12, float r13) {
        if (L.h() == false) goto L5;
        L.b("applyTrimPathIfNeeded");
    L5:
        PathMeasure r3 = (PathMeasure) f23301b.get();
        Path r4 = (Path) f23302c.get();
        Path r5 = (Path) f23303d.get();
        r3.setPath(r10, false);
        float r6 = r3.getLength();
        if (r11 != 1.0f) goto L14;
        if (r12 != 0.0f) goto L14;
        if (L.h() == false) goto L51;
        L.c("applyTrimPathIfNeeded");
        return;
    L51:
        return;
    L14:
        if (r6 < 1.0f) goto L48;
        if (Math.abs((r12 - r11) - 1.0f) < 0.01d) goto L48;
        float r14 = r11 * r6;
        float r15 = r12 * r6;
        float r16 = r13 * r6;
        float r7 = Math.min(r14, r15) + r16;
        float r17 = Math.max(r14, r15) + r16;
        if (r7 < r6) goto L24;
        if (r17 < r6) goto L24;
        r7 = MiscUtils.f(r7, r6);
        r17 = MiscUtils.f(r17, r6);
    L24:
        if (r7 >= 0.0f) goto L27;
        r7 = MiscUtils.f(r7, r6);
    L27:
        if (r17 >= 0.0f) goto L30;
        r17 = MiscUtils.f(r17, r6);
    L30:
        if (r7 != r17) goto L35;
        r10.reset();
        if (L.h() == false) goto L52;
        L.c("applyTrimPathIfNeeded");
        return;
    L52:
        return;
    L35:
        if (r7 < r17) goto L37;
        r7 = r7 - r6;
    L37:
        r4.reset();
        r3.getSegment(r7, r17, r4, true);
        if (r17 <= r6) goto L41;
        r5.reset();
        r3.getSegment(0.0f, r17 % r6, r5, true);
        r4.addPath(r5);
    L43:
        r10.set(r4);
        if (L.h() == false) goto L53;
        L.c("applyTrimPathIfNeeded");
        return;
    L53:
        return;
    L41:
        if (r7 >= 0.0f) goto L43;
        r5.reset();
        r3.getSegment(r7 + r6, r6, r5, true);
        r4.addPath(r5);
    L48:
        if (L.h() == false) goto L54;
        L.c("applyTrimPathIfNeeded");
        return;
    }

    public static void b(Path r3, TrimPathContent r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.l() == true) goto L9;
        float r5 = ((FloatKeyframeAnimation) r4.j()).r();
        float r6 = ((FloatKeyframeAnimation) r4.g()).r();
        a(r3, r5 / 100.0f, r6 / 100.0f, ((FloatKeyframeAnimation) r4.h()).r() / 360.0f);
        return;
    }

    public static void c(Closeable r3) {
        if (r3 != null) goto L9;
        return;
    L9:
        r3.close();     // Catch: Exception -> L8 RuntimeException -> L5
        return;
    L5:
        e = move-exception;
        throw e;
    }

    public static Path d(PointF r7, PointF r8, PointF r9, PointF r10) {
        Path r3 = new Path();
        r3.moveTo(r7.x, r7.y);
        if (r9 == null) goto L11;
        if (r10 == null) goto L11;
        if (r9.length() == 0.0f) goto L8;
    L9:
        float r4 = r7.x + r9.x;
        float r5 = r7.y + r9.y;
        float r6 = r8.x;
        float r11 = r6 + r10.x;
        float r12 = r8.y;
        r3.cubicTo(r4, r5, r11, r12 + r10.y, r6, r12);
        return r3;
    L8:
        if (r10.length() != 0.0f) goto L9;
    L11:
        r3.lineTo(r8.x, r8.y);
        return r3;
    }

    public static float e() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    public static float f(Context r3) {
        return Settings.Global.getFloat(r3.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    public static float g(Matrix r6) {
        float[] r3 = (float[]) f23304e.get();
        r3[0] = 0.0f;
        r3[1] = 0.0f;
        float r4 = f23305f;
        r3[2] = r4;
        r3[3] = r4;
        r6.mapPoints(r3);
        return (float) Math.hypot(r3[2] - r3[0], r3[3] - r3[1]);
    }

    public static boolean h(Matrix r6) {
        float[] r3 = (float[]) f23304e.get();
        r3[0] = 0.0f;
        r3[1] = 0.0f;
        r3[2] = 37394.73f;
        r3[3] = 39575.234f;
        r6.mapPoints(r3);
        if (r3[0] != r3[2]) goto L5;
    L8:
        return true;
    L5:
        if (r3[1] == r3[3]) goto L8;
        return false;
    }

    public static int i(float r3, float r4, float r5, float r6) {
        if (r3 == 0.0f) goto L5;
        int r7 = (int) (527 * r3);
    L7:
        if (r4 == 0.0f) goto L10;
        r7 = (int) ((r7 * 31) * r4);
    L10:
        if (r5 == 0.0f) goto L13;
        r7 = (int) ((r7 * 31) * r5);
    L13:
        if (r6 != 0.0f) goto L15;
        return r7;
    L15:
        return (int) ((r7 * 31) * r6);
    L5:
        r7 = 17;
        goto L7
    }

    public static boolean j(int r3, int r4, int r5, int r6, int r7, int r8) {
        if (r3 >= r6) goto L6;
        return false;
    L6:
        if (r3 <= r6) goto L8;
        return true;
    L8:
        if (r4 >= r7) goto L10;
        return false;
    L10:
        if (r4 <= r7) goto L12;
        return true;
    L12:
        if (r5 < r8) goto L14;
        return true;
    L14:
        return false;
    }

    public static boolean k(Throwable r3) {
        if ((r3 instanceof SocketException) == false) goto L5;
        return true;
    L5:
        if ((r3 instanceof ClosedChannelException) == false) goto L7;
        return true;
    L7:
        if ((r3 instanceof InterruptedIOException) == false) goto L9;
        return true;
    L9:
        if ((r3 instanceof ProtocolException) == false) goto L11;
        return true;
    L11:
        if ((r3 instanceof SSLException) == false) goto L13;
        return true;
    L13:
        if ((r3 instanceof UnknownHostException) == false) goto L15;
        return true;
    L15:
        if ((r3 instanceof UnknownServiceException) == true) goto L26;
        return false;
    L26:
        return true;
    }

    public static int l(int r3, int r4) {
        return (int) ((((r3 / 255.0f) * r4) / 255.0f) * 255.0f);
    }

    public static Bitmap m(Bitmap r3, int r4, int r5) {
        if (r3.getWidth() == r4) goto L5;
    L7:
        Bitmap r6 = Bitmap.createScaledBitmap(r3, r4, r5, true);
        r3.recycle();
        return r6;
    L5:
        if (r3.getHeight() != r5) goto L7;
        return r3;
    }

    public static void n(Canvas r3, RectF r4, Paint r5) {
        o(r3, r4, r5, 31);
    }

    public static void o(Canvas r3, RectF r4, Paint r5, int r6) {
        if (L.h() == false) goto L5;
        L.b("Utils#saveLayer");
    L5:
        r3.saveLayer(r4, r5);
        if (L.h() == false) goto L9;
        L.c("Utils#saveLayer");
        return;
    }
}
