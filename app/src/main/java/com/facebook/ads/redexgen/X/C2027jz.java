package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Window;
import com.facebook.ads.AudienceNetworkActivity;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2027jz {
    public static String[] A02;
    public final AudienceNetworkActivity A00;
    public final C0952Hc A01;

    static {
        A02 = new String[]{"OQyMkRmLK3yQz1hGE", "t4lszE", "3Yfc26OPNiktPGwQDAV4CnWfG8qsLcyB", "ulAF6fWqh9lrp3UyWwNgHB46t", "8f0bd3Ggg0XKH", "Q12Pr1P7kyyUe1KrNEeGickvx2ldBvLV", "gTkcRU2lfjpaknO2gGEtGiknhNP52Q86", "gBi3lq0Y471ZDrQm"};
    }

    public C2027jz(C0952Hc r3, AudienceNetworkActivity r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    private int A00() {
        Rect r3 = new Rect();
        Window r4 = this.A00.getWindow();
        if (r4 != null) goto L10;
        String[] r5 = A02;
        String r6 = r5[5];
        String r7 = r5[6];
        if (r6.charAt(22) != r7.charAt(22)) goto L7;
        A02[7] = "P6bwZdWp90Fv8mnE";
        return 2;
    L7:
        throw new RuntimeException();
    L10:
        r4.getDecorView().getWindowVisibleDisplayFrame(r3);
        if (r3.top < 200) goto L13;
    L16:
        return 0;
    L13:
        if (r3.left >= 200) goto L16;
        return 1;
    }

    public final void A01() {
        if (this.A01.A0H().A01() == true) goto L7;
        if (C2205mv.A25(this.A01) == true) goto L7;
        return;
    L7:
        if (Build.VERSION.SDK_INT < 24) goto L11;
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC2026jy(this), 1000);
        return;
    }

    public final /* synthetic */ void A02() {
        if (this.A00.isInMultiWindowMode() == false) goto L6;
        this.A01.A0F().ACu(A00());
        return;
    }
}
