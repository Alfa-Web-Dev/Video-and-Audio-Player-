package ads_mobile_sdk;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public final class ok3 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pk3 f11739a;

    public ok3(pk3 r3) {
        this.f11739a = r3;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r3, IBinder r4) {
        this.f11739a.f12431b.a("ServiceConnectionImpl.onServiceConnected(%s)", new Object[]{r3});
        this.f11739a.b(new mk3(this, r4));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r3) {
        this.f11739a.f12431b.a("ServiceConnectionImpl.onServiceDisconnected(%s)", new Object[]{r3});
        this.f11739a.b(new nk3(this));
    }
}
