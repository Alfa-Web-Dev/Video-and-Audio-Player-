package ads_mobile_sdk;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f2400a;

    public d(int r3) {
        this.f2400a = tf0.a(r3);
    }

    public final void a(String r3, n03 r4) {
        LinkedHashMap r5 = this.f2400a;
        if (r4 == null) goto L7;
        r5.put(r3, r4);
        return;
    L7:
        throw new NullPointerException("provider");
    }
}
