package com.bumptech.glide.util;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.effect.x2;
import com.bumptech.glide.load.model.Model;
import com.bumptech.glide.request.BaseRequestOptions;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
public final class Util {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f25601a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char[] f25602b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile Handler f25603c;

    /* JADX INFO: renamed from: com.bumptech.glide.util.Util$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f25604a = null;

        static {
            int[] r3 = new int[Bitmap.Config.values().length];
            f25604a = r3;
            r3[Bitmap.Config.ALPHA_8.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            f25604a[Bitmap.Config.RGB_565.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L16:
            f25604a[Bitmap.Config.ARGB_4444.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L18:
            f25604a[x2.a().ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L20:
            f25604a[Bitmap.Config.ARGB_8888.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    static {
        f25601a = "0123456789abcdef".toCharArray();
        f25602b = new char[64];
    }

    public static void a() {
        if (s() == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("You must call this method on a background thread");
    }

    public static void b() {
        if (t() == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("You must call this method on the main thread");
    }

    public static boolean c(BaseRequestOptions r3, BaseRequestOptions r4) {
        if (r3 != null) goto L9;
        if (r4 != null) goto L6;
        return true;
    L6:
        return false;
    L9:
        return r3.S(r4);
    }

    public static boolean d(Object r3, Object r4) {
        if (r3 != null) goto L9;
        if (r4 != null) goto L6;
        return true;
    L6:
        return false;
    L9:
        if ((r3 instanceof Model) == false) goto L13;
        return ((Model) r3).a(r4);
    L13:
        return r3.equals(r4);
    }

    public static boolean e(Object r3, Object r4) {
        if (r3 != null) goto L9;
        if (r4 != null) goto L6;
        return true;
    L6:
        return false;
    L9:
        return r3.equals(r4);
    }

    private static String f(byte[] r5, char[] r6) {
        int r3 = 0;
    L4:
        if (r3 >= r5.length) goto L7;
        byte r4 = r5[r3];
        int r7 = r4 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r8 = r3 * 2;
        char[] r9 = f25601a;
        r6[r8] = r9[r7 >>> 4];
        r6[r8 + 1] = r9[r4 & 15];
        r3 = r3 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static Queue g(int r3) {
        return new ArrayDeque(r3);
    }

    public static int h(int r3, int r4, Bitmap.Config r5) {
        return (r3 * r4) * j(r5);
    }

    public static int i(Bitmap r3) {
        if (r3.isRecycled() == true) goto L9;
        return r3.getAllocationByteCount();
    L7:
        return r3.getHeight() * r3.getRowBytes();
    L9:
        throw new IllegalStateException("Cannot obtain size for recycled Bitmap: " + r3 + "[" + r3.getWidth() + "x" + r3.getHeight() + "] " + r3.getConfig());
    }

    public static int j(Bitmap.Config r3) {
        if (r3 != null) goto L4;
        r3 = Bitmap.Config.ARGB_8888;
    L4:
        int r4 = AnonymousClass1.f25604a[r3.ordinal()];
        int r5 = 1;
        if (r4 == 1) goto L15;
        r5 = 2;
        if (r4 == 2) goto L15;
        if (r4 == 3) goto L15;
        if (r4 == 4) goto L13;
        return 4;
    L13:
        return 8;
    L15:
        return r5;
    }

    public static List k(Collection r3) {
        ArrayList r4 = new ArrayList(r3.size());
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        Object r6 = r5.next();
        if (r6 == null) goto L4;
        r4.add(r6);
        goto L4
    L8:
        return r4;
    }

    private static Handler l() {
        if (f25603c != null) goto L16;
        monitor-enter(Util.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f25603c != null) goto L11;
        f25603c = new Handler(Looper.getMainLooper());     // Catch: Throwable -> L9
    L11:
        monitor-exit(Util.class);     // Catch: Throwable -> L9
    L16:
        return f25603c;
    }

    public static int m(float r3) {
        return n(r3, 17);
    }

    public static int n(float r3, int r4) {
        return p(Float.floatToIntBits(r3), r4);
    }

    public static int o(int r3) {
        return p(r3, 17);
    }

    public static int p(int r3, int r4) {
        return (r4 * 31) + r3;
    }

    public static int q(Object r3, int r4) {
        if (r3 != null) goto L4;
        int r5 = 0;
    L6:
        return p(r5, r4);
    L4:
        r5 = r3.hashCode();
        goto L6
    }

    public static int r(boolean r3, int r4) {
        return p(r3 ? 1 : 0, r4);
    }

    public static boolean s() {
        return !t();
    }

    public static boolean t() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean u(int r3) {
        if (r3 <= 0) goto L4;
        return true;
    L4:
        if (r3 == Integer.MIN_VALUE) goto L10;
        return false;
    L10:
        return true;
    }

    public static boolean v(int r3, int r4) {
        if (u(r3) == true) goto L5;
        return false;
    L5:
        if (u(r4) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static void w(Runnable r3) {
        l().post(r3);
    }

    public static void x(Runnable r3) {
        l().removeCallbacks(r3);
    }

    public static String y(byte[] r3) {
        char[] r4 = f25602b;
        monitor-enter(r4);
        String r5 = f(r3, r4);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }
}
