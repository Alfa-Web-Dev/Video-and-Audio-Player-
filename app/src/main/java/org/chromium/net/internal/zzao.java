package org.chromium.net.internal;

import android.os.Build;
import android.os.Process;
import android.os.Trace;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.net.f;
import org.chromium.net.impl.CronetLogger;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* JADX INFO: loaded from: classes7.dex */
@RequiresApi(30)
public final class zzao extends CronetLogger {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f98569c = "zzao";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f98570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zzat f98571b;

    static {
    }

    public zzao(int r3) {
        zzat r4 = new zzat(1);
        this.f98570a = new AtomicInteger();
        this.f98571b = r4;
    }

    private static int h(CronetLogger.CronetAdaptiveTrafficRequestState r3) {
        CronetLogger.CronetAdaptiveTrafficRequestState r4 = CronetLogger.CronetAdaptiveTrafficRequestState.f97771a;
        CronetLogger.CronetAdaptiveTrafficWinner r5 = CronetLogger.CronetAdaptiveTrafficWinner.f97782a;
        CronetLogger.CronetSource r6 = CronetLogger.CronetSource.f97814b;
        CronetLogger.CronetTrafficInfo.RequestTerminalState r7 = CronetLogger.CronetTrafficInfo.RequestTerminalState.f97852a;
        CronetLogger.CronetEngineBuilderInitializedInfo.Author r8 = CronetLogger.CronetEngineBuilderInitializedInfo.Author.f97805a;
        CronetLogger.CronetTrafficInfo.RequestFailureReason r9 = CronetLogger.CronetTrafficInfo.RequestFailureReason.f97848a;
        int r10 = r3.ordinal();
        int r11 = 1;
        if (r10 == 1) goto L14;
        r11 = 2;
        if (r10 == 2) goto L14;
        r11 = 3;
        if (r10 == 3) goto L14;
        r11 = 4;
        if (r10 == 4) goto L14;
        r11 = 5;
        if (r10 == 5) goto L14;
        return 0;
    L14:
        return r11;
    }

    private static int i(CronetLogger.CronetSource r3) {
        CronetLogger.CronetAdaptiveTrafficRequestState r4 = CronetLogger.CronetAdaptiveTrafficRequestState.f97771a;
        CronetLogger.CronetAdaptiveTrafficWinner r5 = CronetLogger.CronetAdaptiveTrafficWinner.f97782a;
        CronetLogger.CronetSource r6 = CronetLogger.CronetSource.f97814b;
        CronetLogger.CronetTrafficInfo.RequestTerminalState r7 = CronetLogger.CronetTrafficInfo.RequestTerminalState.f97852a;
        CronetLogger.CronetEngineBuilderInitializedInfo.Author r8 = CronetLogger.CronetEngineBuilderInitializedInfo.Author.f97805a;
        CronetLogger.CronetTrafficInfo.RequestFailureReason r9 = CronetLogger.CronetTrafficInfo.RequestFailureReason.f97848a;
        int r10 = r3.ordinal();
        int r11 = 1;
        if (r10 == 1) goto L12;
        r11 = 2;
        if (r10 == 2) goto L12;
        r11 = 3;
        if (r10 == 3) goto L12;
        r11 = 4;
        if (r10 == 4) goto L12;
        return 0;
    L12:
        return r11;
    }

    @Override // org.chromium.net.impl.CronetLogger
    public final long a() {
        long r3 = ThreadLocalRandom.current().nextLong(-9223372036854775807L, 9223372036854775805L);
        if (r3 >= (-1)) goto L5;
        return r3;
    L5:
        return r3 + 2;
    }

    @Override // org.chromium.net.impl.CronetLogger
    public final void b(CronetLogger.CronetSource r9, long r10, boolean r12, boolean r13) {
        zzd.b("CronetLoggerImpl#logCronetAdaptiveTrafficAlternateNetworkComputation");
        zzap.b(215000, Process.myUid(), i(r9), r10, r12, r13);     // Catch: Throwable -> L6
        Trace.endSection();
        return;
    L6:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L10
        throw th;
    L10:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    }

