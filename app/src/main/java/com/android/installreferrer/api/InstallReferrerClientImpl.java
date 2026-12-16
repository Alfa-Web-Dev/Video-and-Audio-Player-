package com.android.installreferrer.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import com.android.installreferrer.commons.InstallReferrerCommons;
import com.google.android.finsky.externalreferrer.IGetInstallReferrerService;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class InstallReferrerClientImpl extends InstallReferrerClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f23793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f23794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IGetInstallReferrerService f23795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ServiceConnection f23796d;

    /* JADX INFO: renamed from: com.android.installreferrer.api.InstallReferrerClientImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ClientState {
        public static final int CLOSED = 3;
        public static final int CONNECTED = 2;
        public static final int CONNECTING = 1;
        public static final int DISCONNECTED = 0;
    }

    private final class InstallReferrerServiceConnection implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InstallReferrerStateListener f23797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InstallReferrerClientImpl f23798b;

        /* synthetic */ InstallReferrerServiceConnection(InstallReferrerClientImpl r3, InstallReferrerStateListener r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName r3, IBinder r4) {
            InstallReferrerCommons.logVerbose("InstallReferrerClient", "Install Referrer service connected.");
            InstallReferrerClientImpl.a(this.f23798b, IGetInstallReferrerService.Stub.O(r4));
            InstallReferrerClientImpl.b(this.f23798b, 2);
            this.f23797a.onInstallReferrerSetupFinished(0);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName r3) {
            InstallReferrerCommons.logWarn("InstallReferrerClient", "Install Referrer service disconnected.");
            InstallReferrerClientImpl.a(this.f23798b, null);
            InstallReferrerClientImpl.b(this.f23798b, 0);
            this.f23797a.onInstallReferrerServiceDisconnected();
        }

        private InstallReferrerServiceConnection(InstallReferrerClientImpl r3, InstallReferrerStateListener r4) {
            this.f23798b = r3;
            if (r4 == null) goto L7;
            this.f23797a = r4;
            return;
        L7:
            throw new RuntimeException("Please specify a listener to know when setup is done.");
        }
    }

    public InstallReferrerClientImpl(Context r3) {
        this.f23793a = 0;
        this.f23794b = r3.getApplicationContext();
    }

    static /* synthetic */ IGetInstallReferrerService a(InstallReferrerClientImpl r3, IGetInstallReferrerService r4) {
        r3.f23795c = r4;
        return r4;
    }

    static /* synthetic */ int b(InstallReferrerClientImpl r3, int r4) {
        r3.f23793a = r4;
        return r4;
    }

    private boolean c() {
        if (this.f23794b.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode < 80837300) goto L8;
        return true;
    L8:
        return false;
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public void endConnection() {
        this.f23793a = 3;
        if (this.f23796d == null) goto L5;
        InstallReferrerCommons.logVerbose("InstallReferrerClient", "Unbinding from service.");
        this.f23794b.unbindService(this.f23796d);
        this.f23796d = null;
    L5:
        this.f23795c = null;
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public ReferrerDetails getInstallReferrer() {
        if (isReady() == false) goto L11;
        Bundle r3 = new Bundle();
        r3.putString("package_name", this.f23794b.getPackageName());
        return new ReferrerDetails(this.f23795c.d(r3));
    L7:
        e = move-exception;
        InstallReferrerCommons.logWarn("InstallReferrerClient", "RemoteException getting install referrer information");
        this.f23793a = 0;
        throw e;
    L11:
        throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public boolean isReady() {
        if (this.f23793a == 2) goto L5;
        return false;
    L5:
        if (this.f23795c != null) goto L7;
        return false;
    L7:
        if (this.f23796d == null) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // com.android.installreferrer.api.InstallReferrerClient
    public void startConnection(InstallReferrerStateListener r9) {
        if (isReady() == false) goto L6;
        InstallReferrerCommons.logVerbose("InstallReferrerClient", "Service connection is valid. No need to re-initialize.");
        r9.onInstallReferrerSetupFinished(0);
        return;
    L6:
        int r3 = this.f23793a;
        if (r3 != 1) goto L10;
        InstallReferrerCommons.logWarn("InstallReferrerClient", "Client is already in the process of connecting to the service.");
        r9.onInstallReferrerSetupFinished(3);
        return;
    L10:
        if (r3 != 3) goto L13;
        InstallReferrerCommons.logWarn("InstallReferrerClient", "Client was already closed and can't be reused. Please create another instance.");
        r9.onInstallReferrerSetupFinished(3);
        return;
    L13:
        InstallReferrerCommons.logVerbose("InstallReferrerClient", "Starting install referrer service setup.");
        Intent r4 = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        r4.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        List<ResolveInfo> r5 = this.f23794b.getPackageManager().queryIntentServices(r4, 0);
        if (r5 != null) goto L16;
    L35:
        this.f23793a = 0;
        InstallReferrerCommons.logVerbose("InstallReferrerClient", "Install Referrer service unavailable on device.");
        r9.onInstallReferrerSetupFinished(2);
        return;
    L16:
        if (r5.isEmpty() == true) goto L35;
        ServiceInfo r6 = r5.get(0).serviceInfo;
        if (r6 == null) goto L35;
        String r7 = r6.packageName;
        String r8 = r6.name;
        if ("com.android.vending".equals(r7) == false) goto L33;
        if (r8 == null) goto L33;
        if (c() == false) goto L33;
        Intent r10 = new Intent(r4);
        InstallReferrerServiceConnection r11 = new InstallReferrerServiceConnection(this, r9, null);
        this.f23796d = r11;
        if (this.f23794b.bindService(r10, r11, 1) == false) goto L29;
        InstallReferrerCommons.logVerbose("InstallReferrerClient", "Service was bonded successfully.");
        return;
    L29:
        InstallReferrerCommons.logWarn("InstallReferrerClient", "Connection to service is blocked.");
        this.f23793a = 0;
        r9.onInstallReferrerSetupFinished(1);
        return;
    L31:
        InstallReferrerCommons.logWarn("InstallReferrerClient", "No permission to connect to service.");
        this.f23793a = 0;
        r9.onInstallReferrerSetupFinished(4);
        return;
    L33:
        InstallReferrerCommons.logWarn("InstallReferrerClient", "Play Store missing or incompatible. Version 8.3.73 or later required.");
        this.f23793a = 0;
        r9.onInstallReferrerSetupFinished(2);
    }
}
