package com.pgl.ssdk;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileReader;
import java.util.HashMap;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final FileFilter f58610a = null;

    static class a implements FileFilter {
        a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File r3) {
            return Pattern.matches("cpu[0-9]", r3.getName());
        }
    }

    static {
        f58610a = new a();
    }

    private static int a() {
        return new File("/sys/devices/system/cpu/").listFiles(f58610a).length;
    L4:
        return -1;
    }

    private static HashMap<String, String> b() {
        HashMap<String, String> r3 = new HashMap();
        BufferedReader r4 = null;
        FileReader r5 = new FileReader("/proc/cpuinfo");     // Catch: Throwable -> L16
        BufferedReader r6 = new BufferedReader(r5);     // Catch: Throwable -> L25
    L37:
        String r7 = r6.readLine();     // Catch: Throwable -> L15
        if (r7 == null) goto L33;
        String[] r8 = r7.split(":", 2);     // Catch: Throwable -> L15
        if (r8.length < 2) goto L37;
        String r9 = r8[0].trim();     // Catch: Throwable -> L15
        String r10 = r8[1].trim();     // Catch: Throwable -> L15
        if (r3.get(r9) != null) goto L37;
        r3.put(r9, r10);     // Catch: Throwable -> L15
        goto L37
    L33:
        r6.close();     // Catch: Throwable -> L23
    L35:
        r5.close();     // Catch: Throwable -> L24
    L22:
        return r3;
    L15:
        r4 = r6;
    L17:
        if (r4 != null) goto L31;
    L19:
        if (r5 != null) goto L35;
    L31:
        r4.close();     // Catch: Throwable -> L26
    L16:
        r5 = null;
        goto L17
    }

    public static String c() {
        JSONObject r3 = new JSONObject();
        HashMap<String, String> r4 = b();     // Catch: Throwable -> L16
        r3.put("core", a());     // Catch: Throwable -> L16
        r3.put("hw", a(r4, "Hardware"));     // Catch: Throwable -> L16
        r3.put("max", a("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq"));     // Catch: Throwable -> L16
        r3.put("min", a("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_min_freq"));     // Catch: Throwable -> L16
        r3.put("ft", a(r4, "Features"));     // Catch: Throwable -> L16
    L10:
        String r5 = r3.toString();
        if (r5 != null) goto L15;
        return "{}";
    L15:
        return r5.trim();
    }

    private static String a(String r3) {
        String r4 = null;
        FileReader r5 = new FileReader(r3);     // Catch: Throwable -> L9
        BufferedReader r6 = new BufferedReader(r5);     // Catch: Throwable -> L8
        r4 = r6.readLine();     // Catch: Throwable -> L22
        r6.close();     // Catch: Throwable -> L20
    L24:
        r5.close();     // Catch: Throwable -> L21
    L15:
        if (r4 != null) goto L19;
        return "0";
    L19:
        return r4.trim();
    L10:
        if (r6 != null) goto L32;
    L12:
        if (r5 != null) goto L24;
    L32:
        r6.close();     // Catch: Throwable -> L23
    L8:
        r6 = null;
    L9:
        r6 = null;
        r5 = null;
        goto L10
    }

    private static String a(HashMap<String, String> r3, String r4) {
        String r5 = r3.get(r4);     // Catch: Throwable -> L4
    L5:
        if (r5 != null) goto L9;
        return "";
    L9:
        return r5.trim();
    L4:
        r5 = null;
        goto L5
    }
}
