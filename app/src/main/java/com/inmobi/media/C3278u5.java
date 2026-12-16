package com.inmobi.media;

import android.content.Context;
import com.inmobi.media.core.config.models.CrashConfig;
import es.dmoral.toasty.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.u5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3278u5 implements InterfaceC3228s5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile CrashConfig f49336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3360xc f49337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f49338c;

    public C3278u5(Context r7, CrashConfig r8, C3360xc r9) {
        Intrinsics.h(r7, "context");
        Intrinsics.h(r8, "crashConfig");
        Intrinsics.h(r9, "eventBus");
        this.f49336a = r8;
        this.f49337b = r9;
        List r10 = Collections.synchronizedList(new ArrayList());
        Intrinsics.g(r10, "synchronizedList(...)");
        this.f49338c = r10;
        if (this.f49336a.getCrashConfig().getEnabled() == false) goto L6;
        r10.add(new S4(Thread.getDefaultUncaughtExceptionHandler(), this));
    L6:
        if (this.f49336a.getANRConfig().getAppExitReason().getEnabled() == false) goto L10;
        C3353x5.f49592a.getClass();
        if (C3353x5.r() == false) goto L10;
        C3278u5 r3 = this;
        r10.add(new C3374y1(r7, r3, this.f49336a.getANRConfig().getAppExitReason().getIncidentWaitInterval(), this.f49336a.getANRConfig().getAppExitReason().getMaxNumberOfLines()));
    L12:
        if (r3.f49336a.getANRConfig().getWatchdog().getEnabled() == false) goto L15;
        r10.add(new C2821c(r3.f49336a.getANRConfig().getWatchdog().getInterval(), this));
        return;
    L15:
        return;
    L10:
        r3 = this;
        goto L12
    }

    public final void a(Q9 r6) {
        Intrinsics.h(r6, "incidentEvent");
        if ((r6 instanceof C3399z1) == false) goto L8;
        if (this.f49336a.getANRConfig().getAppExitReason().getEnabled() == false) goto L8;
        int r3 = 152;
    L17:
        this.f49337b.b(new I2(r3, r6.f48435a, MapsKt.f(TuplesKt.a("data", r6))));
        return;
    L8:
        if ((r6 instanceof T4) == false) goto L13;
        if (this.f49336a.getCrashConfig().getEnabled() == false) goto L13;
        r3 = BuildConfig.VERSION_CODE;
    L13:
        if ((r6 instanceof Wn) == true) goto L15;
        return;
    L15:
        if (this.f49336a.getANRConfig().getWatchdog().getEnabled() == false) goto L20;
        r3 = 151;
        goto L17
    }
}
