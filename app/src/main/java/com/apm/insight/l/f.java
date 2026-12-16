package com.apm.insight.l;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.FtsOptions;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;
import com.apm.insight.nativecrash.NativeImpl;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONObject f24156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f24157d;

    public f(int r3) {
        this.f24154a = r3;
    }

    public static void a(@NonNull File r3, @NonNull String r4, boolean r5) throws IOException {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        r3.getParentFile().mkdirs();
        FileOutputStream r6 = null;
        FileOutputStream r7 = new FileOutputStream(r3, r5);     // Catch: Throwable -> L12
        r7.write(r4.getBytes());     // Catch: Throwable -> L10
        r7.flush();     // Catch: Throwable -> L10
        com.apm.insight.a.a(r7);
        return;
    L10:
        th = th;
        r6 = r7;
    L13:
        com.apm.insight.a.a(r6);
        throw th;
    L12:
        th = th;
        goto L13
    }

    private static String b(File r4, String r5) throws IOException {
        StringBuilder r3 = new StringBuilder();
        BufferedReader r6 = null;
        BufferedReader r7 = new BufferedReader(new FileReader(r4));     // Catch: Throwable -> L16
    L21:
        String r8 = r7.readLine();     // Catch: Throwable -> L10
        if (r8 == null) goto L14;
        if (r3.length() == 0) goto L12;
        if (r5 == null) goto L12;
        r3.append(r5);     // Catch: Throwable -> L10
    L12:
        r3.append(r8);     // Catch: Throwable -> L10
        goto L21
    L14:
        com.apm.insight.a.a(r7);
        return r3.toString();
    L10:
        th = th;
        r6 = r7;
    L17:
        com.apm.insight.a.a(r6);
        throw th;
    L16:
        th = th;
        goto L17
    }

    @Nullable
    public static Map<String, String> c(File r6) {
        FileInputStream r3 = null;
        Properties r4 = new Properties();     // Catch: Throwable -> L15 IOException -> L17
        FileInputStream r5 = new FileInputStream(r6);     // Catch: Throwable -> L15 IOException -> L17
        r4.load(r5);     // Catch: Throwable -> L9 IOException -> L11
        Set<String> r7 = r4.stringPropertyNames();     // Catch: Throwable -> L9 IOException -> L11
        HashMap r8 = new HashMap();     // Catch: Throwable -> L9 IOException -> L11
        Iterator<String> r9 = r7.iterator();     // Catch: Throwable -> L9 IOException -> L11
    L6:
        if (r9.hasNext() == false) goto L13;
        String r10 = r9.next();     // Catch: Throwable -> L9 IOException -> L11
        r8.put(r10, r4.getProperty(r10));     // Catch: Throwable -> L9 IOException -> L11
        goto L6
    L13:
        com.apm.insight.a.a(r5);
        return r8;
    L11:
        e = e;
    L19:
        com.apm.insight.a.b(e);     // Catch: Throwable -> L9
        com.apm.insight.a.a(r5);
        return null;
    L9:
        th = th;
        r3 = r5;
    L22:
        com.apm.insight.a.a(r3);
        throw th;
    L17:
        e = e;
        r5 = null;
    L15:
        th = th;
        goto L22
    }

    public static void d(File r3) {
        File r4 = new File(r3, "lock");
        r4.createNewFile();     // Catch: Throwable -> L5
        NativeImpl.c(r4.getAbsolutePath());     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        com.apm.insight.c.a();
        com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
    }

    public static boolean e(File r3) {
        if (r3.isFile() == true) goto L6;
        r3 = new File(r3, "lock");
    L6:
        if (r3.exists() == true) goto L19;
        return false;
    L19:
        int r4 = NativeImpl.c(r3.getAbsolutePath());     // Catch: Throwable -> L12
        if (r4 <= 0) goto L14;
        NativeImpl.a(r4);     // Catch: Throwable -> L12
        return false;
    L14:
        if (r4 >= 0) goto L18;
        return true;
    L18:
        return false;
    L12:
        th = move-exception;
        com.apm.insight.c.a();
        com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
        goto L18
    }

    private static com.apm.insight.entity.a f(File r5) {
        com.apm.insight.entity.a r3 = a(new File(r5, "logEventStack"), r5.getName().contains("oom"));
        int r4 = 0;
        boolean r6 = false;
    L4:
        if (r4 >= 6) goto L10;
        File r7 = j.a(r5, ".".concat(String.valueOf(r4)));
        if (r7.exists() == false) goto L9;
        r3.c(new JSONObject(a(r7.getAbsolutePath(), "\n")));     // Catch: Throwable -> L18
        r6 = true;
    L9:
        r4 = r4 + 1;
        goto L4
    L10:
        if (r6 == false) goto L12;
        String r8 = "step";
    L13:
        r3.a("crash_type", r8);
        JSONObject r9 = r3.c().optJSONObject("header");
        com.apm.insight.e.g();
        JSONObject r10 = Header.a(r3.c().optLong("crash_time", 0)).f();
        if (r9 != null) goto L16;
        r3.a(r10);
    L17:
        return r3;
    L16:
        com.apm.insight.a.a(r9, r10);
        goto L17
    L12:
        r8 = FtsOptions.TOKENIZER_SIMPLE;
        goto L13
    }

    public f(byte[] r3) {
        this.f24154a = 204;
        this.f24157d = r3;
    }

    public f(int r3, Throwable r4) {
        this.f24154a = r3;
        this.f24155b = r4.getMessage();
    }

    public static void a(@NonNull File r3, @NonNull JSONObject r4) throws IOException {
        if (r4 != null) goto L4;
        return;
    L4:
        r3.getParentFile().mkdirs();
        BufferedWriter r5 = new BufferedWriter(new FileWriter(r3));     // Catch: Throwable -> L9
        h.a(r4, r5);     // Catch: Throwable -> L12
        com.apm.insight.a.a(r5);
        return;
    L10:
        com.apm.insight.a.a(r5);
        return;
    L9:
        r5 = null;
        goto L10
    }

    public f(String r3) {
        this.f24154a = 206;
        this.f24155b = r3;
    }

    public static boolean b(File r3) {
        String[] r4 = r3.list();
        if (r4 != null) goto L5;
        return true;
    L5:
        if (r4.length == 0) goto L11;
        return false;
    L11:
        return true;
    }

    public static void a(@NonNull File r3, @NonNull JSONArray r4) throws IOException {
        if (r4 != null) goto L4;
        return;
    L4:
        r3.getParentFile().mkdirs();
        BufferedWriter r5 = new BufferedWriter(new FileWriter(r3));     // Catch: Throwable -> L9
        h.a(r4, r5);     // Catch: Throwable -> L12
        com.apm.insight.a.a(r5);
        return;
    L10:
        com.apm.insight.a.a(r5);
        return;
    L9:
        r5 = null;
        goto L10
    }

    public static com.apm.insight.f.b c(String r4) {
        JSONObject r3 = new JSONObject(a(r4, "\n"));     // Catch: JSONException -> L10 IOException -> L12
        com.apm.insight.f.b r5 = new com.apm.insight.f.b();     // Catch: JSONException -> L10 IOException -> L12
        r5.d(r3.optString("aid"));     // Catch: JSONException -> L10 IOException -> L12
        r5.c(r3.optString("did"));     // Catch: JSONException -> L10 IOException -> L12
        r5.e(r3.optString("processName"));     // Catch: JSONException -> L10 IOException -> L12
        ArrayList r6 = new ArrayList();     // Catch: JSONException -> L10 IOException -> L12
        JSONArray r7 = r3.optJSONArray("alogFiles");     // Catch: JSONException -> L10 IOException -> L12
        if (r7 == null) goto L9;
        int r8 = 0;
    L6:
        if (r8 >= r7.length()) goto L8;
        r6.add(r7.getString(r8));     // Catch: JSONException -> L10 IOException -> L12
        r8 = r8 + 1;     // Catch: JSONException -> L10 IOException -> L12
        goto L6
    L8:
        r5.a(r6);     // Catch: JSONException -> L10 IOException -> L12
    L9:
        return r5;
    L12:
        e = move-exception;
        e.printStackTrace();
        return null;
    L10:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    public f(JSONObject r3) {
        this.f24154a = 0;
        this.f24156c = r3;
    }

    private static String b(File r3, String r4, String r5, JSONObject r6, boolean r7) {
        if (r3.exists() == true) goto L5;
        r3.mkdirs();
    L5:
        File r8 = new File(r3, r4);
        JSONObject r9 = new JSONObject();
        r9.put("url", r5);     // Catch: IOException -> L8 JSONException -> L10
        r9.put("body", r6);     // Catch: IOException -> L8 JSONException -> L10
        r9.put("dump_file", "");     // Catch: IOException -> L8 JSONException -> L10
        r9.put("encrypt", r7);     // Catch: IOException -> L8 JSONException -> L10
        a(r8, r9);     // Catch: IOException -> L8 JSONException -> L10
    L15:
        return r8.getAbsolutePath();
    L8:
        e = move-exception;
        e.printStackTrace();
    L10:
        e = move-exception;
        e.printStackTrace();
        goto L15
    }

    public static boolean a(@NonNull File r5) {
        boolean r3 = true;
        if (r5.exists() == true) goto L6;
        return true;
    L6:
        if (r5.canWrite() == true) goto L9;
        return false;
    L9:
        if (r5.isFile() == false) goto L13;
        return r5.delete();
    L13:
        if (r5.isDirectory() == false) goto L29;
        File[] r4 = r5.listFiles();
        int r6 = 0;
    L15:
        if (r4 == null) goto L28;
        if (r6 >= r4.length) goto L28;
        if (r4[r6].isFile() == true) goto L21;
        boolean r7 = a(r4[r6]);
    L23:
        r3 = r3 & r7;
    L26:
        r6 = r6 + 1;
        goto L15
    L21:
        if (r4[r6].canWrite() == false) goto L24;
        r7 = r4[r6].delete();
        goto L23
    L24:
        r3 = false;
    L28:
        return r5.delete() & r3;
    L29:
        return true;
    }

    public static void b(String r3, String r4) throws Exception {
        File r5 = new File(r3);
        new File(r4).getParentFile().mkdirs();     // Catch: Throwable -> L9
        ZipOutputStream r6 = new ZipOutputStream(new FileOutputStream(r4));     // Catch: Throwable -> L9
        a(r6, r5, "");     // Catch: Throwable -> L7
        com.apm.insight.a.a(r6);
        return;
    L7:
        Throwable th = th;
    L11:
        com.apm.insight.a.a(r6);
        throw th;
    L9:
        th = move-exception;
        r6 = null;
        th = th;
        goto L11
    }

    public static String a(String r3, String r4) throws IOException {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return null;
    L7:
        return b(new File(r3), r4);
    }

    public static com.apm.insight.f.b b(String r4) {
        String r5 = a(r4, "\n");     // Catch: Throwable -> L8
        if (r5 != null) goto L6;
        return null;
    L6:
        JSONObject r3 = new JSONObject(r5);     // Catch: Throwable -> L8
        com.apm.insight.f.b r6 = new com.apm.insight.f.b();     // Catch: Throwable -> L8
        r6.a(r3.optString("url"));     // Catch: Throwable -> L8
        r6.a(r3.optJSONObject("body"));     // Catch: Throwable -> L8
        r6.b(r3.optString("dump_file"));     // Catch: Throwable -> L8
        r6.a(r3.optBoolean("encrypt", false));     // Catch: Throwable -> L8
        return r6;
    L8:
        return null;
    }

    public static String a(File r3, String r4) throws IOException {
        return b(r3, r4);
    }

    public static JSONArray a(String r3) throws IOException {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return null;
    L7:
        return a(new File(r3), -1);
    }

    public static JSONArray a(@NonNull File r5, long r6) throws IOException {
        JSONArray r3 = new JSONArray();
        BufferedReader r4 = null;
        BufferedReader r7 = new BufferedReader(new FileReader(r5));     // Catch: Throwable -> L15
        if (r6 <= 0) goto L9;
        r7.skip(r6);     // Catch: Throwable -> L7
        r7.readLine();     // Catch: Throwable -> L7
    L7:
        th = th;
        r4 = r7;
    L16:
        com.apm.insight.a.a(r4);
        throw th;
    L9:
        String r8 = r7.readLine();     // Catch: Throwable -> L7
        if (r8 == null) goto L13;
        r3.put(r8);     // Catch: Throwable -> L7
        goto L9
    L13:
        com.apm.insight.a.a(r7);
        return r3;
    L15:
        th = th;
        goto L16
    }

    public static com.apm.insight.f.b a(File r6, CrashType r7) {
        com.apm.insight.entity.a r3 = f(r6);
        String r8 = r6.getName();
        String r9 = r8.substring(r8.lastIndexOf(95) + 1);
        JSONObject r4 = r3.c().optJSONObject("header");
        if (r4.optString("unique_key", null) == null) goto L14;
    L8:
        com.apm.insight.f.b r10 = new com.apm.insight.f.b();
        if (r7 != CrashType.LAUNCH) goto L11;
        String r11 = com.apm.insight.k.e.e();
    L12:
        r10.a(r11);
        r10.a(r3.c());
        r10.a(com.apm.insight.k.e.a());
        return r10;
    L11:
        r11 = com.apm.insight.k.e.c();
        goto L12
    L14:
        r4.put("unique_key", "android_" + com.apm.insight.e.c().a() + "_" + r9 + "_" + CrashType.LAUNCH);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        th.printStackTrace();
        goto L8
    }

    private static com.apm.insight.entity.a a(File r17, boolean r18) {
        com.apm.insight.entity.a r3 = new com.apm.insight.entity.a();
        String r4 = "InvalidStack.NoStackAvailable: Catch a crash not OOM without stack.\n";
        if (r17.exists() == true) goto L72;
        if (r18 == true) goto L10;
    L11:
        String r5 = null;
        String r6 = null;
    L70:
        r3.a("data", r4);
        r3.a("process_name", r6);
        r3.a("crash_thread_name", r5);
        r3.a("isOOM", Boolean.valueOf(r18));
        return r3;
    L10:
        r4 = "InvalidStack.NoStackAvailable: Catch a OOM Exception without stack.\n";
        goto L11
    L72:
        String r7 = a(r17.getAbsolutePath(), "\n");     // Catch: IOException -> L6
    L8:
        if (TextUtils.isEmpty(r7) == false) goto L12;
        if (r18 == false) goto L11;
    L12:
        String[] r8 = r7.split("\n");
        ArrayList r9 = new ArrayList();
        StringBuilder r10 = new StringBuilder();
        StringBuilder r11 = new StringBuilder();
        int r12 = r8.length;
        int r13 = 0;
        boolean r14 = false;
        boolean r15 = false;
    L14:
        if (r13 >= r12) goto L31;
        String r16 = r8[r13];
        if (r14 == false) goto L18;
    L20:
        if (r15 == false) goto L22;
    L24:
        if (r15 == false) goto L26;
        r11.append(r16);
        r11.append("\n");
    L29:
        r13 = r13 + 1;
        goto L14
    L26:
        if (r14 == false) goto L28;
        r10.append(r16);
        r10.append("\n");
        goto L29
    L28:
        r9.add(r16);
        goto L29
    L22:
        if (r16.startsWith("err:") == false) goto L24;
        r15 = true;
        goto L29
    L18:
        if (r16.startsWith("stack:") == false) goto L20;
        r14 = true;
        goto L29
    L31:
        if (r9.size() <= 0) goto L33;
        String r19 = (String) r9.get(0);
    L35:
        if (r9.size() < 2) goto L37;
        String r20 = (String) r9.get(1);
    L39:
        if (r9.size() < 3) goto L41;
        String r21 = (String) r9.get(2);
    L43:
        if (r9.size() < 4) goto L45;
        String r110 = (String) r9.get(3);
    L46:
        if (r14 == false) goto L51;
        if (r10.length() <= 0) goto L51;
        r4 = r10.toString();
    L63:
        if (r15 == true) goto L65;
    L67:
        r6 = r19;
        r5 = r110;
        goto L70
    L65:
        if (r11.length() <= 0) goto L67;
        r4 = r4 + "\nCaused by: InvalidStack.CrashWhenWriteStack: Npth error when dumpping the stack:\n" + r11;
    L51:
        if (r21 == null) goto L56;
        StringBuilder r22 = new StringBuilder();
        r22.append(r21);
        r22.append("\nCaused by: ");
        if (r18 == false) goto L55;
        r4 = "InvalidStack.NoStackAvailable: Catch a OOM Exception without stack.\n";
    L55:
        r22.append(r4);
        r4 = r22.toString();
        goto L63
    L56:
        if (r20 == null) goto L61;
        StringBuilder r23 = new StringBuilder();
        r23.append(r20);
        r23.append("\nCaused by: ");
        if (r18 == false) goto L60;
        r4 = "InvalidStack.NoStackAvailable: Catch a OOM Exception without stack.\n";
    L60:
        r23.append(r4);
        r4 = r23.toString();
        goto L63
    L61:
        if (r18 == false) goto L63;
        r4 = "InvalidStack.NoStackAvailable: Catch a OOM Exception without stack.\n";
        goto L63
    L45:
        r110 = null;
        goto L46
    L41:
        r21 = null;
        goto L43
    L37:
        r20 = null;
        goto L39
    L33:
        r19 = null;
    L6:
        r7 = null;
        goto L8
    }

    @Nullable
    public static void a(File r3, Map<String, String> r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.isEmpty() == true) goto L34;
        FileOutputStream r5 = null;
        Properties r6 = new Properties();     // Catch: Throwable -> L19 IOException -> L21
        FileOutputStream r7 = new FileOutputStream(r3);     // Catch: Throwable -> L19 IOException -> L21
        Iterator<Map.Entry<String, String>> r8 = r4.entrySet().iterator();     // Catch: Throwable -> L12 IOException -> L14
    L10:
        if (r8.hasNext() == false) goto L16;
        Map.Entry<String, String> r9 = r8.next();     // Catch: Throwable -> L12 IOException -> L14
        r6.setProperty(r9.getKey(), r9.getValue());     // Catch: Throwable -> L12 IOException -> L14
        goto L10
    L16:
        r6.store(r7, "no");     // Catch: Throwable -> L12 IOException -> L14
        com.apm.insight.a.a(r7);
        return;
    L14:
        e = e;
        r5 = r7;
    L22:
        com.apm.insight.a.b(e);     // Catch: Throwable -> L19
        com.apm.insight.a.a(r5);
        return;
    L12:
        th = th;
        r5 = r7;
    L25:
        com.apm.insight.a.a(r5);
        throw th;
    L21:
        e = e;
    L19:
        th = th;
        goto L25
    }

    public static String a(File r3, String r4, String r5, JSONObject r6, boolean r7) {
        return b(r3, r4, r5, r6, r7);
    }

    public static void a(File r3, File r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        FileInputStream r5 = null;
        r4.getParentFile().mkdirs();     // Catch: Throwable -> L24 Exception -> L26
        FileInputStream r6 = new FileInputStream(r3);     // Catch: Throwable -> L24 Exception -> L26
        FileOutputStream r7 = new FileOutputStream(r4);     // Catch: Throwable -> L20 Exception -> L22
    L37:
        byte[] r8 = new byte[8192];     // Catch: Throwable -> L13 Exception -> L15
    L9:
        int r9 = r6.read(r8);     // Catch: Throwable -> L13 Exception -> L15
        if (r9 <= 0) goto L17;
        r7.write(r8, 0, r9);     // Catch: Throwable -> L13 Exception -> L15
    L17:
        com.apm.insight.a.a(r6);
    L18:
        com.apm.insight.a.a(r7);
        return;
    L15:
        e = e;
    L16:
        r5 = r6;
    L33:
        e.printStackTrace();     // Catch: Throwable -> L30
        com.apm.insight.a.a(r5);
    L30:
        th = th;
    L31:
        com.apm.insight.a.a(r5);
        com.apm.insight.a.a(r7);
        throw th;
    L13:
        th = th;
    L14:
        r5 = r6;
    L22:
        e = e;
        r7 = null;
    L20:
        th = th;
        r7 = null;
        goto L14
    L26:
        e = e;
        r7 = null;
    L24:
        th = th;
        r7 = null;
        goto L31
    }

    public static void a(OutputStream r3, File... r4) throws IOException {
        ZipOutputStream r5 = null;
        ZipOutputStream r6 = new ZipOutputStream(r3);     // Catch: Throwable -> L12
        r6.putNextEntry(new ZipEntry("/"));     // Catch: Throwable -> L8
        int r7 = r4.length;     // Catch: Throwable -> L8
        int r8 = 0;
    L5:
        if (r8 >= r7) goto L10;
        a(r6, r4[r8]);     // Catch: Throwable -> L8
        r8 = r8 + 1;
        goto L5
    L10:
        com.apm.insight.a.a(r6);
        return;
    L8:
        th = th;
        r5 = r6;
    L13:
        com.apm.insight.a.a(r5);
        throw th;
    L12:
        th = th;
        goto L13
    }

    private static void a(ZipOutputStream r3, File r4) throws IOException {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.exists() == false) goto L17;
        int r5 = 0;
        if (r4.isDirectory() == false) goto L9;
        File[] r6 = r4.listFiles();
    L10:
        if (r6 != null) goto L13;
        return;
    L13:
        if (r5 >= r6.length) goto L19;
        File r7 = r6[r5];
        a(r3, r7, r7.getName());
        r5 = r5 + 1;
        goto L13
    L19:
        return;
    L9:
        r6 = new File[]{r4};
        goto L10
    }

    private static void a(ZipOutputStream r4, File r5, String r6) throws IOException {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.exists() == false) goto L42;
        int r3 = 0;
        if (r5.isDirectory() == false) goto L18;
        File[] r7 = r5.listFiles();
        if (r7 == null) goto L43;
        r4.putNextEntry(new ZipEntry(r6 + "/"));
        if (r6.length() != 0) goto L14;
        String r8 = "";
    L16:
        if (r3 >= r7.length) goto L44;
        a(r4, r7[r3], r8 + r7[r3].getName());
        r3 = r3 + 1;
        goto L16
    L44:
        return;
    L14:
        r8 = r6 + "/";
        goto L16
    L43:
        return;
    L18:
        r4.putNextEntry(new ZipEntry(r6));
        FileInputStream r9 = null;
        FileInputStream r10 = new FileInputStream(r5);     // Catch: Throwable -> L30
        byte[] r11 = new byte[4096];     // Catch: Throwable -> L26
    L22:
        int r12 = r10.read(r11);     // Catch: Throwable -> L26
        if ((-1) == r12) goto L28;
        r4.write(r11, 0, r12);     // Catch: Throwable -> L26
        goto L22
    L28:
        com.apm.insight.a.a(r10);
        return;
    L26:
        th = th;
        r9 = r10;
    L31:
        com.apm.insight.a.a(r9);
        throw th;
    L30:
        th = th;
        goto L31
    }

    public final boolean a() {
        if (this.f24154a == 207) goto L6;
        return true;
    L6:
        return false;
    }
}
