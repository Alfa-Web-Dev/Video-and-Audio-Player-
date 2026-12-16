package com.pgl.ssdk;

import android.content.Context;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes5.dex */
public class ap extends am {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Context f58663n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f58664o;

    public ap(Context r3, int r4) {
        super(r3);
        this.f58663n = r3;
        this.f58664o = r4;
    }

    @Override // com.pgl.ssdk.am
    public String a() {
        int r3 = this.f58664o;
        if (r3 != 222) goto L8;
        StringBuilder r4 = new StringBuilder("/ssdk/v2/r?os=0&ver=8.3.0.0.overseas-rc.1&mode=1&app_ver=");
        r4.append(ab.h(this.f58663n));
        r4.append("&region=");
        r4.append(ad.a());
        r4.append("&did=");
        r4.append(com.pgl.ssdk.ces.c.b());
        r4.append("&aid=");
        String r5 = com.pgl.ssdk.ces.c.a();
    L5:
        r4.append(r5);
        return r4.toString();
    L8:
        if (r3 != 301) goto L10;
        r4 = new StringBuilder("/ssdk/sd/token?os=android&app_id=");
        r4.append(com.pgl.ssdk.ces.c.a());
        r4.append("&did=");
        r4.append(com.pgl.ssdk.ces.c.b());
        r4.append("&app_ver=");
        r4.append(ab.h(this.f58663n));
        r5 = "&platform=android&ver=8.3.0.0.overseas-rc.1&mode=1";
        goto L5
    L10:
        return null;
    }

    @Override // com.pgl.ssdk.am
    public void a(int r3, byte[] r4) {
        int r5 = this.f58664o;     // Catch: Throwable -> L10
        if (r5 != 222) goto L7;
        ((Integer) com.pgl.ssdk.ces.a.meta(Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, null, r4)).getClass();     // Catch: Throwable -> L10
        return;
    L7:
        if (r5 != 301) goto L12;
        a4.a(r4);     // Catch: Throwable -> L10
        return;
    L12:
        return;
    }
}
