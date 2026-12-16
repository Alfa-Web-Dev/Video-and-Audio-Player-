package com.bytedance.sdk.component.adexpress.dynamic.sh;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class xi {
    public float nf;
    public float qam;

    public xi(float r3, float r4) {
        this.qam = r3;
        this.nf = r4;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L15;
        xi r6 = (xi) r5;
        if (Float.compare(r6.qam, this.qam) != 0) goto L15;
        if (Float.compare(r6.nf, this.nf) != 0) goto L15;
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.qam), Float.valueOf(this.nf)});
    }
}
