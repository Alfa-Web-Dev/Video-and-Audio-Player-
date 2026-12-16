package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.CurrentTimeProvider;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
class DefaultSettingsJsonTransform implements SettingsJsonTransform {
    DefaultSettingsJsonTransform() {
    }

    static Settings b(CurrentTimeProvider r12) {
        Settings.SessionData r3 = new Settings.SessionData(8, 4);
        Settings.FeatureFlagData r4 = new Settings.FeatureFlagData(true, false, false);
        return new Settings(r12.a() + ((long) 3600000), r3, r4, 0, 3600, 10.0d, 1.2d, 60);
    }

    @Override // com.google.firebase.crashlytics.internal.settings.SettingsJsonTransform
    public Settings a(CurrentTimeProvider r3, JSONObject r4) {
        return b(r3);
    }
}
