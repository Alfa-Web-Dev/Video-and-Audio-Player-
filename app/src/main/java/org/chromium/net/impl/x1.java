package org.chromium.net.impl;

import android.net.http.NetworkException;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class x1 {
    public static /* bridge */ /* synthetic */ boolean a(NetworkException r3) {
        return r3.isImmediatelyRetryable();
    }
}
