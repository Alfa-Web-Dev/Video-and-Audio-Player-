package ads_mobile_sdk;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;
import android.view.SurfaceControl;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes.dex */
public final class wt3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f17880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SurfaceView f17881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public vt3 f17884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pu3 f17885f;

    public wt3(pu3 r3, Activity r4, ViewGroup r5, View r6) {
        Intrinsics.h(r4, "activity");
        Intrinsics.h(r5, "rootViewGroup");
        Intrinsics.h(r6, "contentView");
        this.f17885f = r3;
        this.f17880a = r6;
        this.f17881b = a(r6);
        int r7 = r6.getWidth();
        Integer r8 = Integer.valueOf(r7);
        Integer r9 = null;
        if (r7 > 0) goto L6;
        r8 = null;
    L6:
        if (r8 != null) goto L13;
        int r10 = r5.getWidth();
        r8 = Integer.valueOf(r10);
        if (r10 > 0) goto L12;
        r8 = null;
    L12:
        if (r8 != null) goto L13;
        int r11 = r4.getResources().getDisplayMetrics().widthPixels;
    L15:
        this.f17882c = r11;
        int r12 = r6.getHeight();
        Integer r13 = Integer.valueOf(r12);
        if (r12 > 0) goto L19;
        r13 = null;
    L19:
        if (r13 != null) goto L26;
        int r14 = r5.getHeight();
        Integer r15 = Integer.valueOf(r14);
        if (r14 <= 0) goto L24;
        r9 = r15;
    L24:
        if (r9 == null) goto L27;
        r13 = r9;
        goto L26
    L27:
        int r16 = r4.getResources().getDisplayMetrics().heightPixels;
    L28:
        this.f17883d = r16;
        this.f17884e = vt3.f17100d;
        return;
    L26:
        r16 = r13.intValue();
    L13:
        r11 = r8.intValue();
        goto L15
    }

    public final void a(vt3 r3) {
        Intrinsics.h(r3, "newTransform");
        this.f17884e = r3;
        this.f17880a.setPivotX(0.0f);
        this.f17880a.setPivotY(0.0f);
        this.f17880a.setScaleX(r3.f17103c);
        this.f17880a.setScaleY(r3.f17103c);
        this.f17880a.setTranslationX(r3.f17101a);
        this.f17880a.setTranslationY(r3.f17102b);
        b();
    }

    public final void b(vt3 r11) {
        SurfaceView r3 = this.f17881b;
        if (r3 == null) goto L31;
        SurfaceControl r4 = un4.a(r3);
        if (r4 != null) goto L7;
        return;
    L7:
        if (xn4.a(r4) == true) goto L10;
        r4 = null;
    L10:
        if (r4 == null) goto L37;
        Rect r5 = new Rect(0, 0, this.f17882c, this.f17883d);
        this.f17885f.f12643w.getClass();
        SurfaceControl.Transaction r6 = rk4.a();
    L17:
        th = move-exception;
        throw th;     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        CloseableKt.a(r6, th);
        throw th;
    L14:
        if (Build.VERSION.SDK_INT < 33) goto L20;
        if (r11 != null) goto L19;
        wn4.a(ao4.a(zn4.a(yn4.a(r6, r4, 0.0f, 0.0f), r4, 1.0f, 1.0f), r4, null));     // Catch: Throwable -> L17
    L24:
        Unit r12 = Unit.f86163a;     // Catch: Throwable -> L17
        CloseableKt.a(r6, null);
        return;
    L19:
        SurfaceControl.Transaction r7 = yn4.a(r6, r4, r11.f17101a, r11.f17102b);     // Catch: Throwable -> L17
        float r13 = r11.f17103c;     // Catch: Throwable -> L17
        wn4.a(ao4.a(zn4.a(r7, r4, r13, r13), r4, r5));     // Catch: Throwable -> L17
        goto L24
    L20:
        if (r11 != null) goto L22;
        Rect r8 = r5;
    L23:
        wn4.a(vn4.a(r6, r4, r5, r8, 0));     // Catch: Throwable -> L17
        goto L24
    L22:
        int r9 = MathKt.d(r11.f17101a);     // Catch: Throwable -> L17
        int r10 = MathKt.d(r11.f17102b);     // Catch: Throwable -> L17
        r8 = new Rect(r9, r10, MathKt.d(this.f17882c * r11.f17103c) + r9, MathKt.d(this.f17883d * r11.f17103c) + r10);     // Catch: Throwable -> L17
        goto L23
    L37:
        return;
    }

    public static SurfaceView a(View r4) {
        if ((r4 instanceof SurfaceView) == false) goto L7;
        return (SurfaceView) r4;
    L7:
        if ((r4 instanceof ViewGroup) == false) goto L14;
        ViewGroup r5 = (ViewGroup) r4;
        int r3 = r5.getChildCount();
        int r6 = 0;
    L9:
        if (r6 >= r3) goto L18;
        View r7 = r5.getChildAt(r6);
        Intrinsics.g(r7, "getChildAt(...)");
        SurfaceView r8 = a(r7);
        if (r8 != null) goto L12;
        r6 = r6 + 1;
        goto L9
    L12:
        return r8;
    L18:
        return null;
    L14:
        return null;
    }

    public final void a() {
        if (Build.VERSION.SDK_INT < 29) goto L6;
        b(null);
        return;
    }

    public final void b() {
        if (Build.VERSION.SDK_INT < 29) goto L6;
        b(this.f17884e);
        return;
    }
}
