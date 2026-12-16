package com.unity3d.coherence;

import android.content.ContentResolver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
final class Coherence {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f79936d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Set f79937e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f79938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f79939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f79940c;

    static {
        HashSet r3 = new HashSet();
        r3.add("android.provider.Settings$Global");
        r3.add("android.provider.Settings$Secure");
        r3.add("android.provider.Settings$System");
        f79936d = Collections.unmodifiableSet(r3);
        HashSet r4 = new HashSet();
        r4.addAll(Arrays.asList(new String[]{"getInt", "getString", "getFloat", "getLong"}));
        f79937e = Collections.unmodifiableSet(r4);
    }

    Coherence(Context r3, SharedPreferences r4) {
        this.f79940c = new Object();
        this.f79938a = r3;
        this.f79939b = r4;
    }

    private Object a(Object r3, String r4) {
        int r5 = r4.indexOf(40);
        if (r5 == (-1)) goto L5;
        String r6 = r4.substring(0, r5);
        String r7 = b(r4);
        if (r7 != null) goto L11;
        return null;
    L11:
        return e(r3, r6, r7);
    L5:
        return d(r3, r4);
    }

    static String b(String r8) {
        int r3 = r8.indexOf(40);
        int r4 = r8.lastIndexOf(41);
        if (r3 == (-1)) goto L29;
        if (r4 == (-1)) goto L29;
        if (r4 < r3) goto L29;
        String r9 = r8.substring(r3 + 1, r4).trim();
        if (r9.length() < 2) goto L29;
        if (r9.startsWith("\"") == false) goto L29;
        if (r9.endsWith("\"") == false) goto L29;
        String r10 = r9.substring(1, r9.length() - 1);
        StringBuilder r5 = new StringBuilder(r10.length());
        int r6 = 0;
    L16:
        if (r6 >= r10.length()) goto L28;
        char r7 = r10.charAt(r6);
        if (r7 != '\\') goto L25;
        int r11 = r6 + 1;
        if (r11 >= r10.length()) goto L25;
        char r12 = r10.charAt(r11);
        if (r12 == '\"') goto L24;
        if (r12 != '\\') goto L25;
    L24:
        r5.append(r12);
        r6 = r11;
    L26:
        r6 = r6 + 1;
    L25:
        r5.append(r7);
        goto L26
    L28:
        return r5.toString();
    L29:
        return null;
    }

    private static String c(List r3, int r4, int r5) {
        StringBuilder r6 = new StringBuilder();
        int r7 = r4;
    L3:
        if (r7 >= r5) goto L8;
        if (r7 <= r4) goto L6;
        r6.append('.');
    L6:
        r6.append((String) r3.get(r7));
        r7 = r7 + 1;
        goto L3
    L8:
        return r6.toString();
    }

    private static Object d(Object r3, String r4) {
        boolean r5 = r3 instanceof Class;
        if (r5 == false) goto L5;
        Class<?> r6 = (Class) r3;
    L7:
        if (r5 == false) goto L15;
        r3 = null;
    L15:
        return r6.getField(r4).get(r3);
    L11:
        return null;
    L12:
        return r6.getMethod(r4, null).invoke(r3, null);
    L14:
        return null;
    L5:
        r6 = r3.getClass();
        goto L7
    }

    private Object e(Object r6, String r7, String r8) {
        boolean r3 = r6 instanceof Class;
        if (r3 == false) goto L5;
        Class<?> r4 = (Class) r6;
    L7:
        if (r3 == false) goto L10;
        r6 = null;
    L10:
        if (r6 == null) goto L12;
    L21:
        return r4.getMethod(r7, new Class[]{String.class}).invoke(r6, new Object[]{r8});
    L20:
        return null;
    L12:
        if (f79936d.contains(r4.getName()) == false) goto L21;
        if (f79937e.contains(r7) == false) goto L21;
        return r4.getMethod(r7, new Class[]{ContentResolver.class, String.class}).invoke(null, new Object[]{this.f79938a.getContentResolver(), r8});
    L17:
        return null;
    L5:
        r4 = r6.getClass();
        goto L7
    }

