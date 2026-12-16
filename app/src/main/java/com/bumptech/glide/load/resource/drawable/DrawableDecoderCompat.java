package com.bumptech.glide.load.resource.drawable;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;

/* JADX INFO: loaded from: classes2.dex */
public final class DrawableDecoderCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile boolean f25257a = true;

    static {
    }

    public static Drawable a(Context r3, int r4, Resources.Theme r5) {
        return c(r3, r3, r4, r5);
    }

    public static Drawable b(Context r3, Context r4, int r5) {
        return c(r3, r4, r5, null);
    }

    private static Drawable c(Context r3, Context r4, int r5, Resources.Theme r6) {
    L6:
        e = move-exception;
        if (r3.getPackageName().equals(r4.getPackageName()) == false) goto L10;
        throw e;
    L10:
        return ContextCompat.getDrawable(r4, r5);
    L12:
        f25257a = false;
        goto L13
    L3:
        if (f25257a == false) goto L13;
        return e(r4, r5, r6);
    L13:
        if (r6 != null) goto L17;
        r6 = r4.getTheme();
    L17:
        return d(r4, r5, r6);
    }

    private static Drawable d(Context r3, int r4, Resources.Theme r5) {
        return ResourcesCompat.getDrawable(r3.getResources(), r4, r5);
    }

    private static Drawable e(Context r3, int r4, Resources.Theme r5) {
        if (r5 == null) goto L5;
        ContextThemeWrapper r6 = new ContextThemeWrapper(r3, r5);
        r6.applyOverrideConfiguration(r5.getResources().getConfiguration());
        r3 = r6;
    L5:
        return AppCompatResources.getDrawable(r3, r4);
    }
}
