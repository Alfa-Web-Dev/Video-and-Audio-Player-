package org.chromium.net.internal.com.google.protobuf;

/* JADX INFO: loaded from: classes7.dex */
final class zzbo {
    zzbo() {
    }

    public static final Object a(Object r3, Object r4) {
        zzbn r5 = (zzbn) r3;
        zzbn r6 = (zzbn) r4;
        if (r6.isEmpty() == false) goto L5;
    L8:
        return r5;
    L5:
        if (r5.n() == true) goto L7;
        r5 = r5.i();
    L7:
        r5.m(r6);
        goto L8
    }
}
