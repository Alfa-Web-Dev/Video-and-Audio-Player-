package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public abstract class rj2 {
    public static void a() {
        if (sg2.f14496a.f16791a == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("Method called before OM SDK activation");
    }

    public static void b(Object r3, String r4) {
        if (r3 == null) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r4);
    }
}
