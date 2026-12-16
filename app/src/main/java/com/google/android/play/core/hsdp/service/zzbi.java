package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
final class zzbi {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final zzbi f34462e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f34463f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentMap f34464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f34465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConcurrentMap f34466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f34467d;

    static {
        f34462e = new zzbi();
    }

    zzbi() {
        this.f34464a = new ConcurrentHashMap();
        this.f34465b = new ConcurrentHashMap();
        this.f34466c = new ConcurrentHashMap();
        this.f34467d = false;
    }

    static zzbi a() {
        return f34462e;
    }

    static /* bridge */ /* synthetic */ void b(zzbi r17, Activity r18, Bundle r19) {
        if (r19 == null) goto L37;
        Bundle r3 = r19.getBundle("hsdp_session_state");
        if (r3 == null) goto L36;
        Log.i("HsdpLifecycleManager", "Restoring HSDP session state from bundle for ".concat(r18.getClass().getName()));
        HsdpDeepLinkService.HsdpDeepLinkServiceListener r7 = (HsdpDeepLinkService.HsdpDeepLinkServiceListener) r17.f34465b.get(r3.getString("session_id"));
        String r4 = r3.getString("session_id");
        if (r4 != null) goto L10;
        String r15 = "";
    L11:
        String r5 = r3.getString("target_package");
        if (r5 != null) goto L14;
        String r6 = "";
    L15:
        String r8 = r3.getString("referrer");
        if (r8 != null) goto L18;
        String r9 = "";
    L19:
        boolean r10 = r3.getBoolean("auto_trigger");
        long r11 = r3.getLong("request_timestamp_ms", 0);
        int r12 = r3.getInt("last_width");
        int r13 = r3.getInt("last_height");
        byte[] r14 = r3.getByteArray("config_proto_bytes");
        Bundle r16 = r3.getBundle("extra_query_params");
        if (r16 == null) goto L30;
        HashMap r20 = new HashMap();
        Iterator<String> r21 = r16.keySet().iterator();
    L23:
        if (r21.hasNext() == false) goto L31;
        String r22 = r21.next();
        String r110 = r16.getString(r22);
        Bundle r111 = r16;
        if (r110 != null) goto L27;
        String r23 = "";
    L28:
        r20.put(r22, r23);
        r16 = r111;
        goto L23
    L27:
        r23 = r110;
    L31:
        zzbh r24 = new zzbh(r6, r9, r7, r20, r10, r11, r12, r13, r14, r15);
        r24.f34459i = true;
        r17.f34464a.put(r18, r24);
        return;
    L30:
        r20 = null;
        goto L31
    L18:
        r9 = r8;
        goto L19
    L14:
        r6 = r5;
        goto L15
    L10:
        r15 = r4;
        goto L11
    L36:
        return;
    }

    static /* bridge */ /* synthetic */ void c(zzbi r3, Activity r4) {
        zzbh r5 = (zzbh) r3.f34464a.remove(r4);
        if (r5 != null) goto L5;
    L8:
        r3.f(r4);
        return;
    L5:
        if (r4.isChangingConfigurations() == false) goto L7;
        Log.i("HsdpLifecycleManager", "Activity is destroying due to config change, keeping listener.");
        goto L8
    L7:
        Log.i("HsdpLifecycleManager", "Activity is destroying permanently, removing listener.");
        r3.f34465b.remove(r5.f34451a);
        goto L8
    }

    static /* bridge */ /* synthetic */ void d(zzbi r3, Activity r4, Bundle r5) {
        zzbh r6 = (zzbh) r3.f34464a.get(r4);
        if (r6 == null) goto L17;
        Log.i("HsdpLifecycleManager", "Saving HSDP session state to bundle for ".concat(r4.getClass().getName()));
        Bundle r7 = new Bundle();
        r7.putString("session_id", r6.f34451a);
        r7.putString("target_package", r6.f34452b);
        r7.putString("referrer", r6.f34453c);
        r7.putBoolean("auto_trigger", r6.f34456f);
        r7.putLong("request_timestamp_ms", r6.f34457g);
        r7.putInt("last_width", r6.f34460j);
        r7.putInt("last_height", r6.f34461k);
        byte[] r8 = r6.f34458h;
        if (r8 == null) goto L7;
        r7.putByteArray("config_proto_bytes", r8);
    L7:
        Map r9 = r6.f34455e;
        if (r9 == null) goto L14;
        Bundle r10 = new Bundle();
        Iterator r11 = r9.entrySet().iterator();
    L11:
        if (r11.hasNext() == false) goto L13;
        Map.Entry r12 = (Map.Entry) r11.next();
        r10.putString((String) r12.getKey(), (String) r12.getValue());
        goto L11
    L13:
        r7.putBundle("extra_query_params", r10);
    L14:
        r5.putBundle("hsdp_session_state", r7);
        return;
    }

    static /* bridge */ /* synthetic */ void e(zzbi r3, Activity r4, zzbc r5, Configuration r6) {
        zzbh r7 = (zzbh) r3.f34464a.get(r4);
        if (r7 != null) goto L5;
        return;
    L5:
        int r8 = zza.a(r4, r6.screenWidthDp);
        int r9 = zza.a(r4, r6.screenHeightDp);
        if (r8 == r7.f34460j) goto L8;
    L11:
        r7.f34460j = r8;
        r7.f34461k = r9;
        Log.i("HsdpLifecycleManager", "Configuration changed (no recreate) with size change, re-showing HSDP.");
        r5.m();
        r5.l(r7, r8, r9);
        return;
    L8:
        if (r9 != r7.f34461k) goto L11;
        Log.i("HsdpLifecycleManager", "Configuration changed but window size did not change. Ignoring.");
    }

    final void f(Activity r3) {
        ComponentCallbacks r4 = (ComponentCallbacks) this.f34466c.remove(r3);
        if (r4 == null) goto L6;
        r3.unregisterComponentCallbacks(r4);
        return;
    }

    final void g(Activity r4, zzbc r5) {
        Application r3 = r4.getApplication();
        if (this.f34467d == true) goto L5;
        r3.registerActivityLifecycleCallbacks(new zzbg(this));
        this.f34467d = true;
    L5:
        zzbh r6 = (zzbh) this.f34464a.get(r4);
        if (r6 != null) goto L8;
    L10:
        zzbf r7 = new zzbf(this, r4, r5);
        r4.registerComponentCallbacks(r7);
        this.f34466c.put(r4, r7);
        return;
    L8:
        if (r6.f34459i == false) goto L10;
        r4.getWindow().getDecorView().addOnAttachStateChangeListener(new zzbe(this, r4, r6, r5));
        goto L10
    }

    final void h(Activity r3) {
        zzbh r4 = (zzbh) this.f34464a.remove(r3);
        if (r4 == null) goto L6;
        this.f34465b.remove(r4.f34451a);
        return;
    }

    final void i(Activity r3, zzbh r4) {
        this.f34464a.put(r3, r4);
        HsdpDeepLinkService.HsdpDeepLinkServiceListener r5 = r4.f34454d;
        if (r5 == null) goto L6;
        this.f34465b.put(r4.f34451a, r5);
        return;
    }

    final boolean j(Activity r3) {
        zzbh r4 = (zzbh) this.f34464a.get(r3);
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.f34459i == false) goto L10;
        return true;
    L10:
        return false;
    }
}
