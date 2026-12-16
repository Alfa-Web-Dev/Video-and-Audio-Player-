package org.chromium.net.impl;

import android.net.http.DnsOptions;
import java.time.Duration;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class d0 {
    public static /* bridge */ /* synthetic */ DnsOptions.Builder a(DnsOptions.Builder r3, Duration r4) {
        return r3.setPersistHostCachePeriod(r4);
    }
}
