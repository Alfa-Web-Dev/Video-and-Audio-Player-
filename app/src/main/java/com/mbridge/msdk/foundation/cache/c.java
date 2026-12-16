package com.mbridge.msdk.foundation.cache;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f53408i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f53409j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f53410k = 3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f53411l = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CopyOnWriteArrayList<CampaignEx> f53412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f53413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f53415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<String> f53416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<String> f53417f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<String> f53418g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<String> f53419h;

    static {
    }

    public c() {
        this.f53414c = 21;
        this.f53415d = f53409j;
        this.f53416e = new ArrayList();
        this.f53417f = new ArrayList();
        this.f53418g = new ArrayList();
        this.f53419h = new ArrayList();
    }

    public void a(CopyOnWriteArrayList<CampaignEx> r3) {
        this.f53412a = r3;
    }

    public String b() {
        List<String> r3 = this.f53419h;
        if (r3 != null) goto L7;
        return "";
    L7:
        return r3.toString();
    }

    public CopyOnWriteArrayList<CampaignEx> c() {
        return this.f53412a;
    }

    public String d() {
        List<String> r3 = this.f53418g;
        if (r3 != null) goto L7;
        return "";
    L7:
        return r3.toString();
    }

    public String e() {
        return this.f53413b;
    }

    public String f() {
        List<String> r3 = this.f53417f;
        if (r3 != null) goto L7;
        return "";
    L7:
        return r3.toString();
    }

    public int g() {
        return this.f53415d;
    }

    public String a() {
        ArrayList<String> r3 = this.f53416e;
        if (r3 != null) goto L7;
        return "";
    L7:
        return r3.toString();
    }

    public void c(String r3) {
        List<String> r4 = this.f53417f;     // Catch: Exception -> L6
        if (r4 == null) goto L8;
        r4.add(r3);     // Catch: Exception -> L6
        return;
    L8:
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
    }

    public void b(String r3) {
        List<String> r4 = this.f53418g;     // Catch: Exception -> L6
        if (r4 == null) goto L8;
        r4.add(r3);     // Catch: Exception -> L6
        return;
    L8:
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
    }

    public void d(String r3) {
        this.f53413b = r3;
    }

    public void a(String r3) {
        ArrayList<String> r4 = this.f53416e;     // Catch: Exception -> L6
        if (r4 == null) goto L8;
        r4.add(r3);     // Catch: Exception -> L6
        return;
    L8:
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
    }

    public void a(int r3) {
        this.f53415d = r3;
    }
}
