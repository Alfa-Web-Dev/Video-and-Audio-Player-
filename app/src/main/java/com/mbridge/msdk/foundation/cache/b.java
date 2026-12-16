package com.mbridge.msdk.foundation.cache;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.k0;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CopyOnWriteArrayList<CampaignEx> f53398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f53399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f53400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f53401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f53402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f53403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f53404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f53405h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f53406i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f53407j;

    public b() {
    }

    public void a(long r3) {
        this.f53407j = r3;
    }

    public double b() {
        return this.f53399b;
    }

    public long c() {
        return this.f53407j;
    }

    public String d() {
        return this.f53400c;
    }

    public String e() {
        return this.f53401d;
    }

    public int f() {
        return this.f53402e;
    }

    public int g() {
        return this.f53404g;
    }

    public long h() {
        return this.f53405h;
    }

    public CopyOnWriteArrayList<CampaignEx> a() {
        return this.f53398a;
    }

    public void b(String r3) {
        this.f53400c = r3;
    }

    public void c(String r3) {
        this.f53401d = r3;
    }

    public void d(String r3) {
        this.f53406i = r3;
    }

    public void a(CopyOnWriteArrayList<CampaignEx> r3) {
        this.f53398a = r3;
    }

    public void b(int r3) {
        this.f53404g = r3;
    }

    public void c(long r3) {
        this.f53405h = r3;
    }

    public void a(String r5) {
        if (TextUtils.isEmpty(r5) == true) goto L18;
        String r6 = k0.a(r5);
        if (TextUtils.isEmpty(r6) == true) goto L19;
        double r3 = Double.parseDouble(r6);     // Catch: Exception -> L13
        if (r3 > 0.0d) goto L11;
        return;
    L11:
        this.f53399b = r3;     // Catch: Exception -> L13
        return;
    L13:
        e = move-exception;
        e.printStackTrace();
        return;
    L19:
        return;
    }

    public void b(long r3) {
        this.f53403f = r3;
    }

    public void a(int r3) {
        this.f53402e = r3;
    }
}
