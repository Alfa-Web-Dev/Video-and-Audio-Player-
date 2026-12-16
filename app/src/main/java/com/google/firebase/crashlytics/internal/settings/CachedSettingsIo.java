package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class CachedSettingsIo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f42752a;

    public CachedSettingsIo(FileStore r3) {
        this.f42752a = r3.g("com.crashlytics.settings.json");
    }

    private File a() {
        return this.f42752a;
    }

    public JSONObject b() {
        Logger.f().b("Checking for cached settings...");
        FileInputStream r3 = null;
        File r4 = a();     // Catch: Throwable -> L12 Exception -> L14
        if (r4.exists() == false) goto L16;
        FileInputStream r5 = new FileInputStream(r4);     // Catch: Throwable -> L12 Exception -> L14
        JSONObject r6 = new JSONObject(CommonUtils.B(r5));     // Catch: Throwable -> L8 Exception -> L10
        r3 = r5;
    L18:
        CommonUtils.f(r3, "Error while closing settings cache file.");
        return r6;
    L10:
        e = e;
    L20:
        Logger.f().e("Failed to fetch cached settings", e);     // Catch: Throwable -> L8
        CommonUtils.f(r5, "Error while closing settings cache file.");
        return null;
    L16:
        Logger.f().i("Settings file does not exist.");     // Catch: Throwable -> L12 Exception -> L14
        r6 = null;
    L8:
        Throwable th = th;
    L23:
        CommonUtils.f(null, "Error while closing settings cache file.");
        throw th;
    L14:
        e = e;
        r5 = null;
    L12:
        th = move-exception;
        th = th;
        goto L23
    }

    public void c(long r4, JSONObject r6) {
        Logger.f().i("Writing settings to cache file...");
        if (r6 == null) goto L21;
        FileWriter r3 = null;
        r6.put("expires_at", r4);     // Catch: Throwable -> L13 Exception -> L15
        FileWriter r5 = new FileWriter(a());     // Catch: Throwable -> L13 Exception -> L15
        r5.write(r6.toString());     // Catch: Throwable -> L9 Exception -> L11
        r5.flush();     // Catch: Throwable -> L9 Exception -> L11
        CommonUtils.f(r5, "Failed to close settings writer.");
        return;
    L11:
        e = e;
        r3 = r5;
    L16:
        Logger.f().e("Failed to cache settings", e);     // Catch: Throwable -> L13
        CommonUtils.f(r3, "Failed to close settings writer.");
        return;
    L9:
        th = th;
        r3 = r5;
    L19:
        CommonUtils.f(r3, "Failed to close settings writer.");
        throw th;
    L13:
        th = th;
    L15:
        e = e;
        goto L16
    }
}
