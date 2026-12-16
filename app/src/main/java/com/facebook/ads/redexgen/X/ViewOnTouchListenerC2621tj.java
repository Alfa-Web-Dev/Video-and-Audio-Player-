package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class ViewOnTouchListenerC2621tj implements View.OnTouchListener {
    public static String[] A01;
    public final /* synthetic */ ViewOnClickListenerC2622tk A00;

    static {
        A01 = new String[]{"nw3GK1YJfCGHoT5CzZQuJNL", "qBkNcCq6erHPEIRyhLgAx5qQPhS15kml", "hKPsn6oFoNQxCgWJ0mJ18v2", "6hVkqBVWqkQ2VmwtT15SPhBZDIeIrpUz", "tnTo5ZKyPj8PGNswlDP8K8OWnpseVTAJ", "xAs1p8", "q05N2S", "8Y6yfxdLCMC0pJKiVageEHpnR6mbXY9F"};
    }

    public ViewOnTouchListenerC2621tj(ViewOnClickListenerC2622tk r3) {
        this.A00 = r3;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r5, MotionEvent r6) {
        if (r6.getActionMasked() != 0) goto L5;
        this.A00.A00(r6.getX(), r6.getY());
    L5:
        String[] r3 = A01;
        String r4 = r3[2];
        String r7 = r3[0];
        if (r4.length() != r7.length()) goto L8;
        String[] r8 = A01;
        r8[2] = "OvxQOl3LXIasYJgnMQDmwFt";
        r8[0] = "0CKQQ25ailg1wOWqO8wBF5J";
        return false;
    L8:
        throw new RuntimeException();
    }
}
