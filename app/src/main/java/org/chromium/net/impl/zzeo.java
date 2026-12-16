package org.chromium.net.impl;

import java.util.Collection;
import java.util.Collections;
import org.chromium.net.CronetException;
import org.chromium.net.RequestFinishedInfo;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes7.dex */
public class zzeo extends RequestFinishedInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f98238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Collection f98239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RequestFinishedInfo.Metrics f98240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f98241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final UrlResponseInfo f98242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CronetException f98243f;

    public zzeo(String r3, Collection r4, RequestFinishedInfo.Metrics r5, int r6, UrlResponseInfo r7, CronetException r8) {
        this.f98238a = r3;
        this.f98239b = r4;
        this.f98240c = r5;
        this.f98241d = r6;
        this.f98242e = r7;
        this.f98243f = r8;
    }

    @Override // org.chromium.net.RequestFinishedInfo
    public final Collection getAnnotations() {
        Collection r3 = this.f98239b;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return Collections.EMPTY_LIST;
    }

    @Override // org.chromium.net.RequestFinishedInfo
    public final CronetException getException() {
        return this.f98243f;
    }

    @Override // org.chromium.net.RequestFinishedInfo
    public final int getFinishedReason() {
        return this.f98241d;
    }

    @Override // org.chromium.net.RequestFinishedInfo
    public RequestFinishedInfo.Metrics getMetrics() {
        return this.f98240c;
    }

    @Override // org.chromium.net.RequestFinishedInfo
    public final UrlResponseInfo getResponseInfo() {
        return this.f98242e;
    }

    @Override // org.chromium.net.RequestFinishedInfo
    public final String getUrl() {
        return this.f98238a;
    }
}
