package com.bumptech.glide.load.engine.cache;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class MemorySizeCalculator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f24919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f24920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f24921d;

    public static final class Builder {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final int f24922i = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f24923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ActivityManager f24924b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ScreenDimensions f24925c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f24926d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f24927e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f24928f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        float f24929g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f24930h;

        static {
            if (Build.VERSION.SDK_INT >= 26) goto L5;
            int r3 = 4;
        L6:
            f24922i = r3;
            return;
        L5:
            r3 = 1;
            goto L6
        }

        public Builder(Context r3) {
            this.f24926d = 2.0f;
            this.f24927e = f24922i;
            this.f24928f = 0.4f;
            this.f24929g = 0.33f;
            this.f24930h = 4194304;
            this.f24923a = r3;
            this.f24924b = (ActivityManager) r3.getSystemService("activity");
            this.f24925c = new DisplayMetricsScreenDimensions(r3.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT >= 26) goto L5;
            return;
        L5:
            if (MemorySizeCalculator.e(this.f24924b) == false) goto L9;
            this.f24927e = 0.0f;
            return;
        }

        public MemorySizeCalculator a() {
            return new MemorySizeCalculator(this);
        }
    }

    private static final class DisplayMetricsScreenDimensions implements ScreenDimensions {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayMetrics f24931a;

        DisplayMetricsScreenDimensions(DisplayMetrics r3) {
            this.f24931a = r3;
        }

        @Override // com.bumptech.glide.load.engine.cache.MemorySizeCalculator.ScreenDimensions
        public int a() {
            return this.f24931a.heightPixels;
        }

        @Override // com.bumptech.glide.load.engine.cache.MemorySizeCalculator.ScreenDimensions
        public int b() {
            return this.f24931a.widthPixels;
        }
    }

    interface ScreenDimensions {
        int a();

        int b();
    }

    MemorySizeCalculator(Builder r7) {
        this.f24920c = r7.f24923a;
        if (e(r7.f24924b) == false) goto L5;
        int r3 = r7.f24930h / 2;
    L6:
        this.f24921d = r3;
        int r4 = c(r7.f24924b, r7.f24928f, r7.f24929g);
        float r5 = (r7.f24925c.b() * r7.f24925c.a()) * 4;
        int r6 = Math.round(r7.f24927e * r5);
        int r8 = Math.round(r5 * r7.f24926d);
        int r9 = r4 - r3;
        int r10 = r8 + r6;
        if (r10 > r9) goto L9;
        this.f24919b = r8;
        this.f24918a = r6;
    L11:
        if (Log.isLoggable("MemorySizeCalculator", 3) == false) goto L18;
        StringBuilder r11 = new StringBuilder();
        r11.append("Calculation complete, Calculated memory cache size: ");
        r11.append(f(this.f24919b));
        r11.append(", pool size: ");
        r11.append(f(this.f24918a));
        r11.append(", byte array size: ");
        r11.append(f(r3));
        r11.append(", memory class limited? ");
        if (r10 <= r4) goto L15;
        boolean r12 = true;
    L16:
        r11.append(r12);
        r11.append(", max size: ");
        r11.append(f(r4));
        r11.append(", memoryClass: ");
        r11.append(r7.f24924b.getMemoryClass());
        r11.append(", isLowMemoryDevice: ");
        r11.append(e(r7.f24924b));
        Log.d("MemorySizeCalculator", r11.toString());
        return;
    L15:
        r12 = false;
        goto L16
    L18:
        return;
    L9:
        float r13 = r9;
        float r14 = r7.f24927e;
        float r15 = r7.f24926d;
        float r16 = r13 / (r14 + r15);
        this.f24919b = Math.round(r15 * r16);
        this.f24918a = Math.round(r16 * r7.f24927e);
        goto L11
    L5:
        r3 = r7.f24930h;
        goto L6
    }

    private static int c(ActivityManager r3, float r4, float r5) {
        float r6 = r3.getMemoryClass() * 1048576;
        if (e(r3) == false) goto L6;
        r4 = r5;
    L6:
        return Math.round(r6 * r4);
    }

    static boolean e(ActivityManager r3) {
        return r3.isLowRamDevice();
    }

    private String f(int r4) {
        return Formatter.formatFileSize(this.f24920c, r4);
    }

    public int a() {
        return this.f24921d;
    }

    public int b() {
        return this.f24918a;
    }

    public int d() {
        return this.f24919b;
    }
}
