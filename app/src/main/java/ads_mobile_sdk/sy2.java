package ads_mobile_sdk;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class sy2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final bx1 f14950c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Intent f14951d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final pk3 f14952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14953b;

    static {
        f14950c = new bx1("PrewarmService");
        f14951d = new Intent("com.google.android.play.core.prewarm.BIND_PREWARM_SERVICE").setPackage("com.android.vending");
    }

    public sy2(Context r6) {
        if (mr2.a(r6) == false) goto L5;
        this.f14952a = new pk3(r6.getApplicationContext(), f14950c, f14951d, new fm4());
    L6:
        this.f14953b = r6.getPackageName();
        return;
    L5:
        this.f14952a = null;
        goto L6
    }

    public static ArrayList a(qu2 r4) {
        ArrayList r3 = new ArrayList();
        r4.getClass();
        Iterator r5 = new ArrayList(r4.f13316a).iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        String r6 = (String) r5.next();
        Bundle r7 = new Bundle();
        r7.putString("url", r6);
        r3.add(r7);
        goto L4
    L6:
        return r3;
    }
}
