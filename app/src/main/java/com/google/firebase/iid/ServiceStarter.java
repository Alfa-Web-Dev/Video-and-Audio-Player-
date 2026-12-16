package com.google.firebase.iid;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public class ServiceStarter {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static ServiceStarter f44046c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f44047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f44048b;

    private ServiceStarter() {
        this.f44047a = null;
        this.f44048b = null;
    }

    public static synchronized ServiceStarter a() {
        monitor-enter(ServiceStarter.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f44046c != null) goto L9;
        f44046c = new ServiceStarter();     // Catch: Throwable -> L7
    L9:
        ServiceStarter r3 = f44046c;     // Catch: Throwable -> L7
        monitor-exit(ServiceStarter.class);
        return r3;
    }

    boolean b(Context r3) {
        if (this.f44048b != null) goto L10;
        if (r3.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0) goto L7;
        boolean r4 = true;
    L8:
        this.f44048b = Boolean.valueOf(r4);
        goto L10
    L7:
        r4 = false;
    L10:
        if (this.f44047a.booleanValue() == true) goto L15;
        if (Log.isLoggable("FirebaseInstanceId", 3) == false) goto L15;
        Log.d("FirebaseInstanceId", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
    L15:
        return this.f44048b.booleanValue();
    }

    boolean c(Context r3) {
        if (this.f44047a != null) goto L10;
        if (r3.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") != 0) goto L7;
        boolean r4 = true;
    L8:
        this.f44047a = Boolean.valueOf(r4);
        goto L10
    L7:
        r4 = false;
    L10:
        if (this.f44047a.booleanValue() == true) goto L15;
        if (Log.isLoggable("FirebaseInstanceId", 3) == false) goto L15;
        Log.d("FirebaseInstanceId", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
    L15:
        return this.f44047a.booleanValue();
    }
}
