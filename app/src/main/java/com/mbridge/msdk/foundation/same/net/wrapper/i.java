package com.mbridge.msdk.foundation.same.net.wrapper;

import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.tracker.network.b0;
import com.mbridge.msdk.tracker.network.j;
import com.mbridge.msdk.tracker.network.q;
import com.mbridge.msdk.tracker.network.v;

/* JADX INFO: loaded from: classes5.dex */
public class i<T> implements j<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.foundation.same.net.b<T> f53937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f53938b;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v f53939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q f53940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i f53941c;

        a(i r3, v r4, q r5) {
            this.f53941c = r3;
            this.f53939a = r4;
            this.f53940b = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
        L6:
            e = move-exception;
            q0.b("MBridgeRequestListenerWrapper", "onResponseSuccess error", e);
            return;
        L3:
            if (i.a(this.f53941c) == null) goto L8;
            i.a(this.f53941c).onSuccess(i.a(this.f53941c, this.f53939a, this.f53940b));     // Catch: Exception -> L6
            return;
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v f53942a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q f53943b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i f53944c;

        b(i r3, v r4, q r5) {
            this.f53944c = r3;
            this.f53942a = r4;
            this.f53943b = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
        L6:
            e = move-exception;
            q0.b("MBridgeRequestListenerWrapper", "onResponseError error", e);
            return;
        L3:
            if (i.a(this.f53944c) == null) goto L8;
            i.a(this.f53944c).onError(i.a(this.f53944c, this.f53942a.f57151c, this.f53943b));     // Catch: Exception -> L6
            return;
        }
    }

    public i(com.mbridge.msdk.foundation.same.net.b<T> r3) {
        this.f53937a = r3;
        this.f53938b = new Handler(Looper.getMainLooper());
    }

    static /* synthetic */ com.mbridge.msdk.foundation.same.net.b a(i r3) {
        return r3.f53937a;
    }

    @Override // com.mbridge.msdk.tracker.network.j
    public void b(com.mbridge.msdk.tracker.network.h<T> r3, v<T> r4, q r5) {
        q0.a("MBridgeRequestListenerWrapper", "onResponseError: " + r4.f57151c.d() + " " + r4.f57151c.getMessage());
        this.f53938b.post(new b(this, r4, r5));
    }

    static /* synthetic */ com.mbridge.msdk.foundation.same.net.e a(i r3, v r4, q r5) {
        return r3.a(r4, r5);
    }

    static /* synthetic */ com.mbridge.msdk.foundation.same.net.exception.a a(i r3, b0 r4, q r5) {
        return r3.a(r4, r5);
    }

    private com.mbridge.msdk.foundation.same.net.e a(v<T> r4, q r5) {
        if (r4 != null) goto L5;
        return null;
    L5:
        com.mbridge.msdk.foundation.same.net.toolbox.a r3 = new com.mbridge.msdk.foundation.same.net.toolbox.a(r5.f57073a, r5.f57074b, r5.f57076d);
        return com.mbridge.msdk.foundation.same.net.e.a(r4.f57149a, r3);
    }

    @Override // com.mbridge.msdk.tracker.network.j
    public void a(com.mbridge.msdk.tracker.network.h<T> r3, v<T> r4, q r5) {
        q0.a("MBridgeRequestListenerWrapper", "onResponseSuccess: " + r4.f57149a);
        this.f53938b.post(new a(this, r4, r5));
    }

    private com.mbridge.msdk.foundation.same.net.exception.a a(b0 r7, q r8) {
        if (r7 != null) goto L5;
        return null;
    L5:
        if (r8 == null) goto L7;
        com.mbridge.msdk.foundation.same.net.toolbox.a r3 = new com.mbridge.msdk.foundation.same.net.toolbox.a(r8.f57073a, r8.f57074b, r8.f57076d);
    L9:
        if (r7.d() != 0) goto L13;
        return new com.mbridge.msdk.foundation.same.net.exception.a(2, r3, r7.getMessage());
    L13:
        if (r7.d() != 1) goto L17;
        return new com.mbridge.msdk.foundation.same.net.exception.a(6, r3, r7.getMessage());
    L17:
        if (r7.d() != 2) goto L21;
        return new com.mbridge.msdk.foundation.same.net.exception.a(8, r3, r7.getMessage());
    L21:
        if (r7.d() != 4) goto L25;
        return new com.mbridge.msdk.foundation.same.net.exception.a(880041, r3, r7.getMessage());
    L25:
        if (r7.d() != 5) goto L29;
        return new com.mbridge.msdk.foundation.same.net.exception.a(8, r3, r7.getMessage());
    L29:
        if (r7.d() != 6) goto L33;
        return new com.mbridge.msdk.foundation.same.net.exception.a(15, r3, r7.getMessage());
    L33:
        if (r7.d() != 7) goto L37;
        return new com.mbridge.msdk.foundation.same.net.exception.a(7, r3, r7.getMessage());
    L37:
        if (r7.d() != 8) goto L41;
        return new com.mbridge.msdk.foundation.same.net.exception.a(10, r3, r7.getMessage());
    L41:
        if (r7.d() != 9) goto L45;
        return new com.mbridge.msdk.foundation.same.net.exception.a(4, r3, r7.getMessage());
    L45:
        return new com.mbridge.msdk.foundation.same.net.exception.a(2, r3, r7.getMessage());
    L7:
        r3 = new com.mbridge.msdk.foundation.same.net.toolbox.a(0, null, null);
        goto L9
    }
}
