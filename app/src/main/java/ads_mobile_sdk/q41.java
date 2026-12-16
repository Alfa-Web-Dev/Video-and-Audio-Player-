package ads_mobile_sdk;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class q41 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q41 f12802a = null;

    static {
        f12802a = new q41();
    }

    public q41() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object r3) {
        String r4 = (String) r3;
        if (r4 != null) goto L5;
    L8:
        boolean r5 = true;
    L10:
        return Boolean.valueOf(!r5);
    L5:
        if (r4.length() == 0) goto L8;
        r5 = false;
        goto L10
    }
}
