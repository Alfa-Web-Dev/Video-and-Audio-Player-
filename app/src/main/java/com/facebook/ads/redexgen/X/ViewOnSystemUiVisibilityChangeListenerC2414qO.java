package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.media3.common.C;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class ViewOnSystemUiVisibilityChangeListenerC2414qO implements View.OnSystemUiVisibilityChangeListener {
    public int A00;
    public Window A01;
    public EnumC2413qN A02;
    public final View A03;
    public final Runnable A04;

    public ViewOnSystemUiVisibilityChangeListenerC2414qO(View r3) {
        this.A02 = EnumC2413qN.A03;
        this.A04 = new C0922Fy(this);
        this.A03 = r3;
        this.A03.setOnSystemUiVisibilityChangeListener(this);
    }

    private void A00(int r4, boolean r5) {
        if (this.A01 != null) goto L5;
        return;
    L5:
        WindowManager.LayoutParams r3 = this.A01.getAttributes();
        if (r5 == false) goto L10;
        r3.flags |= r4;
    L8:
        this.A01.setAttributes(r3);
        return;
    L10:
        r3.flags &= ~r4;
        goto L8
    }

    public static /* synthetic */ void A01(ViewOnSystemUiVisibilityChangeListenerC2414qO r3, boolean r4) {
        r3.A02(r4);
    }

    private void A02(boolean r6) {
        if (EnumC2413qN.A03.equals(this.A02) == false) goto L5;
        return;
    L5:
        int r4 = 3840;
        if (r6 == true) goto L8;
        r4 = 3840 | 7;
    L8:
        Handler r3 = this.A03.getHandler();
        if (r3 == null) goto L12;
        if (r6 == false) goto L12;
        r3.removeCallbacks(this.A04);
        r3.postDelayed(this.A04, 2000);
    L12:
        this.A03.setSystemUiVisibility(r4);
    }

    public final void A03() {
        this.A01 = null;
    }

    public final void A04(Window r3) {
        this.A01 = r3;
    }

    public final void A05(EnumC2413qN r5) {
        this.A02 = r5;
        switch(this.A02.ordinal()) {
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        A00(67108864, false);
        A00(C.BUFFER_FLAG_FIRST_SAMPLE, false);
        this.A03.setSystemUiVisibility(0);
        return;
    L6:
        A00(67108864, true);
        A00(C.BUFFER_FLAG_FIRST_SAMPLE, true);
        A02(false);
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public final void onSystemUiVisibilityChange(int r3) {
        int diff = this.A00 ^ r3;
        this.A00 = r3;
        if ((diff & 2) == 0) goto L8;
        int diff2 = r3 & 2;
        if (diff2 != 0) goto L9;
        A02(true);
        return;
    L9:
        return;
    }
}
