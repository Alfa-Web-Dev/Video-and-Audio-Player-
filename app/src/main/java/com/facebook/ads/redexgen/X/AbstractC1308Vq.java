package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import com.google.common.collect.ParametricNullness;
import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class AbstractC1308Vq {
    public static final AbstractC1308Vq A00 = null;
    public static final AbstractC1308Vq A01 = null;
    public static final AbstractC1308Vq A02 = null;

    public abstract int A05();

    public abstract AbstractC1308Vq A06(int left, int right);

    public abstract AbstractC1308Vq A07(long left, long right);

    public abstract <T> AbstractC1308Vq A08(@ParametricNullness T left, @ParametricNullness T right, Comparator<T> comparator);

    public abstract AbstractC1308Vq A09(boolean left, boolean right);

    public abstract AbstractC1308Vq A0A(boolean left, boolean right);

    static {
        A00 = new C07589p();
        final int r3 = -1;
        A02 = new C07579o(r3);
        final int r4 = 1;
        A01 = new C07579o(r4);
    }

    public AbstractC1308Vq() {
    }

    public /* synthetic */ AbstractC1308Vq(C07589p r3) {
        this();
    }

    public static AbstractC1308Vq A01() {
        return A00;
    }

    public static /* synthetic */ AbstractC1308Vq A02() {
        return A02;
    }

    public static /* synthetic */ AbstractC1308Vq A03() {
        return A01;
    }

    public static /* synthetic */ AbstractC1308Vq A04() {
        return A00;
    }
}
