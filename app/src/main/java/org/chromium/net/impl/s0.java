package org.chromium.net.impl;

import android.net.http.DnsOptions;
import java.time.Duration;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class s0 {
    public static /* bridge */ /* synthetic */ DnsOptions.StaleDnsOptions.Builder a(DnsOptions.StaleDnsOptions.Builder r3, Duration r4) {
        return r3.setFreshLookupTimeout(r4);
    }
}
