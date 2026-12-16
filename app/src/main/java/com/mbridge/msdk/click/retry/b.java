package com.mbridge.msdk.click.retry;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashSet;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f51776k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f51777l = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f51778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f51779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashSet<String> f51780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f51781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CampaignEx f51782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f51783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f51784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f51785h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f51786i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f51787j;

    static {
    }

    public b(String r3, String r4) {
        this.f51780c = new HashSet();
        this.f51781d = System.currentTimeMillis();
        this.f51778a = r3;
        a(r4);
    }

    public void a(boolean r3) {
        this.f51785h = r3;
    }

    public void b(boolean r3) {
        this.f51786i = r3;
    }

    public long c() {
        return this.f51781d;
    }

    public int d() {
        return this.f51787j;
    }

    public int e() {
        return this.f51779b;
    }

    public String f() {
        return this.f51783f;
    }

    public String g() {
        return this.f51778a;
    }

    public int h() {
        return this.f51784g;
    }

    public boolean i() {
        return this.f51785h;
    }

    public boolean j() {
        return this.f51786i;
    }

    public void a(int r3) {
        this.f51787j = r3;
    }

    public void b(int r3) {
        this.f51784g = r3;
    }

    public CampaignEx a() {
        return this.f51782e;
    }

    public void b(String r3) {
        this.f51783f = r3;
    }

    public void a(CampaignEx r3) {
        this.f51782e = r3;
    }

    public HashSet<String> b() {
        return this.f51780c;
    }

    public void a(String r3) {
        this.f51779b++;
        this.f51780c.add(r3);
    }
}
