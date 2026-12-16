package org.chromium.net.impl;

import android.os.Build;
import android.os.Process;
import android.os.Trace;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.cast.MediaError;
import internal.J.N;
import java.nio.ByteBuffer;
import java.time.Duration;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.chromium.net.BidirectionalStream;
import org.chromium.net.CronetException;
import org.chromium.net.ExperimentalBidirectionalStream;

/* JADX INFO: loaded from: classes7.dex */
@VisibleForTesting
public final class CronetBidirectionalStream extends ExperimentalBidirectionalStream {
    private boolean A;
    private boolean B;
    private CronetMetrics C;
    private boolean D;
    private boolean E;
    private long F;
    private int G;
    private int H;
    private zzer I;
    private zzat J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Runnable f97718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CronetUrlRequestContext f97719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f97720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final zzeu f97721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f97722e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f97723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f97724g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String[] f97725h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f97726i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Collection f97727j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f97728k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f97729l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f97730m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f97731n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final long f97732o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f97733p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final CronetLogger f97734q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private zzen f97735r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CronetException f97736s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f97737t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f97738u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f97739v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f97740w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Object f97741x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ArrayList f97742y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ArrayDeque f97743z;

    CronetBidirectionalStream(CronetUrlRequestContext r4, String r5, int r6, BidirectionalStream.Callback r7, Executor r8, String r9, List r10, boolean r11, Collection r12, boolean r13, int r14, boolean r15, int r16, long r17, boolean r19) {
        this.f97741x = new Object();
        int r3 = 0;
        this.G = 0;
        this.H = 0;
        this.f97719b = r4;
        this.f97722e = r5;
        int r18 = 1;
        if (r6 == 0) goto L15;
        if (r6 == 1) goto L14;
        r18 = 3;
        if (r6 == 2) goto L15;
        if (r6 == 3) goto L13;
        if (r6 != 4) goto L12;
        r18 = 5;
        goto L15
    L12:
        throw new IllegalArgumentException("Invalid stream priority.");
    L13:
        r18 = 4;
        goto L15
    L14:
        r18 = 2;
    L15:
        this.f97723f = r18;
        this.f97721d = new zzeu(r7);
        this.f97720c = r8;
        this.f97724g = r9;
        int r20 = r10.size();
        String[] r21 = new String[r20 + r20];
        Iterator r22 = r10.iterator();
    L17:
        if (r22.hasNext() == false) goto L19;
        Map.Entry r23 = (Map.Entry) r22.next();
        int r24 = r3 + 1;
        r21[r3] = (String) r23.getKey();
        r3 = r3 + 2;
        r21[r24] = (String) r23.getValue();
        goto L17
    L19:
        this.f97725h = r21;
        this.f97726i = r11;
        this.f97742y = new ArrayList();
        this.f97743z = new ArrayDeque();
        this.f97727j = r12;
        this.f97728k = r13;
        this.f97729l = r14;
        this.f97730m = r15;
        this.f97731n = r16;
        this.f97732o = r17;
        this.f97734q = r4.g();
        this.f97733p = r19;
    }

    private final int A() {
        c();
        int r3 = this.G;
        if (r3 != 5) goto L5;
        return 2;
    L5:
        if (r3 != 6) goto L7;
        return 1;
    L7:
        if (r3 != 7) goto L9;
        return 0;
    L9:
        if (r3 != 11) goto L12;
        return 1;
    L12:
        throw new IllegalStateException("Cronet bidirectional stream read state is " + r3 + " which is not a valid finished state!");
    }

    private final String B() {
        c();
        int r3 = this.G;
        if (r3 != 5) goto L5;
        return "CANCELED";
    L5:
        if (r3 != 6) goto L7;
        return MediaError.ERROR_TYPE_ERROR;
    L7:
        if (r3 != 7) goto L9;
        return "SUCCESS";
    L9:
        if (r3 != 11) goto L13;
        return "ERROR_POSTING_TO_EXECUTOR";
    L13:
        throw new IllegalStateException(String.format("Unknown callback type to execute: %d", new Object[]{Integer.valueOf(r3)}));
    }

