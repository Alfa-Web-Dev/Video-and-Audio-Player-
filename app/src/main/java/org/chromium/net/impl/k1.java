package org.chromium.net.impl;

import android.net.Network;
import android.net.http.UrlRequest;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class k1 {
    public static /* bridge */ /* synthetic */ UrlRequest.Builder a(UrlRequest.Builder r3, Network r4) {
        return r3.bindToNetwork(r4);
    }
}
