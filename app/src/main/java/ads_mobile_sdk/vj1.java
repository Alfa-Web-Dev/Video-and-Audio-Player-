package ads_mobile_sdk;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final class vj1 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fk1 f16892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ wj1 f16893b;

    public vj1(wj1 r3, kk1 r4) {
        this.f16893b = r3;
        this.f16892a = r4;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r3, IBinder r4) {
        zj1.a("Install Referrer service connected.");
        wj1 r5 = this.f16893b;
        int r6 = ib1.f6917i;
        if (r4 != null) goto L5;
        jb1 r7 = null;
    L9:
        r5.f17723d = r7;
        this.f16893b.f17720a = 2;
        ((kk1) this.f16892a).a(0);
        return;
    L5:
        IInterface r8 = r4.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
        if ((r8 instanceof jb1) == false) goto L8;
        r7 = (jb1) r8;
        goto L9
    L8:
        r7 = new hb1(r4);
        goto L9
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r3) {
        zj1.b("Install Referrer service disconnected.");
        wj1 r4 = this.f16893b;
        r4.f17723d = null;
        r4.f17720a = 0;
        this.f16892a.getClass();
    }
}