    private final void C() {
        org.chromium.net.internal.zzd.b("CronetBidirectionalStream#destroyNativeStreamLocked");
        long r3 = this.F;     // Catch: Throwable -> L9
        if (r3 == 0) goto L12;
        N.MS2l1kNx(r3);     // Catch: Throwable -> L9
        if (this.G == 0) goto L11;
        this.f97719b.h();     // Catch: Throwable -> L9
    L11:
        this.F = 0;     // Catch: Throwable -> L9
    L12:
        Trace.endSection();
        return;
    L9:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L16
    L18:
        throw th;
    L16:
        th = move-exception;
        th.addSuppressed(th);
        goto L18
    }

    private final void a(CronetException r3) {
        this.f97736s = r3;
        Object r4 = this.f97741x;
        monitor-enter(r4);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (e() == false) goto L10;
        monitor-exit(r4);     // Catch: Throwable -> L8
        return;
    L10:
        this.H = 6;     // Catch: Throwable -> L8
        this.G = 6;     // Catch: Throwable -> L8
        this.f97718a = new zzak(this);     // Catch: Throwable -> L8
        C();     // Catch: Throwable -> L8
        monitor-exit(r4);     // Catch: Throwable -> L8
    }

    private final void b() {
        ArrayDeque r3 = this.f97743z;
        int r4 = r3.size();
        ByteBuffer[] r5 = new ByteBuffer[r4];
        int[] r6 = new int[r4];
        int[] r7 = new int[r4];
        int r8 = 0;
    L3:
        if (r8 >= r4) goto L5;
        ByteBuffer r9 = (ByteBuffer) r3.poll();
        r5[r8] = r9;
        r6[r8] = r9.position();
        r7[r8] = r9.limit();
        r8 = r8 + 1;
        goto L3
    L5:
        this.H = 9;
        this.B = true;
        long r10 = this.F;
        if (this.A == true) goto L8;
    L10:
        boolean r11 = false;
    L12:
        if (N.MwJCBTMQ(r10, r5, r6, r7, r11) == false) goto L14;
        return;
    L14:
        this.H = 8;
        throw new IllegalArgumentException("Unable to call native writev.");
    L8:
        if (this.f97742y.isEmpty() == false) goto L10;
        r11 = true;
        goto L12
    }

    private final void c() {
        int r3 = this.G;
        if (r3 != this.H) goto L14;
        if (r3 != 5) goto L7;
        return;
    L7:
        if (r3 != 6) goto L9;
        return;
    L9:
        if (r3 != 7) goto L11;
        return;
    L11:
        if (r3 != 11) goto L14;
        return;
    L14:
        throw new IllegalStateException(String.format("Expected the bidirectional stream to be in a terminal state! readState = %d, writeState = %d", new Object[]{Integer.valueOf(r3), Integer.valueOf(this.H)}));
    }

    private static boolean d(String r3) {
        if (r3.equals("GET") == false) goto L5;
        return false;
    L5:
        if (r3.equals("HEAD") == true) goto L10;
        return true;
    L10:
        return false;
    }

    private final boolean e() {
        if (this.G != 0) goto L5;
        return false;
    L5:
        if (this.F != 0) goto L10;
        return true;
    L10:
        return false;
    }

    static /* bridge */ /* synthetic */ int f(CronetBidirectionalStream r3) {
        return r3.G;
    }

    static /* bridge */ /* synthetic */ int g(CronetBidirectionalStream r3) {
        return r3.H;
    }

    static /* bridge */ /* synthetic */ Object i(CronetBidirectionalStream r3) {
        return r3.f97741x;
    }

    static /* bridge */ /* synthetic */ String j(CronetBidirectionalStream r3) {
        return r3.f97724g;
    }

    static /* bridge */ /* synthetic */ zzer k(CronetBidirectionalStream r3) {
        return r3.I;
    }

