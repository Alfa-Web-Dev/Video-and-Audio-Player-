package org.chromium.net.impl;

import android.net.http.BidirectionalStream;
import android.net.http.BidirectionalStream$Callback;
import android.net.http.HttpEngine;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class p1 {
    public static /* bridge */ /* synthetic */ BidirectionalStream.Builder a(HttpEngine r3, String r4, Executor r5, BidirectionalStream$Callback r6) {
        return r3.newBidirectionalStreamBuilder(r4, r5, r6);
    }
}
