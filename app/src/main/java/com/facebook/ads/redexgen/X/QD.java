package com.facebook.ads.redexgen.X;

import android.media.metrics.LogSessionId;
import java.util.Objects;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class QD {
    public static final QD A03 = null;
    public final String A00;
    public final QC A01;
    public final Object A02;

    static {
        if (N1.A02 >= 31) goto L7;
        QD r3 = new QD("");
    L5:
        A03 = r3;
        return;
    L7:
        r3 = new QD(QC.A01, "");
        goto L5
    }

    public QD(QC r3, String r4) {
        this.A01 = r3;
        this.A00 = r4;
        this.A02 = new Object();
    }

    public QD(String r3) {
        if (N1.A02 >= 31) goto L7;
        boolean r4 = true;
    L5:
        AbstractC1062Ln.A08(r4);
        this.A00 = r3;
        this.A01 = null;
        this.A02 = new Object();
        return;
    L7:
        r4 = false;
        goto L5
    }

    public final LogSessionId A00() {
        return ((QC) AbstractC1062Ln.A01(this.A01)).A00;
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof QD) == true) goto L8;
        return false;
    L8:
        QD r5 = (QD) r4;
        if (Objects.equals(this.A00, r5.A00) == true) goto L11;
    L15:
        return false;
    L11:
        if (Objects.equals(this.A01, r5.A01) == false) goto L15;
        if (Objects.equals(this.A02, r5.A02) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.A00, this.A01, this.A02});
    }
}
