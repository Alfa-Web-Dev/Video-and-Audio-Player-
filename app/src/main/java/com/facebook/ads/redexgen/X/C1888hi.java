package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1888hi extends ViewGroup.LayoutParams {
    public float A00;
    public int A01;
    public int A02;
    public boolean A03;
    public int A04;
    public boolean A05;

    public C1888hi() {
        super(-1, -1);
        this.A00 = 0.0f;
    }

    public C1888hi(Context r4, AttributeSet r5) {
        super(r4, r5);
        this.A00 = 0.0f;
        TypedArray r3 = r4.obtainStyledAttributes(r5, C1895hp.A0u);
        this.A04 = r3.getInteger(0, 48);
        r3.recycle();
    }
}
