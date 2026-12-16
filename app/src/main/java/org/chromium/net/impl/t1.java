package org.chromium.net.impl;

import android.net.http.BidirectionalStream;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class t1 {
    public static /* bridge */ /* synthetic */ BidirectionalStream.Builder a(BidirectionalStream.Builder r3, boolean r4) {
        return r3.setDelayRequestHeadersUntilFirstFlushEnabled(r4);
    }
}
