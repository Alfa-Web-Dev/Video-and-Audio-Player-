package com.mbridge.msdk.mbnative.service;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.mbnative.controller.NativeController;
import com.mbridge.msdk.mbnative.controller.d;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NativeController f54840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f54841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.mbnative.listener.a f54842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private NativeListener.NativeTrackingListener f54843d;

    /* JADX INFO: renamed from: com.mbridge.msdk.mbnative.service.a$a, reason: collision with other inner class name */
    class RunnableC0280a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ a f54844a;

        RunnableC0280a(a r3) {
            this.f54844a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.a(this.f54844a);
        }
    }

    public a() {
        this.f54841b = new Handler(Looper.getMainLooper());
    }

    static /* synthetic */ void a(a r3) {
        r3.f();
    }

    private void f() {
        this.f54842c.onAdLoadError("current request is loading");
        this.f54842c.b();
    }

    public static void preload(Map<String, Object> r3, int r4) {
        q0.c("NativeProvider", "native provider preload");
        new d().a(r3, r4);
    }

    public void b(View r3, Campaign r4) {
        q0.c("NativeProvider", "native provider unregisterView");
        NativeController r5 = this.f54840a;
        if (r5 != null) goto L5;
        return;
    L5:
        r5.b(r4, r3);
    }

    public String c() {
        NativeController r3 = this.f54840a;
        if (r3 != null) goto L5;
        return "";
    L5:
        return r3.g();
    }

    public void d() {
        a(0, "");
    }

    public void e() {
        a(1, "");
    }

    public void g() {
        this.f54840a.i();     // Catch: Exception -> L4
        return;
    L4:
        q0.b("NativeProvider", "release failed");
    }

    public void a(com.mbridge.msdk.mbnative.listener.a r3) {
        this.f54842c = r3;
    }

    public a(com.mbridge.msdk.mbnative.listener.a r3, NativeListener.NativeTrackingListener r4) {
        this.f54841b = new Handler(Looper.getMainLooper());
        this.f54842c = r3;
        this.f54843d = r4;
    }

    public void a(NativeListener.NativeTrackingListener r3) {
        this.f54843d = r3;
    }

    public void a(Context r3, Resources r4, Map<String, Object> r5) {
        this.f54840a = new NativeController(this.f54842c, this.f54843d, r5, r3);
    }

    public void b(View r3, List<View> r4, Campaign r5) {
        q0.c("NativeProvider", "native provider unregisterView");
        NativeController r6 = this.f54840a;
        if (r6 != null) goto L5;
        return;
    L5:
        r6.b(r5, r3, r4);
    }

    public void a(String r3) {
        a(0, r3);
    }

    public void a() {
        this.f54840a.d();     // Catch: Exception -> L4
        return;
    L4:
        q0.b("NativeProvider", "clear cache failed");
    }

    public String b() {
        NativeController r3 = this.f54840a;
        if (r3 != null) goto L5;
        return "";
    L5:
        return r3.e();
    }

    public void a(View r3, List<View> r4, Campaign r5) {
        NativeController r6 = this.f54840a;
        if (r6 != null) goto L5;
        return;
    L5:
        r6.a(r5, r3, r4);
    }

    public void a(View r3, Campaign r4) {
        q0.c("NativeProvider", "native provider registerView");
        NativeController r5 = this.f54840a;
        if (r5 != null) goto L5;
        return;
    L5:
        r5.a(r4, r3);
    }

    private void a(int r3, String r4) {
        if (this.f54840a == null) goto L19;
        com.mbridge.msdk.mbnative.listener.a r5 = this.f54842c;
        if (r5 != null) goto L7;
    L14:
        com.mbridge.msdk.mbnative.listener.a r6 = this.f54842c;
        if (r6 == null) goto L17;
        r6.b();
    L17:
        this.f54840a.a(r3, r4);
        return;
    L7:
        if (r5.a() == false) goto L14;
        if (v0.h() == false) goto L12;
        f();
        return;
    L12:
        this.f54841b.post(new RunnableC0280a(this));
        return;
    }
}
