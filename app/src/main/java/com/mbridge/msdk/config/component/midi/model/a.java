package com.mbridge.msdk.config.component.midi.model;

import android.text.TextUtils;
import com.bykv.vk.openvk.preload.falconx.statistic.StatisticData;
import com.mbridge.msdk.config.component.common.util.c;
import com.mbridge.msdk.config.dynamic.baseview.cusview.CusPlayerView;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f52292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f52293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f52294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f52295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f52296e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f52297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f52298g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f52299h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CusPlayerView f52300i;

    public a(Map<String, Object> r3) {
        this.f52294c = "0";
        this.f52297f = 5000;
        a(r3);
    }

    public void a(Map<String, Object> r3) {
        if (r3 == null) goto L33;
        Object r4 = r3.get(c.b("116"));     // Catch: Exception -> L8
        if (r4 == null) goto L10;
        String r5 = String.valueOf(r4);     // Catch: Exception -> L8
        if (TextUtils.isEmpty(r5) == true) goto L10;
        e(r5);     // Catch: Exception -> L8
    L10:
        Object r6 = r3.get(c.b(StatisticData.ERROR_CODE_NOT_FOUND));     // Catch: Exception -> L8
        if (r6 == null) goto L15;
        String r7 = String.valueOf(r6);     // Catch: Exception -> L8
        if (TextUtils.isEmpty(r7) == true) goto L15;
        a(r7);     // Catch: Exception -> L8
    L15:
        Object r8 = r3.get(c.b("122"));     // Catch: Exception -> L8
        if (r8 == null) goto L20;
        String r9 = String.valueOf(r8);     // Catch: Exception -> L8
        if (TextUtils.isEmpty(r9) == true) goto L20;
        c(r9);     // Catch: Exception -> L8
    L20:
        Object r10 = r3.get(c.b("123"));     // Catch: Exception -> L8
        if (r10 == null) goto L25;
        String r11 = String.valueOf(r10);     // Catch: Exception -> L8
        if (TextUtils.isEmpty(r11) == true) goto L25;
        d(r11);     // Catch: Exception -> L8
    L25:
        Object r12 = r3.get(c.b("124"));     // Catch: Exception -> L8
        if (r12 == null) goto L34;
        b(String.valueOf(r12));     // Catch: Exception -> L8
        return;
    L34:
        return;
    L8:
        e = move-exception;
        q0.b("PlayerModel", e.getMessage(), e);
        return;
    }

    public void b(Map<String, Object> r3) {
        if (r3 == null) goto L27;
    L11:
        e = move-exception;
        q0.b("PlayerModel", e.getMessage(), e);
        return;
    L5:
        if (r3.containsKey(c.b("162")) == false) goto L28;
        Object r4 = r3.get(c.b("162"));     // Catch: Exception -> L11
        if ((r4 instanceof Map) == false) goto L29;
        Map r5 = (Map) r4;     // Catch: Exception -> L11
        Object r6 = r5.get("playTimeout");     // Catch: Exception -> L11
        if ((r6 instanceof String) == false) goto L14;
        b(Integer.valueOf(r6.toString()).intValue() * 1000);     // Catch: Exception -> L11
    L16:
        Object r7 = r5.get("bufferTimeout");     // Catch: Exception -> L11
        if ((r7 instanceof String) == false) goto L21;
        a(Integer.valueOf(r7.toString()).intValue() * 1000);     // Catch: Exception -> L11
        return;
    L21:
        if ((r7 instanceof Integer) == false) goto L30;
        a(((Integer) r7).intValue() * 1000);     // Catch: Exception -> L11
        return;
    L30:
        return;
    L14:
        if ((r6 instanceof Integer) == false) goto L16;
        b(((Integer) r6).intValue() * 1000);     // Catch: Exception -> L11
        goto L16
    L29:
        return;
    L28:
        return;
    }

    public void c(String r3) {
        this.f52294c = r3;
    }

    public CusPlayerView d() {
        return this.f52300i;
    }

    public void e(String r3) {
        this.f52292a = r3;
    }

    public String f() {
        return this.f52294c;
    }

    public int g() {
        return this.f52297f;
    }

    public String h() {
        return this.f52298g;
    }

    public String i() {
        return this.f52292a;
    }

    public int c() {
        return this.f52295d;
    }

    public void d(String r3) {
        this.f52298g = r3;
    }

    public String e() {
        return this.f52299h;
    }

    public String b() {
        return this.f52293b;
    }

    public void b(String r3) {
        this.f52299h = r3;
    }

    public void b(int r3) {
        this.f52297f = r3;
    }

    public void a(CusPlayerView r3) {
        this.f52300i = r3;
    }

    public void a(String r3) {
        this.f52293b = r3;
    }

    public int a() {
        return this.f52296e;
    }

    public void a(int r3) {
        this.f52296e = r3;
    }
}
