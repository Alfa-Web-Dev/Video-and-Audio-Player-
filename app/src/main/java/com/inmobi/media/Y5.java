package com.inmobi.media;

/* JADX INFO: loaded from: classes5.dex */
public final class Y5 {
    public Y5() {
    }

    public static EnumC2776a6 a(int r3) {
        if (400 > r3) goto L9;
        if (500 <= r3) goto L9;
        return EnumC2776a6.f47859f;
    L9:
        if (200 < r3) goto L11;
    L14:
        EnumC2776a6 r4 = (EnumC2776a6) EnumC2776a6.f47856c.get(r3);
        if (r4 == null) goto L17;
        return r4;
    L17:
        return EnumC2776a6.f47857d;
    L11:
        if (300 <= r3) goto L14;
        return EnumC2776a6.f47860g;
    }
}