    @Override // org.chromium.net.impl.CronetLogger
    public final void c(CronetLogger.CronetAdaptiveTrafficTerminatedInfo r8) {
        zzd.b("CronetLoggerImpl#logCronetAdaptiveTraffic");
        int r3 = Process.myUid();     // Catch: Throwable -> L13
        int r4 = i(r8.a());     // Catch: Throwable -> L13
        CronetLogger.CronetAdaptiveTrafficWinner r5 = r8.d();     // Catch: Throwable -> L13
        CronetLogger.CronetAdaptiveTrafficRequestState r6 = CronetLogger.CronetAdaptiveTrafficRequestState.f97771a;     // Catch: Throwable -> L13
        CronetLogger.CronetAdaptiveTrafficWinner r7 = CronetLogger.CronetAdaptiveTrafficWinner.f97782a;     // Catch: Throwable -> L13
        CronetLogger.CronetSource r9 = CronetLogger.CronetSource.f97814b;     // Catch: Throwable -> L13
        CronetLogger.CronetTrafficInfo.RequestTerminalState r10 = CronetLogger.CronetTrafficInfo.RequestTerminalState.f97852a;     // Catch: Throwable -> L13
        CronetLogger.CronetEngineBuilderInitializedInfo.Author r11 = CronetLogger.CronetEngineBuilderInitializedInfo.Author.f97805a;     // Catch: Throwable -> L13
        CronetLogger.CronetTrafficInfo.RequestFailureReason r12 = CronetLogger.CronetTrafficInfo.RequestFailureReason.f97848a;     // Catch: Throwable -> L13
        int r13 = r5.ordinal();     // Catch: Throwable -> L13
        if (r13 == 0) goto L9;
        int r14 = 1;
        if (r13 == 1) goto L10;
        r14 = 2;
        if (r13 != 2) goto L9;
    L10:
        zzap.a(215001, r3, r4, r14, h(r8.c()), h(r8.b()));     // Catch: Throwable -> L13
        Trace.endSection();
        return;
    L9:
        r14 = 0;
    L13:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L17
        throw th;
    L17:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    }

    @Override // org.chromium.net.impl.CronetLogger
    public final void d(CronetLogger.CronetEngineBuilderInitializedInfo r19) {
        zzd.b("CronetLoggerImpl#logCronetEngineBuilderInitializedInfo");
        long r3 = r19.f97797a;     // Catch: Throwable -> L28
        CronetLogger.CronetEngineBuilderInitializedInfo.Author r4 = r19.f97798b;     // Catch: Throwable -> L28
        CronetLogger.CronetAdaptiveTrafficRequestState r5 = CronetLogger.CronetAdaptiveTrafficRequestState.f97771a;     // Catch: Throwable -> L28
        CronetLogger.CronetAdaptiveTrafficWinner r6 = CronetLogger.CronetAdaptiveTrafficWinner.f97782a;     // Catch: Throwable -> L28
        CronetLogger.CronetSource r7 = CronetLogger.CronetSource.f97814b;     // Catch: Throwable -> L28
        CronetLogger.CronetTrafficInfo.RequestTerminalState r8 = CronetLogger.CronetTrafficInfo.RequestTerminalState.f97852a;     // Catch: Throwable -> L28
        CronetLogger.CronetEngineBuilderInitializedInfo.Author r9 = CronetLogger.CronetEngineBuilderInitializedInfo.Author.f97805a;     // Catch: Throwable -> L28
        CronetLogger.CronetTrafficInfo.RequestFailureReason r10 = CronetLogger.CronetTrafficInfo.RequestFailureReason.f97848a;     // Catch: Throwable -> L28
        int r11 = r4.ordinal();     // Catch: Throwable -> L28
        int r12 = 1;
        if (r11 == 0) goto L7;
        if (r11 == 1) goto L8;
        r12 = 0;
        goto L7
    L8:
        r12 = 2;
    L7:
        int r13 = r12;
        int r14 = r19.f97799c;     // Catch: Throwable -> L28
        int r15 = i(r19.f97800d);     // Catch: Throwable -> L28
        int r16 = -1;
        int r17 = zzas.a(r19.f97801e) - 1;     // Catch: Throwable -> L28
        int r18 = r19.f97802f.b();     // Catch: Throwable -> L28
        int r110 = r19.f97802f.c();     // Catch: Throwable -> L28
        int r111 = r19.f97802f.a();     // Catch: Throwable -> L28
        int r112 = r19.f97802f.d();     // Catch: Throwable -> L28
        CronetLogger.CronetVersion r20 = r19.f97803g;     // Catch: Throwable -> L28
        if (r20 != null) goto L12;
        int r113 = -1;
    L13:
        CronetLogger.CronetVersion r21 = r19.f97803g;     // Catch: Throwable -> L28
        if (r21 != null) goto L16;
        int r114 = -1;
    L17:
        CronetLogger.CronetVersion r22 = r19.f97803g;     // Catch: Throwable -> L28
        if (r22 != null) goto L20;
        int r115 = -1;
    L21:
        CronetLogger.CronetVersion r23 = r19.f97803g;     // Catch: Throwable -> L28
        if (r23 == null) goto L25;
        r16 = r23.d();     // Catch: Throwable -> L28
    L25:
        zzap.d(762, r3, r13, r14, r15, r17, r18, r110, r111, r112, r113, r114, r115, r16, r19.f97804h);     // Catch: Throwable -> L28
        Trace.endSection();
        return;
    L20:
        r115 = r22.a();     // Catch: Throwable -> L28
        goto L21
    L16:
        r114 = r21.c();     // Catch: Throwable -> L28
        goto L17
    L12:
        r113 = r20.b();     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L32
        throw th;
    L32:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    }

