package ads_mobile_sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.RemoteException;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class xj1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f18394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public wj1 f18395b;

    public xj1(Context r3) {
        Intrinsics.h(r3, "context");
        this.f18394a = r3;
    }

    public final c73 a() {
        wj1 r3 = this.f18395b;     // Catch: RemoteException -> L14
        if (r3 != null) goto L5;
        return null;
    L5:
        if (r3.f17720a == 2) goto L7;
        return null;
    L7:
        if (r3.f17723d != null) goto L9;
        return null;
    L9:
        if (r3.f17724e == null) goto L19;
        return r3.a();
    L19:
        return null;
    L20:
        return null;
    }

    public final void a(kk1 r9) {
        Intrinsics.h(r9, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Context r3 = this.f18394a;
        if (r3 == null) goto L40;
        wj1 r4 = new wj1(r3);
        int r5 = r4.f17720a;
        if (r5 != 2) goto L12;
        if (r4.f17723d == null) goto L12;
        if (r4.f17724e == null) goto L12;
        zj1.a("Service connection is valid. No need to re-initialize.");
        r9.a(0);
    L37:
        this.f18395b = r4;
        return;
    L12:
        if (r5 != 1) goto L14;
        zj1.b("Client is already in the process of connecting to the service.");
        r9.a(3);
        goto L37
    L14:
        if (r5 != 3) goto L16;
        zj1.b("Client was already closed and can't be reused. Please create another instance.");
        r9.a(3);
        goto L37
    L16:
        zj1.a("Starting install referrer service setup.");
        Intent r6 = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        r6.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        List<ResolveInfo> r7 = r4.f17721b.getPackageManager().queryIntentServices(r6, 0);
        if (r7 != null) goto L19;
    L36:
        r4.f17720a = 0;
        zj1.a("Install Referrer service unavailable on device.");
        r9.a(2);
        goto L37
    L19:
        if (r7.isEmpty() == true) goto L36;
        ServiceInfo r8 = r7.get(0).serviceInfo;
        if (r8 == null) goto L36;
        String r10 = r8.packageName;
        String r11 = r8.name;
        if ("com.android.vending".equals(r10) == false) goto L35;
        if (r11 == null) goto L35;
        if (r4.f17721b.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode < 80837300) goto L35;
        Intent r12 = new Intent(r6);
        vj1 r13 = new vj1(r4, r9);
        r4.f17724e = r13;
        if (r4.f17721b.bindService(r12, r13, 1) == false) goto L33;
        zj1.a("Service was bonded successfully.");
        goto L37
    L33:
        zj1.b("Connection to service is blocked.");
        r4.f17720a = 0;
        r9.a(1);
    L34:
        zj1.b("No permission to connect to service.");
        r4.f17720a = 0;
        r9.a(4);
    L35:
        zj1.b("Play Store missing or incompatible. Version 8.3.73 or later required.");
        r4.f17720a = 0;
        r9.a(2);
        goto L37
    L40:
        throw new IllegalArgumentException("Please provide a valid Context.");
    }
}
