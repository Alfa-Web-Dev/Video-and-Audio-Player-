package com.bykv.vk.openvk.preload.geckox.a;

import android.accounts.NetworkErrorException;
import android.content.Context;
import com.bykv.vk.openvk.preload.geckox.model.Common;
import com.bykv.vk.openvk.preload.geckox.model.ComponentModel;
import com.bykv.vk.openvk.preload.geckox.net.Response;
import com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.vk.openvk.preload.geckox.utils.e;
import com.bykv.vk.openvk.preload.geckox.utils.g;
import com.tiktok.util.UrlConst;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<String> f25657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f25658b;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.a.a$a, reason: collision with other inner class name */
    static class C0028a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f25661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f25662b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25663c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f25664d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        File f25665e;

        C0028a(String r3, String r4, int r5, long r6, File r7) {
            this.f25661a = r3;
            this.f25662b = r4;
            this.f25663c = r5;
            this.f25664d = r6;
            this.f25665e = r7;
        }
    }

    public a(List<String> r3) {
        this.f25658b = 1;
        this.f25657a = r3;
    }

    public static void a(final Context r19, Map<String, ComponentModel.b> r20, File r21, com.bykv.vk.openvk.preload.geckox.d.a r22) {
        if (r20 != null) goto L4;
        return;
    L4:
        if (r20.isEmpty() == true) goto L107;
        final ArrayList r3 = new ArrayList();     // Catch: Exception -> L31
        Iterator<Map.Entry<String, ComponentModel.b>> r4 = r20.entrySet().iterator();     // Catch: Exception -> L31
    L7:
        if (r4.hasNext() == false) goto L57;
        Map.Entry<String, ComponentModel.b> r5 = r4.next();     // Catch: Exception -> L31
        String r6 = r5.getKey();     // Catch: Exception -> L31
        File r7 = new File(r21, r6);     // Catch: Exception -> L31
        if (r7.isDirectory() == false) goto L7;
        ComponentModel.b r8 = r5.getValue();     // Catch: Exception -> L31
        if (r8 == null) goto L7;
        List<ComponentModel.a> r9 = r8.f25795a;     // Catch: Exception -> L31
        if (r9 == null) goto L7;
        if (r9.isEmpty() == true) goto L7;
        List<ComponentModel.a> r10 = r8.f25795a;     // Catch: Exception -> L31
        HashSet r12 = new HashSet();     // Catch: Exception -> L31
        Iterator<ComponentModel.a> r11 = r10.iterator();     // Catch: Exception -> L31
    L19:
        if (r11.hasNext() == false) goto L7;
        ComponentModel.a r13 = r11.next();     // Catch: Exception -> L31
        String r14 = r13.f25792a;     // Catch: Exception -> L31
        if (r12.contains(r14) == true) goto L19;
        r12.add(r14);     // Catch: Exception -> L31
        int r15 = r13.f25793b;     // Catch: Exception -> L31
        List<Long> r16 = r13.f25794c;     // Catch: Exception -> L31
        File r17 = new File(r7, r14);     // Catch: Exception -> L31
        if (r15 != 1) goto L26;
        if (r16 == null) goto L19;
        List<Long> r18 = g.b(r17);     // Catch: Exception -> L31
        if (r18 == null) goto L19;
        if (r18.isEmpty() == true) goto L19;
        Iterator<Long> r110 = r18.iterator();     // Catch: Exception -> L31
    L51:
        if (r110.hasNext() == false) goto L19;
        Long r23 = r110.next();     // Catch: Exception -> L31
        if (r16.contains(r23) == false) goto L51;
        File r111 = new File(r17, r23 + "--pending-delete");     // Catch: Exception -> L31
        new File(r17, String.valueOf(r23)).renameTo(r111);     // Catch: Exception -> L31
        r3.add(new C0028a(r6, r14, r15, r23.longValue(), r111));     // Catch: Exception -> L31
        goto L51
    L26:
        if (r15 != 2) goto L28;
        if (r16 == null) goto L19;
        List<Long> r24 = g.b(r17);     // Catch: Exception -> L31
        if (r24 == null) goto L19;
        if (r24.isEmpty() == true) goto L19;
        Iterator<Long> r112 = r24.iterator();     // Catch: Exception -> L31
    L40:
        if (r112.hasNext() == false) goto L19;
        Long r25 = r112.next();     // Catch: Exception -> L31
        if (r16.get(0).longValue() <= r25.longValue()) goto L40;
        File r113 = new File(r17, r25 + "--pending-delete");     // Catch: Exception -> L31
        new File(r17, String.valueOf(r25)).renameTo(r113);     // Catch: Exception -> L31
        r3.add(new C0028a(r6, r14, r15, r25.longValue(), r113));     // Catch: Exception -> L31
        goto L40
    L28:
        if (r15 != 3) goto L19;
        File r26 = new File(r7, r14);     // Catch: Exception -> L31
        File r114 = new File(r7, r14 + "--pending-delete");     // Catch: Exception -> L31
        r26.renameTo(r114);     // Catch: Exception -> L31
        r3.add(new C0028a(r6, r14, r15, 0, r114));     // Catch: Exception -> L31
    L57:
        if (r3 == null) goto L108;
        com.bykv.vk.openvk.preload.geckox.utils.c.a().execute(new AnonymousClass1(r19, r3));
        return;
    L108:
        return;
    L31:
        e = move-exception;
        e.printStackTrace();
        r3 = null;
        goto L57
    }

    public static List<StatisticModel.PackageStatisticModel> a(Context r3) {
        return b.a(r3).a();
    }

    public static void a(com.bykv.vk.openvk.preload.geckox.b r10) {
        if (r10.c() == false) goto L22;
        Common r3 = new Common(r10.k(), r10.o(), r10.r(), com.bykv.vk.openvk.preload.geckox.utils.a.b(r10.a()), e.a(r10.a()), r10.l(), r10.m());
        StatisticModel r4 = new StatisticModel();
        r4.common = r3;
        r4.packages.addAll(b.a(r10.a()).a());
        if (r4.packages.isEmpty() == true) goto L23;
        String r5 = UrlConst.HTTPS + r10.j() + "/gecko/server/packages/stats";
        Response r11 = r10.i().doPost(r5, r4.toJson());     // Catch: Throwable -> L18
        if (r11.code != 200) goto L17;
        if (new JSONObject(r11.body).getInt("status") != 0) goto L15;
        return;
    L15:
        throw new RuntimeException("upload failed");     // Catch: Throwable -> L18
    L17:
        throw new NetworkErrorException("net work get failed, code: " + r11.code + ", url:" + r5);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        th.printStackTrace();
        return;
    L23:
        return;
    }

    public final String a() {
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L11
        if (this.f25657a == null) goto L9;
        JSONArray r4 = new JSONArray();     // Catch: Throwable -> L11
        int r5 = 0;
    L6:
        if (r5 >= this.f25657a.size()) goto L8;
        r4.put(this.f25657a.get(r5));     // Catch: Throwable -> L11
        r5 = r5 + 1;     // Catch: Throwable -> L11
        goto L6
    L8:
        r3.put("gecko_accesskey", r4);     // Catch: Throwable -> L11
    L9:
        r3.put("os", 0);     // Catch: Throwable -> L11
        r3.put("msg_type", this.f25658b);     // Catch: Throwable -> L11
        return r3.toString();
    L11:
        return null;
    }
}
