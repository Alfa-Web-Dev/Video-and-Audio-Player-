package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.CurrentTimeProvider;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
class SettingsV3JsonTransform implements SettingsJsonTransform {
    SettingsV3JsonTransform() {
    }

    private static Settings.FeatureFlagData b(JSONObject r4) {
        return new Settings.FeatureFlagData(r4.optBoolean("collect_reports", true), r4.optBoolean("collect_anrs", false), r4.optBoolean("collect_build_ids", false));
    }

    private static Settings.SessionData c(JSONObject r3) {
        return new Settings.SessionData(r3.optInt("max_custom_exception_events", 8), 4);
    }

    private static long d(CurrentTimeProvider r4, long r5, JSONObject r7) {
        if (r7.has("expires_at") == false) goto L7;
        return r7.optLong("expires_at");
    L7:
        return r4.a() + (r5 * 1000);
    }

    @Override // com.google.firebase.crashlytics.internal.settings.SettingsJsonTransform
    public Settings a(CurrentTimeProvider r16, JSONObject r17) {
        int r8 = r17.optInt("settings_version", 0);
        int r9 = r17.optInt("cache_duration", 3600);
        double r10 = r17.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double r12 = r17.optDouble("on_demand_backoff_base", 1.2d);
        int r14 = r17.optInt("on_demand_backoff_step_duration_seconds", 60);
        if (r17.has("session") == false) goto L6;
        Settings.SessionData r3 = c(r17.getJSONObject("session"));
    L8:
        return new Settings(d(r16, r9, r17), r3, b(r17.getJSONObject("features")), r8, r9, r10, r12, r14);
    L6:
        r3 = c(new JSONObject());
        goto L8
    }
}
