package org.chromium.net.internal.com.google.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
final class zzbi {
    zzbi() {
    }

    public static final List a(Object r3, long r4) {
        zzax r5 = (zzax) zzcu.f(r3, r4);
        if (r5.zzc() == true) goto L10;
        int r6 = r5.size();
        if (r6 != 0) goto L7;
        int r7 = 10;
    L8:
        zzax r8 = r5.zzd(r7);
        zzcu.o(r3, r4, r8);
        return r8;
    L7:
        r7 = r6 + r6;
        goto L8
    L10:
        return r5;
    }
}
