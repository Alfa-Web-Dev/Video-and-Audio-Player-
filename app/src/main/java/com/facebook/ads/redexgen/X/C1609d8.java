package com.facebook.ads.redexgen.X;

import android.graphics.Paint;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.d8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1609d8 extends Paint {
    public final /* synthetic */ C1607d6 A00;
    public final /* synthetic */ boolean A01;

    public C1609d8(C1607d6 r3, boolean r4) {
        this.A00 = r3;
        this.A01 = r4;
        setStyle(Paint.Style.FILL_AND_STROKE);
        setStrokeCap(Paint.Cap.ROUND);
        setStrokeWidth(3.0f);
        setAntiAlias(true);
        if (this.A01 == false) goto L7;
        int r5 = -1;
    L5:
        setColor(r5);
        return;
    L7:
        r5 = -10066330;
        goto L5
    }
}
