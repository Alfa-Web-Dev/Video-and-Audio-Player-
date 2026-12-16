package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import com.facebook.internal.NativeProtocol;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class zzy implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ SplitInstallRequest f34940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzaa f34941b;

    zzy(zzaa r3, SplitInstallRequest r4) {
        this.f34941b = r3;
        this.f34940a = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzx r3 = zzaa.e(this.f34941b);
        List r4 = this.f34940a.b();
        List r5 = zzaa.f(this.f34940a.a());
        Bundle r6 = new Bundle();
        r6.putInt("session_id", 0);
        r6.putInt("status", 5);
        r6.putInt(NativeProtocol.BRIDGE_ARG_ERROR_CODE, 0);
        if (r4.isEmpty() == true) goto L6;
        r6.putStringArrayList("module_names", new ArrayList(r4));
    L6:
        if (r5.isEmpty() == true) goto L8;
        r6.putStringArrayList("languages", new ArrayList(r5));
    L8:
        r6.putLong("total_bytes_to_download", 0);
        r6.putLong("bytes_downloaded", 0);
        r3.j(SplitInstallSessionState.n(r6));
    }
}
