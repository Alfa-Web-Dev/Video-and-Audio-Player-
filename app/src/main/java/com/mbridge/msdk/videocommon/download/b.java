package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile b f58362f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f58363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ConcurrentHashMap<String, l> f58364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ConcurrentHashMap<String, CopyOnWriteArrayList<Map<String, a>>> f58365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> f58366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ConcurrentHashMap<String, CopyOnWriteArrayList<a>> f58367e;

    private b() {
        this.f58363a = false;
        this.f58364b = new ConcurrentHashMap();
    }

    public static b getInstance() {
        if (f58362f != null) goto L16;
        monitor-enter(b.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f58362f != null) goto L11;
        f58362f = new b();     // Catch: Throwable -> L9
    L11:
        monitor-exit(b.class);     // Catch: Throwable -> L9
    L16:
        return f58362f;
    }

    public a a(String r3, String r4) {
        l r5 = c(r3);
        if (r5 != null) goto L5;
        return null;
    L5:
        return r5.a(r4);
    }

    public CopyOnWriteArrayList<CampaignEx> b(String r3) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> r4 = this.f58366d;
        if (r4 != null) goto L5;
        return null;
    L5:
        if (r4.containsKey(r3) == true) goto L7;
        return null;
    L7:
        return this.f58366d.get(r3);
    }

    public l c(String r3) {
        ConcurrentHashMap<String, l> r4 = this.f58364b;
        if (r4 != null) goto L5;
        return null;
    L5:
        if (r4.containsKey(r3) == true) goto L7;
        return null;
    L7:
        return this.f58364b.get(r3);
    }

    public l createUnitCache(Context r6, String r7, CopyOnWriteArrayList<CampaignEx> r8, int r9, com.mbridge.msdk.videocommon.listener.a r10) {
        if (TextUtils.isEmpty(r7) == true) goto L28;
        if (r8 != null) goto L6;
        return null;
    L6:
        if (r8.size() != 0) goto L9;
        return null;
    L9:
        if (this.f58364b.containsKey(r7) == false) goto L20;
        l r3 = this.f58364b.get(r7);
        if (r3 != null) goto L13;
        r3 = new l(r6, r8, r7, r9);
        this.f58364b.put(r7, r3);
    L13:
        if (r9 == 94) goto L17;
        if (r9 == 287) goto L17;
        r3.a(r10);
    L18:
        r3.b(r8);
        return r3;
    L17:
        r3.a(r8.get(0).getRequestId() + "_" + r8.get(0).getSecondRequestIndex(), r10);
        goto L18
    L20:
        l r4 = new l(r6, r8, r7, r9);
        if (r9 == 94) goto L25;
        if (r9 == 287) goto L25;
        r4.a(r10);
    L26:
        this.f58364b.put(r7, r4);
        return r4;
    L25:
        r4.a(r8.get(0).getRequestId() + "_" + r8.get(0).getSecondRequestIndex(), r10);
        goto L26
    L28:
        return null;
    }

    public void load(String r3) {
        l r4 = c(r3);
        if (r4 == null) goto L6;
        r4.d();
        return;
    }

    public CopyOnWriteArrayList<a> a(String r3) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<a>> r4 = this.f58367e;
        if (r4 != null) goto L5;
        return null;
    L5:
        if (r4.containsKey(r3) == true) goto L7;
        return null;
    L7:
        return this.f58367e.get(r3);
    }

    public boolean b(int r3, String r4, boolean r5) {
        l r6 = c(r4);     // Catch: Exception -> L10
        if (r6 == null) goto L14;
        if (r6.b(r3, r5) != null) goto L8;
        return false;
    L8:
        return true;
    L14:
        return false;
    L10:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L14;
        e.printStackTrace();
        goto L14
    }

    public void c(String r3, String r4) {
        l r5 = c(r3);
        if (r5 == null) goto L13;
        r5.b(r4);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L14;
        q0.b("DownLoadManager", e.getMessage());
        return;
    L14:
        return;
    }

    public a a(int r3, String r4, boolean r5) {
        l r6 = c(r4);
        if (r6 != null) goto L5;
        return null;
    L5:
        return r6.a(r3, r5);
    }

    public boolean a(int r11, String r12, boolean r13, int r14, boolean r15, int r16, List<CampaignEx> r17) {
        return a(r11, r12, r13, r14, r15, r16, r17, false, null);
    }

    public void b(boolean r3) {
        this.f58363a = r3;
        ConcurrentHashMap<String, l> r4 = this.f58364b;
        if (r4 == null) goto L10;
        Iterator<Map.Entry<String, l>> r5 = r4.entrySet().iterator();
    L6:
        if (r5.hasNext() == false) goto L16;
        l r6 = r5.next().getValue();
        if (r6 == null) goto L6;
        r6.e();
        goto L6
    L16:
        return;
    }

    public boolean a(int r8, String r9, List<CampaignEx> r10) {
        l r3 = c(r9);
        if (r3 != null) goto L5;
        String r4 = r9;
        r3 = createUnitCache(com.mbridge.msdk.foundation.controller.c.n().d(), r4, (CopyOnWriteArrayList) r10, r8, null);
    L6:
        if (r3 != null) goto L8;
        return false;
    L8:
        return r3.a(r10, r4);
    L5:
        r4 = r9;
        goto L6
    }

    public boolean a(int r13, String r14, boolean r15, int r16, boolean r17, int r18, List<CampaignEx> r19, boolean r20, com.mbridge.msdk.foundation.same.report.metrics.e r21) {
        boolean r7 = false;
        if (r19 != null) goto L116;
    L115:
        return r7;
    L116:
    L28:
        e = move-exception;
        Exception r110 = e;
    L113:
        if (MBridgeConstans.DEBUG == false) goto L115;
        r110.printStackTrace();
        goto L115
    L5:
        if (r19.size() == 0) goto L115;
        l r3 = c(r14);     // Catch: Exception -> L28
        if (r3 == null) goto L111;
        List<a> r111 = r3.a(r14, r13, r15, r19, r20, r21);     // Catch: Exception -> L28
        if (r111 != null) goto L12;
    L93:
        if (r7 == false) goto L111;
        if (this.f58365c != null) goto L98;
        this.f58365c = new ConcurrentHashMap();     // Catch: Exception -> L28
    L98:
        if (this.f58367e != null) goto L101;
        this.f58367e = new ConcurrentHashMap();     // Catch: Exception -> L28
    L101:
        if (this.f58366d != null) goto L103;
        this.f58366d = new ConcurrentHashMap();     // Catch: Exception -> L28
    L103:
        if (r111 == null) goto L111;
        if (r111.size() <= 0) goto L111;
        CopyOnWriteArrayList<Map<String, a>> r4 = new CopyOnWriteArrayList();     // Catch: Exception -> L28
        CopyOnWriteArrayList<CampaignEx> r5 = new CopyOnWriteArrayList();     // Catch: Exception -> L28
        CopyOnWriteArrayList<a> r6 = new CopyOnWriteArrayList();     // Catch: Exception -> L28
        Iterator<a> r112 = r111.iterator();     // Catch: Exception -> L28
    L108:
        if (r112.hasNext() == false) goto L110;
        a r8 = r112.next();     // Catch: Exception -> L28
        ConcurrentHashMap r9 = new ConcurrentHashMap();     // Catch: Exception -> L28
        CampaignEx r10 = r8.h();     // Catch: Exception -> L28
        r9.put(r10.getId() + r10.getVideoUrlEncode() + r10.getBidToken(), r8);     // Catch: Exception -> L28
        r4.add(r9);     // Catch: Exception -> L28
        r5.add(r10);     // Catch: Exception -> L28
        r6.add(r8);     // Catch: Exception -> L28
        goto L108
    L110:
        a(r14, r4, r5, r6);     // Catch: Exception -> L28
        goto L111
    L12:
        if (r111.size() == 0) goto L93;
        if (r17 == true) goto L17;
        ArrayList r11 = new ArrayList();     // Catch: Exception -> L28
        Iterator<a> r12 = r111.iterator();     // Catch: Exception -> L28
    L76:
        if (r12.hasNext() == false) goto L91;
        a r22 = r12.next();     // Catch: Exception -> L28
        Iterator<CampaignEx> r23 = r19.iterator();     // Catch: Exception -> L28
    L79:
        if (r23.hasNext() == false) goto L76;
        CampaignEx r24 = r23.next();     // Catch: Exception -> L28
        if (r22 == null) goto L79;
        if (r22.h() == null) goto L79;
        if (r24 == null) goto L79;
        if (r24.getId().equals(r22.h().getId()) == false) goto L79;
        if (r24.getRequestId().equals(r22.h().getRequestId()) == false) goto L79;
        r11.add(r22);     // Catch: Exception -> L28
        goto L79
    L91:
        if (r11.size() <= 0) goto L93;
    L52:
        r7 = true;
        goto L93
    L17:
        if (r19.size() <= 0) goto L30;
        CampaignEx r25 = r19.get(0);     // Catch: Exception -> L28
        if (r25 == null) goto L30;
        if (r25.getRsIgnoreCheckRule() == null) goto L30;
        if (r25.getRsIgnoreCheckRule().size() <= 0) goto L30;
        if (r25.getRsIgnoreCheckRule().contains(0) == false) goto L30;
        q0.c("DownLoadManager", "Is not check video download status with TPL");     // Catch: Exception -> L28
        boolean r26 = true;
    L118:
        if (r18 != 0) goto L54;
        ArrayList r27 = new ArrayList();     // Catch: Exception -> L48
        Iterator<a> r28 = r111.iterator();     // Catch: Exception -> L48
    L34:
        if (r28.hasNext() == false) goto L51;
        a r29 = r28.next();     // Catch: Exception -> L48
        Iterator<CampaignEx> r30 = r19.iterator();     // Catch: Exception -> L48
    L37:
        if (r30.hasNext() == false) goto L34;
        CampaignEx r31 = r30.next();     // Catch: Exception -> L48
        if (r29 == null) goto L37;
        if (r29.h() == null) goto L37;
        if (r31 == null) goto L37;
        if (r31.getId().equals(r29.h().getId()) == false) goto L37;
        if (r31.getRequestId().equals(r29.h().getRequestId()) == false) goto L37;
        r27.add(r29);     // Catch: Exception -> L48
        goto L37
    L51:
        if (r27.size() > 0) goto L52;
        r7 = r26;
        goto L93
    L54:
        ArrayList r32 = new ArrayList();     // Catch: Exception -> L48
        Iterator<a> r33 = r111.iterator();     // Catch: Exception -> L48
    L56:
        if (r33.hasNext() == false) goto L72;
        a r34 = r33.next();     // Catch: Exception -> L48
        Iterator<CampaignEx> r35 = r19.iterator();     // Catch: Exception -> L48
    L59:
        if (r35.hasNext() == false) goto L56;
        CampaignEx r36 = r35.next();     // Catch: Exception -> L48
        if (r34 == null) goto L59;
        if (r34.h() == null) goto L59;
        if (r36 == null) goto L59;
        if (r36.getId().equals(r34.h().getId()) == false) goto L59;
        if (r36.getRequestId().equals(r34.h().getRequestId()) == false) goto L59;
        r32.add(r34);     // Catch: Exception -> L48
        goto L59
    L72:
        if (r32.size() < r16) goto L93;
    L48:
        e = move-exception;
        r110 = e;
        r7 = r26;
    L30:
        r26 = false;
    L111:
        return r7;
    }

    public l createUnitCache(Context r5, String r6, CampaignEx r7, int r8, com.mbridge.msdk.videocommon.listener.a r9) {
        if (TextUtils.isEmpty(r6) == true) goto L26;
        if (r7 != null) goto L7;
        return null;
    L7:
        if (this.f58364b.containsKey(r6) == false) goto L18;
        l r3 = this.f58364b.get(r6);
        if (r3 != null) goto L11;
        r3 = new l(r5, r7, r6, r8);
        this.f58364b.put(r6, r3);
    L11:
        if (r8 == 94) goto L15;
        if (r8 == 287) goto L15;
        r3.a(r9);
    L16:
        r3.f(r7);
        return r3;
    L15:
        r3.a(r7.getRequestId() + "_" + r7.getSecondRequestIndex(), r9);
        goto L16
    L18:
        l r4 = new l(r5, r7, r6, r8);
        if (r8 == 94) goto L23;
        if (r8 == 287) goto L23;
        r4.a(r9);
    L24:
        this.f58364b.put(r6, r4);
        return r4;
    L23:
        r4.a(r7.getRequestId() + "_" + r7.getSecondRequestIndex(), r9);
        goto L24
    L26:
        return null;
    }

    public int b(String r8, String r9) {
        ConcurrentHashMap<String, l> r10 = this.f58364b;
        if (r10 == null) goto L32;
        Iterator<Map.Entry<String, l>> r11 = r10.entrySet().iterator();
    L6:
        if (r11.hasNext() == false) goto L32;
        l r3 = r11.next().getValue();
        if (r3 == null) goto L6;
        CopyOnWriteArrayList<Map<String, a>> r4 = r3.c();
        if (r4 == null) goto L6;
        int r5 = r4.size();
        int r6 = 0;
    L14:
        if (r6 >= r5) goto L6;
        Map<String, a> r7 = r4.get(r6);
        if (r7 == null) goto L31;
        Iterator<Map.Entry<String, a>> r12 = r7.entrySet().iterator();
        if (r12.hasNext() == false) goto L31;
        a r13 = r12.next().getValue();
        if (r13 == null) goto L31;
        CampaignEx r14 = r13.h();
        if (r14 == null) goto L31;
        String r15 = r14.getVideoUrlEncode();
        if (TextUtils.isEmpty(r9) == true) goto L31;
        if (TextUtils.isEmpty(r15) == true) goto L31;
        if (r9.equals(r15) == false) goto L31;
        return r13.o();
    L31:
        r6 = r6 + 1;
    L32:
        return 0;
    }

    private void a(String r5, CopyOnWriteArrayList<Map<String, a>> r6, CopyOnWriteArrayList<CampaignEx> r7, CopyOnWriteArrayList<a> r8) {
        if (r7 != null) goto L4;
    L16:
        ConcurrentHashMap<String, CopyOnWriteArrayList<Map<String, a>>> r3 = this.f58365c;
        if (r3 != null) goto L19;
        this.f58365c = new ConcurrentHashMap();
    L20:
        ConcurrentHashMap<String, CopyOnWriteArrayList<a>> r4 = this.f58367e;
        if (r4 != null) goto L23;
        this.f58367e = new ConcurrentHashMap();
    L24:
        ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> r9 = this.f58366d;
        if (r9 != null) goto L27;
        this.f58366d = new ConcurrentHashMap();
    L28:
        this.f58365c.put(r5, r6);
        this.f58366d.put(r5, r7);
        this.f58367e.put(r5, r8);
        return;
    L27:
        r9.remove(r5);
        goto L28
    L23:
        r4.remove(r5);
        goto L24
    L19:
        r3.remove(r5);
        goto L20
    L4:
        if (r7.size() <= 0) goto L16;
        CampaignEx r10 = r7.get(0);
        if (r10.getSecondRequestIndex() != 1) goto L16;
        ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> r11 = this.f58366d;
        if (r11 == null) goto L16;
        CopyOnWriteArrayList<CampaignEx> r12 = r11.get(r5);
        if (r12 == null) goto L16;
        if (r12.size() <= 0) goto L16;
        if (r12.get(0).getLocalRequestId().equals(r10.getLocalRequestId()) == false) goto L16;
    }

    public void a(boolean r3) {
        if (r3 == true) goto L4;
        this.f58363a = false;
    L7:
        ConcurrentHashMap<String, l> r4 = this.f58364b;
        if (r4 == null) goto L13;
        Iterator<Map.Entry<String, l>> r5 = r4.entrySet().iterator();
    L11:
        if (r5.hasNext() == false) goto L16;
        r5.next().getValue().d();
        goto L11
    L16:
        return;
    L13:
        return;
    L4:
        if (this.f58363a == false) goto L7;
    }

    public void a() {
        ConcurrentHashMap<String, l> r3 = this.f58364b;
        if (r3 == null) goto L8;
        Iterator<Map.Entry<String, l>> r4 = r3.entrySet().iterator();
    L6:
        if (r4.hasNext() == false) goto L10;
        Map.Entry<String, l> r5 = r4.next();
        a(r5.getValue(), r5.getKey());
        goto L6
    L10:
        return;
    }

    private void a(l r5, String r6) {
        com.mbridge.msdk.videocommon.setting.c r3 = com.mbridge.msdk.videocommon.setting.b.b().c(com.mbridge.msdk.foundation.controller.c.n().b(), r6);     // Catch: Exception -> L10
        if (r3 != null) goto L7;
        return;
    L7:
        if (r3.l() != 2) goto L12;
        r5.e();     // Catch: Exception -> L10
        return;
    L12:
        r5.d();     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        q0.b("DownLoadManager", e.getMessage());
    L20:
        e = move-exception;
        q0.b("DownLoadManager", e.getMessage());
        return;
    L16:
        if (TextUtils.isEmpty(r6) == true) goto L32;
        com.mbridge.msdk.setting.l r4 = com.mbridge.msdk.setting.h.b().e(com.mbridge.msdk.foundation.controller.c.n().b(), r6);     // Catch: Exception -> L20
        if (r4 != null) goto L23;
        r4 = com.mbridge.msdk.setting.l.j(r6);     // Catch: Exception -> L20
    L23:
        if (r4.q() != 2) goto L25;
        r5.e();     // Catch: Exception -> L20
        return;
    L25:
        r5.d();     // Catch: Exception -> L20
        return;
    }
}
