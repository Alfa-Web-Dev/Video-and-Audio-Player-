package org.chromium.net.impl;

import android.content.Context;
import android.os.Trace;
import android.util.Log;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandlerFactory;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.net.BidirectionalStream;
import org.chromium.net.ExperimentalBidirectionalStream;
import org.chromium.net.ExperimentalUrlRequest;
import org.chromium.net.NetworkQualityRttListener;
import org.chromium.net.NetworkQualityThroughputListener;
import org.chromium.net.RequestFinishedInfo;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UrlRequest;

/* JADX INFO: loaded from: classes7.dex */
public final class JavaCronetEngine extends CronetEngineBase {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f97950h = "JavaCronetEngine";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f97951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExecutorService f97952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f97953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CronetLogger f97954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicInteger f97955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f97956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f97957g;

    static {
    }

    public JavaCronetEngine(CronetEngineBuilderImpl r13) {
        this.f97955e = new AtomicInteger();
        this.f97956f = -1;
        org.chromium.net.internal.zzd.b("JavaCronetEngine#JavaCronetEngine");
        Context r3 = r13.s();     // Catch: Throwable -> L7
        this.f97957g = r3;     // Catch: Throwable -> L7
        int r4 = hashCode();     // Catch: Throwable -> L7
        this.f97953c = r4;     // Catch: Throwable -> L7
        this.f97951a = r13.u();     // Catch: Throwable -> L7
        this.f97952b = new ThreadPoolExecutor(10, 10, 50, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzck(this));     // Catch: Throwable -> L7
        CronetLogger.CronetSource r10 = CronetLogger.CronetSource.f97817e;     // Catch: Throwable -> L7
        CronetLogger r5 = zzbd.a(r3, r10);     // Catch: Throwable -> L7
        this.f97954d = r5;     // Catch: Throwable -> L7
        r5.e(r4, r13.z(), new CronetLogger.CronetVersion(getVersionString().split("/")[1].split("@")[0]), r10);     // Catch: Throwable -> L7 RuntimeException -> L9
    L12:
        Log.w("cn_".concat(String.valueOf(f97950h)), "using the fallback Cronet Engine implementation. Performance will suffer and many HTTP client features, including caching, will not work.");     // Catch: Throwable -> L7
        Trace.endSection();
        return;
    L9:
        e = move-exception;
        Log.e("cn_".concat(String.valueOf(f97950h)), "Error while trying to log JavaCronetEngine creation: ", e);     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L17
        throw th;
    L17:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    }

    @Override // org.chromium.net.impl.CronetEngineBase
    protected ExperimentalBidirectionalStream a(String r3, BidirectionalStream.Callback r4, Executor r5, String r6, List r7, int r8, boolean r9, Collection r10, boolean r11, int r12, boolean r13, int r14, long r15) {
        throw new UnsupportedOperationException("Can't create a bidi stream - httpurlconnection doesn't have those APIs");
    }

    @Override // org.chromium.net.CronetEngine
    public void addRequestFinishedListener(RequestFinishedInfo.Listener r3) {
    }

    @Override // org.chromium.net.CronetEngine
    public void addRttListener(NetworkQualityRttListener r3) {
    }

    @Override // org.chromium.net.CronetEngine
    public void addThroughputListener(NetworkQualityThroughputListener r3) {
    }

    @Override // org.chromium.net.impl.CronetEngineBase
    public ExperimentalUrlRequest b(String r19, UrlRequest.Callback r20, Executor r21, int r22, Collection r23, boolean r24, boolean r25, boolean r26, boolean r27, int r28, boolean r29, int r30, RequestFinishedInfo.Listener r31, int r32, long r33, String r35, ArrayList r36, UploadDataProvider r37, Executor r38, byte[] r39, ByteBuffer r40, String r41) {
        if (r33 == (-1)) goto L6;
        this.f97956f = r33;
    L6:
        return new zzec(this, r20, this.f97952b, r21, r19, this.f97951a, r26, r27, r28, r29, r30, this.f97956f, r35, r36, r37, r38);
    }

