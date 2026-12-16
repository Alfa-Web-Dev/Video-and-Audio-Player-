package ads_mobile_sdk;

import com.google.common.io.BaseEncoding;

/* JADX INFO: loaded from: classes.dex */
public abstract class ej {
    public static BaseEncoding a(boolean r3) {
        if (r3 == false) goto L6;
        return BaseEncoding.c().r();
    L6:
        return BaseEncoding.b();
    }

    public static byte[] b(String r3, boolean r4) {
        byte[] r5 = a(r4).d(r3);
        if (r5.length == 0) goto L5;
    L9:
        return r5;
    L5:
        if (r3.length() <= 0) goto L9;
        throw new IllegalArgumentException("Unable to decode ".concat(r3));
    }
}