    @Override // org.chromium.net.impl.CronetLogger
    public final void e(long r45, CronetLogger.CronetEngineBuilderInfo r47, CronetLogger.CronetVersion r48, CronetLogger.CronetSource r49) {
        if (r47 == null) goto L51;
        if (r48 == null) goto L52;
        if (r49 != null) goto L46;
        return;
    L46:
        zzd.b("CronetLoggerImpl#writeCronetEngineCreation");     // Catch: Exception -> L35
        zzaq r3 = new zzaq(r47.b());     // Catch: Throwable -> L27
        int r7 = r48.b();     // Catch: Throwable -> L27
        int r8 = r48.c();     // Catch: Throwable -> L27
        int r9 = r48.a();     // Catch: Throwable -> L27
        int r10 = r48.d();     // Catch: Throwable -> L27
        CronetLogger.CronetAdaptiveTrafficRequestState r4 = CronetLogger.CronetAdaptiveTrafficRequestState.f97771a;     // Catch: Throwable -> L27
        CronetLogger.CronetAdaptiveTrafficWinner r5 = CronetLogger.CronetAdaptiveTrafficWinner.f97782a;     // Catch: Throwable -> L27
        CronetLogger.CronetTrafficInfo.RequestTerminalState r6 = CronetLogger.CronetTrafficInfo.RequestTerminalState.f97852a;     // Catch: Throwable -> L27
        CronetLogger.CronetEngineBuilderInitializedInfo.Author r11 = CronetLogger.CronetEngineBuilderInitializedInfo.Author.f97805a;     // Catch: Throwable -> L27
        CronetLogger.CronetTrafficInfo.RequestFailureReason r12 = CronetLogger.CronetTrafficInfo.RequestFailureReason.f97848a;     // Catch: Throwable -> L27
        int r13 = r49.ordinal();     // Catch: Throwable -> L27
        if (r13 == 0) goto L14;
        if (r13 == 1) goto L18;
        if (r13 == 2) goto L17;
        if (r13 == 3) goto L16;
        if (r13 != 4) goto L14;
        int r14 = 4;
    L19:
        boolean r15 = r47.e();     // Catch: Throwable -> L27
        boolean r16 = r47.f();     // Catch: Throwable -> L27
        int r17 = r47.c();     // Catch: Throwable -> L27
        if (r17 == 0) goto L31;
        if (r17 == 1) goto L30;
        if (r17 == 2) goto L29;
        if (r17 != 3) goto L26;
        int r18 = 4;
    L32:
        zzap.e(IMediaPlayer.MEDIA_INFO_NETWORK_BANDWIDTH, r45, r7, r8, r9, r10, r14, r15, r16, r18, r47.h(), r47.i(), r47.g(), r47.d(), r3.k(), r3.B() - 1, r3.e(), r3.c(), r3.t() - 1, r3.p() - 1, r3.v() - 1, r3.u() - 1, r3.q() - 1, r3.f(), r3.d(), r3.s() - 1, r3.o() - 1, r3.y() - 1, r3.g(), r3.h(), r3.i(), r3.x() - 1, r3.z() - 1, r3.j(), r3.A() - 1, r3.r() - 1, r47.a(), Process.myUid());     // Catch: Throwable -> L27
        Trace.endSection();     // Catch: Exception -> L35
        return;
    L26:
        throw new IllegalArgumentException("Expected httpCacheMode to range from 0 to 3");     // Catch: Throwable -> L27
    L29:
        r18 = 3;
        goto L32
    L30:
        r18 = 2;
        goto L32
    L31:
        r18 = 1;
        goto L32
    L16:
        r14 = 3;
        goto L19
    L17:
        r14 = 2;
        goto L19
    L18:
        r14 = 1;
    L14:
        r14 = 0;
    L27:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L39
    L50:
        throw th;     // Catch: Exception -> L35
    L39:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Exception -> L35
        throw th;     // Catch: Exception -> L35
    L35:
        e = move-exception;
        String r19 = f98569c;
        if (Log.isLoggable(r19, 3) == false) goto L53;
        org.chromium.base.zzn.a(r19, String.format("Failed to log CronetEngine:%s creation: %s", new Object[]{Long.valueOf(r45), e.getMessage()}), new Object[0]);
        return;
    L53:
        return;
    L52:
        return;
    }

