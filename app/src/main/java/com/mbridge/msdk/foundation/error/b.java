package com.mbridge.msdk.foundation.error;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.out.MBridgeIds;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class b implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f53699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f53700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f53701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Throwable f53702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CampaignEx f53703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MBridgeIds f53704f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f53705g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f53706h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f53707i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f53708j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f53709k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private HashMap<Object, Object> f53710l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f53711m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f53712n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f53713o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f53714p;

    public b(int r3) {
        this.f53708j = -1;
        this.f53699a = r3;
        this.f53700b = a.b(r3);
    }

    public void a(Throwable r3) {
        this.f53702d = r3;
    }

    public void b(String r3) {
        this.f53706h = r3;
    }

    public void c(String r3) {
        this.f53701c = r3;
    }

    public CampaignEx d() {
        return this.f53703e;
    }

    public int g() {
        return this.f53699a;
    }

    public int h() {
        return this.f53700b;
    }

    public String i() {
        return this.f53714p;
    }

    public MBridgeIds j() {
        if (this.f53704f != null) goto L6;
        this.f53704f = new MBridgeIds();
    L6:
        return this.f53704f;
    }

    public String k() {
        return this.f53706h;
    }

    public String l() {
        if (TextUtils.isEmpty(this.f53701c) == true) goto L5;
        String r3 = this.f53701c;
    L7:
        if (TextUtils.isEmpty(r3) == false) goto L11;
        int r4 = this.f53699a;
        if (r4 == (-1)) goto L11;
        r3 = a.a(r4);
    L11:
        Throwable r5 = this.f53702d;
        if (r5 == null) goto L17;
        String r6 = r5.getMessage();
        if (TextUtils.isEmpty(r6) == false) goto L16;
        return r3;
    L16:
        return r3 + " # " + r6;
    L17:
        return r3;
    L5:
        r3 = "";
        goto L7
    }

    public String m() {
        return this.f53709k;
    }

    public int n() {
        return this.f53708j;
    }

    public String toString() {
        return "MBFailureReason{errorCode=" + this.f53699a + ", errorSubType=" + this.f53700b + ", message='" + this.f53701c + "', cause=" + this.f53702d + ", campaign=" + this.f53703e + ", ids=" + this.f53704f + ", requestId='" + this.f53705g + "', localRequestId='" + this.f53706h + "', isHeaderBidding=" + this.f53707i + ", typeD=" + this.f53708j + ", reasonD='" + this.f53709k + "', extraMap=" + this.f53710l + ", serverErrorCode=" + this.f53711m + ", errorUrl='" + this.f53712n + "', serverErrorResponse='" + this.f53713o + "'}";
    }

    public void a(CampaignEx r3) {
        this.f53703e = r3;
    }

    public void d(String r3) {
        this.f53709k = r3;
    }

    public void a(MBridgeIds r3) {
        this.f53704f = r3;
    }

    public void a(boolean r3) {
        this.f53707i = r3;
    }

    public b(int r3, String r4) {
        this.f53708j = -1;
        this.f53699a = r3;
        if (TextUtils.isEmpty(r4) == true) goto L5;
        a("his_reason", r4);
    L5:
        this.f53701c = r4;
        this.f53700b = a.b(r3);
    }

    public void a(Object r3, Object r4) {
        if (this.f53710l != null) goto L5;
        this.f53710l = new HashMap();
    L5:
        this.f53710l.put(r3, r4);
    }

    public Object a(Object r3) {
        HashMap<Object, Object> r4 = this.f53710l;
        if (r4 != null) goto L6;
        return null;
    L6:
        if (r4.containsKey(r3) == true) goto L8;
        return null;
    L8:
        return this.f53710l.get(r3);
    }

    public void a(int r3) {
        this.f53708j = r3;
    }

    public void a(String r3) {
        this.f53714p = r3;
    }
}
