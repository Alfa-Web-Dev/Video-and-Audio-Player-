package org.chromium.net.impl;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Executor;
import org.chromium.net.BidirectionalStream;
import org.chromium.net.ExperimentalBidirectionalStream;
import org.chromium.net.ExperimentalCronetEngine;
import org.chromium.net.ExperimentalUrlRequest;
import org.chromium.net.RequestFinishedInfo;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UrlRequest;

/* JADX INFO: loaded from: classes7.dex */
public abstract class CronetEngineBase extends ExperimentalCronetEngine {
    public CronetEngineBase() {
    }

    protected abstract ExperimentalBidirectionalStream a(String r3, BidirectionalStream.Callback r4, Executor r5, String r6, List r7, int r8, boolean r9, Collection r10, boolean r11, int r12, boolean r13, int r14, long r15);

    protected abstract ExperimentalUrlRequest b(String r3, UrlRequest.Callback r4, Executor r5, int r6, Collection r7, boolean r8, boolean r9, boolean r10, boolean r11, int r12, boolean r13, int r14, RequestFinishedInfo.Listener r15, int r16, long r17, String r18, ArrayList r19, UploadDataProvider r110, Executor r20, byte[] r21, ByteBuffer r22, String r23);

    @Override // org.chromium.net.ExperimentalCronetEngine, org.chromium.net.CronetEngine
    public /* bridge */ /* synthetic */ BidirectionalStream.Builder newBidirectionalStreamBuilder(String r3, BidirectionalStream.Callback r4, Executor r5) {
        return super.newBidirectionalStreamBuilder(r3, r4, r5);
    }

    @Override // org.chromium.net.ExperimentalCronetEngine, org.chromium.net.CronetEngine
    public ExperimentalUrlRequest.Builder newUrlRequestBuilder(String r3, UrlRequest.Callback r4, Executor r5) {
        return new zzep(r3, r4, r5, this);
    }

    @Override // org.chromium.net.ExperimentalCronetEngine, org.chromium.net.CronetEngine
    public /* bridge */ /* synthetic */ UrlRequest.Builder newUrlRequestBuilder(String r3, UrlRequest.Callback r4, Executor r5) {
        return newUrlRequestBuilder(r3, r4, r5);
    }
}
