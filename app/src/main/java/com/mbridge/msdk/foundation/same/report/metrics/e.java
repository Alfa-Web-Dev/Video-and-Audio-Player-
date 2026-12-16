package com.mbridge.msdk.foundation.same.report.metrics;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, String> f54055a;

    public e() {
        this.f54055a = new HashMap();
    }

    public void a(String r3, Object r4) {
        if (TextUtils.isEmpty(r3) == true) goto L21;
        if (r4 == null) goto L24;
    L12:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L23;
        e.printStackTrace();
        return;
    L23:
        return;
    L7:
        if ((r4 instanceof String) == true) goto L9;
        this.f54055a.put(r3, r4 + "");     // Catch: Exception -> L12
        return;
    L9:
        if (TextUtils.isEmpty((String) r4) == true) goto L22;
        this.f54055a.put(r3, (String) r4);     // Catch: Exception -> L12
        return;
    L22:
        return;
    L24:
        return;
    }

    public Object b(String r3) {
        return this.f54055a.get(r3);
    }

    public void c(String r3) {
        if (this.f54055a != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L9;
        this.f54055a.remove(r3);
        return;
    }

    public boolean a(String r3) {
        return this.f54055a.containsKey(r3);
    }

    public Map<String, String> a() {
        return this.f54055a;
    }

    public void a(e r3) {
        if (r3 == null) goto L9;
        Map<String, String> r4 = r3.f54055a;
        if (r4 == null) goto L10;
        Map<String, String> r5 = this.f54055a;
        if (r5 == null) goto L11;
        r5.putAll(r4);
        return;
    L11:
        return;
    L10:
        return;
    }

    public void a(Map r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.size() <= 0) goto L8;
        this.f54055a.putAll(r3);
        return;
    }
}