    static List g(char r11, String r12, boolean r13) {
        ArrayList r3 = new ArrayList();
        StringBuilder r4 = new StringBuilder();
        int r5 = 0;
        boolean r6 = false;
        boolean r7 = false;
        int r8 = 0;
    L4:
        if (r5 >= r12.length()) goto L35;
        char r9 = r12.charAt(r5);
        if (r6 == false) goto L9;
        r4.append(r9);
        r6 = false;
    L34:
        r5 = r5 + 1;
        goto L4
    L9:
        if (r7 == true) goto L11;
        if (r9 != '\"') goto L19;
        r4.append(r9);
        r7 = true;
        goto L34
    L19:
        if (r9 != '(') goto L22;
        r8 = r8 + 1;
        r4.append(r9);
        goto L34
    L22:
        if (r9 != ')') goto L26;
        if (r8 <= 0) goto L25;
        r8 = r8 - 1;
    L25:
        r4.append(r9);
        goto L34
    L26:
        if (r9 != r11) goto L33;
        if (r8 != 0) goto L33;
        if (r13 == false) goto L30;
    L31:
        r3.add(r4.toString());
    L32:
        r4.setLength(0);
        goto L34
    L30:
        if (r4.length() <= 0) goto L32;
    L33:
        r4.append(r9);
        goto L34
    L11:
        if (r9 != '\\') goto L13;
        r6 = true;
    L15:
        r4.append(r9);
        goto L34
    L13:
        if (r9 != '\"') goto L15;
        r7 = false;
        goto L15
    L35:
        if (r13 == false) goto L37;
    L40:
        r3.add(r4.toString());
        return r3;
    L37:
        if (r4.length() > 0) goto L40;
        return r3;
    }

    static List h(String r3) {
        return g('.', r3, false);
    }

    Object f(String r8) {
        if (r8 != null) goto L5;
    L42:
        return null;
    L5:
        if (r8.isEmpty() == true) goto L42;
        List r9 = h(r8);
        if (r9.isEmpty() == true) goto L42;
        if (r9.size() > 32) goto L42;
        int r3 = 0;
        String r4 = (String) r9.get(0);
        int r5 = 1;
        if ("context".equals(r4) == false) goto L16;
        Object r6 = this.f79938a;
    L37:
        if (r5 >= r9.size()) goto L41;
        if (r6 == null) goto L39;
        r6 = a(r6, (String) r9.get(r5));
        r5 = r5 + 1;
        goto L37
    L39:
        return null;
    L41:
        return r6;
    L16:
        if (r4.startsWith("stickyIntent(") == false) goto L23;
        String r7 = b(r4);
        if (r7 != null) goto L47;
        return null;
    L47:
        r6 = this.f79938a.registerReceiver(null, new IntentFilter(r7));     // Catch: Throwable -> L43
        if (r6 != null) goto L37;
    L22:
        return null;
    L23:
        int r10 = r9.size();
    L25:
        if (r10 < 1) goto L33;
        if (((String) r9.get(r10 - 1)).indexOf(40) != (-1)) goto L32;
        r6 = Class.forName(c(r9, r3, r10));     // Catch: ClassNotFoundException -> L44
        r5 = r10;
    L34:
        if (r6 != null) goto L37;
        return null;
    L32:
        r10 = r10 - 1;
        goto L25
    L33:
        r6 = null;
        r5 = -1;
        goto L34
    }

    String generateUuid() {
        return UUID.randomUUID().toString();
    }

    String kvGet(String r3) {
        return this.f79939b.getString(r3, null);
    }

    boolean kvSet(String r3, String r4) {
        this.f79939b.edit().putString(r3, r4).apply();
        return true;
    }

    Boolean reflectBool(String r3) {
        Object r4 = f(r3);
        if ((r4 instanceof Boolean) == true) goto L5;
        return null;
    L5:
        return (Boolean) r4;
    }

    Long reflectInt(String r3) {
        Object r4 = f(r3);
        if ((r4 instanceof Number) == true) goto L5;
        return null;
    L5:
        return Long.valueOf(((Number) r4).longValue());
    }

    String reflectString(String r3) {
        Object r4 = f(r3);
        if ((r4 instanceof String) == true) goto L5;
        return null;
    L5:
        return (String) r4;
    }
}
