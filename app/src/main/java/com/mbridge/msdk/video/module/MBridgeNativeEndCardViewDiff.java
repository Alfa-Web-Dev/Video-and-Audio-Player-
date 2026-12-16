package com.mbridge.msdk.video.module;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.video.signal.factory.b;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MBridgeNativeEndCardViewDiff extends MBridgeBaseView {
    public TextView ctaView;

    public MBridgeNativeEndCardViewDiff(Context r3) {
        super(r3);
    }

    public boolean checkChinaShakeState() {
        return false;
    }

    public boolean checkProgressBarIntercepted() {
        return false;
    }

    public boolean ctaViewCanGet(View r3, boolean r4) {
        View r5 = r3.findViewById(filterFindViewId(r4, "mbridge_tv_cta"));     // Catch: Exception -> L6
        if ((r5 instanceof TextView) == false) goto L11;
        this.ctaView = (TextView) r5;     // Catch: Exception -> L6
    L11:
        if (this.ctaView != null) goto L13;
        return false;
    L13:
        return true;
    L6:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L11;
        e.printStackTrace();
        goto L11
    }

    public abstract /* synthetic */ void preLoadData(b r3);

    public MBridgeNativeEndCardViewDiff(Context r3, AttributeSet r4, boolean r5, int r6, boolean r7, int r8, int r9) {
        super(r3, r4, r5, r6, r7, r8, r9);
    }

    public MBridgeNativeEndCardViewDiff(Context r3, AttributeSet r4) {
        super(r3, r4);
    }
}
