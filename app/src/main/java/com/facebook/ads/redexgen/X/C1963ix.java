package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ix, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1963ix extends ViewGroup.MarginLayoutParams {
    public AbstractC1980jE A00;
    public boolean A01;
    public boolean A02;
    public final Rect A03;

    public C1963ix(int r3, int r4) {
        super(r3, r4);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public C1963ix(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public C1963ix(ViewGroup.LayoutParams r3) {
        super(r3);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public C1963ix(ViewGroup.MarginLayoutParams r3) {
        super(r3);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public C1963ix(C1963ix r3) {
        super(r3);
        this.A03 = new Rect();
        this.A01 = true;
        this.A02 = false;
    }

    public final int A00() {
        return this.A00.A0T();
    }

    public final boolean A01() {
        return this.A00.A0q();
    }

    public final boolean A02() {
        return this.A00.A0n();
    }

    public final boolean A03() {
        return this.A00.A0m();
    }
}
