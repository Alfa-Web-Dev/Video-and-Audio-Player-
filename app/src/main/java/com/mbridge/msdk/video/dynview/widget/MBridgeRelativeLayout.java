package com.mbridge.msdk.video.dynview.widget;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.mbridge.msdk.video.dynview.moffer.b;
import com.mbridge.msdk.video.dynview.moffer.d;

/* JADX INFO: loaded from: classes5.dex */
public class MBridgeRelativeLayout extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f57601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f57602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AnimatorSet f57603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f57604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f57605e;

    public MBridgeRelativeLayout(Context r3) {
        super(r3);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        AnimatorSet r3 = this.f57603c;
        if (r3 == null) goto L11;
        r3.start();     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f57602b == true) goto L7;
        d r3 = this.f57601a;
        if (r3 == null) goto L7;
        this.f57602b = true;
        r3.a();
    L7:
        AnimatorSet r4 = this.f57603c;
        if (r4 == null) goto L16;
        r4.cancel();     // Catch: Exception -> L11
        return;
    L11:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NonNull View r3, int r4) {
        super.onVisibilityChanged(r3, r4);
        if ((r3 instanceof MBridgeRelativeLayout) == false) goto L11;
        if (r4 != 0) goto L12;
        b r5 = this.f57605e;
        if (r5 != null) goto L8;
        return;
    L8:
        if (this.f57604d == true) goto L14;
        this.f57604d = true;
        r5.a();
        return;
    L14:
        return;
    L12:
        return;
    }

    public void setAnimatorSet(AnimatorSet r3) {
        this.f57603c = r3;
    }

    public void setMoreOfferCacheReportCallBack(b r3) {
        this.f57605e = r3;
    }

    public void setMoreOfferShowFailedCallBack(d r3) {
        this.f57601a = r3;
    }

    public MBridgeRelativeLayout(Context r3, AttributeSet r4) {
        super(r3, r4);
    }

    public MBridgeRelativeLayout(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
    }
}
