package com.bytedance.sdk.openadsdk.api.reward;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;

/* JADX INFO: loaded from: classes3.dex */
public class PAGRewardFullExpressAdListenerProxy implements PAGExpressAdWrapperListener {
    private final Handler lej;
    private boolean nf;
    private final PAGExpressAdWrapperListener qam;

    public PAGRewardFullExpressAdListenerProxy(PAGExpressAdWrapperListener r3) {
        this.nf = false;
        this.lej = new Handler(Looper.getMainLooper());
        this.qam = r3;
    }

    static /* synthetic */ PAGExpressAdWrapperListener nf(PAGRewardFullExpressAdListenerProxy r3) {
        return r3.qam;
    }

    static /* synthetic */ boolean qam(PAGRewardFullExpressAdListenerProxy r3) {
        return r3.nf;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        PAGExpressAdWrapperListener r3 = this.qam;
        if (r3 == null) goto L6;
        r3.onAdClicked();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
    public void onAdDismissed() {
        PAGExpressAdWrapperListener r3 = this.qam;
        if (r3 == null) goto L6;
        r3.onAdDismissed();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
    public void onAdShow(View r3, int r4) {
        PAGExpressAdWrapperListener r5 = this.qam;
        if (r5 == null) goto L6;
        r5.onAdShow(r3, r4);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
    public void onRenderFail(final View r3, final String r4, final int r5) {
        nf(new AnonymousClass2(this, r3, r4, r5));
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
    public void onRenderSuccess(final View r3, final float r4, final float r5) {
        nf(new AnonymousClass3(this, r3, r4, r5));
    }

    public void triggerUnfinishedFail(final View r3) {
        nf(new AnonymousClass4(this, r3));
    }

    private void nf(final Runnable r3) {
        qam(new AnonymousClass1(this, r3));
    }

    static /* synthetic */ boolean qam(PAGRewardFullExpressAdListenerProxy r3, boolean r4) {
        r3.nf = r4;
        return r4;
    }

    private void qam(Runnable r3) {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L6;
        r3.run();
        return;
    L6:
        this.lej.post(r3);
    }
}
