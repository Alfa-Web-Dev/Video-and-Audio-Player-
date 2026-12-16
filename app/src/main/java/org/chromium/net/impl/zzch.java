package org.chromium.net.impl;

import android.content.Context;

/* JADX INFO: loaded from: classes7.dex */
public final class zzch {
    public static org.chromium.net.internal.zzad a(Context r3, CronetLogger.CronetSource r4) {
        boolean r5 = zzbe.b(r3, r4);
        return org.chromium.net.internal.zzab.a(r3, ImplVersion.getCronetVersion(), false, r5);
    }
}
