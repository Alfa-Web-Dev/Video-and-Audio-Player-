package org.chromium.net.impl;

import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresExtension;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import org.chromium.net.NetError;
import org.chromium.net.NetworkException;

/* JADX INFO: loaded from: classes7.dex */
@RequiresExtension(extension = 31, version = 7)
@RequiresApi(31)
final class zzj extends NetworkException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final android.net.http.NetworkException f98298a;

    zzj(android.net.http.NetworkException r3, boolean r4) {
        super(y1.a(r3), null);
        this.f98298a = r3;
        a(this, r3);
        if (r4 == false) goto L5;
        return;
    L5:
        if (l.a(r3) == true) goto L8;
        return;
    L8:
        throw new IllegalArgumentException("Translating QuicException as NetworkException results in loss of information. Make sure you handle QuicException first. See the stacktrace for where the translation is being performed, and the cause for the exception being translated.", r3);
    }

    static void a(Throwable r3, Throwable r4) {
        r3.addSuppressed(r4);
        Set r5 = Collections.newSetFromMap(new IdentityHashMap());
    L4:
        if (r4.getCause() == null) goto L8;
        if (r5.add(r4.getCause()) == false) goto L8;
        r4 = r4.getCause();
    L8:
        r3.setStackTrace(r4.getStackTrace());
    }

    @Override // org.chromium.net.NetworkException
    public final int getCronetInternalErrorCode() {
        return NetError.ERR_HTTPENGINE_PROVIDER_IN_USE;
    }

    @Override // org.chromium.net.NetworkException
    public final int getErrorCode() {
        return androidx.media3.datasource.c0.a(this.f98298a);
    }

    @Override // org.chromium.net.NetworkException
    public final boolean immediatelyRetryable() {
        return x1.a(this.f98298a);
    }
}
