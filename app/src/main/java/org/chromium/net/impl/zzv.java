package org.chromium.net.impl;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.Executor;
import org.chromium.net.BidirectionalStream;
import org.chromium.net.ExperimentalBidirectionalStream;

/* JADX INFO: loaded from: classes7.dex */
public final class zzv extends ExperimentalBidirectionalStream.Builder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CronetEngineBase f98322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f98323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final BidirectionalStream.Callback f98324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f98325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayList f98326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f98327f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f98328g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f98329h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Collection f98330i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f98331j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f98332k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f98333l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f98334m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f98335n;

    zzv(String r3, BidirectionalStream.Callback r4, Executor r5, CronetEngineBase r6) {
        this.f98326e = new ArrayList();
        this.f98327f = "POST";
        this.f98328g = 3;
        this.f98335n = -1;
        Objects.requireNonNull(r3, "URL is required.");
        this.f98323b = r3;
        Objects.requireNonNull(r4, "Callback is required.");
        this.f98324c = r4;
        Objects.requireNonNull(r5, "Executor is required.");
        this.f98325d = r5;
        Objects.requireNonNull(r6, "CronetEngine is required.");
        this.f98322a = r6;
    }

    public final zzv a(String r3, String r4) {
        Objects.requireNonNull(r3, "Invalid header name.");
        Objects.requireNonNull(r4, "Invalid header value.");
        AbstractMap.SimpleImmutableEntry r5 = new AbstractMap.SimpleImmutableEntry(r3, r4);
        this.f98326e.add(r5);
        return this;
    }

    @Override // org.chromium.net.ExperimentalBidirectionalStream.Builder, org.chromium.net.BidirectionalStream.Builder
    public final /* bridge */ /* synthetic */ BidirectionalStream.Builder addHeader(String r3, String r4) {
        a(r3, r4);
        return this;
    }

    @Override // org.chromium.net.ExperimentalBidirectionalStream.Builder, org.chromium.net.BidirectionalStream.Builder
    public final /* bridge */ /* synthetic */ BidirectionalStream.Builder addRequestAnnotation(Object r3) {
        addRequestAnnotation(r3);
        return this;
    }

    public final zzv b(String r3) {
        Objects.requireNonNull(r3, "Method is required.");
        this.f98327f = r3;
        return this;
    }

    @Override // org.chromium.net.BidirectionalStream.Builder
    public final /* synthetic */ BidirectionalStream.Builder bindToNetwork(long r3) {
        this.f98335n = r3;
        return this;
    }

    @Override // org.chromium.net.ExperimentalBidirectionalStream.Builder, org.chromium.net.BidirectionalStream.Builder
    public final /* bridge */ /* synthetic */ BidirectionalStream build() {
        return build();
    }

    @Override // org.chromium.net.ExperimentalBidirectionalStream.Builder, org.chromium.net.BidirectionalStream.Builder
    public final /* synthetic */ BidirectionalStream.Builder delayRequestHeadersUntilFirstFlush(boolean r3) {
        this.f98329h = r3;
        return this;
    }

    @Override // org.chromium.net.ExperimentalBidirectionalStream.Builder, org.chromium.net.BidirectionalStream.Builder
    public final /* bridge */ /* synthetic */ BidirectionalStream.Builder setHttpMethod(String r3) {
        b(r3);
        return this;
    }

    @Override // org.chromium.net.ExperimentalBidirectionalStream.Builder, org.chromium.net.BidirectionalStream.Builder
    public final /* synthetic */ BidirectionalStream.Builder setPriority(int r3) {
        this.f98328g = r3;
        return this;
    }

    @Override // org.chromium.net.ExperimentalBidirectionalStream.Builder, org.chromium.net.BidirectionalStream.Builder
    public final ExperimentalBidirectionalStream.Builder setTrafficStatsTag(int r3) {
        this.f98331j = true;
        this.f98332k = r3;
        return this;
    }

    @Override // org.chromium.net.ExperimentalBidirectionalStream.Builder, org.chromium.net.BidirectionalStream.Builder
    public final ExperimentalBidirectionalStream.Builder setTrafficStatsUid(int r3) {
        this.f98333l = true;
        this.f98334m = r3;
        return this;
    }

    @Override // org.chromium.net.ExperimentalBidirectionalStream.Builder, org.chromium.net.BidirectionalStream.Builder
    public final /* bridge */ /* synthetic */ ExperimentalBidirectionalStream.Builder addHeader(String r3, String r4) {
        a(r3, r4);
        return this;
    }

    @Override // org.chromium.net.ExperimentalBidirectionalStream.Builder, org.chromium.net.BidirectionalStream.Builder
    public final ExperimentalBidirectionalStream.Builder addRequestAnnotation(Object r3) {
        Objects.requireNonNull(r3, "Invalid metrics annotation.");
        if (this.f98330i != null) goto L5;
        this.f98330i = new ArrayList();
    L5:
        this.f98330i.add(r3);
        return this;
    }

    @Override // org.chromium.net.ExperimentalBidirectionalStream.Builder, org.chromium.net.BidirectionalStream.Builder
    public final ExperimentalBidirectionalStream build() {
        return this.f98322a.a(this.f98323b, this.f98324c, this.f98325d, this.f98327f, this.f98326e, this.f98328g, this.f98329h, this.f98330i, this.f98331j, this.f98332k, this.f98333l, this.f98334m, this.f98335n);
    }

    @Override // org.chromium.net.ExperimentalBidirectionalStream.Builder, org.chromium.net.BidirectionalStream.Builder
    public final /* synthetic */ ExperimentalBidirectionalStream.Builder delayRequestHeadersUntilFirstFlush(boolean r3) {
        this.f98329h = r3;
        return this;
    }

    @Override // org.chromium.net.ExperimentalBidirectionalStream.Builder, org.chromium.net.BidirectionalStream.Builder
    public final /* bridge */ /* synthetic */ ExperimentalBidirectionalStream.Builder setHttpMethod(String r3) {
        b(r3);
        return this;
    }

    @Override // org.chromium.net.ExperimentalBidirectionalStream.Builder, org.chromium.net.BidirectionalStream.Builder
    public final /* synthetic */ ExperimentalBidirectionalStream.Builder setPriority(int r3) {
        this.f98328g = r3;
        return this;
    }

    @Override // org.chromium.net.ExperimentalBidirectionalStream.Builder, org.chromium.net.BidirectionalStream.Builder
    public final /* bridge */ /* synthetic */ BidirectionalStream.Builder setTrafficStatsTag(int r3) {
        setTrafficStatsTag(r3);
        return this;
    }

    @Override // org.chromium.net.ExperimentalBidirectionalStream.Builder, org.chromium.net.BidirectionalStream.Builder
    public final /* bridge */ /* synthetic */ BidirectionalStream.Builder setTrafficStatsUid(int r3) {
        setTrafficStatsUid(r3);
        return this;
    }
}
