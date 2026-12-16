package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okhttp.internal.publicsuffix.PublicSuffixDatabase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f56730j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f56731k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Pattern f56732l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Pattern f56733m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f56734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f56735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f56736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f56737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f56738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f56739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f56740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f56741h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f56742i;

    static {
        f56730j = Pattern.compile("(\\d{2,4})[^\\d]*");
        f56731k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
        f56732l = Pattern.compile("(\\d{1,2})[^\\d]*");
        f56733m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");
    }

    private k(String r3, String r4, long r5, String r6, String r7, boolean r8, boolean r9, boolean r10, boolean r11) {
        this.f56734a = r3;
        this.f56735b = r4;
        this.f56736c = r5;
        this.f56737d = r6;
        this.f56738e = r7;
        this.f56739f = r8;
        this.f56740g = r9;
        this.f56742i = r10;
        this.f56741h = r11;
    }

    public String a() {
        return this.f56734a;
    }

    public String b() {
        return this.f56735b;
    }

    public boolean equals(@Nullable Object r7) {
        if ((r7 instanceof k) == true) goto L5;
        return false;
    L5:
        k r8 = (k) r7;
        if (r8.f56734a.equals(this.f56734a) == true) goto L8;
    L25:
        return false;
    L8:
        if (r8.f56735b.equals(this.f56735b) == false) goto L25;
        if (r8.f56737d.equals(this.f56737d) == false) goto L25;
        if (r8.f56738e.equals(this.f56738e) == false) goto L25;
        if (r8.f56736c != this.f56736c) goto L25;
        if (r8.f56739f != this.f56739f) goto L25;
        if (r8.f56740g != this.f56740g) goto L25;
        if (r8.f56741h != this.f56741h) goto L25;
        if (r8.f56742i != this.f56742i) goto L25;
        return true;
    }

    public int hashCode() {
        int r3 = (((((((this.f56734a.hashCode() + 527) * 31) + this.f56735b.hashCode()) * 31) + this.f56737d.hashCode()) * 31) + this.f56738e.hashCode()) * 31;
        long r4 = this.f56736c;
        return ((((((((r3 + ((int) (r4 ^ (r4 >>> 32)))) * 31) + (!this.f56739f ? 1 : 0)) * 31) + (!this.f56740g ? 1 : 0)) * 31) + (!this.f56741h ? 1 : 0)) * 31) + (!this.f56742i ? 1 : 0);
    }

    public String toString() {
        return a(false);
    }

    private static boolean a(String r3, String r4) {
        if (r3.equals(r4) == false) goto L6;
        return true;
    L6:
        if (r3.endsWith(r4) == true) goto L8;
        return false;
    L8:
        if (r3.charAt((r3.length() - r4.length()) - 1) == '.') goto L10;
        return false;
    L10:
        if (com.mbridge.msdk.thrid.okhttp.internal.c.d(r3) == true) goto L15;
        return true;
    L15:
        return false;
    }

    private static long b(String r6) {
        long r3 = Long.parseLong(r6);     // Catch: NumberFormatException -> L8
        if (r3 > 0) goto L7;
        return Long.MIN_VALUE;
    L7:
        return r3;
    L8:
        e = move-exception;
        if (r6.matches("-?\\d+") == true) goto L12;
        throw e;
    L12:
        if (r6.startsWith("-") == true) goto L19;
        return Long.MAX_VALUE;
    L19:
        return Long.MIN_VALUE;
    }

    @Nullable
    public static k a(s r3, String r4) {
        return a(System.currentTimeMillis(), r3, r4);
    }

    @Nullable
    static k a(long r26, s r28, String r29) {
        int r3 = r29.length();
        char r4 = ';';
        int r5 = com.mbridge.msdk.thrid.okhttp.internal.c.a(r29, 0, r3, ';');
        int r6 = com.mbridge.msdk.thrid.okhttp.internal.c.a(r29, 0, r5, '=');
        String r7 = null;
        if (r6 != r5) goto L5;
        return null;
    L5:
        String r9 = com.mbridge.msdk.thrid.okhttp.internal.c.d(r29, 0, r6);
        if (r9.isEmpty() == true) goto L82;
        if (com.mbridge.msdk.thrid.okhttp.internal.c.c(r9) != (-1)) goto L82;
        String r8 = com.mbridge.msdk.thrid.okhttp.internal.c.d(r29, r6 + 1, r5);
        if (com.mbridge.msdk.thrid.okhttp.internal.c.c(r8) == (-1)) goto L13;
        return null;
    L13:
        int r10 = r5 + 1;
        boolean r19 = false;
        boolean r22 = false;
        boolean r23 = false;
        boolean r18 = true;
        long r20 = 253402300799999L;
        long r14 = -1;
        String r11 = null;
    L14:
        if (r10 >= r3) goto L42;
        int r12 = com.mbridge.msdk.thrid.okhttp.internal.c.a(r29, r10, r3, r4);
        int r13 = com.mbridge.msdk.thrid.okhttp.internal.c.a(r29, r10, r12, '=');
        String r15 = com.mbridge.msdk.thrid.okhttp.internal.c.d(r29, r10, r13);
        if (r13 >= r12) goto L18;
        String r16 = com.mbridge.msdk.thrid.okhttp.internal.c.d(r29, r13 + 1, r12);
    L20:
        if (r15.equalsIgnoreCase("expires") == false) goto L24;
        r20 = a(r16, 0, r16.length());     // Catch: Throwable -> L83
    L26:
        r19 = true;
    L40:
        r10 = r12 + 1;
        r4 = ';';
        goto L14
    L24:
        if (r15.equalsIgnoreCase("max-age") == false) goto L28;
        r14 = b(r16);
        goto L26
    L28:
        if (r15.equalsIgnoreCase("domain") == false) goto L32;
        r7 = a(r16);     // Catch: Throwable -> L83
        r18 = false;
        goto L40
    L32:
        if (r15.equalsIgnoreCase("path") == false) goto L35;
        r11 = r16;
        goto L40
    L35:
        if (r15.equalsIgnoreCase("secure") == false) goto L38;
        r22 = true;
        goto L40
    L38:
        if (r15.equalsIgnoreCase("httponly") == false) goto L40;
        r23 = true;
        goto L40
    L18:
        r16 = "";
        goto L20
    L42:
        if (r14 != Long.MIN_VALUE) goto L45;
        long r17 = Long.MIN_VALUE;
    L58:
        String r21 = r28.g();
        if (r7 != null) goto L62;
        String r110 = r21;
    L66:
        if (r21.length() == r110.length()) goto L71;
        if (PublicSuffixDatabase.a().a(r110) != null) goto L71;
        return null;
    L71:
        if (r11 != null) goto L73;
    L76:
        String r24 = r28.c();
        int r25 = r24.lastIndexOf(47);
        if (r25 == 0) goto L79;
        r11 = r24.substring(0, r25);
    L75:
        String r111 = r11;
    L81:
        return new k(r9, r8, r17, r110, r111, r22, r23, r18, r19);
    L79:
        r111 = "/";
        goto L81
    L73:
        if (r11.startsWith("/") == true) goto L75;
    L62:
        if (a(r21, r7) == true) goto L64;
        return null;
    L64:
        r110 = r7;
        goto L66
    L45:
        if (r14 != (-1)) goto L47;
        r17 = r20;
        goto L58
    L47:
        if (r14 > 9223372036854775L) goto L49;
        long r112 = r14 * 1000;
    L50:
        long r113 = r26 + r112;
        if (r113 >= r26) goto L53;
    L56:
        r17 = 253402300799999L;
        goto L58
    L53:
        if (r113 > 253402300799999L) goto L56;
        r17 = r113;
        goto L58
    L49:
        r112 = Long.MAX_VALUE;
    L82:
        return null;
    }

    private static long a(String r12, int r13, int r14) {
        int r15 = a(r12, r13, r14, false);
        Matcher r3 = f56733m.matcher(r12);
        int r4 = -1;
        int r5 = -1;
        int r6 = -1;
        int r7 = -1;
        int r8 = -1;
        int r9 = -1;
    L4:
        if (r15 >= r14) goto L24;
        int r11 = a(r12, r15 + 1, r14, true);
        r3.region(r15, r11);
        if (r5 == (-1)) goto L8;
    L10:
        if (r6 == (-1)) goto L12;
    L14:
        if (r7 != (-1)) goto L18;
        Pattern r16 = f56731k;
        if (r3.usePattern(r16).matches() == false) goto L18;
        r7 = r16.pattern().indexOf(r3.group(1).toLowerCase(Locale.US)) / 4;
    L22:
        r15 = a(r12, r11 + 1, r14, false);
    L18:
        if (r4 != (-1)) goto L22;
        if (r3.usePattern(f56730j).matches() == false) goto L22;
        r4 = Integer.parseInt(r3.group(1));
        goto L22
    L12:
        if (r3.usePattern(f56732l).matches() == false) goto L14;
        r6 = Integer.parseInt(r3.group(1));
        goto L22
    L8:
        if (r3.usePattern(f56733m).matches() == false) goto L10;
        r5 = Integer.parseInt(r3.group(1));
        r8 = Integer.parseInt(r3.group(2));
        r9 = Integer.parseInt(r3.group(3));
        goto L22
    L24:
        if (r4 >= 70) goto L26;
    L28:
        if (r4 < 0) goto L33;
        if (r4 > 69) goto L33;
        r4 = r4 + 2000;
    L33:
        if (r4 < 1601) goto L59;
        if (r7 == (-1)) goto L57;
        if (r6 < 1) goto L55;
        if (r6 > 31) goto L55;
        if (r5 < 0) goto L53;
        if (r5 > 23) goto L53;
        if (r8 < 0) goto L51;
        if (r8 > 59) goto L51;
        if (r9 < 0) goto L49;
        if (r9 > 59) goto L49;
        GregorianCalendar r17 = new GregorianCalendar(com.mbridge.msdk.thrid.okhttp.internal.c.f56373p);
        r17.setLenient(false);
        r17.set(1, r4);
        r17.set(2, r7 - 1);
        r17.set(5, r6);
        r17.set(11, r5);
        r17.set(12, r8);
        r17.set(13, r9);
        r17.set(14, 0);
        return r17.getTimeInMillis();
    L49:
        throw new IllegalArgumentException();
    L51:
        throw new IllegalArgumentException();
    L53:
        throw new IllegalArgumentException();
    L55:
        throw new IllegalArgumentException();
    L57:
        throw new IllegalArgumentException();
    L59:
        throw new IllegalArgumentException();
    L26:
        if (r4 > 99) goto L28;
        r4 = r4 + 1900;
        goto L28
    }

    private static int a(String r3, int r4, int r5, boolean r6) {
    L2:
        if (r4 >= r5) goto L30;
        char r7 = r3.charAt(r4);
        if (r7 >= ' ') goto L8;
        if (r7 == '\t') goto L8;
    L25:
        boolean r8 = true;
    L27:
        if (r8 == (!r6)) goto L28;
        r4 = r4 + 1;
        goto L2
    L28:
        return r4;
    L8:
        if (r7 >= 127) goto L25;
        if (r7 < '0') goto L14;
        if (r7 <= '9') goto L25;
    L14:
        if (r7 < 'a') goto L18;
        if (r7 <= 'z') goto L25;
    L18:
        if (r7 < 'A') goto L22;
        if (r7 <= 'Z') goto L25;
    L22:
        if (r7 == ':') goto L25;
        r8 = false;
        goto L27
    L30:
        return r5;
    }

    private static String a(String r3) {
        if (r3.endsWith(".") == true) goto L13;
        if (r3.startsWith(".") == false) goto L7;
        r3 = r3.substring(1);
    L7:
        String r4 = com.mbridge.msdk.thrid.okhttp.internal.c.a(r3);
        if (r4 == null) goto L11;
        return r4;
    L11:
        throw new IllegalArgumentException();
    L13:
        throw new IllegalArgumentException();
    }

    public static List<k> a(s r4, r r5) {
        List<String> r6 = r5.c("Set-Cookie");
        int r3 = r6.size();
        ArrayList r7 = null;
        int r8 = 0;
    L3:
        if (r8 >= r3) goto L11;
        k r9 = a(r4, r6.get(r8));
        if (r9 == null) goto L10;
        if (r7 != null) goto L9;
        r7 = new ArrayList();
    L9:
        r7.add(r9);
    L10:
        r8 = r8 + 1;
        goto L3
    L11:
        if (r7 == null) goto L15;
        return Collections.unmodifiableList(r7);
    L15:
        return Collections.EMPTY_LIST;
    }

    String a(boolean r6) {
        StringBuilder r3 = new StringBuilder();
        r3.append(this.f56734a);
        r3.append('=');
        r3.append(this.f56735b);
        if (this.f56741h == false) goto L9;
        if (this.f56736c != Long.MIN_VALUE) goto L7;
        r3.append("; max-age=0");
        goto L9
    L7:
        r3.append("; expires=");
        r3.append(com.mbridge.msdk.thrid.okhttp.internal.http.d.a(new Date(this.f56736c)));
    L9:
        if (this.f56742i == true) goto L14;
        r3.append("; domain=");
        if (r6 == false) goto L13;
        r3.append(".");
    L13:
        r3.append(this.f56737d);
    L14:
        r3.append("; path=");
        r3.append(this.f56738e);
        if (this.f56739f == false) goto L18;
        r3.append("; secure");
    L18:
        if (this.f56740g == false) goto L21;
        r3.append("; httponly");
    L21:
        return r3.toString();
    }
}
