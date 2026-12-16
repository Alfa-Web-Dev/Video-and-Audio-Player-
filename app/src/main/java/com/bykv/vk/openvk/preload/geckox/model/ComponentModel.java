package com.bykv.vk.openvk.preload.geckox.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ComponentModel {
    private Map<String, List<UpdatePackage>> packages;
    private Map<String, b> universalStrategies;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f25792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f25793b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<Long> f25794c;

        public a() {
        }

        public final a a(JSONObject r12) {
            if (r12 != null) goto L35;
        L33:
            return this;
        L35:
            if (r12.has("c") == false) goto L9;
            this.f25792a = (String) com.bykv.vk.openvk.preload.falconx.a.a.a(r12, "c", String.class);     // Catch: Throwable -> L34
        L9:
            if (r12.has("clean_type") == false) goto L12;
            this.f25793b = r12.optInt("clean_type");     // Catch: Throwable -> L34
        L12:
            if (r12.has("version") == false) goto L22;
            JSONArray r4 = r12.optJSONArray("version");     // Catch: Throwable -> L34
            if (r4 == null) goto L22;
            if (r4.length() <= 0) goto L22;
            this.f25794c = new ArrayList();     // Catch: Throwable -> L34
            int r5 = 0;
        L19:
            if (r5 >= r4.length()) goto L22;
            this.f25794c.add(Long.valueOf(r4.optLong(r5)));     // Catch: Throwable -> L34
            r5 = r5 + 1;     // Catch: Throwable -> L34
        L22:
            if (r12.has("status") == false) goto L25;
            r12.optInt("status");     // Catch: Throwable -> L34
        L25:
            if (r12.has("pkg_id") == false) goto L28;
            r12.optInt("pkg_id");     // Catch: Throwable -> L34
        L28:
            if (r12.has("err_code") == false) goto L31;
            r12.optInt("err_code");     // Catch: Throwable -> L34
        L31:
            if (r12.has("err_msg") == false) goto L33;
            com.bykv.vk.openvk.preload.falconx.a.a.a(r12, "err_msg", String.class);     // Catch: Throwable -> L34
            goto L33
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<a> f25795a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c f25796b;

        public b() {
        }

        public final b a(JSONObject r6) {
            if (r6 != null) goto L24;
        L22:
            return this;
        L24:
            if (r6.has("specified_clean") == false) goto L18;
            JSONArray r3 = r6.optJSONArray("specified_clean");     // Catch: Throwable -> L23
            if (r3 == null) goto L18;
            if (r3.length() <= 0) goto L18;
            this.f25795a = new ArrayList();     // Catch: Throwable -> L23
            int r4 = 0;
        L12:
            if (r4 >= r3.length()) goto L18;
            JSONObject r5 = r3.optJSONObject(r4);     // Catch: Throwable -> L23
            if (r5 == null) goto L16;
            a r7 = new a();     // Catch: Throwable -> L23
            r7.a(r5);     // Catch: Throwable -> L23
            this.f25795a.add(r7);     // Catch: Throwable -> L23
        L16:
            r4 = r4 + 1;     // Catch: Throwable -> L23
        L18:
            if (r6.has("group_clean") == false) goto L22;
            JSONObject r8 = r6.optJSONObject("group_clean");     // Catch: Throwable -> L23
            if (r8 == null) goto L22;
            c r9 = new c();     // Catch: Throwable -> L23
            this.f25796b = r9;     // Catch: Throwable -> L23
            r9.a(r8);     // Catch: Throwable -> L23
            goto L22
        }
    }

    public static class c {
        public c() {
        }

        public final c a(JSONObject r5) {
            if (r5 != null) goto L15;
        L13:
            return this;
        L15:
            if (r5.has("rule") == false) goto L8;
            r5.optInt("rule");     // Catch: Throwable -> L14
        L8:
            if (r5.has("policy") == false) goto L11;
            r5.optInt("policy");     // Catch: Throwable -> L14
        L11:
            if (r5.has("limit") == false) goto L13;
            r5.optInt("limit");     // Catch: Throwable -> L14
            goto L13
        }
    }

    public ComponentModel() {
    }

    public ComponentModel fromJson(JSONObject r10) {
        if (r10 != null) goto L36;
    L34:
        return this;
    L36:
        if (r10.has("packages") == false) goto L24;
        JSONObject r3 = r10.optJSONObject("packages");     // Catch: Throwable -> L35
        if (r3 == null) goto L24;
        this.packages = new HashMap();     // Catch: Throwable -> L35
        Iterator<String> r4 = r3.keys();     // Catch: Throwable -> L35
    L10:
        if (r4.hasNext() == false) goto L24;
        String r5 = r4.next();     // Catch: Throwable -> L35
        JSONArray r6 = r3.optJSONArray(r5);     // Catch: Throwable -> L35
        if (r6 == null) goto L10;
        if (r6.length() <= 0) goto L10;
        ArrayList r7 = new ArrayList();     // Catch: Throwable -> L35
        int r8 = 0;
    L17:
        if (r8 >= r6.length()) goto L22;
        JSONObject r9 = r6.optJSONObject(r8);     // Catch: Throwable -> L35
        if (r9 == null) goto L21;
        UpdatePackage r11 = new UpdatePackage();     // Catch: Throwable -> L35
        r11.fromJson(r9);     // Catch: Throwable -> L35
        r7.add(r11);     // Catch: Throwable -> L35
    L21:
        r8 = r8 + 1;     // Catch: Throwable -> L35
        goto L17
    L22:
        this.packages.put(r5, r7);     // Catch: Throwable -> L35
    L24:
        if (r10.has("universal_strategies") == false) goto L34;
        JSONObject r12 = r10.optJSONObject("universal_strategies");     // Catch: Throwable -> L35
        if (r12 == null) goto L34;
        this.universalStrategies = new HashMap();     // Catch: Throwable -> L35
        Iterator<String> r13 = r12.keys();     // Catch: Throwable -> L35
    L28:
        if (r13.hasNext() == false) goto L34;
        String r14 = r13.next();     // Catch: Throwable -> L35
        JSONObject r15 = r12.optJSONObject(r14);     // Catch: Throwable -> L35
        if (r15 == null) goto L28;
        b r16 = new b();     // Catch: Throwable -> L35
        r16.a(r15);     // Catch: Throwable -> L35
        this.universalStrategies.put(r14, r16);     // Catch: Throwable -> L35
        goto L28
    }

    public Map<String, List<UpdatePackage>> getPackages() {
        return this.packages;
    }

    public Map<String, b> getUniversalStrategies() {
        return this.universalStrategies;
    }
}
