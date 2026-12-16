package com.bytedance.adsdk.nf.lej;

import android.util.Pair;

/* JADX INFO: loaded from: classes2.dex */
public class no<T> {
    T nf;
    T qam;

    public no() {
    }

    private static boolean nf(Object r3, Object r4) {
        if (r3 == r4) goto L9;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.equals(r4) == true) goto L12;
        return false;
    L12:
        return true;
    L9:
        return true;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof Pair) == true) goto L5;
        return false;
    L5:
        Pair r5 = (Pair) r4;
        if (nf(r5.first, this.qam) == true) goto L8;
    L11:
        return false;
    L8:
        if (nf(r5.second, this.nf) == false) goto L11;
        return true;
    }

    public int hashCode() {
        T r3 = this.qam;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        T r6 = this.nf;
        if (r6 == null) goto L11;
        r4 = r6.hashCode();
    L11:
        return r5 ^ r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public void qam(T r3, T r4) {
        this.qam = r3;
        this.nf = r4;
    }

    public String toString() {
        return "Pair{" + this.qam + " " + this.nf + "}";
    }
}
