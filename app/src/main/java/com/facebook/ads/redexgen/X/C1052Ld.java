package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.text.Layout;
import androidx.core.view.ViewCompat;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ld, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1052Ld {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public Bitmap A0C;
    public Layout.Alignment A0D;
    public Layout.Alignment A0E;
    public CharSequence A0F;
    public boolean A0G;

    public C1052Ld() {
        this.A0F = null;
        this.A0C = null;
        this.A0E = null;
        this.A0D = null;
        this.A01 = -3.4028235E38f;
        this.A07 = Integer.MIN_VALUE;
        this.A06 = Integer.MIN_VALUE;
        this.A02 = -3.4028235E38f;
        this.A08 = Integer.MIN_VALUE;
        this.A09 = Integer.MIN_VALUE;
        this.A05 = -3.4028235E38f;
        this.A04 = -3.4028235E38f;
        this.A00 = -3.4028235E38f;
        this.A0G = false;
        this.A0B = ViewCompat.MEASURED_STATE_MASK;
        this.A0A = Integer.MIN_VALUE;
    }

    public C1052Ld(C1245Tb r3) {
        this.A0F = r3.A0F;
        this.A0C = r3.A0C;
        this.A0E = r3.A0E;
        this.A0D = r3.A0D;
        this.A01 = r3.A01;
        this.A07 = r3.A07;
        this.A06 = r3.A06;
        this.A02 = r3.A02;
        this.A08 = r3.A08;
        this.A09 = r3.A09;
        this.A05 = r3.A05;
        this.A04 = r3.A04;
        this.A00 = r3.A00;
        this.A0G = r3.A0G;
        this.A0B = r3.A0B;
        this.A0A = r3.A0A;
        this.A03 = r3.A03;
    }

    public /* synthetic */ C1052Ld(C1245Tb r3, C1050Lb r4) {
        this(r3);
    }

    @Pure
    public final int A00() {
        return this.A06;
    }

    @Pure
    public final int A01() {
        return this.A08;
    }

    public final C1052Ld A02() {
        this.A0G = false;
        return this;
    }

    public final C1052Ld A03(float r3) {
        this.A00 = r3;
        return this;
    }

    public final C1052Ld A04(float r3) {
        this.A02 = r3;
        return this;
    }

    public final C1052Ld A05(float r3) {
        this.A03 = r3;
        return this;
    }

    public final C1052Ld A06(float r3) {
        this.A04 = r3;
        return this;
    }

    public final C1052Ld A07(float r3, int r4) {
        this.A01 = r3;
        this.A07 = r4;
        return this;
    }

    public final C1052Ld A08(float r3, int r4) {
        this.A05 = r3;
        this.A09 = r4;
        return this;
    }

    public final C1052Ld A09(int r3) {
        this.A06 = r3;
        return this;
    }

    public final C1052Ld A0A(int r3) {
        this.A08 = r3;
        return this;
    }

    public final C1052Ld A0B(int r3) {
        this.A0A = r3;
        return this;
    }

    public final C1052Ld A0C(int r3) {
        this.A0B = r3;
        this.A0G = true;
        return this;
    }

    public final C1052Ld A0D(Bitmap r3) {
        this.A0C = r3;
        return this;
    }

    public final C1052Ld A0E(Layout.Alignment r3) {
        this.A0D = r3;
        return this;
    }

    public final C1052Ld A0F(Layout.Alignment r3) {
        this.A0E = r3;
        return this;
    }

    public final C1052Ld A0G(CharSequence r3) {
        this.A0F = r3;
        return this;
    }

    public final C1245Tb A0H() {
        return new C1245Tb(this.A0F, this.A0E, this.A0D, this.A0C, this.A01, this.A07, this.A06, this.A02, this.A08, this.A09, this.A05, this.A04, this.A00, this.A0G, this.A0B, this.A0A, this.A03, null);
    }

    @Pure
    public final CharSequence A0I() {
        return this.A0F;
    }
}
