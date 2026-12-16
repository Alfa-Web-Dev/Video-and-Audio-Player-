package org.chromium.net.impl;

import android.net.http.HttpEngine;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class t {
    public static /* bridge */ /* synthetic */ HttpEngine.Builder a(HttpEngine.Builder r3, String r4, int r5, int r6) {
        return r3.addQuicHint(r4, r5, r6);
    }
}
