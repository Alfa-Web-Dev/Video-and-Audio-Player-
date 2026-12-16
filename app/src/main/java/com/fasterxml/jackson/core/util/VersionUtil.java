package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.Version;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class VersionUtil {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f32096b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Version f32097a;

    static {
        f32096b = Pattern.compile("[-_./;:]");
    }

    protected VersionUtil() {
        Version r3 = c(getClass());     // Catch: Exception -> L5
    L6:
        if (r3 != null) goto L8;
        r3 = Version.h();
    L8:
        this.f32097a = r3;
        return;
    L5:
        System.err.println("ERROR: Failed to load Version information for bundle (via " + getClass().getName() + ").");
        r3 = null;
        goto L6
    }

    public static Version a(String r10, String r11, String r12) {
        String r3 = null;
        if (r10 != null) goto L5;
        return null;
    L5:
        String r13 = r10.trim();
        if (r13.length() != 0) goto L8;
        return null;
    L8:
        String[] r14 = f32096b.split(r13);
        int r4 = 0;
        int r5 = b(r14[0]);
        if (r14.length <= 1) goto L11;
        int r6 = b(r14[1]);
    L13:
        if (r14.length <= 2) goto L15;
        r4 = b(r14[2]);
    L15:
        int r7 = r4;
        if (r14.length <= 3) goto L19;
        r3 = r14[3];
    L19:
        return new Version(r5, r6, r7, r3, r11, r12);
    L11:
        r6 = 0;
        goto L13
    }

    protected static int b(String r5) {
        String r6 = r5.toString();
        int r3 = r6.length();
        int r4 = 0;
        int r7 = 0;
    L3:
        if (r4 >= r3) goto L10;
        char r8 = r6.charAt(r4);
        if (r8 > '9') goto L10;
        if (r8 < '0') goto L10;
        r7 = (r7 * 10) + (r8 - '0');
        r4 = r4 + 1;
    L10:
        return r7;
    }

    public static Version c(Class r4) {
        Version r3 = null;
        InputStream r5 = r4.getResourceAsStream("VERSION.txt");     // Catch: IOException -> L30
        if (r5 == null) goto L27;
        BufferedReader r6 = new BufferedReader(new InputStreamReader(r5, "UTF-8"));     // Catch: Throwable -> L12
        String r7 = r6.readLine();     // Catch: Throwable -> L12
        if (r7 == null) goto L15;
        String r8 = r6.readLine();     // Catch: Throwable -> L12
        if (r8 == null) goto L14;
        r8 = r8.trim();     // Catch: Throwable -> L12
        String r9 = r6.readLine();     // Catch: Throwable -> L12
        if (r9 == null) goto L16;
        r9 = r9.trim();     // Catch: Throwable -> L12
    L16:
        r3 = a(r7, r8, r9);     // Catch: Throwable -> L12
        goto L27
    L36:
        r5.close();     // Catch: IOException -> L19
    L19:
        e = move-exception;
        throw new RuntimeException(e);     // Catch: IOException -> L30
    L14:
        r9 = null;
        goto L16
    L15:
        r9 = null;
        r8 = null;
    L12:
        th = move-exception;
        r5.close();     // Catch: IOException -> L24
        throw th;     // Catch: IOException -> L30
    L24:
        e = move-exception;
        throw new RuntimeException(e);     // Catch: IOException -> L30
    L27:
        if (r3 == null) goto L29;
        return r3;
    L29:
        return Version.h();
    }
}
