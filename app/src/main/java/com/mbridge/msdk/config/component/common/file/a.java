package com.mbridge.msdk.config.component.common.file;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.download.download.ResourceManager;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.c1;
import com.mbridge.msdk.foundation.tools.q0;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static b a(String r4, int r5, String r6) {
        b r3 = null;
        if (TextUtils.isEmpty(r4) == false) goto L24;
        return null;
    L24:
        String r7 = d(r4);     // Catch: Throwable -> L18
        String r8 = f(r4);     // Catch: Throwable -> L18
        b r9 = new b();     // Catch: Throwable -> L18
        r9.a(a());     // Catch: Throwable -> L13
        r9.c(r7);     // Catch: Throwable -> L13
        if (r7.contains("mp4") == true) goto L10;
        r8 = r8.concat(r7);     // Catch: Throwable -> L13
    L10:
        r9.b(r8);     // Catch: Throwable -> L13
        if (r7.contains("zip") == false) goto L15;
        r9.d(j(r4));     // Catch: Throwable -> L13
        String r10 = b(r4, r5, r6);     // Catch: Throwable -> L13
        r9.a(b(r10));     // Catch: Throwable -> L13
        r9.e(r10);     // Catch: Throwable -> L13
    L20:
        if (r9 == null) goto L22;
        a(r9.a());
    L22:
        return r9;
    L15:
        r9.a(b(r9.a()));     // Catch: Throwable -> L13
    L13:
        th = th;
        r3 = r9;
    L19:
        q0.b("ComponentFileUtil", th.getMessage());
        r9 = r3;
    L18:
        th = th;
        goto L19
    }

    public static boolean b(String r12, String r13) {
        if (TextUtils.isEmpty(r12) == false) goto L5;
        return false;
    L5:
        File r4 = new File(r12);
        if (r4.exists() == true) goto L8;
        return false;
    L8:
        FileOutputStream r14 = null;
        InputStream r15 = null;
        FileOutputStream r16 = null;
        ZipFile r6 = new ZipFile(r4);     // Catch: Throwable -> L102 IOException -> L104
        Enumeration<? extends ZipEntry> r5 = r6.entries();     // Catch: Throwable -> L102 IOException -> L104
        FileOutputStream r7 = null;
    L153:
    L49:
        e = move-exception;
        IOException r3 = e;
        InputStream r17 = r15;
        r16 = r7;
    L106:
        FileOutputStream r9 = r16;
        r15 = r17;
        IOException e3 = r3;
    L135:
        q0.b("ComponentFileUtil", "unzip error", e3);     // Catch: Throwable -> L119
        if (r15 != null) goto L133;
    L113:
        if (r9 != null) goto L151;
    L118:
        return false;
    L151:
        r9.close();     // Catch: IOException -> L116
    L116:
        e = move-exception;
        q0.b("ComponentFileUtil", "unzip error", e);
        goto L118
    L133:
        r15.close();     // Catch: IOException -> L111
    L111:
        e = move-exception;
        q0.b("ComponentFileUtil", "unzip error", e);
    L119:
        th = move-exception;
        Throwable r8 = th;
        InputStream r18 = r15;
        r14 = r9;
    L121:
        r9 = r14;
        r15 = r18;
        Throwable th = r8;
    L122:
        if (r15 != null) goto L139;
    L127:
        if (r9 == null) goto L182;
        r9.close();     // Catch: IOException -> L130
        throw th;
    L130:
        e = move-exception;
        q0.b("ComponentFileUtil", "unzip error", e);
        throw th;
    L182:
        throw th;
    L139:
        r15.close();     // Catch: IOException -> L125
    L125:
        e = move-exception;
        q0.b("ComponentFileUtil", "unzip error", e);
    L36:
        th = move-exception;
        r8 = th;
        r18 = r15;
        r14 = r7;
        goto L121
    L12:
        if (r5.hasMoreElements() == false) goto L89;
        ZipEntry r10 = r5.nextElement();     // Catch: Throwable -> L36 IOException -> L49
        if (r10 == null) goto L15;
        String r11 = r10.getName();     // Catch: Throwable -> L36 IOException -> L49
        if (TextUtils.isEmpty(r11) == true) goto L78;
        if (r11.startsWith("..") == true) goto L78;
        if (r11.startsWith("../") == true) goto L78;
        File r19 = new File(r13 + r11);     // Catch: Throwable -> L36 IOException -> L49
        String r20 = r19.getCanonicalPath();     // Catch: Throwable -> L36 IOException -> L38
    L40:
        if (TextUtils.isEmpty(r20) == true) goto L67;
        if (r20.startsWith("..") == true) goto L67;
        if (r20.startsWith("../") == true) goto L67;
        if (r10.isDirectory() == true) goto L48;
        if (r19.getParentFile() != null) goto L54;
    L56:
        r9 = new FileOutputStream(r19);     // Catch: Throwable -> L36 IOException -> L49
        r15 = r6.getInputStream(r10);     // Catch: Throwable -> L62 IOException -> L64
        byte[] r21 = new byte[1024];     // Catch: Throwable -> L62 IOException -> L64
    L58:
        int r110 = r15.read(r21, 0, 1024);     // Catch: Throwable -> L62 IOException -> L64
        if (r110 == (-1)) goto L66;
        r9.write(r21, 0, r110);     // Catch: Throwable -> L62 IOException -> L64
        r9.flush();     // Catch: Throwable -> L62 IOException -> L64
    L66:
        r7 = r9;
    L64:
        e3 = e;
    L62:
        th = th;
        goto L122
    L54:
        if (r19.getParentFile().exists() == true) goto L56;
        r19.getParentFile().mkdirs();     // Catch: Throwable -> L36 IOException -> L49
        goto L56
    L48:
        r19.mkdirs();     // Catch: Throwable -> L36 IOException -> L49
    L67:
        if (r15 != null) goto L147;
    L72:
        if (r7 != null) goto L141;
    L77:
        return false;
    L141:
        r7.close();     // Catch: IOException -> L75
    L75:
        e = move-exception;
        q0.b("ComponentFileUtil", "unzip error", e);
        goto L77
    L147:
        r15.close();     // Catch: IOException -> L70
    L70:
        e = move-exception;
        q0.b("ComponentFileUtil", "unzip error", e);
    L38:
        r20 = "";
    L78:
        if (r15 != null) goto L157;
    L83:
        if (r7 != null) goto L143;
    L88:
        return false;
    L143:
        r7.close();     // Catch: IOException -> L86
    L86:
        e = move-exception;
        q0.b("ComponentFileUtil", "unzip error", e);
        goto L88
    L157:
        r15.close();     // Catch: IOException -> L81
    L81:
        e = move-exception;
        q0.b("ComponentFileUtil", "unzip error", e);
        goto L83
    L15:
        if (r15 != null) goto L159;
    L20:
        if (r7 != null) goto L145;
    L25:
        return false;
    L145:
        r7.close();     // Catch: IOException -> L23
    L23:
        e = move-exception;
        q0.b("ComponentFileUtil", "unzip error", e);
        goto L25
    L159:
        r15.close();     // Catch: IOException -> L18
    L18:
        e = move-exception;
        q0.b("ComponentFileUtil", "unzip error", e);
        goto L20
    L89:
        r6.close();     // Catch: Throwable -> L36 IOException -> L49
        if (r15 != null) goto L137;
    L95:
        if (r7 == null) goto L184;
        r7.close();     // Catch: IOException -> L98
        return true;
    L98:
        e = move-exception;
        q0.b("ComponentFileUtil", "unzip error", e);
        return true;
    L184:
        return true;
    L137:
        r15.close();     // Catch: IOException -> L93
    L93:
        e = move-exception;
        q0.b("ComponentFileUtil", "unzip error", e);
        goto L95
    L104:
        e = move-exception;
        r3 = e;
        r17 = null;
    L102:
        th = move-exception;
        r8 = th;
        r18 = null;
        goto L121
    }

    public static String c(String r6) {
        String r3 = "";
        if (TextUtils.isEmpty(r6) == false) goto L5;
        return "";
    L5:
        File r4 = new File(r6);
        if (r4.exists() == true) goto L8;
    L28:
        return r3;
    L8:
        if (r4.length() <= 0) goto L28;
        FileInputStream r7 = new FileInputStream(r4);     // Catch: Throwable -> L20
        MessageDigest r5 = MessageDigest.getInstance(SameMD5.TAG);     // Catch: Throwable -> L15
        byte[] r8 = new byte[4096];     // Catch: Throwable -> L15
    L12:
        int r9 = r7.read(r8);     // Catch: Throwable -> L15
        if (r9 == (-1)) goto L17;
        r5.update(r8, 0, r9);     // Catch: Throwable -> L15
        goto L12
    L17:
        r3 = SameMD5.hexEncode(r5.digest());     // Catch: Throwable -> L15
        r5.reset();     // Catch: Throwable -> L15
        r7.close();     // Catch: Throwable -> L20
        return r3;
    L15:
        th = move-exception;
        r7.close();     // Catch: Throwable -> L24
    L26:
        throw th;     // Catch: Throwable -> L20
    L24:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        q0.b("ComponentFileUtil", th.getMessage());
        goto L28
    }

    public static String d(String r3) {
        String r4 = "";
        String r5 = Uri.parse(r3).getLastPathSegment();     // Catch: Throwable -> L9
        if (TextUtils.isEmpty(r5) == true) goto L11;
        String[] r6 = r5.split("\\.");     // Catch: Throwable -> L9
        if (r6.length <= 0) goto L11;
        String r7 = r6[r6.length - 1];     // Catch: Throwable -> L9
    L21:
    L17:
        th = move-exception;
        r4 = r7;
        th = th;
    L19:
        q0.b("ComponentFileUtil", th.getMessage());
        return r4;
    L13:
        if (TextUtils.isEmpty(r7) == false) goto L15;
        return "";
    L15:
        return ".".concat(r7);
    L11:
        r7 = "";
    L9:
        th = th;
        goto L19
    }

    public static b e(String r3) {
        return a(r3, 0, null);
    }

    public static String f(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return "";
    L5:
        return SameMD5.getMD5(c1.b(r3.trim()));
    }

    public static String g(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return "";
    L7:
        return a() + "/" + f(r3) + "/";
    }

    private static String h(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return "";
    L5:
        List<String> r4 = Uri.parse(r3).getQueryParameters("filename");
        if (r4 != null) goto L8;
    L12:
        return "";
    L8:
        if (r4.isEmpty() == true) goto L12;
        String r5 = r4.get(0);
        if (TextUtils.isEmpty(r5) == true) goto L12;
        return r5;
    }

    private static String i(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L19;
    L17:
        return "";
    L19:
        Uri r4 = Uri.parse(r3);     // Catch: Exception -> L18
        List<String> r5 = r4.getQueryParameters(ResourceManager.KEY_INDEX_HTML);     // Catch: Exception -> L18
        if (r5 != null) goto L8;
    L11:
        String r6 = r4.getPath();     // Catch: Exception -> L18
        if (TextUtils.isEmpty(r6) == true) goto L17;
        String r7 = r6.substring(r6.lastIndexOf(47) + 1);     // Catch: Exception -> L18
        if (TextUtils.isEmpty(r7) == true) goto L17;
        return r7.replace(".zip", "");
    L8:
        if (r5.isEmpty() == true) goto L11;
        return r5.get(0);
    }

    public static String j(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return "";
    L5:
        String r3 = a();
        String r5 = f(r4);
        String r6 = i(r4);
        if (TextUtils.isEmpty(r6) == true) goto L10;
        String r7 = r3 + r5 + "/" + r6 + "/";
        if (TextUtils.isEmpty(r7) == true) goto L10;
        return r7;
    L10:
        return "";
    }

    private static /* synthetic */ void k(String r4) {
        com.mbridge.msdk.config.component.database.a.a().c("UPDATE FileDB SET touchTime=" + System.currentTimeMillis() + " WHERE filePath='" + r4 + "'");
    }

    public static /* synthetic */ void l(String r3) {
        k(r3);
    }

    public static String a() {
        File r3 = new File(c.n().d().getFilesDir(), "mbCache");
        if (r3.exists() == true) goto L6;
        r3.mkdirs();
    L6:
        return r3.getAbsolutePath().concat(File.separator);
    }

    private static void a(final String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L13;
        File r3 = new File(r4);
        if (r3.exists() == true) goto L8;
        return;
    L8:
        if (r3.length() <= 0) goto L12;
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new p0.a(r4));
        return;
    L12:
        return;
    }

    public static String a(String r3, String r4) {
        String r5 = "";
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return "";
    L5:
        String r6 = r3.substring(r3.indexOf("?") + 1);
        if (TextUtils.isEmpty(r6) == true) goto L9;
        r5 = "?" + r6;
    L9:
        return "file://" + r4 + r5;
    }

    private static String b(String r4, int r5, String r6) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return "";
    L5:
        String r3 = j(r4);
        String r7 = i(r4);
        String r8 = h(r4);
        if (TextUtils.isEmpty(r7) == true) goto L26;
        if (r5 == 0) goto L25;
        if (r5 == 1) goto L23;
        if (r5 != 2) goto L26;
        StringBuilder r9 = new StringBuilder();
        r9.append(r3);
        if (TextUtils.isEmpty(r8) == true) goto L17;
        r7 = r8;
    L17:
        r9.append(r7);
        r9.append("_");
        if (r6.equals("0") == false) goto L20;
        r6 = "";
    L20:
        r9.append(r6);
        r9.append(".xml");
        return r9.toString();
    L23:
        return r3 + r7 + ".html";
    L25:
        return r3 + r7 + "/" + r8;
    L26:
        return "";
    }

    private static boolean b(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L12;
        return false;
    L12:
        if (new File(r3).exists() == false) goto L11;
        return true;
    L11:
        return false;
    L9:
        th = move-exception;
        q0.b("ComponentFileUtil", th.getMessage(), th);
        goto L11
    }
}
