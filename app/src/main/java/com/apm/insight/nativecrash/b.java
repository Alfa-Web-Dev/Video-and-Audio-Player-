package com.apm.insight.nativecrash;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.apm.insight.ICommonParams;
import com.apm.insight.l.m;
import com.apm.insight.runtime.j;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f24200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ICommonParams f24201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ICommonParams f24202c;

    public static class a extends c {
        a(File r3) {
            super(r3);
            this.f24204b = "Total FD Count:";
            this.f24205c = ":";
            this.f24206d = -2;
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.nativecrash.b$b, reason: collision with other inner class name */
    public static class C0024b extends c {
        C0024b(File r3) {
            super(r3);
            this.f24204b = "VmSize:";
            this.f24205c = "\\s+";
            this.f24206d = -1;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected File f24203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected String f24204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected String f24205c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected int f24206d;

        public c(File r3) {
            this.f24203a = r3;
        }

        public final int a() {
            if (this.f24203a.exists() == true) goto L5;
        L29:
            return -1;
        L5:
            if (this.f24203a.isFile() == false) goto L29;
            BufferedReader r3 = null;
            BufferedReader r4 = new BufferedReader(new FileReader(this.f24203a));     // Catch: Throwable -> L19
            int r5 = -1;
        L34:
            String r6 = r4.readLine();     // Catch: Throwable -> L15
            if (r6 == null) goto L17;
            r5 = a(r6);     // Catch: Throwable -> L15
            if (r5 == (-1)) goto L34;
        L17:
            com.apm.insight.a.a(r4);
            return r5;
        L15:
            Throwable th = th;
            int r7 = r5;
            r3 = r4;
        L32:
            com.apm.insight.c.a();     // Catch: Throwable -> L25
            j.a(th, "NPTH_CATCH");     // Catch: Throwable -> L25
            if (r3 == null) goto L24;
            com.apm.insight.a.a(r3);
        L24:
            return r7;
        L25:
            th = move-exception;
            if (r3 == null) goto L28;
            com.apm.insight.a.a(r3);
        L28:
            throw th;
        L19:
            th = move-exception;
            r7 = -1;
            th = th;
            goto L32
        }

        private int a(String r3) {
            int r4 = this.f24206d;
            if (r3.startsWith(this.f24204b) == true) goto L12;
            return r4;
        L12:
            r4 = Integer.parseInt(r3.split(this.f24205c)[1].trim());     // Catch: NumberFormatException -> L7
        L9:
            if (r4 >= 0) goto L15;
            return -2;
        L15:
            return r4;
        L7:
            e = move-exception;
            com.apm.insight.c.a();
            j.a(e, "NPTH_CATCH");
            goto L9
        }
    }

    public static class d extends c {
        d(File r3) {
            super(r3);
        }

        @NonNull
        public final HashMap<String, List<String>> b() {
            HashMap<String, List<String>> r3 = new HashMap();
            JSONArray r4 = com.apm.insight.l.f.a(this.f24203a.getAbsolutePath());     // Catch: Throwable -> L18 IOException -> L28
            if (r4 == null) goto L27;
            int r5 = 0;
        L7:
            if (r5 >= r4.length()) goto L27;
            String r6 = r4.optString(r5);     // Catch: Throwable -> L18 IOException -> L28
            if (TextUtils.isEmpty(r6) == true) goto L25;
            if (r6.startsWith("[tid:0") == false) goto L25;
            if (r6.endsWith("sigstack:0x0]") == false) goto L25;
            int r7 = r6.indexOf("[routine:0x");     // Catch: Throwable -> L18 IOException -> L28
            int r8 = r7 + 11;     // Catch: Throwable -> L18 IOException -> L28
            int r9 = r6.indexOf(93, r8);     // Catch: Throwable -> L18 IOException -> L28
            if (r7 <= 0) goto L20;
            String r10 = r6.substring(r8, r9);     // Catch: Throwable -> L18 IOException -> L28
        L21:
            List<String> r11 = r3.get(r10);     // Catch: Throwable -> L18 IOException -> L28
            if (r11 != null) goto L24;
            r11 = new ArrayList();     // Catch: Throwable -> L18 IOException -> L28
            r3.put(r10, r11);     // Catch: Throwable -> L18 IOException -> L28
        L24:
            r11.add(r6);     // Catch: Throwable -> L18 IOException -> L28
            goto L25
        L20:
            r10 = "unknown addr";
        L25:
            r5 = r5 + 1;
            goto L7
        L18:
            th = move-exception;
            com.apm.insight.c.a();
            j.a(th, "NPTH_CATCH");
        L27:
            return r3;
        }
    }

    public static class e extends c {
        e(File r3) {
            super(r3);
        }

        @NonNull
        public final JSONArray a(HashMap<String, List<String>> r9) {
            JSONArray r3 = new JSONArray();
            if (r9.isEmpty() == false) goto L38;
        L36:
            return r3;
        L38:
            JSONArray r4 = com.apm.insight.l.f.a(this.f24203a.getAbsolutePath());     // Catch: Throwable -> L23 IOException -> L37
            if (r4 == null) goto L36;
            int r5 = 0;
        L10:
            if (r5 >= r4.length()) goto L27;
            String r6 = r4.optString(r5);     // Catch: Throwable -> L23 IOException -> L37
            if (TextUtils.isEmpty(r6) == true) goto L26;
            int r7 = r6.indexOf(":");     // Catch: Throwable -> L23 IOException -> L37
            if (r7 <= 2) goto L26;
            String r8 = r6.substring(2, r7);     // Catch: Throwable -> L23 IOException -> L37
            if (r9.containsKey(r8) == false) goto L26;
            List<String> r10 = r9.get(r8);     // Catch: Throwable -> L23 IOException -> L37
            if (r10 == null) goto L26;
            Iterator<String> r11 = r10.iterator();     // Catch: Throwable -> L23 IOException -> L37
        L21:
            if (r11.hasNext() == false) goto L25;
            r3.put(r11.next() + " " + r6);     // Catch: Throwable -> L23 IOException -> L37
            goto L21
        L25:
            r9.remove(r8);     // Catch: Throwable -> L23 IOException -> L37
        L26:
            r5 = r5 + 1;     // Catch: Throwable -> L23 IOException -> L37
            goto L10
        L27:
            Iterator<List<String>> r12 = r9.values().iterator();     // Catch: Throwable -> L23 IOException -> L37
        L28:
            if (r12.hasNext() == false) goto L36;
            Iterator<String> r13 = r12.next().iterator();     // Catch: Throwable -> L23 IOException -> L37
        L32:
            if (r13.hasNext() == false) goto L28;
            r3.put(r13.next() + "  0x000000:unknown");     // Catch: Throwable -> L23 IOException -> L37
            goto L32
        L23:
            th = move-exception;
            com.apm.insight.c.a();
            j.a(th, "NPTH_CATCH");
            goto L36
        }
    }

    public static class f extends c {
        f(File r3) {
            super(r3);
            this.f24204b = "Total Threads Count:";
            this.f24205c = ":";
            this.f24206d = -2;
        }
    }

    public b(Context r3, ICommonParams r4) {
        this(r3, r4, null);
    }

    @NonNull
    public static JSONArray a(File r3, File r4) {
        HashMap<String, List<String>> r5 = new d(r3).b();
        return new e(r4).a(r5);
    }

    public static int b(String r3) {
        return new f(com.apm.insight.l.j.c(r3)).a();
    }

    public static int c(String r3) {
        return new C0024b(com.apm.insight.l.j.d(r3)).a();
    }

    public final String d() {
        return this.f24201b.getDid();
    L4:
        return "";
    }

    public final String e() {
        return String.valueOf(this.f24201b.getCommonParams().get("aid"));
    L4:
        return "4444";
    }

    public final long f() {
        return this.f24201b.getUserId();
    L4:
        return 0;
    }

    public b(Context r3, ICommonParams r4, b r5) {
        this.f24200a = r3;
        this.f24201b = r4;
        if (r5 != null) goto L5;
        ICommonParams r6 = null;
    L6:
        this.f24202c = r6;
        return;
    L5:
        r6 = r5.f24201b;
        goto L6
    }

    @NonNull
    public final Map<String, Object> b() {
        Object r3 = null;
        ICommonParams r4 = this.f24202c;     // Catch: Throwable -> L6
        if (r4 == null) goto L8;
        Map<String, Object> r5 = r4.getCommonParams();     // Catch: Throwable -> L6
    L43:
        r5.putAll(this.f24201b.getCommonParams());     // Catch: Throwable -> L11
        Throwable r6 = null;
    L14:
        if (r5 != null) goto L19;
        r5 = new HashMap(4);
        if (r6 == null) goto L19;
        r5.put("err_info", m.a(r6));     // Catch: Throwable -> L38
    L19:
        if (a(r5) == false) goto L45;
        PackageInfo r7 = this.f24200a.getPackageManager().getPackageInfo(this.f24200a.getPackageName(), 128);     // Catch: Throwable -> L29
        r5.put("version_name", r7.versionName);     // Catch: Throwable -> L29
        r5.put("version_code", Integer.valueOf(r7.versionCode));     // Catch: Throwable -> L29
        if (r5.get("update_version_code") != null) goto L37;
        Bundle r8 = r7.applicationInfo.metaData;     // Catch: Throwable -> L29
        if (r8 == null) goto L25;
        r3 = r8.get("UPDATE_VERSION_CODE");     // Catch: Throwable -> L29
    L25:
        if (r3 != null) goto L27;
        r3 = r5.get("version_code");     // Catch: Throwable -> L29
    L27:
        r5.put("update_version_code", r3);     // Catch: Throwable -> L29
    L37:
        return r5;
    L29:
        r5.put("version_name", com.apm.insight.l.a.c(this.f24200a));
        r5.put("version_code", Integer.valueOf(com.apm.insight.l.a.d(this.f24200a)));
        if (r5.get("update_version_code") != null) goto L37;
        r5.put("update_version_code", r5.get("version_code"));
        goto L37
    L45:
        String r9 = this.f24200a.getPackageManager().getPackageInfo(this.f24200a.getPackageName(), 128).versionName;     // Catch: Throwable -> L39
        String r10 = (String) Class.forName(this.f24200a.getPackageName() + ".BuildConfig").getDeclaredField("VERSION_NAME").get(null);     // Catch: Throwable -> L39
        if (r9 == null) goto L37;
        if (r9.equals(r10) == true) goto L37;
        r5.put("manifest_version", r9);     // Catch: Throwable -> L39
    L11:
        th = move-exception;
        Map<String, Object> r11 = r5;
        th = th;
    L13:
        Map<String, Object> r12 = r11;
        r6 = th;
        r5 = r12;
        goto L14
    L8:
        r5 = new HashMap();     // Catch: Throwable -> L6
    L6:
        th = th;
        r11 = null;
        goto L13
    }

    @NonNull
    public final ICommonParams c() {
        return this.f24201b;
    }

    public static int a(String r3) {
        return new a(com.apm.insight.l.j.b(r3)).a();
    }

    public final Map<String, Object> a() {
        Map<String, Object> r3 = b();
        if (r3 == null) goto L7;
        Object r4 = r3.get("aid");
        if (r4 == null) goto L7;
        String r5 = String.valueOf(r4);
    L8:
        if (r5 != null) goto L10;
        r3.put("aid", 4444);
    L10:
        return r3;
    L7:
        r5 = null;
        goto L8
    }

    public static boolean a(Map<String, Object> r3) {
        if (r3 != null) goto L4;
        return true;
    L4:
        if (r3.isEmpty() == false) goto L6;
        return true;
    L6:
        if (r3.containsKey("app_version") == true) goto L10;
        if (r3.containsKey("version_name") == true) goto L10;
        return true;
    L10:
        if (r3.containsKey("version_code") == true) goto L12;
        return true;
    L12:
        if (r3.containsKey("update_version_code") == false) goto L21;
        return false;
    L21:
        return true;
    }
}