    @Override // org.chromium.net.CronetEngine
    public void bindToNetwork(long r3) {
        this.f97956f = r3;
    }

    final int c() {
        return this.f97953c;
    }

    @Override // org.chromium.net.CronetEngine
    public void configureNetworkQualityEstimatorForTesting(boolean r3, boolean r4, boolean r5) {
    }

    @Override // org.chromium.net.CronetEngine
    public URLStreamHandlerFactory createURLStreamHandlerFactory() {
        return new zzcl(this);
    }

    final Context d() {
        return this.f97957g;
    }

    final CronetLogger e() {
        return this.f97954d;
    }

    final void f() {
        this.f97955e.decrementAndGet();
    }

    final void g() {
        this.f97955e.incrementAndGet();
    }

    @Override // org.chromium.net.CronetEngine
    public int getActiveRequestCount() {
        return this.f97955e.get();
    }

    @Override // org.chromium.net.CronetEngine
    public int getDownstreamThroughputKbps() {
        return -1;
    }

    @Override // org.chromium.net.CronetEngine
    public int getEffectiveConnectionType() {
        return 0;
    }

    @Override // org.chromium.net.CronetEngine
    public byte[] getGlobalMetricsDeltas() {
        return new byte[0];
    }

    @Override // org.chromium.net.CronetEngine
    public int getHttpRttMs() {
        return -1;
    }

    @Override // org.chromium.net.CronetEngine
    public int getTransportRttMs() {
        return -1;
    }

    @Override // org.chromium.net.CronetEngine
    public String getVersionString() {
        return "CronetHttpURLConnection/".concat(ImplVersion.getCronetVersionWithLastChange());
    }

    @Override // org.chromium.net.impl.CronetEngineBase, org.chromium.net.ExperimentalCronetEngine, org.chromium.net.CronetEngine
    public final /* bridge */ /* synthetic */ BidirectionalStream.Builder newBidirectionalStreamBuilder(String r3, BidirectionalStream.Callback r4, Executor r5) {
        return newBidirectionalStreamBuilder(r3, r4, r5);
    }

    @Override // org.chromium.net.impl.CronetEngineBase, org.chromium.net.ExperimentalCronetEngine, org.chromium.net.CronetEngine
    public final /* bridge */ /* synthetic */ UrlRequest.Builder newUrlRequestBuilder(String r3, UrlRequest.Callback r4, Executor r5) {
        return super.newUrlRequestBuilder(r3, r4, r5);
    }

    @Override // org.chromium.net.CronetEngine
    public URLConnection openConnection(URL r3) {
        return r3.openConnection();
    }

    @Override // org.chromium.net.CronetEngine
    public void removeRequestFinishedListener(RequestFinishedInfo.Listener r3) {
    }

    @Override // org.chromium.net.CronetEngine
    public void removeRttListener(NetworkQualityRttListener r3) {
    }

    @Override // org.chromium.net.CronetEngine
    public void removeThroughputListener(NetworkQualityThroughputListener r3) {
    }

    @Override // org.chromium.net.CronetEngine
    public void shutdown() {
        this.f97952b.shutdown();
    }

    @Override // org.chromium.net.CronetEngine
    public void startNetLogToDisk(String r3, boolean r4, int r5) {
    }

    @Override // org.chromium.net.CronetEngine
    public void startNetLogToFile(String r3, boolean r4) {
    }

    @Override // org.chromium.net.CronetEngine
    public void stopNetLog() {
    }

    @Override // org.chromium.net.impl.CronetEngineBase, org.chromium.net.ExperimentalCronetEngine, org.chromium.net.CronetEngine
    public ExperimentalBidirectionalStream.Builder newBidirectionalStreamBuilder(String r3, BidirectionalStream.Callback r4, Executor r5) {
        throw new UnsupportedOperationException("The bidirectional stream API is not supported by the Java implementation of Cronet Engine");
    }

    @Override // org.chromium.net.ExperimentalCronetEngine
    public URLConnection openConnection(URL r3, Proxy r4) {
        return r3.openConnection(r4);
    }
}
