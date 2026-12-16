package com.inmobi.media;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: loaded from: classes5.dex */
public final class A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f46238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f46239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f46240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3398z0 f46241d;

    public A0() {
        this.f46238a = new AtomicBoolean(false);
        this.f46239b = new AtomicBoolean(false);
        this.f46240c = new HashMap();
        this.f46241d = new C3398z0(this);
        Runnable r3 = new i0.b(this);
        Context r4 = Ji.f46860a;
        Intrinsics.h(r3, "runnable");
        Ji.f46866g.submit(r3);
    }

    public static final void a(A0 r3) {
        H0 r4 = (H0) E0.f46465a.getValue();
        C3398z0 r5 = r3.f46241d;
        r4.getClass();
        Intrinsics.h(r5, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        r4.f46676b = new WeakReference(r5);
    }

    public static final Unit b(A0 r7) {
        r7.f46238a.set(true);
        C2979i4 r3 = Y3.f47724a;
        Intrinsics.h(AdConfig.class, "clazz");
        AdConfig r4 = (AdConfig) Y3.f47724a.a(AdConfig.class);
        BuildersKt.d(A9.f46260c, null, null, new C3373y0(r7, r4, null), 3, null);
        return Unit.f86163a;
    }

    public final void a() {
        AbstractC2847d.a(new i0.a(this));
    }

    public static void a(AdQualityResult r3) {
        Intrinsics.h(r3, "result");
        BuildersKt.f(null, new C3348x0(r3, null), 1, null);     // Catch: Exception -> L8
        if (r3.getImageLocation().length() == 0) goto L11;
        new File(r3.getImageLocation()).delete();     // Catch: Exception -> L8
        return;
    L11:
        return;
    }
}
