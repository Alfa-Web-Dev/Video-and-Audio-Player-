package com.facebook.ads.redexgen.X;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2434qi extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ InterfaceC2435qj A02;
    public final /* synthetic */ ViewOnTouchListenerC2436qk A03;

    public C2434qi(ViewOnTouchListenerC2436qk r3, InterfaceC2435qj r4, int r5, int r6) {
        this.A03 = r3;
        this.A02 = r4;
        this.A00 = r5;
        this.A01 = r6;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent r3) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent r6, MotionEvent r7, float r8, float r9) {
        if (r6 == null) goto L5;
        if (r7 == null) goto L5;
        float r3 = r7.getY() - r6.getY();
        float diffX = r7.getX() - r6.getX();
        float diffY = Math.abs(r3);
        if (diffY > Math.abs(diffX)) goto L9;
    L14:
        return false;
    L9:
        if (r3 <= this.A00) goto L14;
        float diffY2 = Math.abs(r9);
        if (diffY2 <= this.A01) goto L14;
        this.A02.AHG();
        return true;
    L5:
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent r3) {
        this.A02.AH5();
        return true;
    }
}
