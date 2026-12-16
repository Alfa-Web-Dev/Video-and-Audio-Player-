package com.google.firebase.messaging;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.cloudmessaging.Rpc;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.installations.InstallationTokenResult;
import com.google.firebase.platforminfo.UserAgentPublisher;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
class GmsRpc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FirebaseApp f44251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Metadata f44252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rpc f44253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Provider f44254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider f44255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final FirebaseInstallationsApi f44256f;

    GmsRpc(FirebaseApp r8, Metadata r9, Provider r10, Provider r11, FirebaseInstallationsApi r12) {
        this(r8, r9, new Rpc(r8.k()), r10, r11, r12);
    }

    public static /* synthetic */ String a(GmsRpc r3, Task r4) {
        r3.getClass();
        return r3.g((Bundle) r4.getResult(IOException.class));
    }

    private static String b(byte[] r3) {
        return Base64.encodeToString(r3, 11);
    }

    private Task c(Task r3) {
        return r3.continueWith(new androidx.media3.exoplayer.dash.offline.b(), new u(this));
    }

    private String d() {
        String r3 = this.f44251a.m();
        return b(MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1).digest(r3.getBytes()));
    L5:
        return "[HASH-ERROR]";
    }

    private String g(Bundle r4) {
        if (r4 == null) goto L20;
        String r3 = r4.getString("registration_id");
        if (r3 == null) goto L7;
        return r3;
    L7:
        String r5 = r4.getString("unregistered");
        if (r5 == null) goto L10;
        return r5;
    L10:
        String r6 = r4.getString("error");
        if ("RST".equals(r6) == true) goto L18;
        if (r6 != null) goto L14;
        Log.w("FirebaseMessaging", "Unexpected response: " + r4, new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    L14:
        throw new IOException(r6);
    L18:
        throw new IOException("INSTANCE_ID_RESET");
    L20:
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    static boolean h(String r3) {
        if ("SERVICE_NOT_AVAILABLE".equals(r3) == false) goto L5;
        return true;
    L5:
        if ("INTERNAL_SERVER_ERROR".equals(r3) == false) goto L7;
        return true;
    L7:
        if ("InternalServerError".equals(r3) == true) goto L14;
        return false;
    L14:
        return true;
    }

    private void i(String r3, String r4, Bundle r5) {
        r5.putString("scope", r4);
        r5.putString("sender", r3);
        r5.putString("subtype", r3);
        r5.putString("gmp_app_id", this.f44251a.n().c());
        r5.putString("gmsv", Integer.toString(this.f44252b.d()));
        r5.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        r5.putString("app_ver", this.f44252b.a());
        r5.putString("app_ver_name", this.f44252b.b());
        r5.putString("firebase-app-name-hash", d());
        String r6 = ((InstallationTokenResult) Tasks.await(this.f44256f.a(false))).b();     // Catch: InterruptedException -> L6 ExecutionException -> L8
        if (TextUtils.isEmpty(r6) == true) goto L10;
        r5.putString("Goog-Firebase-Installations-Auth", r6);     // Catch: InterruptedException -> L6 ExecutionException -> L8
    L20:
    L13:
        r5.putString("appid", (String) Tasks.await(this.f44256f.getId()));
        r5.putString("cliv", "fcm-25.0.1");
        HeartBeatInfo r7 = (HeartBeatInfo) this.f44255e.get();
        UserAgentPublisher r8 = (UserAgentPublisher) this.f44254d.get();
        if (r7 == null) goto L23;
        if (r8 == null) goto L24;
        HeartBeatInfo.HeartBeat r9 = r7.a("fire-iid");
        if (r9 == HeartBeatInfo.HeartBeat.f43970b) goto L25;
        r5.putString("Firebase-Client-Log-Type", Integer.toString(r9.h()));
        r5.putString("Firebase-Client", r8.a());
        return;
    L25:
        return;
    L24:
        return;
    L23:
        return;
    L10:
        Log.w("FirebaseMessaging", "FIS auth token is empty");     // Catch: InterruptedException -> L6 ExecutionException -> L8
    L6:
        e = e;
    L12:
        Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
    L8:
        e = e;
        goto L12
    }

    private Task k(String r3, String r4, Bundle r5) {
        i(r3, r4, r5);     // Catch: Throwable -> L5 InterruptedException -> L7
        return this.f44253c.send(r5);
    L5:
        e = move-exception;
        return Tasks.forException(e);
    }

    Task e() {
        return this.f44253c.getProxiedNotificationData();
    }

    Task f() {
        return c(k(Metadata.c(this.f44251a), ProxyConfig.MATCH_ALL_SCHEMES, new Bundle()));
    }

    Task j(boolean r3) {
        return this.f44253c.setRetainProxiedNotifications(r3);
    }

    Task l(String r5, String r6) {
        Bundle r3 = new Bundle();
        r3.putString("gcm.topic", "/topics/" + r6);
        return c(k(r5, "/topics/" + r6, r3));
    }

    Task m(String r5, String r6) {
        Bundle r3 = new Bundle();
        r3.putString("gcm.topic", "/topics/" + r6);
        r3.putString("delete", "1");
        return c(k(r5, "/topics/" + r6, r3));
    }

    GmsRpc(FirebaseApp r3, Metadata r4, Rpc r5, Provider r6, Provider r7, FirebaseInstallationsApi r8) {
        this.f44251a = r3;
        this.f44252b = r4;
        this.f44253c = r5;
        this.f44254d = r6;
        this.f44255e = r7;
        this.f44256f = r8;
    }
}
