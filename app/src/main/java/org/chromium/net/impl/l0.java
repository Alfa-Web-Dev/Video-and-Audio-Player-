package org.chromium.net.impl;

import android.net.http.QuicOptions;
import java.time.Duration;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class l0 {
    public static /* bridge */ /* synthetic */ QuicOptions.Builder a(QuicOptions.Builder r3, Duration r4) {
        return r3.setIdleConnectionTimeout(r4);
    }
}
