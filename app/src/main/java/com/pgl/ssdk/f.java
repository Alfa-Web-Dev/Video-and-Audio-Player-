package com.pgl.ssdk;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import com.facebook.internal.NativeProtocol;
import com.pgl.ssdk.ces.out.PglSSCallBack;
import com.pgl.ssdk.ces.out.PglSSManager;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f58733a = 28800;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f58734b = 5;

    static {
    }

    public static long a(long r4, InputStream r6) {
        if (r4 == (-1)) goto L5;
        return r4;
    L5:
        byte[] r5 = new byte[8192];
        long r3 = 0;
    L6:
        int r7 = r6.read(r5);
        if (r7 == (-1)) goto L9;
        r3 = r3 + ((long) r7);
        goto L6
    L9:
        return r3;
    }

    public static long b() {
        Context r3 = z.a();
        if (r3 == null) goto L9;
        long r4 = aw.a(r3, "pgl_frt", 0);
        if (r4 != 0) goto L8;
        long r5 = System.currentTimeMillis() / 1000;
        aw.b(r3, "pgl_frt", r5);
        return r5;
    L8:
        return r4;
    L9:
        return 0;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static synchronized void c() {
        monitor-enter(f.class);
        if (d() == true) goto L8;
        monitor-exit(f.class);
        return;
    L8:
        String r3 = v.e();     // Catch: Throwable -> L31
        if (TextUtils.isEmpty(r3) == false) goto L12;
        monitor-exit(f.class);
        return;
    L12:
        File r4 = new File(r3);     // Catch: Throwable -> L31
        if (r4.exists() == false) goto L29;
        JSONObject r5 = a(r4, true);     // Catch: Throwable -> L31
        r5.put("apk_info", v.c());     // Catch: Throwable -> L31
        r5.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, ab.d(z.a()));     // Catch: Throwable -> L31
        PglSSManager r6 = PglSSManager.getInstance();     // Catch: Throwable -> L31
        if (r6 == null) goto L29;
        PglSSCallBack r7 = r6.getPglCallBack();     // Catch: Throwable -> L31
        if (r7 == null) goto L29;
        r7.reportSoftDecData("detailed_app_info", r5.toString());     // Catch: Throwable -> L31
        monitor-exit(f.class);
        return;
    L29:
        monitor-exit(f.class);
    }

    private static boolean d() {
        if (aw.a(z.a(), "pgl_is_hit", 0) <= 0) goto L5;
        return false;
    L5:
        long r3 = b();
        if (((System.currentTimeMillis() / 1000) - r3) >= f58733a) goto L8;
        return false;
    L8:
        aw.b(z.a(), "pgl_is_hit", 1);
        return e();
    }

    private static boolean e() {
        if (f58734b != 100) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L8;
        return r3;
    L8:
        if (((int) ((Math.random() * 100.0d) + 1.0d)) > f58734b) goto L10;
        return true;
    L10:
        return false;
    L5:
        r3 = false;
        goto L6
    }

    public static JSONObject a() {
        Context r3 = z.a();
        ArrayList r4 = new ArrayList();
        JSONObject r5 = new JSONObject();
        JSONObject r6 = new JSONObject();
        if (r3 == null) goto L40;
        ApplicationInfo r7 = r3.getApplicationInfo();
        String r8 = r7.nativeLibraryDir;
        if (TextUtils.isEmpty(r8) == true) goto L26;
        File r9 = new File(r8);
        if (r9.exists() == false) goto L26;
        if (r9.isDirectory() == false) goto L26;
        File[] r10 = r9.listFiles();
        if (r10 == null) goto L18;
        if (r10.length <= 0) goto L18;
        int r11 = r10.length;
        int r12 = 0;
    L15:
        if (r12 >= r11) goto L18;
        r4.add(r10[r12].getName());
        r12 = r12 + 1;
    L18:
        if ("arm64".equals(r9.getName()) == false) goto L21;
        String r13 = "v8a";
    L20:
        a(r6, r13, r4, false);
        if (r6.length() <= 0) goto L26;
        r5.put("lib", r6);
        goto L26
    L21:
        r13 = "v7a";
    L26:
        if (r4.isEmpty() == false) goto L40;
        String[] r14 = r7.splitPublicSourceDirs;
        if (r14 == null) goto L40;
        int r15 = r14.length;
        int r16 = 0;
    L30:
        if (r16 >= r15) goto L40;
        String r17 = r14[r16];
        if (r17.endsWith("armeabi-v7a.apk") == true) goto L36;
        if (r17.endsWith("arm64_v8a.apk") == true) goto L36;
        r16 = r16 + 1;
    L36:
        File r18 = new File(r17);
        if (r18.exists() == false) goto L40;
        return a(r18, false);
    L40:
        return r5;
    }

    public static JSONObject a(File r19, boolean r20) {
        JSONObject r3 = new JSONObject();
        ArrayList r4 = new ArrayList();
        ArrayList r5 = new ArrayList();
        ArrayList r6 = new ArrayList();
        ArrayList r7 = new ArrayList();
        ArrayList r8 = new ArrayList();
        ArrayList r9 = new ArrayList();
        JSONObject r10 = new JSONObject();
        ZipFile r11 = new ZipFile(r19);     // Catch: Throwable -> L82
        Enumeration<? extends ZipEntry> r12 = r11.entries();     // Catch: Throwable -> L88
    L6:
        if (r12.hasMoreElements() == false) goto L61;
        ZipEntry r13 = r12.nextElement();     // Catch: Throwable -> L88
        if (r13 == null) goto L6;
        String r14 = r13.getName();     // Catch: Throwable -> L88
        if (TextUtils.isEmpty(r14) == false) goto L13;
        if (r13.isDirectory() == true) goto L6;
    L13:
        String[] r15 = r14.split("/");     // Catch: Throwable -> L88
        long r16 = r13.getSize();     // Catch: Throwable -> L88
        ArrayList r17 = r5;
        if (r14.startsWith("res/drawable/") == false) goto L18;
        int r110 = 2;
        if (r14.length() <= 13) goto L20;
        String r18 = r15[2];     // Catch: Throwable -> L88
        ArrayList r111 = r17;
    L60:
        r111.add(r18);     // Catch: Throwable -> L88
    L44:
        r5 = r17;
    L20:
        if (r14.startsWith("res/") == false) goto L24;
        char r112 = 1;
        if (r15.length != r110) goto L26;
        r18 = r15[1];     // Catch: Throwable -> L88
        r111 = r6;
    L26:
        if (r14.startsWith("assets/") == false) goto L46;
        if (r15.length < 2) goto L46;
        r4.add(r15[r112]);     // Catch: Throwable -> L88
        if (r14.startsWith("assets/assets/resources/native/") == false) goto L44;
        if (r15.length < 6) goto L44;
        if (r10.length() >= 10) goto L44;
        if (TextUtils.isEmpty(r15[4]) == true) goto L41;
        if (r10.has(r15[4]) == true) goto L41;
        String r21 = r15[4];     // Catch: Throwable -> L88
        long r113 = a(r16, r11.getInputStream(r13));     // Catch: Throwable -> L88
    L43:
        r10.put(r21, r113);     // Catch: Throwable -> L88
    L41:
        if (r10.has(r15[4]) == false) goto L44;
        long r114 = r10.getLong(r15[4]);     // Catch: Throwable -> L88
        r21 = r15[4];     // Catch: Throwable -> L88
        r113 = r114 + a(r16, r11.getInputStream(r13));     // Catch: Throwable -> L88
    L46:
        if (r14.startsWith("lib/armeabi/") == false) goto L51;
        if (r14.length() <= 12) goto L51;
        r18 = r15[2];     // Catch: Throwable -> L88
        r111 = r7;
    L51:
        if (r14.startsWith("lib/armeabi-v7a/") == false) goto L56;
        if (r14.length() <= 16) goto L56;
        r18 = r15[2];     // Catch: Throwable -> L88
        r111 = r8;
    L56:
        if (r14.startsWith("lib/arm64-v8a/") == false) goto L44;
        if (r14.length() <= 14) goto L44;
        r18 = r15[2];     // Catch: Throwable -> L88
        r111 = r9;
        goto L60
    L24:
        r112 = 1;
        goto L26
    L18:
        r110 = 2;
        goto L20
    L61:
        ArrayList r115 = r5;
        JSONObject r22 = new JSONObject();     // Catch: Throwable -> L88
        a(r22, "eabi", r7, false);     // Catch: Throwable -> L88
        a(r22, "v7a", r8, false);     // Catch: Throwable -> L88
        a(r22, "v8a", r9, false);     // Catch: Throwable -> L88
        if (r22.length() <= 0) goto L64;
        r3.put("lib", r22);     // Catch: Throwable -> L88
    L64:
        if (r20 == false) goto L69;
        if (r22.length() > 0) goto L69;
        r3 = a();     // Catch: Throwable -> L88
    L69:
        if (r10.length() <= 0) goto L71;
        r3.put("cocos", r10);     // Catch: Throwable -> L88
    L71:
        a(r3, "assets", r4, false);     // Catch: Throwable -> L88
        JSONObject r23 = a(r115);     // Catch: Throwable -> L88
        if (r23 != null) goto L74;
    L76:
        JSONObject r24 = a(r6);     // Catch: Throwable -> L88
        if (r24 != null) goto L79;
    L89:
        r11.close();     // Catch: IOException -> L87
    L86:
        return r3;
    L79:
        if (r24.length() <= 0) goto L89;
        r3.put("res", r24);     // Catch: Throwable -> L88
    L74:
        if (r23.length() <= 0) goto L76;
        r3.put("drawable", r23);     // Catch: Throwable -> L88
    L83:
        if (r11 != null) goto L89;
    L82:
        r11 = null;
        goto L83
    }

    private static JSONObject a(List<String> r8) {
        if (r8 != null) goto L4;
        return null;
    L4:
        if (r8.isEmpty() == true) goto L28;
        JSONObject r3 = new JSONObject();
        ArrayList r4 = new ArrayList();
        ArrayList r5 = new ArrayList();
        ArrayList r6 = new ArrayList();
        Iterator<String> r9 = r8.iterator();
    L7:
        if (r9.hasNext() == false) goto L15;
        String r7 = r9.next();
        if (r7.endsWith(".png") == true) goto L10;
        if (r7.endsWith(".xml") == true) goto L13;
        r6.add(r7);
        goto L7
    L13:
        r4.add(r7.substring(0, r7.lastIndexOf(".xml")));
        goto L7
    L10:
        r5.add(r7.substring(0, r7.lastIndexOf(".png")));
        goto L7
    L15:
        a(r3, "xml", r4, true);
        a(r3, "png", r5, true);
        a(r3, "other", r6, true);
        return r3;
    L28:
        return null;
    }

    public static void a(JSONObject r3, String r4, List<String> r5, boolean r6) {
        if (r3 == null) goto L13;
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.isEmpty() == true) goto L15;
        if (r6 == true) goto L11;
    L8:
        r3.put(r4, n.a(r5));     // Catch: JSONException -> L10
        return;
    L16:
        return;
    L11:
        r3.put(r4 + "_size", r5.size());     // Catch: JSONException -> L10
        goto L8
    L15:
        return;
    }
}
