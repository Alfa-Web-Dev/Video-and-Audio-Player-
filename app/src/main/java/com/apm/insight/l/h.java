package com.apm.insight.l;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Writer f24159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<a> f24160b;

    static final enum a extends Enum<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f24161a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f24162b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f24163c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f24164d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f24165e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f24166f = null;

        static {
            f24161a = new a("EMPTY_ARRAY", 0);
            f24162b = new a("NONEMPTY_ARRAY", 1);
            f24163c = new a("EMPTY_OBJECT", 2);
            f24164d = new a("DANGLING_KEY", 3);
            f24165e = new a("NONEMPTY_OBJECT", 4);
            f24166f = new a("NULL", 5);
        }

        private a(String r3, int r4) {
            super(r3, r4);
        }
    }

    private h(Writer r3) {
        this.f24160b = new ArrayList();
        this.f24159a = r3;
    }

    private h a() throws JSONException, IOException {
        return a(a.f24161a, "[");
    }

    private h b() throws JSONException, IOException {
        a r3 = a.f24161a;
        return a("]");
    }

    private h c() throws JSONException, IOException {
        return a(a.f24163c, "{");
    }

    private h d() throws JSONException, IOException {
        a r3 = a.f24161a;
        return a("}");
    }

    private a e() throws JSONException {
        List<a> r3 = this.f24160b;
        return r3.get(r3.size() - 1);
    }

    private void f() throws JSONException, IOException {
        if (this.f24160b.isEmpty() == true) goto L22;
        a r3 = e();
        if (r3 != a.f24161a) goto L10;
        a(a.f24162b);
        return;
    L10:
        if (r3 != a.f24162b) goto L14;
        this.f24159a.write(44);
        return;
    L14:
        if (r3 != a.f24164d) goto L18;
        this.f24159a.write(":");
        a(a.f24165e);
        return;
    L18:
        if (r3 != a.f24166f) goto L21;
        return;
    L21:
        throw new JSONException("Nesting problem");
    }

    public final String toString() {
        return "";
    }

    private h a(a r3, String r4) throws JSONException, IOException {
        f();
        this.f24160b.add(r3);
        this.f24159a.write(r4);
        return this;
    }

    private void b(String r7) throws IOException {
        this.f24159a.write("\"");
        int r3 = r7.length();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L25;
        char r5 = r7.charAt(r4);
        if (r5 != '\f') goto L7;
        this.f24159a.write("\\f");
    L24:
        r4 = r4 + 1;
        goto L3
    L7:
        if (r5 != '\r') goto L9;
        this.f24159a.write("\\r");
        goto L24
    L9:
        if (r5 != '\"') goto L11;
    L20:
        this.f24159a.write(92);
    L21:
        this.f24159a.write(r5);
        goto L24
    L11:
        if (r5 == '/') goto L20;
        if (r5 == '\\') goto L20;
        switch(r5) {
            case 8: goto L19;
            case 9: goto L18;
            case 10: goto L17;
            default: goto L15;
        };
    L17:
        this.f24159a.write("\\n");
        goto L24
    L18:
        this.f24159a.write("\\t");
        goto L24
    L19:
        this.f24159a.write("\\b");
        goto L24
    L15:
        if (r5 > 31) goto L21;
        this.f24159a.write(String.format("\\u%04x", new Object[]{Integer.valueOf(r5)}));
        goto L24
    L25:
        this.f24159a.write("\"");
    }

    private h c(String r3) throws JSONException, IOException {
        a r4 = e();
        if (r4 != a.f24165e) goto L6;
        this.f24159a.write(44);
    L7:
        a(a.f24164d);
        b(r3);
        return this;
    L6:
        if (r4 == a.f24163c) goto L7;
        throw new JSONException("Nesting problem");
    }

    private h a(String r3) throws JSONException, IOException {
        e();
        List<a> r4 = this.f24160b;
        r4.remove(r4.size() - 1);
        this.f24159a.write(r3);
        return this;
    }

    private void a(a r3) {
        List<a> r4 = this.f24160b;
        r4.set(r4.size() - 1, r3);
    }

    private h a(Object r3) throws JSONException, IOException {
        if ((r3 instanceof JSONArray) == false) goto L7;
        a((JSONArray) r3);
        return this;
    L7:
        if ((r3 instanceof JSONObject) == false) goto L10;
        a((JSONObject) r3);
        return this;
    L10:
        f();
        if (r3 != null) goto L13;
    L25:
        this.f24159a.write("null");
        return this;
    L13:
        if (r3 == JSONObject.NULL) goto L25;
        if ((r3 instanceof Boolean) == false) goto L20;
        this.f24159a.write(String.valueOf(r3));
        return this;
    L20:
        if ((r3 instanceof Number) == false) goto L23;
        this.f24159a.write(JSONObject.numberToString((Number) r3));
        return this;
    L23:
        b(r3.toString());
        return this;
    }

    public static void a(JSONObject r3, Writer r4) throws Throwable {
        new h(r4).a(r3);
        r4.flush();
    }

    public static void a(JSONArray r3, Writer r4) throws Throwable {
        new h(r4).a(r3);
        r4.flush();
    }

    private void a(JSONObject r4) throws JSONException, IOException {
        c();
        Iterator<String> r3 = r4.keys();
    L4:
        if (r3.hasNext() == false) goto L6;
        String r5 = r3.next();
        Object r6 = r4.get(r5);
        c(r5).a(r6);
        goto L4
    L6:
        d();
    }

    private void a(JSONArray r3) throws JSONException, IOException {
        a();
        int r4 = 0;
    L4:
        if (r4 >= r3.length()) goto L6;
        a(r3.get(r4));
        r4 = r4 + 1;
        goto L4
    L6:
        b();
    }
}
