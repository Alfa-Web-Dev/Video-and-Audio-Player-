package org.chromium.net.impl;

import java.util.concurrent.Executor;
import org.chromium.net.RequestFinishedInfo;

/* JADX INFO: loaded from: classes7.dex */
public final class zzex extends RequestFinishedInfo.Listener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RequestFinishedInfo.Listener f98284a;

    public zzex(RequestFinishedInfo.Listener r3) {
        super(r3.getExecutor());
        this.f98284a = r3;
    }

    @Override // org.chromium.net.RequestFinishedInfo.Listener
    public final Executor getExecutor() {
        return this.f98284a.getExecutor();
    }

    @Override // org.chromium.net.RequestFinishedInfo.Listener
    public final void onRequestFinished(RequestFinishedInfo r3) {
        this.f98284a.onRequestFinished(r3);
    }
}