    static /* bridge */ /* synthetic */ zzeu l(CronetBidirectionalStream r3) {
        return r3.f97721d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [org.chromium.net.impl.zzen] */
    public static /* synthetic */ void m(CronetBidirectionalStream r5) {
        r5.f97718a.run();     // Catch: Throwable -> L4 Exception -> L6
    L8:
        r5 = r5.f97735r;
        r5.a();
        return;
    L4:
        th = move-exception;
        r5.f97735r.a();
        throw th;
    L6:
        e = move-exception;
        String r3 = r5.B();     // Catch: Throwable -> L4
        r5.f97740w = true;     // Catch: Throwable -> L4
        String r4 = "Exception in " + r3 + " method";     // Catch: Throwable -> L4
        Log.e("cn_".concat(String.valueOf(CronetUrlRequestContext.A)), r4, e);     // Catch: Throwable -> L4
        goto L8
    }

    public static /* synthetic */ void n(CronetBidirectionalStream r47) {
        if (Build.VERSION.SDK_INT < 26) goto L51;
        CronetLogger r3 = r47.f97734q;
        long r4 = r47.f97719b.d();
        int r5 = r47.A();
        boolean r6 = r47.D;
        boolean r7 = r47.E;
        zzer r8 = r47.I;
        if (r8 == null) goto L8;
        Boolean r9 = Boolean.valueOf(r8.a());
    L7:
        Boolean r43 = r9;
        zzer r10 = r47.I;
        if (r10 == null) goto L13;
        Map r11 = r10.getAllHeaders();
        String r12 = r47.I.getNegotiatedProtocol();
        int r13 = r47.I.getHttpStatusCode();
        boolean r14 = r47.I.wasCached();
        int r15 = r13;
    L12:
        String r16 = r12;
        long r17 = r47.C.getSentByteCount().longValue();
        long r18 = 0;
        if (r14 == true) goto L17;
    L19:
        String[] r19 = r47.f97725h;
        long r110 = 0;
        int r20 = 0;
    L21:
        if (r20 >= r19.length) goto L26;
        String r111 = r19[r20];
        if (r111 == null) goto L25;
        r110 = r110 + ((long) r111.length());
    L25:
        r20 = r20 + 1;
        goto L21
    L26:
        r18 = 0;
        long r21 = Math.max(0, r17 - r110);
    L27:
        long r22 = r47.C.getReceivedByteCount().longValue();
        if (r14 == true) goto L30;
    L32:
        long r112 = zzbg.a(r11);
        r18 = Math.max(r18, r22 - r112);
    L34:
        if (r47.C.getRequestStart() != null) goto L36;
    L38:
        Duration r23 = b.a(0);
    L39:
        CronetLogger.CronetTrafficInfo.RequestFailureReason r24 = CronetLogger.CronetTrafficInfo.RequestFailureReason.f97848a;
        Duration r25 = r23;
        CronetException r26 = r47.f97736s;
        if ((r26 instanceof zzej) == false) goto L44;
        int r27 = ((zzej) r26).f98232b;
        CronetLogger.CronetTrafficInfo.RequestFailureReason r29 = CronetLogger.CronetTrafficInfo.RequestFailureReason.f97849b;
    L42:
        int r28 = 0;
        int r210 = 0;
    L50:
        long r45 = r110;
        r3.g(r4, new CronetLogger.CronetTrafficInfo(r45, r21, r112, r18, r15, r25, r16, r6, r7, zzbg.b(r5), r47.f97737t, r47.f97738u, r47.f97739v, true, r47.f97740w, Process.myUid(), r27, r28, r210, r29, r47.C.getSocketReused(), ImplVersion.getCronetVersion(), zzei.H(), r47.C.b(), r47.C.d(), r47.C.a(), r47.C.f(), r47.C.e(), r43, r47.f97733p));
        goto L51
    L44:
        if ((r26 instanceof zzem) == false) goto L46;
        zzem r30 = (zzem) r26;
        int r31 = r30.getCronetInternalErrorCode();
        int r113 = r30.getQuicDetailedErrorCode();
        r210 = r30.getConnectionCloseSource();
        r27 = r31;
        r28 = r113;
        r29 = CronetLogger.CronetTrafficInfo.RequestFailureReason.f97849b;
        goto L50
    L46:
        if (r26 == null) goto L49;
        r29 = CronetLogger.CronetTrafficInfo.RequestFailureReason.f97850c;
    L48:
        r27 = 0;
        goto L42
    L49:
        r29 = r24;
        goto L48
    L36:
        if (r47.C.getRequestEnd() == null) goto L38;
        r23 = a.a(r47.C.getRequestEnd().getTime() - r47.C.getRequestStart().getTime());
        goto L39
    L30:
        if (r22 != r18) goto L32;
        r112 = r18;
        goto L34
    L17:
        if (r17 != 0) goto L19;
        r21 = 0;
        r110 = 0;
        goto L27
    L13:
        r11 = Collections.EMPTY_MAP;
        r12 = "";
        r14 = false;
        r15 = 0;
        goto L12
    L8:
        r9 = null;
    L51:
        r47.f97719b.i();
    }

    public static /* synthetic */ void o(CronetBidirectionalStream r3) {
        zzer r4 = r3.I;
        CronetException r5 = r3.f97736s;
        r3.f97721d.onFailed(r3, r4, r5);
    }

    public static /* synthetic */ void p(CronetBidirectionalStream r3) {
        zzer r4 = r3.I;
        r3.f97721d.onSucceeded(r3, r4);
    }

    public static /* synthetic */ void q(CronetBidirectionalStream r3) {
        zzer r4 = r3.I;
        r3.f97721d.onCanceled(r3, r4);
    }

    static /* bridge */ /* synthetic */ void r(CronetBidirectionalStream r3, int r4) {
        r3.G = r4;
    }

    static /* bridge */ /* synthetic */ void s(CronetBidirectionalStream r3, boolean r4) {
        r3.B = r4;
    }

    static /* bridge */ /* synthetic */ void t(CronetBidirectionalStream r3, int r4) {
        r3.H = r4;
    }

    static /* bridge */ /* synthetic */ void u(CronetBidirectionalStream r3, CronetException r4) {
        r3.a(r4);
    }

    static /* bridge */ /* synthetic */ void v(final CronetBidirectionalStream r3) {
        org.chromium.net.internal.zzd.b("CronetBidirectionalStream#maybeOnSucceededOnExecutor");
        Object r4 = r3.f97741x;     // Catch: Throwable -> L24
        monitor-enter(r4);     // Catch: Throwable -> L24
    L9:
        th = move-exception;
        throw th;     // Catch: Throwable -> L24
    L6:
        if (r3.e() == false) goto L12;
        monitor-exit(r4);     // Catch: Throwable -> L9
    L20:
        Trace.endSection();
        return;
    L12:
        if (r3.H == 10) goto L14;
    L19:
        monitor-exit(r4);     // Catch: Throwable -> L9
        goto L20
    L14:
        if (r3.G != 4) goto L19;
        r3.H = 7;     // Catch: Throwable -> L9
        r3.G = 7;     // Catch: Throwable -> L9
        r3.f97718a = new zzan(r3);     // Catch: Throwable -> L9
        r3.C();     // Catch: Throwable -> L9
        monitor-exit(r4);     // Catch: Throwable -> L9
    L24:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L27
    L29:
        throw th;
    L27:
        th = move-exception;
        th.addSuppressed(th);
        goto L29
    }

    static /* bridge */ /* synthetic */ void w(CronetBidirectionalStream r3, Exception r4) {
        r3.f97737t++;
        zzx r5 = new zzx("CalledByNative method has thrown an exception", r4);
        Log.e("cn_".concat(String.valueOf(CronetUrlRequestContext.A)), "Exception in CalledByNative method", r4);
        r3.a(r5);
    }

    static /* bridge */ /* synthetic */ boolean x(CronetBidirectionalStream r3) {
        return r3.B;
    }

    static /* bridge */ /* synthetic */ boolean y(CronetBidirectionalStream r3) {
        return r3.e();
    }

    static /* bridge */ /* synthetic */ boolean z(String r3) {
        return d(r3);
    }

    @Override // org.chromium.net.BidirectionalStream
    public final void cancel() {
        org.chromium.net.internal.zzd.b("CronetBidirectionalStream#cancel");
        Object r3 = this.f97741x;     // Catch: Throwable -> L20
        monitor-enter(r3);     // Catch: Throwable -> L20
    L13:
        th = move-exception;
        throw th;     // Catch: Throwable -> L20
    L6:
        if (e() == false) goto L8;
    L15:
        monitor-exit(r3);     // Catch: Throwable -> L13
    L16:
        Trace.endSection();
        return;
    L8:
        if (this.G == 0) goto L15;
        this.H = 5;     // Catch: Throwable -> L13
        this.G = 5;     // Catch: Throwable -> L13
        this.f97718a = new zzam(this);     // Catch: Throwable -> L13
        C();     // Catch: Throwable -> L13
        monitor-exit(r3);     // Catch: Throwable -> L13
    L20:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L23
    L25:
        throw th;
    L23:
        th = move-exception;
        th.addSuppressed(th);
        goto L25
    }

    @Override // org.chromium.net.BidirectionalStream
    public final void flush() {
        org.chromium.net.internal.zzd.b("CronetBidirectionalStream#flush");
        Object r3 = this.f97741x;     // Catch: Throwable -> L39
        monitor-enter(r3);     // Catch: Throwable -> L39
    L20:
        th = move-exception;
        throw th;     // Catch: Throwable -> L39
    L6:
        if (e() == true) goto L34;
        int r4 = this.H;     // Catch: Throwable -> L20
        if (r4 == 8) goto L11;
        if (r4 != 9) goto L34;
    L11:
        ArrayList r5 = this.f97742y;     // Catch: Throwable -> L20
        if (r5.isEmpty() == false) goto L25;
        if (this.f97743z.isEmpty() == false) goto L25;
        if (this.B == true) goto L22;
        this.B = true;     // Catch: Throwable -> L20
        N.MGLIR7Sc(this.F);     // Catch: Throwable -> L20
        if (d(this.f97724g) == true) goto L22;
        this.H = 10;     // Catch: Throwable -> L20
    L22:
        monitor-exit(r3);     // Catch: Throwable -> L20
    L35:
        Trace.endSection();
        return;
    L25:
        if (r5.isEmpty() == true) goto L28;
        this.f97743z.addAll(r5);     // Catch: Throwable -> L20
        r5.clear();     // Catch: Throwable -> L20
    L28:
        if (this.H != 9) goto L31;
        monitor-exit(r3);     // Catch: Throwable -> L20
        goto L35
    L31:
        b();     // Catch: Throwable -> L20
        this.f97739v++;     // Catch: Throwable -> L20
        monitor-exit(r3);     // Catch: Throwable -> L20
    L34:
        monitor-exit(r3);     // Catch: Throwable -> L20
    L39:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L42
    L44:
        throw th;
    L42:
        th = move-exception;
        th.addSuppressed(th);
        goto L44
    }

    final long h() {
        return this.f97732o;
    }

    @Override // org.chromium.net.BidirectionalStream
    public final boolean isDone() {
        Object r3 = this.f97741x;
        monitor-enter(r3);
        boolean r4 = e();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // org.chromium.net.BidirectionalStream
    public final void read(ByteBuffer r7) {
        org.chromium.net.internal.zzd.b("CronetBidirectionalStream#read");
        Object r3 = this.f97741x;     // Catch: Throwable -> L28
        monitor-enter(r3);     // Catch: Throwable -> L28
        zzel.b(r7);     // Catch: Throwable -> L11
        zzel.a(r7);     // Catch: Throwable -> L11
        if (this.G != 2) goto L25;
        if (e() == false) goto L14;
        monitor-exit(r3);     // Catch: Throwable -> L11
    L20:
        Trace.endSection();
        return;
    L14:
        if (this.J != null) goto L16;
        this.J = new zzat(this, null);     // Catch: Throwable -> L11
    L16:
        this.G = 3;     // Catch: Throwable -> L11
        if (N.Md_rPmgC(this.F, r7, r7.position(), r7.limit()) == false) goto L22;
        this.f97738u++;     // Catch: Throwable -> L11
        monitor-exit(r3);     // Catch: Throwable -> L11
        goto L20
    L22:
        this.G = 2;     // Catch: Throwable -> L11
        throw new IllegalArgumentException("Unable to call native read");     // Catch: Throwable -> L11
    L25:
        throw new IllegalStateException("Unexpected read attempt.");     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L31
    L33:
        throw th;
    L31:
        th = move-exception;
        th.addSuppressed(th);
        goto L33
    }

    @Override // org.chromium.net.BidirectionalStream
    public final void start() {
        org.chromium.net.internal.zzd.b("CronetBidirectionalStream#start");
        Object r11 = this.f97741x;     // Catch: Throwable -> L29
        monitor-enter(r11);     // Catch: Throwable -> L29
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L29
    L6:
        if (this.G != 0) goto L26;
        CronetUrlRequestContext r3 = this.f97719b;     // Catch: Throwable -> L14 RuntimeException -> L16
        long r13 = N.MqTDYvZd(this, r3.e(), !this.f97726i, this.f97728k, this.f97729l, this.f97730m, this.f97731n, this.f97732o);     // Catch: Throwable -> L14 RuntimeException -> L16
        this.F = r13;     // Catch: Throwable -> L14 RuntimeException -> L16
        String r15 = this.f97722e;     // Catch: Throwable -> L14 RuntimeException -> L16
        int r4 = this.f97723f;     // Catch: Throwable -> L14 RuntimeException -> L16
        String r5 = this.f97724g;     // Catch: Throwable -> L14 RuntimeException -> L16
        String[] r6 = this.f97725h;     // Catch: Throwable -> L14 RuntimeException -> L16
        int r7 = N.McDUim_I(r13, r15, r4, r5, r6, !d(r5));     // Catch: Throwable -> L14 RuntimeException -> L16
        if (r7 == (-1)) goto L22;
        if (r7 > 0) goto L20;
        r3.j();     // Catch: Throwable -> L14 RuntimeException -> L16
        zzen r8 = new zzen(new zzal(this));     // Catch: Throwable -> L14 RuntimeException -> L16
        this.f97735r = r8;     // Catch: Throwable -> L14 RuntimeException -> L16
        r8.b();     // Catch: Throwable -> L14 RuntimeException -> L16
        this.H = 1;     // Catch: Throwable -> L14 RuntimeException -> L16
        this.G = 1;     // Catch: Throwable -> L14 RuntimeException -> L16
        monitor-exit(r11);     // Catch: Throwable -> L14
        Trace.endSection();
        return;
    L20:
        throw new IllegalArgumentException("Invalid header with headername: " + r6[r7 - 1]);     // Catch: Throwable -> L14 RuntimeException -> L16
    L22:
        throw new IllegalArgumentException("Invalid http method " + r5);     // Catch: Throwable -> L14 RuntimeException -> L16
    L16:
        e = move-exception;
        C();     // Catch: Throwable -> L14
        throw e;     // Catch: Throwable -> L14
    L26:
        throw new IllegalStateException("Stream is already started.");     // Catch: Throwable -> L14
    L29:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L33
        throw th;
    L33:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    }

    @Override // org.chromium.net.BidirectionalStream
    public final void write(ByteBuffer r3, boolean r4) {
        org.chromium.net.internal.zzd.b("CronetBidirectionalStream#write");
        Object r5 = this.f97741x;     // Catch: Throwable -> L29
        monitor-enter(r5);     // Catch: Throwable -> L29
        zzel.a(r3);     // Catch: Throwable -> L11
        if (r3.hasRemaining() == true) goto L14;
        if (r4 == true) goto L14;
        throw new IllegalArgumentException("Empty buffer before end of stream.");     // Catch: Throwable -> L11
    L14:
        if (this.A == true) goto L26;
        if (e() == false) goto L19;
        monitor-exit(r5);     // Catch: Throwable -> L11
    L23:
        Trace.endSection();
        return;
    L19:
        this.f97742y.add(r3);     // Catch: Throwable -> L11
        if (r4 == false) goto L22;
        this.A = true;     // Catch: Throwable -> L11
    L22:
        monitor-exit(r5);     // Catch: Throwable -> L11
        goto L23
    L26:
        throw new IllegalArgumentException("Write after writing end of stream.");     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L32
    L34:
        throw th;
    L32:
        th = move-exception;
        th.addSuppressed(th);
        goto L34
    }
}
