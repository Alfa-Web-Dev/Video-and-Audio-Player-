package org.chromium.net.impl;

import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresExtension;
import org.chromium.net.CallbackException;

/* JADX INFO: loaded from: classes7.dex */
@RequiresExtension(extension = 31, version = 7)
@RequiresApi(31)
final class zzc extends CallbackException {
    protected zzc(android.net.http.CallbackException r3) {
        super(r.a(r3), s.a(r3));
    }
}
