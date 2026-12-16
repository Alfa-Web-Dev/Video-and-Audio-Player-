package com.google.firebase.remoteconfig.internal;

import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ConfigContainer {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Date f44520h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f44521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private JSONObject f44522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Date f44523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private JSONArray f44524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private JSONObject f44525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f44526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private JSONArray f44527g;

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.ConfigContainer$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private JSONObject f44528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Date f44529b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private JSONArray f44530c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private JSONObject f44531d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f44532e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private JSONArray f44533f;

        /* synthetic */ Builder(AnonymousClass1 r3) {
            this();
        }

        public ConfigContainer a() {
            return new ConfigContainer(this.f44528a, this.f44529b, this.f44530c, this.f44531d, this.f44532e, this.f44533f, null);
        }

        public Builder b(Map r3) {
            this.f44528a = new JSONObject(r3);
            return this;
        }

        public Builder c(JSONObject r3) {
            this.f44528a = new JSONObject(r3.toString());     // Catch: JSONException -> L4
        L3:
            return this;
        }

        public Builder d(JSONArray r3) {
            this.f44530c = new JSONArray(r3.toString());     // Catch: JSONException -> L4
        L3:
            return this;
        }

        public Builder e(Date r3) {
            this.f44529b = r3;
            return this;
        }

        public Builder f(JSONObject r3) {
            this.f44531d = new JSONObject(r3.toString());     // Catch: JSONException -> L4
        L3:
            return this;
        }

        public Builder g(JSONArray r3) {
            this.f44533f = new JSONArray(r3.toString());     // Catch: JSONException -> L4
        L3:
            return this;
        }

        public Builder h(long r3) {
            this.f44532e = r3;
            return this;
        }

        private Builder() {
            this.f44528a = new JSONObject();
            this.f44529b = ConfigContainer.a();
            this.f44530c = new JSONArray();
            this.f44531d = new JSONObject();
            this.f44532e = 0;
            this.f44533f = new JSONArray();
        }
    }

    static {
        f44520h = new Date(0);
    }

    /* synthetic */ ConfigContainer(JSONObject r3, Date r4, JSONArray r5, JSONObject r6, long r7, JSONArray r8, AnonymousClass1 r9) {
        this(r3, r4, r5, r6, r7, r8);
    }

    static /* synthetic */ Date a() {
        return f44520h;
    }

    static ConfigContainer b(JSONObject r9) {
        JSONObject r3 = r9.optJSONObject("personalization_metadata_key");
        if (r3 != null) goto L5;
        r3 = new JSONObject();
    L5:
        JSONObject r5 = r3;
        JSONArray r4 = r9.optJSONArray("rollout_metadata_key");
        if (r4 != null) goto L8;
        r4 = new JSONArray();
    L8:
        JSONObject r6 = r9.getJSONObject("configs_key");
        Date r7 = new Date(r9.getLong("fetch_time_key"));
        JSONArray r8 = r9.getJSONArray("abt_experiments_key");
        long r10 = r9.optLong("template_version_number_key");
        return new ConfigContainer(r6, r7, r8, r5, r10, r4);
    }

    private Map c() {
        HashMap r3 = new HashMap();
        int r4 = 0;
    L4:
        if (r4 >= j().length()) goto L16;
        JSONObject r5 = j().getJSONObject(r4);
        String r6 = r5.getString("rolloutId");
        String r7 = r5.getString("variantId");
        JSONArray r8 = r5.getJSONArray("affectedParameterKeys");
        int r9 = 0;
    L7:
        if (r9 >= r8.length()) goto L15;
        String r10 = r8.getString(r9);
        if (r3.containsKey(r10) == true) goto L11;
        r3.put(r10, new HashMap());
    L11:
        Map r11 = (Map) r3.get(r10);
        if (r11 == null) goto L14;
        r11.put(r6, r7);
    L14:
        r9 = r9 + 1;
        goto L7
    L15:
        r4 = r4 + 1;
        goto L4
    L16:
        return r3;
    }

    private static ConfigContainer d(JSONObject r3) {
        return b(new JSONObject(r3.toString()));
    }

    public static Builder l() {
        return new Builder(null);
    }

    public JSONArray e() {
        return this.f44524d;
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof ConfigContainer) == true) goto L10;
        return false;
    L10:
        return this.f44521a.toString().equals(((ConfigContainer) r3).toString());
    }

    public Set f(ConfigContainer r9) {
        JSONObject r3 = d(r9.f44521a).g();
        Map r4 = c();
        Map r5 = r9.c();
        HashSet r6 = new HashSet();
        Iterator<String> r7 = g().keys();
    L4:
        if (r7.hasNext() == false) goto L38;
        String r8 = r7.next();
        if (r9.g().has(r8) == false) goto L7;
        if (g().get(r8).equals(r9.g().get(r8)) == false) goto L10;
        if (i().has(r8) == false) goto L16;
        if (r9.i().has(r8) == true) goto L16;
    L19:
        r6.add(r8);
    L16:
        if (i().has(r8) == true) goto L21;
        if (r9.i().has(r8) == true) goto L19;
    L21:
        if (i().has(r8) == false) goto L28;
        if (r9.i().has(r8) == false) goto L28;
        if (i().getJSONObject(r8).toString().equals(r9.i().getJSONObject(r8).toString()) == true) goto L28;
        r6.add(r8);
    L28:
        if (r4.containsKey(r8) != r5.containsKey(r8)) goto L29;
        if (r4.containsKey(r8) == false) goto L37;
        if (r5.containsKey(r8) == false) goto L37;
        if (((Map) r4.get(r8)).equals(r5.get(r8)) == true) goto L37;
        r6.add(r8);
    L37:
        r3.remove(r8);
        goto L4
    L29:
        r6.add(r8);
        goto L4
    L10:
        r6.add(r8);
        goto L4
    L7:
        r6.add(r8);
        goto L4
    L38:
        Iterator<String> r10 = r3.keys();
    L40:
        if (r10.hasNext() == false) goto L42;
        r6.add(r10.next());
        goto L40
    L42:
        return r6;
    }

    public JSONObject g() {
        return this.f44522b;
    }

    public Date h() {
        return this.f44523c;
    }

    public int hashCode() {
        return this.f44521a.hashCode();
    }

    public JSONObject i() {
        return this.f44525e;
    }

    public JSONArray j() {
        return this.f44527g;
    }

    public long k() {
        return this.f44526f;
    }

    public String toString() {
        return this.f44521a.toString();
    }

    private ConfigContainer(JSONObject r5, Date r6, JSONArray r7, JSONObject r8, long r9, JSONArray r11) {
        JSONObject r3 = new JSONObject();
        r3.put("configs_key", r5);
        r3.put("fetch_time_key", r6.getTime());
        r3.put("abt_experiments_key", r7);
        r3.put("personalization_metadata_key", r8);
        r3.put("template_version_number_key", r9);
        r3.put("rollout_metadata_key", r11);
        this.f44522b = r5;
        this.f44523c = r6;
        this.f44524d = r7;
        this.f44525e = r8;
        this.f44526f = r9;
        this.f44527g = r11;
        this.f44521a = r3;
    }
}
