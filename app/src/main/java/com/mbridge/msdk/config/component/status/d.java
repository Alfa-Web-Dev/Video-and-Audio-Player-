package com.mbridge.msdk.config.component.status;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences f52415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f52416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<com.mbridge.msdk.config.component.status.a> f52417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    SharedPreferences.OnSharedPreferenceChangeListener f52418d;

    class a implements SharedPreferences.OnSharedPreferenceChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f52419a;

        a(d r3) {
            this.f52419a = r3;
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences r6, String r7) {
            if (d.a(this.f52419a) != null) goto L5;
            return;
        L5:
            if (d.a(this.f52419a).contains(r7) == false) goto L20;
            com.mbridge.msdk.config.component.base.b r3 = new com.mbridge.msdk.config.component.base.b();
            r3.b("916006");
            HashMap r4 = new HashMap();
            Object r5 = d.a(this.f52419a).getAll().get(r7);     // Catch: Exception -> L9
            r4.put(com.mbridge.msdk.config.component.common.util.c.b("key"), r7);     // Catch: Exception -> L9
            r4.put(com.mbridge.msdk.config.component.common.util.c.b("value"), r5);     // Catch: Exception -> L9
        L11:
            if (d.b(this.f52419a).isEmpty() == false) goto L13;
            r3.a(r4);
            d.a(this.f52419a, r3);
            return;
        L13:
            if (d.b(this.f52419a).contains(r7) == false) goto L21;
            r3.a(r4);
            d.a(this.f52419a, r3);
            return;
        L21:
            return;
        L9:
            r4.put(com.mbridge.msdk.config.component.common.util.c.b("key"), r7);
            r4.put(com.mbridge.msdk.config.component.common.util.c.b("value"), d.a(this.f52419a).getString(r7, ""));
            goto L11
        }
    }

    public d(String r3) {
        this.f52416b = new ArrayList();
        this.f52417c = new CopyOnWriteArrayList();
        this.f52418d = new a(this);
        Context r4 = com.mbridge.msdk.foundation.controller.c.n().d();
        if (r4 == null) goto L13;
        Context r5 = r4.getApplicationContext();
        if (TextUtils.isEmpty(r3) == false) goto L8;
        r3 = r5.getPackageName() + "_preferences";
    L8:
        SharedPreferences r6 = r5.getSharedPreferences(r3, 0);
        this.f52415a = r6;
        if (r6 == null) goto L12;
        r6.registerOnSharedPreferenceChangeListener(this.f52418d);
        return;
    L12:
        return;
    }

    static /* synthetic */ SharedPreferences a(d r3) {
        return r3.f52415a;
    }

    static /* synthetic */ List b(d r3) {
        return r3.f52416b;
    }

    static /* synthetic */ void a(d r3, com.mbridge.msdk.config.component.base.b r4) {
        r3.a(r4);
    }

    public void b(com.mbridge.msdk.config.component.status.a r3) {
        if (r3 == null) goto L5;
        this.f52417c.remove(r3);
        return;
    }

    public void a(com.mbridge.msdk.config.component.status.a r3) {
        if (r3 == null) goto L5;
        this.f52417c.add(r3);
        return;
    }

    public void a(List<String> r3) {
        if (r3 == null) goto L5;
        this.f52416b.addAll(r3);
        return;
    }

    private void a(com.mbridge.msdk.config.component.base.b r3) {
        Iterator<com.mbridge.msdk.config.component.status.a> r4 = this.f52417c.iterator();     // Catch: Throwable -> L7
    L4:
        if (r4.hasNext() == false) goto L9;
        r4.next().a(r3);     // Catch: Throwable -> L7
        goto L4
    L9:
        return;
    L7:
        th = move-exception;
        q0.b("PreferencePublisher", th.getMessage());
    }
}
