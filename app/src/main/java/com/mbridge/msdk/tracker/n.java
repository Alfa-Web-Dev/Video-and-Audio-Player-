package com.mbridge.msdk.tracker;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class n implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<String, a> f57008a;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f57009a;

        public a(boolean r3) {
            this.f57009a = r3;
        }

        public boolean a() {
            return this.f57009a;
        }
    }

    public n() {
        this.f57008a = new ConcurrentHashMap();
    }

    @Override // com.mbridge.msdk.tracker.f
    public boolean a(e r4) throws Exception {
        if (r4 != null) goto L5;
    L22:
        return false;
    L5:
        if (TextUtils.isEmpty(r4.g()) == true) goto L22;
        String r5 = r4.g();     // Catch: Exception -> L10
        if (this.f57008a.containsKey(r5) == false) goto L12;
        a r6 = this.f57008a.get(r5);     // Catch: Exception -> L10
    L13:
        if (r6 == null) goto L18;
        if (r6.a() == false) goto L18;
        return true;
    L18:
        return false;
    L12:
        a r3 = new a(com.mbridge.msdk.foundation.same.report.c.a(r5));     // Catch: Exception -> L10
        this.f57008a.put(r5, r3);     // Catch: Exception -> L10
        r6 = r3;
    L10:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L22;
        q0.b("TrackManager", "apply", e);
        goto L22
    }
}
