package org.chromium.net.internal;

import android.os.Trace;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public final class zzd implements AutoCloseable {
    private zzd(String r3) {
        if (r3.length() <= 127) goto L5;
        r3 = String.valueOf(r3.substring(0, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE)).concat("...");
    L5:
        Trace.beginSection(r3);
    }

    public static zzd b(String r3) {
        return new zzd(r3);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        Trace.endSection();
    }
}
