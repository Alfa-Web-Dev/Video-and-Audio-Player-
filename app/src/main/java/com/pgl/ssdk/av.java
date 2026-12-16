package com.pgl.ssdk;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.facebook.internal.FacebookRequestErrorClassification;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class av {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static List<String> f58671a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f58672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f58673b;

        public a(int r4, String... r5) {
            this.f58672a = r4;
            JSONArray r6 = new JSONArray();
            int r3 = r5.length;
            int r7 = 0;
        L3:
            if (r7 >= r3) goto L5;
            r6.put(r5[r7]);
            r7 = r7 + 1;
            goto L3
        L5:
            this.f58673b = r6.toString();
        }
    }

    static {
        f58671a = new ArrayList();
    }

    private static a a(Context r6, String r7, File r8) {
        ZipFile r3 = null;
        FileOutputStream r4 = null;
        r4 = null;
        ZipFile r5 = new ZipFile(new File(r6.getApplicationInfo().sourceDir), 1);     // Catch: Throwable -> L33
        ZipEntry r9 = a(r5, Build.CPU_ABI, r7);     // Catch: Throwable -> L28
        if (r9 == null) goto L41;
    L11:
        if (r9 == null) goto L30;
        r8.createNewFile();     // Catch: Throwable -> L28
        InputStream r10 = r5.getInputStream(r9);     // Catch: Throwable -> L28
        FileOutputStream r11 = new FileOutputStream(r8);     // Catch: Throwable -> L26
        byte[] r12 = new byte[16384];     // Catch: Throwable -> L19
    L16:
        int r13 = r10.read(r12);     // Catch: Throwable -> L19
        if (r13 <= 0) goto L21;
        r11.write(r12, 0, r13);     // Catch: Throwable -> L19
        goto L16
    L21:
        as.a(r8.getAbsolutePath(), FacebookRequestErrorClassification.ESC_APP_INACTIVE);     // Catch: Throwable -> L19
        as.a(r11);
        as.a(r10);
        as.a(r5);
        return null;
    L19:
        th = move-exception;
        r4 = r11;
        InputStream r14 = r10;
        th = th;
    L25:
        FileOutputStream r15 = r4;
    L10:
        r3 = r5;
    L46:
        a r16 = new a(3, new String[]{th.getMessage()});     // Catch: Throwable -> L38
        as.a(r15);
        as.a(r14);
        as.a(r3);
        return r16;
    L38:
        th = move-exception;
        as.a(r15);
        as.a(r14);
        as.a(r3);
        throw th;
    L26:
        th = move-exception;
        r14 = r10;
        th = th;
        goto L25
    L30:
        a r17 = new a(2, new String[]{a(r5, r7)});     // Catch: Throwable -> L28
        as.a(null);
        as.a(null);
        as.a(r5);
        return r17;
    L41:
        r9 = a(r5, Build.CPU_ABI2, r7);     // Catch: Throwable -> L8
    L8:
        th = th;
        r14 = null;
        r15 = null;
    L28:
        th = th;
        r14 = null;
    L33:
        th = th;
        r14 = null;
        r15 = null;
        goto L46
    }

    public static synchronized a b(Context r6, String r7) {
        monitor-enter(av.class);
    L19:
        th = move-exception;
        throw th;
    L6:
        if (f58671a.contains(r7) == false) goto L45;
        monitor-exit(av.class);
        return null;
    L45:
        System.loadLibrary(r7);     // Catch: Throwable -> L12 UnsatisfiedLinkError -> L14
        f58671a.add(r7);     // Catch: Throwable -> L12 UnsatisfiedLinkError -> L14
    L34:
        monitor-exit(av.class);
        return null;
    L14:
        e = move-exception;
        File r4 = a(r6, r7);     // Catch: Throwable -> L19
        if (r4 != null) goto L27;
        return new a(3, new String[]{e.getMessage(), "output null"});
    L27:
        if (r4.exists() == false) goto L29;
        r4.delete();     // Catch: Throwable -> L19
    L29:
        a r8 = a(r6, r7, r4);     // Catch: Throwable -> L19
        if (r8 != null) goto L32;
        System.load(r4.getAbsolutePath());     // Catch: Throwable -> L36
        f58671a.add(r7);     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        return new a(3, new String[]{e.getMessage(), th.getMessage()});
    L32:
        return r8;
    L12:
        th = move-exception;
        return new a(3, new String[]{th.getMessage()});
    }

    private static File a(Context r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.getFilesDir() == null) goto L11;
        File r4 = new File(r3.getFilesDir(), "libso");
        if (r4.exists() == true) goto L8;
        as.a(r4.getAbsolutePath());
    L8:
        return r4;
    L11:
        return null;
    }

    public static void b(String r3) {
        if (f58671a.contains(r3) == true) goto L10;
        System.loadLibrary(r3);     // Catch: Throwable -> L7
        f58671a.add(r3);     // Catch: Throwable -> L7
        return;
    L11:
        return;
    }

    private static File a(Context r3, String r4) {
        String r5 = System.mapLibraryName(r4);
        File r6 = a(r3);
        if (r6 != null) goto L5;
        return null;
    L5:
        return new File(r6, r5);
    }

    private static String a(ZipFile r6, String r7) {
        ArrayList r3 = new ArrayList();
        String[] r4 = {"armeabi-v7a", "arm64-v8a", "x86", "x86_64", "armeabi"};
        int r5 = 0;
    L4:
        if (r5 >= 5) goto L9;
        String r8 = r4[r5];
        if (a(r6, r8, r7) == null) goto L8;
        r3.add(r8);
    L8:
        r5 = r5 + 1;
        goto L4
    L9:
        List r9 = Arrays.asList(Build.SUPPORTED_ABIS);
        ArrayList r10 = new ArrayList();
        String r11 = Build.CPU_ABI;
        if (TextUtils.isEmpty(r11) == true) goto L12;
        r10.add(r11);
    L12:
        String r12 = Build.CPU_ABI2;
        if (TextUtils.isEmpty(r12) == true) goto L15;
        r10.add(r12);
    L15:
        JSONObject r13 = new JSONObject();
        r13.put("supportedABIS", r9);     // Catch: JSONException -> L18
        r13.put("curABIs", r10);     // Catch: JSONException -> L18
        r13.put("apkABIS", r3);     // Catch: JSONException -> L18
        return r13.toString();
    L18:
        return "";
    }

    private static ZipEntry a(ZipFile r4, String r5, String r6) {
        ZipEntry r3 = r4.getEntry("lib/" + r5 + "/" + System.mapLibraryName(r6));
        if (r3 == null) goto L5;
        return r3;
    L5:
        int r7 = r5.indexOf(45);
        StringBuilder r8 = new StringBuilder("lib/");
        if (r7 > 0) goto L8;
        r7 = r5.length();
    L8:
        r8.append(r5.substring(0, r7));
        r8.append("/");
        r8.append(System.mapLibraryName(r6));
        return r4.getEntry(r8.toString());
    }

    public static boolean a(String r3) {
        return f58671a.contains(r3);
    }
}
