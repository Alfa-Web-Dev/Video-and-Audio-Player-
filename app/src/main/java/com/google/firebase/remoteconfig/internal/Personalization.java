package com.google.firebase.remoteconfig.internal;

import android.os.Bundle;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.inject.Provider;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class Personalization {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f44625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f44626b;

    public Personalization(Provider r3) {
        this.f44626b = Collections.synchronizedMap(new HashMap());
        this.f44625a = r3;
    }

    public void a(String r6, ConfigContainer r7) {
        AnalyticsConnector r3 = (AnalyticsConnector) this.f44625a.get();
        if (r3 == null) goto L32;
        JSONObject r4 = r7.i();
        if (r4.length() < 1) goto L33;
        JSONObject r8 = r7.g();
        if (r8.length() < 1) goto L34;
        JSONObject r5 = r4.optJSONObject(r6);
        if (r5 == null) goto L35;
        String r9 = r5.optString("choiceId");
        if (r9.isEmpty() == false) goto L17;
        return;
    L17:
        Map r10 = this.f44626b;
        monitor-enter(r10);
    L23:
        th = move-exception;
        throw th;
    L20:
        if (r9.equals(this.f44626b.get(r6)) == false) goto L25;
        monitor-exit(r10);     // Catch: Throwable -> L23
        return;
    L25:
        this.f44626b.put(r6, r9);     // Catch: Throwable -> L23
        monitor-exit(r10);     // Catch: Throwable -> L23
        Bundle r11 = new Bundle();
        r11.putString("arm_key", r6);
        r11.putString("arm_value", r8.optString(r6));
        r11.putString("personalization_id", r5.optString("personalizationId"));
        r11.putInt("arm_index", r5.optInt("armIndex", -1));
        r11.putString("group", r5.optString("group"));
        r3.a("fp", "personalization_assignment", r11);
        Bundle r12 = new Bundle();
        r12.putString("_fpid", r9);
        r3.a("fp", "_fpc", r12);
        return;
    L35:
        return;
    L34:
        return;
    L33:
        return;
    }
}
