package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import com.facebook.internal.NativeProtocol;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.splitinstall.internal.zzbp;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class zzbb extends zzbp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TaskCompletionSource f34888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzbc f34889b;

    zzbb(zzbc r3, TaskCompletionSource r4) {
        this.f34889b = r3;
        this.f34888a = r4;
    }

    public void C(int r3, Bundle r4) {
        this.f34889b.f34893b.u(this.f34888a);
        zzbc.d().d("onStartInstall(%d)", new Object[]{Integer.valueOf(r3)});
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzbq
    public final void D(Bundle r3) {
        this.f34889b.f34893b.u(this.f34888a);
        zzbc.d().d("onCompleteInstallForAppUpdate", new Object[0]);
    }

    public void E(int r3, Bundle r4) {
        this.f34889b.f34893b.u(this.f34888a);
        zzbc.d().d("onGetSession(%d)", new Object[]{Integer.valueOf(r3)});
    }

    public void a(Bundle r3) {
        this.f34889b.f34893b.u(this.f34888a);
        zzbc.d().d("onDeferredInstall", new Object[0]);
    }

    public void s(Bundle r3) {
        this.f34889b.f34893b.u(this.f34888a);
        zzbc.d().d("onDeferredLanguageInstall", new Object[0]);
    }

    public void x(List r3) {
        this.f34889b.f34893b.u(this.f34888a);
        zzbc.d().d("onGetSessionStates", new Object[0]);
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzbq
    public final void y(int r3, Bundle r4) {
        this.f34889b.f34893b.u(this.f34888a);
        zzbc.d().d("onCompleteInstall(%d)", new Object[]{Integer.valueOf(r3)});
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzbq
    public final void z(Bundle r4) {
        this.f34889b.f34893b.u(this.f34888a);
        int r5 = r4.getInt(NativeProtocol.BRIDGE_ARG_ERROR_CODE);
        zzbc.d().b("onError(%d)", new Object[]{Integer.valueOf(r5)});
        this.f34888a.trySetException(new SplitInstallException(r5));
    }

    public void zzb(int r3, Bundle r4) {
        this.f34889b.f34893b.u(this.f34888a);
        zzbc.d().d("onCancelInstall(%d)", new Object[]{Integer.valueOf(r3)});
    }

    public void zze(Bundle r3) {
        this.f34889b.f34893b.u(this.f34888a);
        zzbc.d().d("onDeferredLanguageUninstall", new Object[0]);
    }

    public void zzf(Bundle r3) {
        this.f34889b.f34893b.u(this.f34888a);
        zzbc.d().d("onDeferredUninstall", new Object[0]);
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzbq
    public final void zzm(Bundle r3) {
        this.f34889b.f34893b.u(this.f34888a);
        zzbc.d().d("onGetSplitsForAppUpdate", new Object[0]);
    }
}
