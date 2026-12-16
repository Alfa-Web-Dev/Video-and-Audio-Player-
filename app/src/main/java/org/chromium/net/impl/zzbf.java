package org.chromium.net.impl;

import android.app.privatecompute.PccSandboxManager;

/* JADX INFO: loaded from: classes7.dex */
final class zzbf {
    zzbf() {
    }

    public static final boolean a(int r3) {
        PccSandboxManager r4 = b();
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.isPrivateComputeServicesUid(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    private static final PccSandboxManager b() {
        return (PccSandboxManager) org.chromium.base.zze.a().getSystemService(PccSandboxManager.class);
    }
}
