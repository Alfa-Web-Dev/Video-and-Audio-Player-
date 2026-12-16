package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class IR extends AbstractC1958is {
    public static String[] A01;
    public boolean A00;

    public abstract boolean A0X(AbstractC1980jE r3);

    public abstract boolean A0Y(AbstractC1980jE r3);

    public abstract boolean A0Z(AbstractC1980jE r3, int r4, int r5, int r6, int r7);

    public abstract boolean A0a(AbstractC1980jE r3, AbstractC1980jE r4, int r5, int r6, int r7, int r8);

    static {
        A01 = new String[]{"ufm8s7LRmOM7", "sIBwdoM05ajejE", "0NxvrnR7UZDHrBy4xVhLU5lsqzWJ5R3x", "FsILnIqpIa8iE3wffvJrO4tNlZdDmpUd", "wKnqjXSh8f61FKWyknAGi8xlXXoDdiLA", "lpMPMGmveEx5YZPPZgDkriuB4nzdouJK", "fQPzW90JHWOApVaaQbndX59CGXgCnXlm", "Pp9SKBa6RS3IfLIGXA9e4oeVKGHa5CsE"};
    }

    public IR() {
        this.A00 = true;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1958is
    public final boolean A0N(AbstractC1980jE r3) {
        if (this.A00 == true) goto L5;
    L6:
        return true;
    L5:
        if (r3.A0m() == true) goto L6;
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1958is
    public final boolean A0O(AbstractC1980jE r8, C1957ir r9, C1957ir r10) {
        if (r9 == null) goto L11;
        if (r9.A01 != r10.A01) goto L9;
        if (r9.A03 == r10.A03) goto L11;
    L9:
        return A0Z(r8, r9.A01, r9.A03, r10.A01, r10.A03);
    L11:
        return A0X(r8);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1958is
    public final boolean A0P(AbstractC1980jE r9, C1957ir r10, C1957ir r11) {
        int r4 = r10.A01;
        int r5 = r10.A03;
        View r3 = r9.A0H;
        if (r11 != null) goto L14;
        int oldLeft = r3.getLeft();
    L5:
        if (r11 != null) goto L13;
        int oldTop = r3.getTop();
    L8:
        if (r9.A0n() == true) goto L16;
        if (r4 != oldLeft) goto L11;
        if (r5 == oldTop) goto L16;
    L11:
        r3.layout(oldLeft, oldTop, r3.getWidth() + oldLeft, r3.getHeight() + oldTop);
        return A0Z(r9, r4, r5, oldLeft, oldTop);
    L16:
        return A0Y(r9);
    L13:
        oldTop = r11.A03;
        goto L8
    L14:
        oldLeft = r11.A01;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1958is
    public final boolean A0Q(AbstractC1980jE r8, C1957ir r9, C1957ir r10) {
        if (r9.A01 != r10.A01) goto L7;
        if (r9.A03 != r10.A03) goto L7;
        A0U(r8);
        return false;
    L7:
        return A0Z(r8, r9.A01, r9.A03, r10.A01, r10.A03);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1958is
    public final boolean A0R(AbstractC1980jE r11, AbstractC1980jE r12, C1957ir r13, C1957ir r14) {
        int r6 = r13.A01;
        int fromLeft = r13.A03;
        if (r12.A0s() == false) goto L9;
        int fromTop = r13.A01;
        int toLeft = r13.A03;
    L5:
        int toTop = A01[1].length();
        if (toTop != 14) goto L8;
        A01[1] = "7F8ns227Orjao7";
        return A0a(r11, r12, r6, fromLeft, fromTop, toLeft);
    L8:
        throw new RuntimeException();
    L9:
        fromTop = r14.A01;
        toLeft = r14.A03;
        goto L5
    }

    public final void A0T(AbstractC1980jE r3) {
        A0K(r3);
    }

    public final void A0U(AbstractC1980jE r3) {
        A0K(r3);
    }

    public final void A0V(AbstractC1980jE r3) {
        A0K(r3);
    }

    public final void A0W(AbstractC1980jE r3, boolean r4) {
        A0K(r3);
    }
}
