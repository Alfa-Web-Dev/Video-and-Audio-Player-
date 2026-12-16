package com.apm.insight.runtime;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.apm.insight.entity.Header;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static o f24319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private File f24320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private File f24321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private File f24322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f24323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f24324f;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f24327a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f24328b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private File f24329c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private JSONObject f24330d;

        /* synthetic */ a(File r3, byte r4) {
            this(r3);
        }

        static /* synthetic */ JSONObject a(a r3) {
            return r3.a();
        }

        static /* synthetic */ long b(a r3) {
            return r3.f24327a;
        }

        static /* synthetic */ File c(a r3) {
            return r3.f24329c;
        }

        static /* synthetic */ void d(a r3) {
            r3.f24329c.delete();
        }

        static /* synthetic */ long e(a r3) {
            return r3.f24328b;
        }

        private a(File r5) {
            this.f24330d = null;
            this.f24329c = r5;
            String[] r3 = r5.getName().split("-|\\.");
            if (r3.length < 2) goto L6;
            this.f24327a = Long.parseLong(r3[0]);
            this.f24328b = Long.parseLong(r3[1]);
            return;
        L6:
            String r6 = r5.getName();
            if (TextUtils.isEmpty(r6) == false) goto L9;
            return;
        L9:
            if (r6.length() < 13) goto L15;
            String r7 = r6.substring(0, 13);
            if (TextUtils.isDigitsOnly(r7) == false) goto L16;
            long r4 = Long.parseLong(r7);
            this.f24327a = r4;
            this.f24328b = r4;
            return;
        L16:
            return;
        }

        private JSONObject a() {
            if (this.f24330d != null) goto L9;
            this.f24330d = new JSONObject(com.apm.insight.l.f.a(this.f24329c.getAbsolutePath(), "\n"));     // Catch: Throwable -> L10
        L6:
            if (this.f24330d != null) goto L9;
            this.f24330d = new JSONObject();
        L9:
            return this.f24330d;
        }

        static /* synthetic */ boolean a(a r5, long r6) {
            long r3 = r5.f24327a;
            if (r3 > r6) goto L5;
        L6:
            long r4 = r5.f24328b;
            if (r4 >= r6) goto L11;
            if ((r6 - r4) <= 604800000) goto L11;
            return true;
        L11:
            if (r5.f24329c.lastModified() < r6) goto L13;
            return false;
        L13:
            if ((r6 - r5.f24329c.lastModified()) <= 604800000) goto L20;
            return true;
        L20:
            return false;
        L5:
            if ((r3 - r6) <= 604800000) goto L6;
            return true;
        }
    }

    static {
    }

    private o(Context r4) {
        this.f24324f = null;
        File r3 = com.apm.insight.l.j.c(r4);
        if (r3.exists() == true) goto L5;
    L8:
        r3.mkdirs();
        com.apm.insight.runtime.a.b.a();
    L9:
        this.f24320b = r3;
        this.f24321c = new File(r3, "did");
        this.f24322d = new File(r3, "device_uuid");
        this.f24323e = r4;
        return;
    L5:
        if (r3.isDirectory() == true) goto L9;
        if (r3.delete() == false) goto L9;
        goto L8
    }

    public static o a() {
        if (f24319a != null) goto L6;
        f24319a = new o(com.apm.insight.e.g());
    L6:
        return f24319a;
    }

    protected final String b() {
        return com.apm.insight.l.f.a(this.f24321c.getAbsolutePath(), "\n");
    L4:
        return "0";
    }

    public final String c() {
        return com.apm.insight.l.f.a(this.f24322d.getAbsolutePath(), "\n");
    L4:
        return null;
    }

    private ArrayList<a> c(final String r13) {
        File[] r3 = this.f24320b.listFiles(new AnonymousClass1(this, r13));
        ArrayList<a> r4 = new ArrayList();
        if (r3 == null) goto L25;
        com.apm.insight.a.a("foundRuntimeContextFiles " + r3.length);
        int r5 = r3.length;
        byte r6 = 0;
        a r7 = null;
        int r8 = 0;
    L6:
        if (r8 >= r5) goto L22;
        a r9 = new a(r3[r8], r6);     // Catch: Throwable -> L18
        r4.add(r9);     // Catch: Throwable -> L18
        if (this.f24324f != null) goto L20;
        if (".ctx".equals(r13) == false) goto L20;
        if (r7 != null) goto L14;
    L13:
        r7 = r9;
        goto L20
    L14:
        if (a.e(r9) >= a.e(r7)) goto L13;
    L20:
        r8 = r8 + 1;
    L18:
        th = move-exception;
        com.apm.insight.c.a();
        j.a(th, "NPTH_CATCH");
        goto L20
    L22:
        if (this.f24324f != null) goto L25;
        if (r7 == null) goto L25;
        this.f24324f = r7;
    L25:
        return r4;
    }

    public final void a(Map<String, Object> r9, JSONArray r10) {
        JSONObject r6 = Header.a(this.f24323e).a(r9);
        if (Header.c(r6) == true) goto L35;
        long r3 = System.currentTimeMillis();
        if (this.f24324f != null) goto L8;
        c(".ctx");
    L8:
        a r11 = this.f24324f;
        if (r11 != null) goto L12;
        a(r3, r3, r6, r10);
        return;
    L12:
        JSONObject r12 = a.a(r11);
        if (Header.c(r12) == false) goto L15;
    L22:
        a(r3, r3, r6, r10);
    L38:
        ArrayList<a> r13 = c("");     // Catch: Throwable -> L33
        if (r13.size() <= 6) goto L45;
        Iterator<a> r14 = r13.iterator();     // Catch: Throwable -> L33
    L28:
        if (r14.hasNext() == false) goto L46;
        a r15 = r14.next();     // Catch: Throwable -> L33
        if (a.a(r15, r3) == false) goto L28;
        a.d(r15);     // Catch: Throwable -> L33
        goto L28
    L46:
        return;
    L45:
        return;
    L33:
        th = move-exception;
        com.apm.insight.c.a();
        j.a(th, "NPTH_CATCH");
        return;
    L15:
        if (Header.c(r6) == true) goto L38;
        if (String.valueOf(r6.opt("update_version_code")).equals(String.valueOf(r12.opt("update_version_code"))) == false) goto L22;
        if (Header.d(r12) == false) goto L22;
        a(a.b(r11), r3, r6, r10);
        r3 = r3;
        com.apm.insight.l.f.a(a.c(r11));
        goto L38
    }

    public final void b(String r3) {
        com.apm.insight.l.f.a(this.f24322d, r3, false);     // Catch: Throwable -> L4
        return;
    }

    @Nullable
    public final JSONArray b(long r9) {
        Iterator<a> r3 = c(".allData").iterator();
    L4:
        if (r3.hasNext() == false) goto L10;
        a r4 = r3.next();
        if (r9 < a.b(r4)) goto L4;
        if (r9 > a.e(r4)) goto L4;
        File r5 = a.c(r4);
    L11:
        if (r5 != null) goto L23;
        Iterator<a> r6 = c(".allData").iterator();
        a r7 = null;
    L14:
        if (r6.hasNext() == false) goto L20;
        a r8 = r6.next();
        if (r7 == null) goto L19;
        if (Math.abs(a.e(r7) - r9) <= Math.abs(a.e(r8) - r9)) goto L14;
    L19:
        r7 = r8;
        goto L14
    L20:
        if (r7 != null) goto L22;
        r5 = null;
        goto L23
    L22:
        r5 = a.c(r7);
    L23:
        if (r5 != null) goto L35;
    L32:
        return null;
    L35:
        String r10 = com.apm.insight.l.f.a(r5.getAbsolutePath(), "\n");     // Catch: Throwable -> L29
        return new JSONArray(r10);
    L27:
        th = th;
    L31:
        com.apm.insight.c.a();
        j.a(new IOException("content :".concat(String.valueOf(r10)), th), "NPTH_CATCH");
    L29:
        th = th;
        r10 = null;
        goto L31
    L10:
        r5 = null;
        goto L11
    }

    private void a(long r6, long r8, JSONObject r10, JSONArray r11) {
        File r3 = new File(this.f24320b, r6 + "-" + r8 + ".ctx");
        File r4 = new File(this.f24320b, r6 + "-" + r8 + ".allData");
        com.apm.insight.l.f.a(r3, r10);     // Catch: IOException -> L5
        com.apm.insight.l.f.a(r4, r11);     // Catch: IOException -> L5
        this.f24324f = new a(r3, 0);     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        com.apm.insight.c.a();
        j.a(e, "NPTH_CATCH");
    }

    protected final void a(String r3) {
        com.apm.insight.l.f.a(this.f24321c, r3, false);     // Catch: Throwable -> L4
        return;
    }

    @Nullable
    public final JSONObject a(long r10) {
        Iterator<a> r3 = c(".ctx").iterator();
    L3:
        JSONObject r4 = null;
        if (r3.hasNext() == false) goto L10;
        a r5 = r3.next();
        if (r10 < a.b(r5)) goto L3;
        if (r10 > a.e(r5)) goto L3;
        File r6 = a.c(r5);
    L12:
        if (r6 != null) goto L25;
        Iterator<a> r7 = c(".ctx").iterator();
        a r8 = null;
    L15:
        if (r7.hasNext() == false) goto L21;
        a r9 = r7.next();
        if (r8 == null) goto L20;
        if (Math.abs(a.e(r8) - r10) <= Math.abs(a.e(r9) - r10)) goto L15;
    L20:
        r8 = r9;
        goto L15
    L21:
        if (r8 != null) goto L23;
        r6 = null;
    L24:
        boolean r11 = true;
    L27:
        if (r6 != null) goto L47;
    L36:
        if (r4 == null) goto L42;
        if (r11 == false) goto L42;
        r4.put("unauthentic_version", 1);     // Catch: JSONException -> L40
    L40:
        e = move-exception;
        com.apm.insight.c.a();
        j.a(e, "NPTH_CATCH");
    L42:
        return r4;
    L47:
        String r12 = com.apm.insight.l.f.a(r6.getAbsolutePath(), "\n");     // Catch: Throwable -> L33
        r4 = new JSONObject(r12);     // Catch: Throwable -> L31
    L31:
        th = th;
    L35:
        com.apm.insight.c.a();
        j.a(new IOException("content :".concat(String.valueOf(r12)), th), "NPTH_CATCH");
    L33:
        th = th;
        r12 = null;
        goto L35
    L23:
        r6 = a.c(r8);
        goto L24
    L25:
        r11 = false;
        goto L27
    L10:
        r6 = null;
        goto L12
    }
}
