package com.google.firebase.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import com.google.firebase.events.Publisher;

/* JADX INFO: loaded from: classes4.dex */
public class DataCollectionConfigStorage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f44170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f44171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Publisher f44172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f44173d;

    public DataCollectionConfigStorage(Context r3, String r4, Publisher r5) {
        Context r6 = a(r3);
        this.f44170a = r6;
        this.f44171b = r6.getSharedPreferences("com.google.firebase.common.prefs:" + r4, 0);
        this.f44172c = r5;
        this.f44173d = c();
    }

    private static Context a(Context r3) {
        return ContextCompat.createDeviceProtectedStorageContext(r3);
    }

    private boolean c() {
        if (this.f44171b.contains("firebase_data_collection_default_enabled") == false) goto L7;
        return this.f44171b.getBoolean("firebase_data_collection_default_enabled", true);
    L7:
        return d();
    }

    private boolean d() {
        PackageManager r3 = this.f44170a.getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L15
        if (r3 == null) goto L13;
        ApplicationInfo r4 = r3.getApplicationInfo(this.f44170a.getPackageName(), 128);     // Catch: PackageManager.NameNotFoundException -> L15
        if (r4 == null) goto L18;
        Bundle r5 = r4.metaData;     // Catch: PackageManager.NameNotFoundException -> L15
        if (r5 != null) goto L10;
        return true;
    L10:
        if (r5.containsKey("firebase_data_collection_default_enabled") == false) goto L20;
        return r4.metaData.getBoolean("firebase_data_collection_default_enabled");
    L20:
        return true;
    L18:
        return true;
    L13:
        return true;
    L21:
        return true;
    }

    public synchronized boolean b() {
        monitor-enter(this);
        boolean r3 = this.f44173d;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }
}
