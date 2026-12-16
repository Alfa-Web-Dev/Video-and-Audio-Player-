package ads_mobile_sdk;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class t82 implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w42 f15197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f15198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15199c;

    public t82(w42 r3, WeakReference r4, boolean r5) {
        Intrinsics.h(r3, "nativeAdCore");
        Intrinsics.h(r4, "clickedView");
        this.f15197a = r3;
        this.f15198b = r4;
        this.f15199c = r5;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent r3) {
        Intrinsics.h(r3, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent r3) {
        Intrinsics.h(r3, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent r3) {
        Intrinsics.h(r3, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent r5, MotionEvent r6, float r7, float r8) {
        Intrinsics.h(r6, "e2");
        if (r5 != null) goto L6;
        return false;
    L6:
        if (Math.abs(r7) <= Math.abs(r8)) goto L12;
        if (r7 <= 0.0f) goto L10;
        int r3 = NativeAd.SwipeGestureDirection.f33896b.d();
    L18:
        if (r3 == this.f15197a.e()) goto L21;
        return false;
    L21:
        if (r3 != NativeAd.SwipeGestureDirection.f33896b.d()) goto L24;
    L25:
        float r9 = (r6.getX() - r5.getX()) / r7;
    L26:
        int r10 = (int) (r9 * 1000);
    L35:
        if (this.f15199c == false) goto L39;
        View r11 = (View) this.f15197a.f17377f.get();
        if (r11 != null) goto L40;
        r11 = (View) this.f15198b.get();
    L40:
        this.f15197a.a(r11, r10);
    L41:
        return false;
    L39:
        r11 = (View) this.f15198b.get();
        goto L40
    L24:
        if (r3 == NativeAd.SwipeGestureDirection.f33897c.d()) goto L25;
        if (r3 != NativeAd.SwipeGestureDirection.f33898d.d()) goto L31;
    L32:
        r9 = (r6.getY() - r5.getY()) / r8;
        goto L26
    L31:
        if (r3 == NativeAd.SwipeGestureDirection.f33899e.d()) goto L32;
        r10 = 0;
        goto L35
    L10:
        r3 = NativeAd.SwipeGestureDirection.f33897c.d();
        goto L18
    L12:
        if (r8 <= 0.0f) goto L15;
        r3 = NativeAd.SwipeGestureDirection.f33899e.d();
        goto L18
    L15:
        if (r8 >= 0.0f) goto L41;
        r3 = NativeAd.SwipeGestureDirection.f33898d.d();
        goto L18
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent r3) {
        Intrinsics.h(r3, "e");
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent r3, MotionEvent r4, float r5, float r6) {
        Intrinsics.h(r4, "e2");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent r3) {
        Intrinsics.h(r3, "e");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent r3) {
        Intrinsics.h(r3, "e");
        if (this.f15197a.d() == false) goto L7;
        this.f15197a.c();
        return false;
    L7:
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent r3) {
        Intrinsics.h(r3, "e");
        return false;
    }
}
