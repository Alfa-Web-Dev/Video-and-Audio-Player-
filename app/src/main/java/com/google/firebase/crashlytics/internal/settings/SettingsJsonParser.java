package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CurrentTimeProvider;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class SettingsJsonParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CurrentTimeProvider f42784a;

    SettingsJsonParser(CurrentTimeProvider r3) {
        this.f42784a = r3;
    }

    private static SettingsJsonTransform a(int r3) {
        if (r3 == 3) goto L7;
        Logger.f().d("Could not determine SettingsJsonTransform for settings version " + r3 + ". Using default settings values.");
        return new DefaultSettingsJsonTransform();
    L7:
        return new SettingsV3JsonTransform();
    }

    public Settings b(JSONObject r3) {
        return a(r3.getInt("settings_version")).a(this.f42784a, r3);
    }
}
