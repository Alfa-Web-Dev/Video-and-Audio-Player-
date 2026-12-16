package com.afollestad.materialdialogs.util;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.util.TypedValue;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.afollestad.materialdialogs.GravityEnum;
import com.afollestad.materialdialogs.MaterialDialog;

/* JADX INFO: loaded from: classes2.dex */
public class DialogUtils {

    /* JADX INFO: renamed from: com.afollestad.materialdialogs.util.DialogUtils$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f22364a = null;

        static {
            int[] r3 = new int[GravityEnum.values().length];
            f22364a = r3;
            r3[GravityEnum.f22206b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            f22364a[GravityEnum.f22207c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public static int a(int r3, float r4) {
        return Color.argb(Math.round(Color.alpha(r3) * r4), Color.red(r3), Color.green(r3), Color.blue(r3));
    }

    public static ColorStateList b(Context r3, int r4) {
        int r5 = l(r3, R.attr.textColorPrimary);
        if (r4 != 0) goto L6;
        r4 = r5;
    L6:
        return new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{a(r4, 0.4f), r4});
    }

    public static int c(Context r3, int r4) {
        return ContextCompat.getColor(r3, r4);
    }

    public static int d(Context r3) {
        if (g(l(r3, R.attr.textColorPrimary)) == false) goto L5;
        int r4 = ViewCompat.MEASURED_STATE_MASK;
    L7:
        return a(r4, 0.3f);
    L5:
        r4 = -1;
        goto L7
    }

    private static int e(GravityEnum r3) {
        int r4 = AnonymousClass2.f22364a[r3.ordinal()];
        int r5 = 1;
        if (r4 == 1) goto L8;
        r5 = 2;
        if (r4 == 2) goto L8;
        return 0;
    L8:
        return r5;
    }

    public static void f(DialogInterface r3, MaterialDialog.Builder r4) {
        MaterialDialog r5 = (MaterialDialog) r3;
        if (r5.j() == null) goto L16;
        InputMethodManager r6 = (InputMethodManager) r4.m().getSystemService("input_method");
        if (r6 == null) goto L14;
        View r7 = r5.getCurrentFocus();
        if (r7 == null) goto L10;
        IBinder r8 = r7.getWindowToken();
    L11:
        if (r8 == null) goto L15;
        r6.hideSoftInputFromWindow(r8, 0);
        return;
    L15:
        return;
    L10:
        r8 = r5.n().getWindowToken();
        goto L11
    L14:
        return;
    }

    public static boolean g(int r6) {
        if ((1.0d - ((((((double) Color.red(r6)) * 0.299d) + (((double) Color.green(r6)) * 0.587d)) + (((double) Color.blue(r6)) * 0.114d)) / 255.0d)) < 0.5d) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean h(Object r4, Object[] r5) {
        if (r5 != null) goto L5;
    L14:
        return false;
    L5:
        if (r5.length == 0) goto L14;
        int r3 = r5.length;
        int r6 = 0;
    L8:
        if (r6 >= r3) goto L14;
        if (r5[r6].equals(r4) == true) goto L11;
        r6 = r6 + 1;
        goto L8
    L11:
        return true;
    }

    public static ColorStateList i(Context r4, int r5, ColorStateList r6) {
        TypedArray r7 = r4.getTheme().obtainStyledAttributes(new int[]{r5});
        TypedValue r3 = r7.peekValue(0);     // Catch: Throwable -> L14
        if (r3 != null) goto L7;
        r7.recycle();
        return r6;
    L7:
        int r8 = r3.type;     // Catch: Throwable -> L14
        if (r8 >= 28) goto L10;
    L16:
        ColorStateList r9 = r7.getColorStateList(0);     // Catch: Throwable -> L14
        if (r9 == null) goto L20;
        r7.recycle();
        return r9;
    L20:
        r7.recycle();
        return r6;
    L10:
        if (r8 > 31) goto L16;
        ColorStateList r10 = b(r4, r3.data);     // Catch: Throwable -> L14
        r7.recycle();
        return r10;
    L14:
        th = move-exception;
        r7.recycle();
        throw th;
    }

    public static boolean j(Context r3, int r4) {
        return k(r3, r4, false);
    }

    public static boolean k(Context r3, int r4, boolean r5) {
        TypedArray r6 = r3.getTheme().obtainStyledAttributes(new int[]{r4});
        boolean r7 = r6.getBoolean(0, r5);     // Catch: Throwable -> L6
        r6.recycle();
        return r7;
    L6:
        th = move-exception;
        r6.recycle();
        throw th;
    }

    public static int l(Context r3, int r4) {
        return m(r3, r4, 0);
    }

    public static int m(Context r3, int r4, int r5) {
        TypedArray r6 = r3.getTheme().obtainStyledAttributes(new int[]{r4});
        int r7 = r6.getColor(0, r5);     // Catch: Throwable -> L6
        r6.recycle();
        return r7;
    L6:
        th = move-exception;
        r6.recycle();
        throw th;
    }

    public static int n(Context r3, int r4) {
        return o(r3, r4, -1);
    }

    private static int o(Context r3, int r4, int r5) {
        TypedArray r6 = r3.getTheme().obtainStyledAttributes(new int[]{r4});
        int r7 = r6.getDimensionPixelSize(0, r5);     // Catch: Throwable -> L6
        r6.recycle();
        return r7;
    L6:
        th = move-exception;
        r6.recycle();
        throw th;
    }

    public static Drawable p(Context r3, int r4) {
        return q(r3, r4, null);
    }

    private static Drawable q(Context r3, int r4, Drawable r5) {
        TypedArray r6 = r3.getTheme().obtainStyledAttributes(new int[]{r4});
        Drawable r7 = r6.getDrawable(0);     // Catch: Throwable -> L10
        if (r7 != null) goto L7;
        if (r5 == null) goto L7;
    L8:
        r6.recycle();
        return r5;
    L7:
        r5 = r7;
    L10:
        th = move-exception;
        r6.recycle();
        throw th;
    }

    public static GravityEnum r(Context r3, int r4, GravityEnum r5) {
        TypedArray r6 = r3.getTheme().obtainStyledAttributes(new int[]{r4});
        int r7 = r6.getInt(0, e(r5));     // Catch: Throwable -> L10
        if (r7 != 1) goto L6;
        GravityEnum r8 = GravityEnum.f22206b;     // Catch: Throwable -> L10
        r6.recycle();
        return r8;
    L6:
        if (r7 == 2) goto L12;
        GravityEnum r9 = GravityEnum.f22205a;     // Catch: Throwable -> L10
        r6.recycle();
        return r9;
    L12:
        GravityEnum r10 = GravityEnum.f22207c;     // Catch: Throwable -> L10
        r6.recycle();
        return r10;
    L10:
        th = move-exception;
        r6.recycle();
        throw th;
    }

    public static String s(Context r3, int r4) {
        TypedValue r5 = new TypedValue();
        r3.getTheme().resolveAttribute(r4, r5, true);
        return (String) r5.string;
    }

    public static void t(View r3, Drawable r4) {
        r3.setBackground(r4);
    }

    public static void u(DialogInterface r3, final MaterialDialog.Builder r4) {
        final MaterialDialog r5 = (MaterialDialog) r3;
        if (r5.j() != null) goto L5;
        return;
    L5:
        r5.j().post(new AnonymousClass1(r5, r4));
    }
}
