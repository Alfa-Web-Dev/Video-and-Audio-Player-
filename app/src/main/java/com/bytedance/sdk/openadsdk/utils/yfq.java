package com.bytedance.sdk.openadsdk.utils;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Picture;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.u1;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class yfq {
    private static Boolean cd = null;
    private static ViewConfiguration dvi = null;
    private static int jdl = -1;
    private static int lej = -1;
    private static float mug = 0.0f;
    private static int nf = -1;
    private static int nih = 0;
    private static int no = -1;
    private static int oe = 0;
    private static float qam = -1.0f;
    private static final Point qgq = null;
    private static final Object qi = null;
    private static boolean rmk = false;
    private static float sh = -1.0f;
    private static int wc = -1;
    private static int xi;

    static {
        qgq = new Point();
        xi = -1;
        nih = -1;
        oe = -1;
        mug = -1.0f;
        qi = new Object();
        rmk = true;
    }

    public static boolean bb(Context r3) {
        return r3.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    public static int cd(Context r3) {
        return nf(r3).x;
    }

    public static int dvi(Context r3) {
        qam(r3);
        return nf;
    }

    public static int jdl(Context r3) {
        qam(r3);
        return lej(r3, jdl);
    }

    private static boolean lej() {
        if (qam >= 0.0f) goto L5;
        return true;
    L5:
        if (nf >= 0) goto L7;
        return true;
    L7:
        if (sh >= 0.0f) goto L9;
        return true;
    L9:
        if (jdl >= 0) goto L11;
        return true;
    L11:
        if (wc < 0) goto L20;
        return false;
    L20:
        return true;
    }

    public static int mug(Context r3) {
        return nf(r3).y;
    }

    static /* synthetic */ void nf(com.bytedance.sdk.openadsdk.core.model.as r3, String r4, String r5, Bitmap r6, String r7, long r8) {
        lej(r3, r4, r5, r6, r7, r8);
    }

    public static float nih(Context r3) {
        qam(r3);
        return sh;
    }

    public static int no(Context r3) {
        if (r3 != null) goto L4;
        com.bytedance.sdk.openadsdk.core.xp.qam();
    L4:
        if (r3 != null) goto L8;
        return no;
    L8:
        if (r3.getResources() == null) goto L13;
        if (r3.getResources().getConfiguration() == null) goto L13;
        no = r3.getResources().getConfiguration().smallestScreenWidthDp;
    L13:
        return no;
    }

    public static int oe(Context r3) {
        qam(r3);
        return lej;
    }

    private static boolean qam(int r3) {
        if (r3 != 0) goto L4;
        return true;
    L4:
        if (r3 != 8) goto L6;
        return true;
    L6:
        if (r3 == 4) goto L13;
        return false;
    L13:
        return true;
    }

    public static int qgq(Context r3) {
        qam(r3);
        return lej(r3, wc);
    }

    public static boolean qi(Context r5) {
        Class<?> r6 = r5.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");     // Catch: Exception -> L5 NoSuchMethodException -> L7 ClassNotFoundException -> L9
        return ((Boolean) r6.getMethod("hasNotchInScreen", null).invoke(r6, null)).booleanValue();
    L9:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "bscYgQqweg==", "U+8+uwyoas+hXv9IjQalIQ==", 817);
        return false;
    L7:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "bscYgQqweg==", "U+8+uwyoas+hXv9IjQalIQ==", 818);
        return false;
    L5:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "bscYgQqweg==", "U+8+uwyoas+hXv9IjQalIQ==", 819);
        return false;
    }

    public static boolean qz(Context r5) {
        Resources r6 = r5.getResources();     // Catch: Exception -> L6
        int r3 = r6.getIdentifier("config_mainBuiltInDisplayCutout", TypedValues.Custom.S_STRING, "android");     // Catch: Exception -> L6
        if (r3 <= 0) goto L8;
        String r7 = r6.getString(r3);     // Catch: Exception -> L6
    L9:
        if (r7 == null) goto L14;
        if (TextUtils.isEmpty(r7) == true) goto L14;
        return true;
    L14:
        return false;
    L8:
        r7 = null;
    L6:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "bscYgQqweg==", "U+8+sQqvecuBU/RImB61PHr6HpQOr3zJhw==", 866);
        return false;
    }

    public static boolean rmk(Context r5) {
        Class<?> r6 = r5.getClassLoader().loadClass("android.util.FtFeature");     // Catch: Exception -> L5 NoSuchMethodException -> L7 ClassNotFoundException -> L9
        return ((Boolean) r6.getMethod("isFeatureSupport", new Class[]{Integer.TYPE}).invoke(r6, new Object[]{32})).booleanValue();
    L9:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "bscYgQqweg==", "U+8+uwyoas+hXuFUmh4=", 839);
        return false;
    L7:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "bscYgQqweg==", "U+8+uwyoas+hXuFUmh4=", 840);
        return false;
    L5:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "bscYgQqweg==", "U+8+uwyoas+hXuFUmh4=", 841);
        return false;
    }

    public static int sh(Context r3) {
        qam(r3);
        return jdl;
    }

    private static void vpf(Context r4) {
        if (xi > 0) goto L5;
    L7:
        if (r4 == null) goto L14;
    L9:
        Display r5 = ((WindowManager) r4.getSystemService("window")).getDefaultDisplay();     // Catch: Throwable -> L11
        Point r3 = new Point();     // Catch: Throwable -> L11
        r5.getRealSize(r3);     // Catch: Throwable -> L11
        xi = r3.x;     // Catch: Throwable -> L11
        nih = r3.y;     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "bscYgQqweg==", "UuAkgTG5aMuzQ81Y", 199);
        return;
    L14:
        r4 = com.bytedance.sdk.openadsdk.core.xp.qam();     // Catch: Throwable -> L11
        goto L9
    L5:
        if (nih <= 0) goto L7;
    }

    public static int wc(Context r3) {
        qam(r3);
        return wc;
    }

    public static float xi(Context r3) {
        qam(r3, true);
        return qam;
    }

    public static boolean xp(Context r3) {
        String r4 = Build.MODEL;
        if (r4.equals("IN2010") == false) goto L5;
        return true;
    L5:
        if (r4.equals("IN2020") == false) goto L7;
        return true;
    L7:
        if (r4.equals("KB2000") == false) goto L9;
        return true;
    L9:
        if (r4.startsWith("ONEPLUS") == true) goto L17;
        return false;
    L17:
        return true;
    }

    public static int lej(Context r3, float r4) {
        qam(r3, true);
        float r5 = xi(r3);
        if (r5 > 0.0f) goto L6;
        r5 = 1.0f;
    L6:
        return (int) ((r4 / r5) + 0.5f);
    }

    public static int nf(Context r3, float r4) {
        if (r4 != 0.0f) goto L7;
        return 0;
    L7:
        return Float.valueOf(qam(r3, r4, true)).intValue();
    }

    public static void qam(Context r3) {
        qam(r3, false);
    }

    public static void jdl(View r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        final WeakReference r4 = new WeakReference(r3);
        ObjectAnimator r5 = ObjectAnimator.ofFloat(r3, "alpha", new float[]{1.0f, 0.0f});
        r5.addListener(new AnonymousClass1(r4));
        r5.setDuration(800);
        r5.start();
    }

    public static Point nf(Context r3) {
        if (r3 != null) goto L4;
        r3 = com.bytedance.sdk.openadsdk.core.xp.qam();
    L4:
        vpf(r3);
        int r4 = xi;
        if (r4 <= 0) goto L9;
        int r5 = nih;
        if (r5 <= 0) goto L9;
        qgq.set(r4, r5);
    L9:
        Point r6 = qgq;
        if (r6.x > 0) goto L12;
    L15:
        DisplayMetrics r7 = r3.getResources().getDisplayMetrics();
        r6.set(r7.widthPixels, r7.heightPixels);
        return r6;
    L12:
        if (r6.y <= 0) goto L15;
        return r6;
    }

    public static void qam(Context r3, boolean r4) {
        if (r3 != null) goto L4;
        Context r5 = com.bytedance.sdk.openadsdk.core.xp.qam();
    L5:
        if (r5 != null) goto L8;
        return;
    L8:
        if (lej() == true) goto L10;
        if (r4 == true) goto L10;
    L13:
        if (r3 != null) goto L15;
        return;
    L15:
        if (r3.getResources() != null) goto L17;
        return;
    L17:
        if (r3.getResources().getConfiguration() == null) goto L30;
        Configuration r6 = r3.getResources().getConfiguration();
        if (r6.orientation != 1) goto L23;
        int r7 = jdl;
        int r8 = wc;
        if (r7 <= r8) goto L26;
        jdl = r8;
        wc = r7;
    L26:
        no = r6.smallestScreenWidthDp;
        return;
    L23:
        int r9 = jdl;
        int r10 = wc;
        if (r9 >= r10) goto L26;
        jdl = r10;
        wc = r9;
        goto L26
    L30:
        return;
    L10:
        DisplayMetrics r11 = r5.getResources().getDisplayMetrics();
        qam = r11.density;
        nf = r11.densityDpi;
        sh = r11.scaledDensity;
        jdl = r11.widthPixels;
        wc = r11.heightPixels;
        DisplayMetrics r12 = Resources.getSystem().getDisplayMetrics();
        if (r12 == null) goto L13;
        lej = r12.densityDpi;
        goto L13
    L4:
        r5 = r3;
        goto L5
    }

    public static boolean sh(View r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.getVisibility() != 0) goto L9;
        return true;
    L9:
        return false;
    }

    public static void wc(View r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        qam(r3, 0);
        ObjectAnimator r4 = ObjectAnimator.ofFloat(r3, "alpha", new float[]{0.0f, 1.0f});
        r4.addListener(new AnonymousClass2());
        r4.setDuration(300);
        r4.start();
    }

    public static int[] lej(Context r3) {
        Point r4 = nf(r3);
        return new int[]{r4.x, r4.y};
    }

    public static boolean sh(Activity r8) {
        if (cd != null) goto L47;
        Object r3 = qi;
        monitor-enter(r3);
    L20:
        th = move-exception;
        throw th;
    L7:
        if (cd != null) goto L42;
        String r4 = com.bytedance.sdk.openadsdk.sks.jdl.qam("cutout_devices", "");     // Catch: Throwable -> L20
        String r5 = Build.MODEL;     // Catch: Throwable -> L20
        boolean r6 = false;
        if (TextUtils.isEmpty(r4) == true) goto L27;
        if (TextUtils.isEmpty(r5) == true) goto L27;
        JSONArray r7 = new JSONArray(r4);     // Catch: Throwable -> L20 Exception -> L22
        int r9 = 0;
    L14:
        if (r9 >= r7.length()) goto L27;
        if (r5.equals(r7.getString(r9)) == true) goto L17;
        r9 = r9 + 1;     // Catch: Throwable -> L20
        goto L14
    L17:
        cd = Boolean.TRUE;     // Catch: Throwable -> L20 Exception -> L22
        monitor-exit(r3);     // Catch: Throwable -> L20
        return true;
    L22:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "bscYgQqweg==", "U+8+uwyoas+zScVYiR8=", 718);     // Catch: Throwable -> L20
        com.bytedance.sdk.component.utils.vpf.lej("UIUtils", e.getMessage());     // Catch: Throwable -> L20
    L27:
        if (jdl(r8) == false) goto L29;
    L40:
        r6 = true;
    L41:
        cd = Boolean.valueOf(r6);     // Catch: Throwable -> L20
        goto L42
    L29:
        if (qam("ro.miui.notch", r8) == 1) goto L40;
        if (qi(r8) == true) goto L40;
        if (bb(r8) == true) goto L40;
        if (rmk(r8) == true) goto L40;
        if (xp(r8) == true) goto L40;
        if (qz(r8) == false) goto L41;
    L42:
        monitor-exit(r3);     // Catch: Throwable -> L20
    L47:
        return cd.booleanValue();
    }

    @Nullable
    public static int[] lej(View r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        return new int[]{r3.getWidth(), r3.getHeight()};
    }

    public static void no(View r3) {
        if (r3 == null) goto L9;
        ViewParent r4 = r3.getParent();
        if ((r4 instanceof ViewGroup) == false) goto L8;
        ((ViewGroup) r4).removeView(r3);
        return;
    L8:
        return;
    }

    public static boolean jdl(Activity r5) {
        if (Build.VERSION.SDK_INT >= 28) goto L16;
    L15:
        return false;
    L16:
        WindowInsets r6 = r5.getWindow().getDecorView().getRootWindowInsets();     // Catch: Exception -> L8
        if (r6 == null) goto L10;
        DisplayCutout r7 = u1.a(r6);     // Catch: Exception -> L8
        rmk = false;     // Catch: Exception -> L8
    L11:
        if (r7 == null) goto L15;
        return true;
    L10:
        r7 = null;
    L8:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "bscYgQqweg==", "Uv0MmweuZs6Eev9cnz+vPFjm", 758);
        com.bytedance.sdk.component.utils.vpf.lej("UIUtils", e.getMessage());
        goto L15
    }

    public static void lej(Activity r4) {
        if (r4 != null) goto L9;
        return;
    L9:
        r4.getWindow().getDecorView().setSystemUiVisibility(1792);     // Catch: Exception -> L6
        r4.getWindow().clearFlags(1792);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "bscYgQqweg==", "SOYigjCletOFR+J0", 688);
    }

    public static int[] nf(View r3) {
        if (r3 == null) goto L5;
        int[] r4 = new int[2];
        r3.getLocationOnScreen(r4);
        return r4;
    L5:
        return null;
    }

    public static void nf(Activity r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.isFinishing() == true) goto L14;
        r4.getWindow().getDecorView().setSystemUiVisibility(3846);     // Catch: Exception -> L8
        r4.getWindow().addFlags(1792);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "bscYgQqweg==", "U+cpkCGzfdOPR+J0oRSuPQ==", 668);
        com.bytedance.sdk.component.utils.vpf.lej("UIUtils", e.getMessage());
        return;
    }

    private static void lej(final com.bytedance.sdk.openadsdk.core.model.as r6, String r7, String r8, final Bitmap r9, final String r10, final long r11) {
        if (r9 == null) goto L17;
    L12:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "bscYgQqweg==", "WOYolgiMZcaZS9VRiSK0KU/7PqUGrmrCjl7WWok=", 1047);
        com.bytedance.sdk.component.utils.vpf.lej("UIUtils", "(Developers can ignore this detection exception)checkWebViewIsTransparent->throwable ex>>>".concat(String.valueOf(th)));
        return;
    L4:
        if (r9.getWidth() > 0) goto L6;
        return;
    L6:
        if (r9.getHeight() > 0) goto L8;
        return;
    L8:
        if (r9.isRecycled() == true) goto L20;
        com.bytedance.sdk.openadsdk.sh.lej.qam(System.currentTimeMillis(), r6, r7, r8, new AnonymousClass4(r9, r10, r11, r6));     // Catch: Throwable -> L12
        return;
    L20:
        return;
    }

    public static boolean nf() {
        if (rmk == true) goto L5;
        return false;
    L5:
        if (Build.VERSION.SDK_INT < 28) goto L10;
        return true;
    L10:
        return false;
    }

    private static Bitmap nf(com.bytedance.sdk.component.nih.qgq r5) {
        if (r5 != null) goto L10;
        return null;
    L10:
        Bitmap r3 = Bitmap.createBitmap(r5.getWidth(), r5.getHeight(), Bitmap.Config.RGB_565);     // Catch: Throwable -> L7
        r5.draw(new Canvas(r3));     // Catch: Throwable -> L7
        return r3;
    L7:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "bscYgQqweg==", "WO89gRaubPSDWNJYghevOmnrLpoRuA==", 1063);
        return null;
    }

    public static float qam(Context r3, float r4) {
        qam(r3);
        return r4 * nih(r3);
    }

    private static ArrayList<Integer> nf(Bitmap r10) {
        if (r10 != null) goto L14;
        return null;
    L14:
        int r5 = r10.getWidth();     // Catch: Throwable -> L9
        int r9 = r10.getHeight();     // Catch: Throwable -> L9
        int r3 = r5 * r9;     // Catch: Throwable -> L9
        int[] r4 = new int[r3];     // Catch: Throwable -> L9
        r10.getPixels(r4, 0, r5, 0, 0, r5, r9);     // Catch: Throwable -> L9
        ArrayList<Integer> r11 = new ArrayList();     // Catch: Throwable -> L9
        int r6 = 0;
    L6:
        if (r6 >= r3) goto L11;
        int r7 = r4[r6];     // Catch: Throwable -> L9
        r11.add(Integer.valueOf(Color.rgb((16711680 & r7) >> 16, (65280 & r7) >> 8, r7 & 255)));     // Catch: Throwable -> L9
        r6 = r6 + 1;
        goto L6
    L11:
        return r11;
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "bscYgQqweg==", "XOs5pQq/fdKST+dUlBSs", 1134);
        return null;
    }

    public static float qam(Context r3, float r4, boolean r5) {
        qam(r3);
        float r6 = r4 * xi(r3);
        if (r5 == false) goto L5;
        float r7 = 0.5f;
    L7:
        return r6 + r7;
    L5:
        r7 = 0.0f;
        goto L7
    }

    public static boolean qam(Activity r5) {
        if (r5 != null) goto L20;
    L19:
        return false;
    L20:
    L15:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "bscYgQqweg==", "SOYigA+4XNSFZtZPixSTK0nrKJshs3zJhEPZWq4euA==", 279);
        goto L19
    L5:
        if (r5.getResources() == null) goto L19;
        Configuration r6 = r5.getResources().getConfiguration();     // Catch: Throwable -> L15
        if (Build.VERSION.SDK_INT < 36) goto L17;
        if (r6 == null) goto L17;
        if (r6.smallestScreenWidthDp < 600) goto L17;
        return true;
    L17:
        return false;
    }

    @Nullable
    public static int[] qam(View r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.getVisibility() != 0) goto L9;
        int[] r4 = new int[2];
        r3.getLocationOnScreen(r4);
        return r4;
    L9:
        return null;
    }

    public static void nf(View r3, final float r4) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r4 > 0.0f) goto L7;
        return;
    L7:
        r3.setOutlineProvider(new AnonymousClass5(r4));
        r3.setClipToOutline(true);
    }

    public static void qam(View r3, int r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.getVisibility() != r4) goto L6;
        return;
    L6:
        if (qam(r4) == false) goto L12;
        r3.setVisibility(r4);
        return;
    }

    public static void qam(TextView r3, CharSequence r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r4) == true) goto L9;
        r3.setText(r4);
        return;
    }

    public static void qam(View r8, int r9, int r10, int r11, int r12) {
        if (r8 == null) goto L12;
        ViewGroup.LayoutParams r3 = r8.getLayoutParams();
        if (r3 != null) goto L8;
        return;
    L8:
        if ((r3 instanceof ViewGroup.MarginLayoutParams) == false) goto L11;
        qam(r8, (ViewGroup.MarginLayoutParams) r3, r9, r10, r11, r12);
        return;
    L11:
        return;
    }

    private static void qam(View r3, ViewGroup.MarginLayoutParams r4, int r5, int r6, int r7, int r8) {
        if (r3 == null) goto L24;
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.leftMargin != r5) goto L14;
        if (r4.topMargin != r6) goto L14;
        if (r4.rightMargin != r7) goto L14;
        if (r4.bottomMargin != r8) goto L14;
        return;
    L14:
        if (r5 == (-3)) goto L16;
        r4.leftMargin = r5;
    L16:
        if (r6 == (-3)) goto L18;
        r4.topMargin = r6;
    L18:
        if (r7 == (-3)) goto L20;
        r4.rightMargin = r7;
    L20:
        if (r8 == (-3)) goto L22;
        r4.bottomMargin = r8;
    L22:
        r3.setLayoutParams(r4);
        return;
    }

    private static Bitmap qam(WebView r5) {
        Bitmap r3 = null;
        Picture r6 = r5.capturePicture();     // Catch: Throwable -> L5
        r3 = Bitmap.createBitmap(r6.getWidth(), r6.getHeight(), Bitmap.Config.ARGB_8888);     // Catch: Throwable -> L5
        r6.draw(new Canvas(r3));     // Catch: Throwable -> L5
        return r3;
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "bscYgQqweg==", "WO89gRaubPCFSOFUiQY=", 563);
        com.bytedance.sdk.component.utils.vpf.lej("UIUtils", th.getMessage());
        return r3;
    }

    public static float qam() {
        float r3 = mug;
        if (r3 <= 0.0f) goto L5;
        return r3;
    L5:
        Resources r4 = com.bytedance.sdk.openadsdk.core.xp.qam().getResources();
        int r5 = r4.getIdentifier("status_bar_height", "dimen", "android");
        if (r5 <= 0) goto L9;
        float r6 = r4.getDimensionPixelSize(r5);
        mug = r6;
        return r6;
    L9:
        return 0.0f;
    }

    public static int qam(String r7, Activity r8) {
        if (hvj.wc() == true) goto L22;
    L21:
        return 0;
    L22:
        Class<?> r9 = r8.getClassLoader().loadClass("android.os.SystemProperties");     // Catch: InvocationTargetException -> L6 IllegalArgumentException -> L8 IllegalAccessException -> L10 NoSuchMethodException -> L12 ClassNotFoundException -> L14
        return ((Integer) r9.getMethod("getInt", new Class[]{String.class, Integer.TYPE}).invoke(r9, new Object[]{new String(r7), 0})).intValue();
    L14:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "bscYgQqweg==", "XOs5vA2o", 790);
        com.bytedance.sdk.component.utils.vpf.lej("UIUtils", e.getMessage());
    L10:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "bscYgQqweg==", "XOs5vA2o", 794);
        com.bytedance.sdk.component.utils.vpf.lej("UIUtils", e.getMessage());
    L8:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "bscYgQqweg==", "XOs5vA2o", 796);
        com.bytedance.sdk.component.utils.vpf.lej("UIUtils", e.getMessage());
    L12:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "bscYgQqweg==", "XOs5vA2o", 792);
        com.bytedance.sdk.component.utils.vpf.lej("UIUtils", e.getMessage());
    L6:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "bscYgQqweg==", "XOs5vA2o", 798);
        com.bytedance.sdk.component.utils.vpf.lej("UIUtils", e.getMessage());
        goto L21
    }

    public static void qam(View r3, View.OnClickListener r4, String r5) {
        if (r3 != null) goto L5;
        com.bytedance.sdk.component.utils.vpf.lej("OnclickListener ", r5 + " is null , can not set OnClickListener !!!");
        return;
    L5:
        r3.setOnClickListener(r4);
    }

    public static void qam(View r3, View.OnTouchListener r4, String r5) {
        if (r3 != null) goto L5;
        com.bytedance.sdk.component.utils.vpf.lej("OnTouchListener ", r5 + " is null , can not set OnTouchListener !!!");
        return;
    L5:
        r3.setOnTouchListener(r4);
    }

    public static void qam(View r3, float r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        r3.setAlpha(r4);
    }

    public static void qam(TextView r3, com.bytedance.sdk.openadsdk.core.widget.xp r4, com.bytedance.sdk.openadsdk.core.model.as r5) {
        qam(r3, r4, r5, 14);
    }

    public static void qam(TextView r3, com.bytedance.sdk.openadsdk.core.widget.xp r4, com.bytedance.sdk.openadsdk.core.model.as r5, int r6) {
        if (r5 != null) goto L4;
    L6:
        double r7 = -1.0d;
    L7:
        qam(r3, r4, r7, r6);
        return;
    L4:
        if (r5.ft() == null) goto L6;
        r7 = r5.ft().sh();
        goto L7
    }

    public static void qam(TextView r3, com.bytedance.sdk.openadsdk.core.widget.xp r4, double r5, int r7) {
        if (r5 == (-1.0d)) goto L5;
        if (r3 == null) goto L11;
        r3.setText(String.format(Locale.getDefault(), "%.1f", new Object[]{Double.valueOf(r5)}));
    L11:
        qam(r4, r5, r7);
        return;
    L5:
        if (r3 == null) goto L7;
        r3.setVisibility(8);
    L7:
        r4.setVisibility(8);
    }

    public static void qam(com.bytedance.sdk.openadsdk.core.widget.xp r3, double r4, int r5) {
        if (r4 >= 0.0d) goto L6;
        r3.setVisibility(8);
        return;
    L6:
        r3.setVisibility(0);
        r3.qam(r4, r5);
    }

    public static Bitmap qam(com.bytedance.sdk.component.nih.qgq r4) {
        WebView r3 = r4.getWebView();
        int r5 = r3.getLayerType();
        r3.setLayerType(1, null);
        Bitmap r6 = nf(r4);
        if (r6 != null) goto L5;
        r6 = qam(r3);
    L5:
        r3.setLayerType(r5, null);
        if (r6 != null) goto L9;
        return null;
    L9:
        return com.bytedance.sdk.component.utils.sh.qam(r6, r6.getWidth() / 6, r6.getHeight() / 6);
    }

    public static void qam(final com.bytedance.sdk.openadsdk.core.model.as r9, final String r10, final String r11, final Bitmap r12, final String r13, final long r14) {
        final String r3 = "startCheckPlayableStatusPercentage";
        il.nf(new AnonymousClass3(r3, r9, r10, r11, r12, r13, r14), 10);
    }

    public static int qam(Bitmap r6) {
        ArrayList<Integer> r3 = nf(r6);     // Catch: Throwable -> L12
        if (r3 != null) goto L6;
        return -1;
    L6:
        HashMap r4 = new HashMap();     // Catch: Throwable -> L12
        Iterator<Integer> r5 = r3.iterator();     // Catch: Throwable -> L12
    L8:
        if (r5.hasNext() == false) goto L15;
        Integer r7 = r5.next();     // Catch: Throwable -> L12
        if (r4.containsKey(r7) == true) goto L11;
        r4.put(r7, 1);     // Catch: Throwable -> L12
        goto L8
    L11:
        Integer r8 = Integer.valueOf(((Integer) r4.get(r7)).intValue() + 1);     // Catch: Throwable -> L12
        r4.remove(r7);     // Catch: Throwable -> L12
        r4.put(r7, r8);     // Catch: Throwable -> L12
        goto L8
    L15:
        Iterator r9 = r4.entrySet().iterator();     // Catch: Throwable -> L12
        int r10 = 0;
        int r11 = 0;
    L17:
        if (r9.hasNext() == false) goto L21;
        Map.Entry r12 = (Map.Entry) r9.next();     // Catch: Throwable -> L12
        int r13 = ((Integer) r12.getValue()).intValue();     // Catch: Throwable -> L12
        if (r11 >= r13) goto L17;
        r10 = ((Integer) r12.getKey()).intValue();     // Catch: Throwable -> L12
        r11 = r13;
        goto L17
    L21:
        if (r10 != 0) goto L23;
        return -1;
    L23:
        return (int) ((r11 / ((r6.getWidth() * r6.getHeight()) * 1.0f)) * 100.0f);
    L12:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "bscYgQqweg==", "XOs5tgywZtWwT8VeiR+0", 1107);
        return -1;
    }

    public static boolean qam(float r3, float r4, Context r5) {
        if (r3 != (-1.0f)) goto L5;
    L17:
        return false;
    L5:
        if (r4 == (-1.0f)) goto L17;
        if (dvi != null) goto L11;
        dvi = ViewConfiguration.get(r5);
    L11:
        if (oe != (-1)) goto L14;
        oe = dvi.getScaledTouchSlop();
    L14:
        if ((r3 - r4) <= oe) goto L17;
        return true;
    }

    public static void qam(boolean r3) {
        cd = Boolean.valueOf(r3);
    }
}
