package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.squareup.picasso.Picasso;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: classes5.dex */
public final class Pf implements Application.ActivityLifecycleCallbacks {
    public Pf() {
    }

    public static final Object a(Pf r5, Activity r6, ContinuationImpl r7) {
        if ((r7 instanceof Nf) == false) goto L7;
        Nf r3 = (Nf) r7;
        int r4 = r3.f47153e;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f47153e = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f47151c;
        Object r9 = IntrinsicsKt.g();
        int r10 = r3.f47153e;
        if (r10 == 0) goto L14;
        if (r10 != 1) goto L13;
        Mutex r11 = r3.f47150b;
        Activity r12 = r3.f47149a;
        ResultKt.b(r8);
    L38:
    L25:
        th = move-exception;
        r11.unlock(null);
        throw th;
    L19:
        if (Qf.f47296a == null) goto L34;
        int r13 = Qf.f47298c.size();     // Catch: Throwable -> L25
        int r14 = 0;
    L21:
        if (r14 >= r13) goto L28;
        ArrayList r15 = Qf.f47298c;     // Catch: Throwable -> L25
        if (Intrinsics.c((Context) ((WeakReference) r15.get(r14)).get(), r12) == true) goto L24;
        r14 = r14 + 1;     // Catch: Throwable -> L25
        goto L21
    L24:
        WeakReference r16 = (WeakReference) r15.get(r14);     // Catch: Throwable -> L25
    L29:
        if (r16 == null) goto L34;
        ArrayList r17 = Qf.f47298c;     // Catch: Throwable -> L25
        r17.remove(r16);     // Catch: Throwable -> L25
        if (r17.isEmpty() == false) goto L33;
        r5.a(r12);     // Catch: Throwable -> L25
    L33:
        Unit r18 = Unit.f86163a;     // Catch: Throwable -> L25
        goto L34
    L28:
        r16 = null;
    L34:
        r11.unlock(null);
        return Unit.f86163a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r8);
        Mutex r19 = Qf.f47297b;
        r3.f47149a = r6;
        r3.f47150b = r19;
        r3.f47153e = 1;
        if (r19.lock(null, r3) != r9) goto L17;
        return r9;
    L17:
        r12 = r6;
        r11 = r19;
    L7:
        r3 = new Nf(r5, r7);
        goto L8
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity r3, Bundle r4) {
        Intrinsics.h(r3, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity r3) {
        Intrinsics.h(r3, "activity");
        BuildersKt.f(null, new Of(this, r3, null), 1, null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity r3) {
        Intrinsics.h(r3, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity r3) {
        Intrinsics.h(r3, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity r3, Bundle r4) {
        Intrinsics.h(r3, "activity");
        Intrinsics.h(r4, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity r3) {
        Intrinsics.h(r3, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity r3) {
        Intrinsics.h(r3, "activity");
    }

    public final void a(Activity r3) {
        Picasso r4 = Qf.f47296a;
        Intrinsics.g("Qf", "access$getTAG$p(...)");
        Objects.toString(Qf.f47296a);
        r3.getApplication().unregisterActivityLifecycleCallbacks(this);
        Picasso r5 = Qf.f47296a;
        if (r5 == null) goto L5;
        r5.shutdown();
    L5:
        Qf.f47296a = null;
    }
}