    @Override // org.chromium.net.impl.CronetLogger
    public final void f(CronetLogger.CronetInitializedInfo r14) {
        if (Build.VERSION.SDK_INT >= 33) goto L5;
        return;
    L5:
        zzd.b("CronetLoggerImpl#logCronetInitializedInfo");
        zzap.c(764, r14.f97808a, r14.f97809b, r14.f97810c, -1, 0, new long[0], new long[0], r14.f97812e, i(r14.f97813f), Process.myUid());     // Catch: Throwable -> L9
        Trace.endSection();
        return;
    L9:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L13
        throw th;
    L13:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    }

    @Override // org.chromium.net.impl.CronetLogger
    public final void g(long r57, CronetLogger.CronetTrafficInfo r59) {
        if (r59 != null) goto L6;
        return;
    L6:
        if (this.f98571b.a() == true) goto L9;
        this.f98570a.incrementAndGet();
        return;
    L9:
        int r17 = this.f98570a.getAndSet(0);
        zzd.b("CronetLoggerImpl#writeCronetTrafficReported");
        int r6 = zzau.b(r59.p());     // Catch: Throwable -> L54
        int r7 = zzau.a(r59.o());     // Catch: Throwable -> L54
        int r8 = zzau.d(r59.r());     // Catch: Throwable -> L54
        int r9 = zzau.c(r59.q());     // Catch: Throwable -> L54
        int r10 = r59.s();     // Catch: Throwable -> L54
        long r11 = zzar.a(r59.i());     // Catch: Throwable -> L54
        if (r59.x() != (-1)) goto L13;
        int r3 = -1;
    L14:
        int r4 = (int) f.a(r59.z());     // Catch: Throwable -> L54
        boolean r15 = r59.D();     // Catch: Throwable -> L54
        boolean r16 = r59.a();     // Catch: Throwable -> L54
        CronetLogger.CronetTrafficInfo.RequestTerminalState r5 = r59.t();     // Catch: Throwable -> L54
        CronetLogger.CronetAdaptiveTrafficRequestState r18 = CronetLogger.CronetAdaptiveTrafficRequestState.f97771a;     // Catch: Throwable -> L54
        CronetLogger.CronetAdaptiveTrafficWinner r19 = CronetLogger.CronetAdaptiveTrafficWinner.f97782a;     // Catch: Throwable -> L54
        CronetLogger.CronetSource r110 = CronetLogger.CronetSource.f97814b;     // Catch: Throwable -> L54
        CronetLogger.CronetTrafficInfo.RequestTerminalState r111 = CronetLogger.CronetTrafficInfo.RequestTerminalState.f97852a;     // Catch: Throwable -> L54
        CronetLogger.CronetEngineBuilderInitializedInfo.Author r112 = CronetLogger.CronetEngineBuilderInitializedInfo.Author.f97805a;     // Catch: Throwable -> L54
        CronetLogger.CronetTrafficInfo.RequestFailureReason r113 = CronetLogger.CronetTrafficInfo.RequestFailureReason.f97848a;     // Catch: Throwable -> L54
        int r12 = r5.ordinal();     // Catch: Throwable -> L54
        if (r12 == 0) goto L22;
        if (r12 == 1) goto L21;
        if (r12 == 2) goto L19;
        int r13 = 0;
    L23:
        int r114 = r59.k();     // Catch: Throwable -> L54
        int r24 = r59.n();     // Catch: Throwable -> L54
        int r25 = r59.l();     // Catch: Throwable -> L54
        int r26 = zzas.a(Boolean.valueOf(r59.g())) - 1;     // Catch: Throwable -> L54
        int r27 = zzas.a(Boolean.valueOf(r59.f())) - 1;     // Catch: Throwable -> L54
        int r28 = r59.A();     // Catch: Throwable -> L54
        int r29 = r59.j();     // Catch: Throwable -> L54
        int r30 = r59.m();     // Catch: Throwable -> L54
        int r14 = r59.b();     // Catch: Throwable -> L54
        if (r14 == 1) goto L28;
        if (r14 == 2) goto L27;
        int r31 = 0;
    L29:
        int r115 = r59.e().ordinal();     // Catch: Throwable -> L54
        if (r115 == 1) goto L34;
        if (r115 == 2) goto L33;
        int r32 = 0;
    L35:
        int r33 = zzas.a(Boolean.valueOf(r59.h())) - 1;     // Catch: Throwable -> L54
        String r34 = r59.d();     // Catch: Throwable -> L54
        int r35 = i(r59.c());     // Catch: Throwable -> L54
        if (r59.v() != (-1)) goto L38;
        long r36 = -1;
    L40:
        if (r59.w() != (-1)) goto L42;
        long r38 = -1;
    L44:
        if (r59.u() != (-1)) goto L46;
        long r40 = -1;
    L48:
        if (r59.y() != (-1)) goto L50;
        long r42 = -1;
    L51:
        zzap.f(TypedValues.TransitionType.TYPE_AUTO_TRANSITION, r57, r6, r7, r8, r9, r10, r11, r3, r4, r15, r16, r17, r13, r114, -1, -1, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r38, r40, r42, r59.v(), r59.w(), r59.u(), r59.y(), r59.x(), zzas.a(r59.C()) - 1, zzas.a(Boolean.valueOf(r59.B())) - 1);     // Catch: Throwable -> L54
        Trace.endSection();
        return;
    L50:
        r42 = TimeUnit.MICROSECONDS.toMillis(r59.y());     // Catch: Throwable -> L54
        goto L51
    L46:
        r40 = TimeUnit.MICROSECONDS.toMillis(r59.u());     // Catch: Throwable -> L54
        goto L48
    L42:
        r38 = TimeUnit.MICROSECONDS.toMillis(r59.w());     // Catch: Throwable -> L54
        goto L44
    L38:
        r36 = TimeUnit.MICROSECONDS.toMillis(r59.v());     // Catch: Throwable -> L54
        goto L40
    L33:
        r32 = 100;
        goto L35
    L34:
        r32 = 1;
        goto L35
    L27:
        r31 = 1;
        goto L29
    L28:
        r31 = 2;
        goto L29
    L19:
        r13 = 3;
        goto L23
    L21:
        r13 = 2;
        goto L23
    L22:
        r13 = 1;
        goto L23
    L13:
        r3 = (int) TimeUnit.MICROSECONDS.toMillis(r59.x());     // Catch: Throwable -> L54
    L54:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L58
        throw th;
    L58:
        th = move-exception;
        th.addSuppressed(th);
        throw th;
    }
}
