package ads_mobile_sdk;

import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class ht1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ft1 f6580a = null;

    static {
        f6580a = ft1.f5025d;
    }

    public static String a(String r3, int r4, String r5, ft1 r6) {
        String r7 = StringsKt.L1(r3, 1000) + " -- From line " + r4 + " of " + r5;
        int r8 = r6.ordinal();
        if (r8 != 0) goto L5;
        j21.c(r7);
        return r7;
    L5:
        if (r8 != 1) goto L7;
        j21.a(r7, null, null, 6);
        return r7;
    L7:
        if (r8 != 2) goto L9;
        j21.d(r7);
        return r7;
    L9:
        if (r8 == 3) goto L11;
        return r7;
    L11:
        j21.a(r7);
        return r7;
    }
}
