package ads_mobile_sdk;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class w71 extends z11 implements h02 {
    private static final w71 DEFAULT_INSTANCE = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f17447c = 1;
    private String action_;

    static {
        w71 r3 = new w71();
        DEFAULT_INSTANCE = r3;
        z11.a(w71.class, r3);
    }

    public w71() {
        this.action_ = "";
    }

    static /* bridge */ /* synthetic */ w71 X() {
        return DEFAULT_INSTANCE;
    }

    public static v71 v() {
        return (v71) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.z11
    public final Object a(z11.d r3, Object r4, Object r5) {
        int r6 = u71.f15872a[r3.ordinal()];
        if (r6 == 1) goto L23;
        if (r6 == 2) goto L21;
        if (r6 != 3) goto L9;
        w71 r7 = DEFAULT_INSTANCE;
        return z11.a(r7, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"action_"});
    L9:
        if (r6 == 4) goto L17;
        if (r6 == 5) goto L15;
        return null;
    L15:
        return z11.b(w71.class);
    L17:
        return DEFAULT_INSTANCE;
    L21:
        return new v71();
    L23:
        return new w71();
    }

    public final void b(String r3) {
        Objects.requireNonNull(r3);
        this.action_ = r3;
    }
}
