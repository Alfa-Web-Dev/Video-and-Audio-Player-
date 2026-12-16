package com.apm.insight.k;

import android.text.TextUtils;
import com.apm.insight.CustomRequestHeader;
import com.apm.insight.MonitorCrash;
import com.apm.insight.Npth;
import com.loopj.android.http.AsyncHttpClient;
import com.rareprob.adsengine.ListAdTypeShortCode;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.zip.Deflater;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f24101a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static com.apm.insight.b.h.a f24102b;

    public static final enum a extends Enum<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f24103a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f24104b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static a f24105c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f24106d;

        static {
            f24105c = new a(ListAdTypeShortCode.NONE, 0, 0);
            f24103a = new a("GZIP", 1, 1);
            f24104b = new a("DEFLATER", 2, 2);
        }

        private a(String r3, int r4, int r5) {
            super(r3, r4);
            this.f24106d = r5;
        }
    }

    public static final enum b extends Enum<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f24107a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f24108b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f24109c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f24110d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f24111e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final b f24112f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b f24113g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static b f24114h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static b f24115i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static b f24116j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static b f24117k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final /* synthetic */ b[] f24118m = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f24119l;

        static {
            b r3 = new b(ListAdTypeShortCode.NONE, 0, 0);
            f24107a = r3;
            b r4 = new b("MOBILE", 1, 1);
            f24108b = r4;
            b r5 = new b("MOBILE_2G", 2, 2);
            f24109c = r5;
            b r6 = new b("MOBILE_3G", 3, 3);
            f24110d = r6;
            b r7 = new b("WIFI", 4, 4);
            f24111e = r7;
            b r8 = new b("MOBILE_4G", 5, 5);
            f24112f = r8;
            b r9 = new b("MOBILE_5G", 6, 6);
            f24113g = r9;
            f24114h = new b("WIFI_24GHZ", 7, 7);
            f24115i = new b("WIFI_5GHZ", 8, 8);
            f24116j = new b("MOBILE_3G_H", 9, 9);
            b r10 = new b("MOBILE_3G_HP", 10, 10);
            f24117k = r10;
            f24118m = new b[]{r3, r4, r5, r6, r7, r8, r9, f24114h, f24115i, f24116j, r10};
        }

        private b(String r3, int r4, int r5) {
            super(r3, r4);
            this.f24119l = r5;
        }

        public static b[] a() {
            return (b[]) f24118m.clone();
        }
    }

    static {
    }

    public static boolean a() {
        return false;
    }

    public static boolean b() {
        return false;
    }

    private static String c(String r3, String r4) {
        if (TextUtils.isEmpty(new URL(r3).getQuery()) == false) goto L9;
        if (r3.endsWith("?") == true) goto L11;
        r3 = r3 + "?";     // Catch: Throwable -> L13
    L11:
        return r3 + r4;
    L9:
        if (r3.endsWith("&") == true) goto L11;
        r3 = r3 + "&";     // Catch: Throwable -> L13
    L16:
        return r3;
    }

    public static String d() {
        return com.apm.insight.e.i().getAlogUploadUrl();
    }

    public static String e() {
        return com.apm.insight.e.i().getLaunchCrashUploadUrl();
    }

    public static String f() {
        return com.apm.insight.e.i().getExceptionUploadUrl();
    }

    public static String g() {
        return com.apm.insight.e.i().getNativeCrashUploadUrl();
    }

    private static byte[] a(byte[] r3) throws IOException {
        ByteArrayOutputStream r4 = new ByteArrayOutputStream(8192);
        GZIPOutputStream r5 = new GZIPOutputStream(r4);
        r5.write(r3);     // Catch: Throwable -> L6
        r5.close();
        return r4.toByteArray();
    L6:
        th = move-exception;
        com.apm.insight.a.b(th);     // Catch: Throwable -> L10
        r5.close();
        return null;
    L10:
        th = move-exception;
        r5.close();
        throw th;
    }

    public static com.apm.insight.l.f b(String r3, String r4) {
        return d(r3, r4);
    }

    private static com.apm.insight.l.f d(String r6, String r7) {
    L36:
        th = move-exception;
        com.apm.insight.a.b(th);
        return new com.apm.insight.l.f(207, th);
    L3:
        if (TextUtils.isEmpty(r7) == true) goto L35;
        if (TextUtils.isEmpty(r6) == true) goto L35;
        byte[] r8 = r7.getBytes();     // Catch: Throwable -> L36
        a r3 = a.f24103a;     // Catch: Throwable -> L36
        if (Npth.isStopUpload() == true) goto L10;
        if (r6 != null) goto L15;
        return new com.apm.insight.l.f(201);
    L15:
        if (r8 != null) goto L17;
        r8 = new byte[0];     // Catch: Throwable -> L36
    L17:
        int r4 = r8.length;     // Catch: Throwable -> L36
        if (r4 <= 128) goto L21;
        r8 = a(r8);     // Catch: Throwable -> L36
        String r5 = AsyncHttpClient.ENCODING_GZIP;
    L29:
        if (r8 != null) goto L33;
        return new com.apm.insight.l.f(202);
    L33:
        return a(r6, r8, "application/json; charset=utf-8", r5, "POST");
    L21:
        if (a.f24104b != r3) goto L28;
        if (r4 <= 128) goto L28;
        ByteArrayOutputStream r9 = new ByteArrayOutputStream(8192);     // Catch: Throwable -> L36
        Deflater r10 = new Deflater();     // Catch: Throwable -> L36
        r10.setInput(r8);     // Catch: Throwable -> L36
        r10.finish();     // Catch: Throwable -> L36
        byte[] r11 = new byte[8192];     // Catch: Throwable -> L36
    L25:
        if (r10.finished() == true) goto L27;
        r9.write(r11, 0, r10.deflate(r11));     // Catch: Throwable -> L36
        goto L25
    L27:
        r10.end();     // Catch: Throwable -> L36
        r8 = r9.toByteArray();     // Catch: Throwable -> L36
        r5 = "deflate";
    L28:
        r5 = null;
        goto L29
    L10:
        return new com.apm.insight.l.f(201);
    L35:
        return new com.apm.insight.l.f(201);
    }

    private static com.apm.insight.l.f b(String r3, String r4, File... r5) {
        if (Npth.isStopUpload() == true) goto L5;
        i r6 = new i(c(r3, "have_dump=true"), "UTF-8", true);     // Catch: IOException -> L12
        r6.b("json", r4);     // Catch: IOException -> L12
        r6.a("file", r5);     // Catch: IOException -> L12
        return new com.apm.insight.l.f(new JSONObject(r6.a()));
    L9:
        e = move-exception;
        return new com.apm.insight.l.f(0, e);
    L12:
        e = move-exception;
        e.printStackTrace();
        return new com.apm.insight.l.f(207);
    L5:
        return new com.apm.insight.l.f(201);
    }

    public static String c() {
        return com.apm.insight.e.i().getJavaCrashUploadUrl();
    }

    public static void a(com.apm.insight.b.h.a r3) {
        f24102b = r3;
    }

    private static com.apm.insight.l.f a(String r4, byte[] r5, String r6, String r7, String r8) {
        HttpURLConnection r3 = null;
        GZIPInputStream r9 = null;
        com.apm.insight.b.h.a r10 = f24102b;     // Catch: Throwable -> L53
        if (r10 != null) goto L89;
    L6:
        HttpURLConnection r11 = (HttpURLConnection) new URL(r4).openConnection();     // Catch: Throwable -> L53
        r11.setDoOutput(true);     // Catch: Throwable -> L11
        CustomRequestHeader r12 = MonitorCrash.mCustomRequestHeader;     // Catch: Throwable -> L11
        if (r12 == null) goto L13;
        r12.addRequestHeader(r11);     // Catch: Throwable -> L11
    L13:
        r11.setRequestProperty("Content-Type", r6);     // Catch: Throwable -> L11
        if (r7 == null) goto L16;
        r11.setRequestProperty("Content-Encoding", r7);     // Catch: Throwable -> L11
    L16:
        r11.setRequestProperty("Accept-Encoding", AsyncHttpClient.ENCODING_GZIP);     // Catch: Throwable -> L11
        r11.setRequestMethod(r8);     // Catch: Throwable -> L11
        if (r5 != null) goto L19;
    L29:
        int r13 = r11.getResponseCode();     // Catch: Throwable -> L11
        if (r13 != 200) goto L49;
        InputStream r14 = r11.getInputStream();     // Catch: Throwable -> L11
    L37:
        th = move-exception;
        r3 = r11;
        InputStream r15 = r14;
        th = th;
    L83:
        com.apm.insight.a.a(th);     // Catch: Throwable -> L60
        com.apm.insight.l.f r16 = new com.apm.insight.l.f(207, th);     // Catch: Throwable -> L60
        if (r3 != null) goto L91;
    L58:
        com.apm.insight.a.a(r15);
        return r16;
    L91:
        r3.disconnect();     // Catch: Exception -> L67
    L60:
        th = move-exception;
        if (r3 != null) goto L75;
    L63:
        com.apm.insight.a.a(r15);
        throw th;
    L75:
        r3.disconnect();     // Catch: Exception -> L68
        goto L63
    L33:
        if (AsyncHttpClient.ENCODING_GZIP.equalsIgnoreCase(r11.getContentEncoding()) == true) goto L85;
        byte[] r17 = a(r14);     // Catch: Throwable -> L37
    L45:
        com.apm.insight.l.f r18 = new com.apm.insight.l.f(r17);     // Catch: Throwable -> L37
        r11.disconnect();     // Catch: Exception -> L66
    L47:
        com.apm.insight.a.a(r14);
        return r18;
    L85:
        GZIPInputStream r19 = new GZIPInputStream(r14);     // Catch: Throwable -> L41
        r17 = a(r19);     // Catch: Throwable -> L39
        com.apm.insight.a.a(r19);     // Catch: Throwable -> L37
    L39:
        th = th;
        r9 = r19;
    L42:
        com.apm.insight.a.a(r9);     // Catch: Throwable -> L37
        throw th;     // Catch: Throwable -> L37
    L41:
        th = th;
        goto L42
    L49:
        com.apm.insight.l.f r20 = new com.apm.insight.l.f("http response code ".concat(String.valueOf(r13)));     // Catch: Throwable -> L11
        r11.disconnect();     // Catch: Exception -> L69
    L51:
        com.apm.insight.a.a(null);
        return r20;
    L19:
        if (r5.length <= 0) goto L29;
        DataOutputStream r21 = new DataOutputStream(r11.getOutputStream());     // Catch: Throwable -> L25
        r21.write(r5);     // Catch: Throwable -> L23
        r21.flush();     // Catch: Throwable -> L23
        com.apm.insight.a.a(r21);     // Catch: Throwable -> L11
    L23:
        th = th;
    L27:
        com.apm.insight.a.a(r21);     // Catch: Throwable -> L11
        throw th;     // Catch: Throwable -> L11
    L25:
        th = th;
        r21 = null;
    L11:
        th = th;
        r3 = r11;
        r15 = null;
        goto L83
    L89:
        r4 = r10.c();     // Catch: Throwable -> L65
    L53:
        th = th;
        r15 = null;
        goto L83
    }

    public static com.apm.insight.l.f a(String r3, String r4) {
        return d(r3, r4);
    }

    public static com.apm.insight.l.f a(String r3, String r4, File... r5) {
        return b(r3, r4, r5);
    }

    public static boolean a(String r3, String r4, String r5, String r6, List<String> r7) {
        if (Npth.isStopUpload() == false) goto L25;
        return false;
    L25:
        i r8 = new i(r3, "UTF-8", false);     // Catch: IOException -> L11
        r8.a("aid", r4);     // Catch: IOException -> L11
        r8.a("device_id", r5);     // Catch: IOException -> L11
        r8.a("os", "Android");     // Catch: IOException -> L11
        r8.a("process_name", r6);     // Catch: IOException -> L11
        Iterator<String> r9 = r7.iterator();     // Catch: IOException -> L11
    L7:
        if (r9.hasNext() == false) goto L23;
        File r10 = new File(r9.next());     // Catch: IOException -> L11
        if (r10.exists() == false) goto L7;
        HashMap r11 = new HashMap();     // Catch: IOException -> L11
        r11.put("logtype", "alog");     // Catch: IOException -> L11
        r11.put("scene", "Crash");     // Catch: IOException -> L11
        r8.a(r10.getName(), r10, r11);     // Catch: IOException -> L11
        goto L7
    L23:
        goto L19
    L16:
        if (new JSONObject(r8.a()).optInt("errno", -1) != 200) goto L19;
        return true;
    L19:
        return false;
    L11:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    private static byte[] a(InputStream r4) throws IOException {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        byte[] r5 = new byte[8192];
    L3:
        int r6 = r4.read(r5);
        if ((-1) == r6) goto L6;
        r3.write(r5, 0, r6);
        goto L3
    L6:
        r4.close();
        byte[] r7 = r3.toByteArray();     // Catch: Throwable -> L10
        com.apm.insight.a.a(r3);
        return r7;
    L10:
        th = move-exception;
        com.apm.insight.a.a(r3);
        throw th;
    }
}
