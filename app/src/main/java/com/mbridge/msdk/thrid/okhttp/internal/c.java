package com.mbridge.msdk.thrid.okhttp.internal;

import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.thrid.okhttp.b0;
import com.mbridge.msdk.thrid.okhttp.r;
import com.mbridge.msdk.thrid.okhttp.z;
import com.mbridge.msdk.thrid.okio.e;
import com.mbridge.msdk.thrid.okio.f;
import com.mbridge.msdk.thrid.okio.s;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Method;
import java.net.IDN;
import java.net.InetAddress;
import java.net.Socket;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f56358a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f56359b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b0 f56360c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z f56361d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final f f56362e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final f f56363f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final f f56364g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final f f56365h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final f f56366i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Charset f56367j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Charset f56368k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Charset f56369l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Charset f56370m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Charset f56371n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Charset f56372o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final TimeZone f56373p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Comparator<String> f56374q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Method f56375r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Pattern f56376s = null;

    static class a implements Comparator<String> {
        a() {
        }

        public int a(String r3, String r4) {
            return r3.compareTo(r4);
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(String r3, String r4) {
            return a(r3, r4);
        }
    }

    static class b implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f56377a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f56378b;

        b(String r3, boolean r4) {
            this.f56377a = r3;
            this.f56378b = r4;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r3) {
            Thread r4 = new Thread(r3, this.f56377a);
            r4.setDaemon(this.f56378b);
            return r4;
        }
    }

    static {
        byte[] r3 = new byte[0];
        f56358a = r3;
        f56359b = new String[0];
        Method r4 = null;
        f56360c = b0.a(null, r3);
        f56361d = z.a(null, r3);
        f56362e = f.a("efbbbf");
        f56363f = f.a("feff");
        f56364g = f.a("fffe");
        f56365h = f.a("0000ffff");
        f56366i = f.a("ffff0000");
        f56367j = Charset.forName("UTF-8");
        f56368k = Charset.forName("ISO-8859-1");
        f56369l = Charset.forName("UTF-16BE");
        f56370m = Charset.forName("UTF-16LE");
        f56371n = Charset.forName("UTF-32BE");
        f56372o = Charset.forName("UTF-32LE");
        f56373p = TimeZone.getTimeZone("GMT");
        f56374q = new a();
        r4 = Throwable.class.getDeclaredMethod("addSuppressed", new Class[]{Throwable.class});     // Catch: Exception -> L6
    L4:
        f56375r = r4;
        f56376s = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    }

    public static int a(char r3) {
        if (r3 < '0') goto L9;
        if (r3 > '9') goto L9;
        return r3 - '0';
    L9:
        if (r3 < 'a') goto L15;
        if (r3 > 'f') goto L15;
        return r3 - 'W';
    L15:
        if (r3 >= 'A') goto L17;
        return -1;
    L17:
        if (r3 <= 'F') goto L19;
        return -1;
    L19:
        return r3 - '7';
    }

    public static boolean b(s r11, int r12, TimeUnit r13) throws IOException {
        long r3 = System.nanoTime();
        if (r11.b().d() == false) goto L5;
        long r5 = r11.b().c() - r3;
    L6:
        r11.b().a(Math.min(r5, r13.toNanos(r12)) + r3);
        com.mbridge.msdk.thrid.okio.c r14 = new com.mbridge.msdk.thrid.okio.c();     // Catch: Throwable -> L12 InterruptedIOException -> L25
    L9:
        if (r11.b(r14, 8192) == (-1)) goto L15;
        r14.k();     // Catch: Throwable -> L12 InterruptedIOException -> L25
        goto L26
    L15:
        if (r5 != Long.MAX_VALUE) goto L18;
        r11.b().a();
        return true;
    L18:
        r11.b().a(r3 + r5);
        return true;
    L12:
        th = move-exception;
        if (r5 != Long.MAX_VALUE) goto L23;
        r11.b().a();
    L24:
        throw th;
    L23:
        r11.b().a(r3 + r5);
    L26:
        if (r5 != Long.MAX_VALUE) goto L28;
        r11.b().a();
        return false;
    L28:
        r11.b().a(r3 + r5);
        return false;
    L5:
        r5 = Long.MAX_VALUE;
        goto L6
    }

    public static int c(String r3, int r4, int r5) {
        int r6 = r5 - 1;
    L3:
        if (r6 < r4) goto L17;
        char r7 = r3.charAt(r6);
        if (r7 == '\t') goto L16;
        if (r7 == '\n') goto L16;
        if (r7 == '\f') goto L16;
        if (r7 == '\r') goto L16;
        if (r7 == ' ') goto L16;
        return r6 + 1;
    L16:
        r6 = r6 - 1;
        goto L3
    L17:
        return r4;
    }

    public static String d(String r3, int r4, int r5) {
        int r6 = b(r3, r4, r5);
        return r3.substring(r6, c(r3, r6, r5));
    }

    public static void a(Throwable r3, Throwable r4) {
        Method r5 = f56375r;
        if (r5 == null) goto L9;
        r5.invoke(r3, new Object[]{r4});     // Catch: Throwable -> L6
        return;
    L10:
        return;
    }

    public static int c(String r4) {
        int r3 = r4.length();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L11;
        char r6 = r4.charAt(r5);
        if (r6 <= 31) goto L10;
        if (r6 >= 127) goto L10;
        r5 = r5 + 1;
    L10:
        return r5;
    L11:
        return -1;
    }

    public static void a(long r4, long r6, long r8) {
        if ((r6 | r8) < 0) goto L10;
        if (r6 > r4) goto L10;
        if ((r4 - r6) < r8) goto L10;
        return;
    L10:
        throw new ArrayIndexOutOfBoundsException();
    }

    public static boolean d(String r3) {
        return f56376s.matcher(r3).matches();
    }

    public static boolean a(Object r3, Object r4) {
        if (r3 == r4) goto L9;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.equals(r4) == true) goto L12;
        return false;
    L12:
        return true;
    L9:
        return true;
    }

    public static void a(Closeable r3) {
        if (r3 != null) goto L9;
        return;
    L9:
        r3.close();     // Catch: Exception -> L8 RuntimeException -> L5
        return;
    L5:
        e = move-exception;
        throw e;
    }

    public static void a(Socket r3) {
        if (r3 != null) goto L17;
        return;
    L17:
        r3.close();     // Catch: RuntimeException -> L5 AssertionError -> L10 Exception -> L16
        return;
    L10:
        e = move-exception;
        if (a(e) == true) goto L20;
        throw e;
    L20:
        return;
    L5:
        e = move-exception;
        if ("bio == null".equals(e.getMessage()) == true) goto L19;
        throw e;
    L19:
        return;
    }

    public static boolean a(s r3, int r4, TimeUnit r5) {
        return b(r3, r4, r5);
    L4:
        return false;
    }

    public static <T> List<T> a(List<T> r3) {
        return Collections.unmodifiableList(new ArrayList(r3));
    }

    public static <K, V> Map<K, V> a(Map<K, V> r3) {
        if (r3.isEmpty() == false) goto L7;
        return Collections.EMPTY_MAP;
    L7:
        return Collections.unmodifiableMap(new LinkedHashMap(r3));
    }

    public static boolean b(Comparator<String> r7, String[] r8, String[] r9) {
        if (r8 == null) goto L20;
        if (r9 == null) goto L20;
        if (r8.length == 0) goto L20;
        if (r9.length == 0) goto L20;
        int r3 = r8.length;
        int r4 = 0;
    L11:
        if (r4 >= r3) goto L20;
        String r5 = r8[r4];
        int r6 = r9.length;
        int r10 = 0;
    L13:
        if (r10 >= r6) goto L19;
        if (r7.compare(r5, r9[r10]) == 0) goto L16;
        r10 = r10 + 1;
        goto L13
    L16:
        return true;
    L19:
        r4 = r4 + 1;
    L20:
        return false;
    }

    public static <T> List<T> a(T... r3) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) r3.clone()));
    }

    public static ThreadFactory a(String r3, boolean r4) {
        return new b(r3, r4);
    }

    public static String[] a(Comparator<? super String> r8, String[] r9, String[] r10) {
        ArrayList r3 = new ArrayList();
        int r4 = r9.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L12;
        String r6 = r9[r5];
        int r7 = r10.length;
        int r11 = 0;
    L5:
        if (r11 >= r7) goto L10;
        if (r8.compare(r6, r10[r11]) == 0) goto L8;
        r11 = r11 + 1;
        goto L5
    L8:
        r3.add(r6);
    L10:
        r5 = r5 + 1;
        goto L3
    L12:
        return (String[]) r3.toArray(new String[r3.size()]);
    }

    public static int b(String r3, int r4, int r5) {
    L2:
        if (r4 >= r5) goto L15;
        char r6 = r3.charAt(r4);
        if (r6 == '\t') goto L14;
        if (r6 == '\n') goto L14;
        if (r6 == '\f') goto L14;
        if (r6 == '\r') goto L14;
        if (r6 == ' ') goto L14;
        return r4;
    L14:
        r4 = r4 + 1;
        goto L2
    L15:
        return r5;
    }

    private static boolean b(String r5) {
        int r3 = 0;
    L4:
        if (r3 >= r5.length()) goto L15;
        char r4 = r5.charAt(r3);
        if (r4 <= 31) goto L14;
        if (r4 >= 127) goto L14;
        if (" #%/:?@[\\]".indexOf(r4) != (-1)) goto L12;
        r3 = r3 + 1;
        goto L4
    L12:
        return true;
    L14:
        return true;
    L15:
        return false;
    }

    public static r b(List<com.mbridge.msdk.thrid.okhttp.internal.http2.c> r4) {
        r.a r3 = new r.a();
        Iterator<com.mbridge.msdk.thrid.okhttp.internal.http2.c> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L7;
        com.mbridge.msdk.thrid.okhttp.internal.http2.c r6 = r5.next();
        com.mbridge.msdk.thrid.okhttp.internal.a.f56356a.a(r3, r6.f56516a.m(), r6.f56517b.m());
        goto L4
    L7:
        return r3.a();
    }

    public static String a(com.mbridge.msdk.thrid.okhttp.s r3, boolean r4) {
        if (r3.g().contains(":") == false) goto L5;
        String r5 = "[" + r3.g() + "]";
    L6:
        if (r4 == true) goto L12;
        if (r3.j() != com.mbridge.msdk.thrid.okhttp.s.a(r3.m())) goto L12;
        return r5;
    L12:
        return r5 + ":" + r3.j();
    L5:
        r5 = r3.g();
        goto L6
    }

    public static boolean a(AssertionError r3) {
        if (r3.getCause() != null) goto L5;
        return false;
    L5:
        if (r3.getMessage() != null) goto L7;
        return false;
    L7:
        if (r3.getMessage().contains("getsockname failed") == false) goto L13;
        return true;
    L13:
        return false;
    }

    public static int a(Comparator<String> r3, String[] r4, String r5) {
        int r6 = r4.length;
        int r7 = 0;
    L3:
        if (r7 >= r6) goto L8;
        if (r3.compare(r4[r7], r5) == 0) goto L6;
        r7 = r7 + 1;
        goto L3
    L6:
        return r7;
    L8:
        return -1;
    }

    public static String[] a(String[] r4, String r5) {
        int r3 = r4.length;
        String[] r6 = new String[r3 + 1];
        System.arraycopy(r4, 0, r6, 0, r4.length);
        r6[r3] = r5;
        return r6;
    }

    public static int a(String r3, int r4, int r5, String r6) {
    L2:
        if (r4 >= r5) goto L7;
        if (r6.indexOf(r3.charAt(r4)) != (-1)) goto L5;
        r4 = r4 + 1;
        goto L2
    L5:
        return r4;
    L7:
        return r5;
    }

    public static int a(String r3, int r4, int r5, char r6) {
    L2:
        if (r4 >= r5) goto L7;
        if (r3.charAt(r4) == r6) goto L5;
        r4 = r4 + 1;
        goto L2
    L5:
        return r4;
    L7:
        return r5;
    }

    public static String a(String r3) {
        if (r3.contains(":") == true) goto L5;
        String r4 = IDN.toASCII(r3).toLowerCase(Locale.US);     // Catch: IllegalArgumentException -> L25
        if (r4.isEmpty() == false) goto L21;
        return null;
    L21:
        if (b(r4) == false) goto L24;
        return null;
    L24:
        return r4;
    L25:
        return null;
    L5:
        if (r3.startsWith("[") == true) goto L7;
    L9:
        InetAddress r5 = a(r3, 0, r3.length());
    L10:
        if (r5 != null) goto L12;
        return null;
    L12:
        byte[] r6 = r5.getAddress();
        if (r6.length != 16) goto L17;
        return a(r6);
    L17:
        throw new AssertionError("Invalid IPv6 address: '" + r3 + "'");
    L7:
        if (r3.endsWith("]") == false) goto L9;
        r5 = a(r3, 1, r3.length() - 1);
        goto L10
    }

    public static String a(String r3, Object... r4) {
        return String.format(Locale.US, r3, r4);
    }

    public static Charset a(e r4, Charset r5) throws IOException {
        f r3 = f56362e;
        if (r4.a(0, r3) == false) goto L6;
        r4.skip(r3.j());
        return f56367j;
    L6:
        f r6 = f56363f;
        if (r4.a(0, r6) == false) goto L10;
        r4.skip(r6.j());
        return f56369l;
    L10:
        f r7 = f56364g;
        if (r4.a(0, r7) == false) goto L14;
        r4.skip(r7.j());
        return f56370m;
    L14:
        f r8 = f56365h;
        if (r4.a(0, r8) == false) goto L18;
        r4.skip(r8.j());
        return f56371n;
    L18:
        f r9 = f56366i;
        if (r4.a(0, r9) == false) goto L22;
        r4.skip(r9.j());
        return f56372o;
    L22:
        return r5;
    }

    public static int a(String r5, long r6, TimeUnit r8) {
        if (r6 < 0) goto L20;
        if (r8 == null) goto L18;
        long r7 = r8.toMillis(r6);
        if (r7 > 2147483647L) goto L16;
        if (r7 != 0) goto L14;
        if (r6 <= 0) goto L14;
        throw new IllegalArgumentException(r5 + " too small.");
    L14:
        return (int) r7;
    L16:
        throw new IllegalArgumentException(r5 + " too large.");
    L18:
        throw new NullPointerException("unit == null");
    L20:
        throw new IllegalArgumentException(r5 + " < 0");
    }

    public static AssertionError a(String r3, Exception r4) {
        AssertionError r5 = new AssertionError(r3);
        r5.initCause(r4);     // Catch: IllegalStateException -> L5
    L4:
        return r5;
    }

    @Nullable
    private static InetAddress a(String r12, int r13, int r14) {
        byte[] r3 = new byte[16];
        int r4 = 0;
        int r5 = -1;
        int r6 = -1;
    L4:
        if (r13 >= r14) goto L42;
        if (r4 == 16) goto L6;
        int r8 = r13 + 2;
        if (r8 <= r14) goto L10;
    L17:
        if (r4 != 0) goto L19;
    L21:
        r6 = r13;
    L29:
        int r9 = 0;
        r13 = r6;
    L30:
        if (r13 >= r14) goto L35;
        int r10 = a(r12.charAt(r13));
        if (r10 == (-1)) goto L35;
        r9 = (r9 << 4) + r10;
        r13 = r13 + 1;
    L35:
        int r11 = r13 - r6;
        if (r11 == 0) goto L41;
        if (r11 > 4) goto L41;
        int r7 = r4 + 1;
        r3[r4] = (byte) ((r9 >>> 8) & 255);
        r4 = r4 + 2;
        r3[r7] = (byte) (r9 & 255);
    L41:
        return null;
    L19:
        if (r12.regionMatches(r13, ":", 0, 1) == false) goto L23;
        r13 = r13 + 1;
        goto L21
    L23:
        if (r12.regionMatches(r13, ".", 0, 1) == true) goto L25;
        return null;
    L25:
        if (a(r12, r6, r14, r3, r4 - 2) == true) goto L27;
        return null;
    L27:
        r4 = r4 + 2;
        goto L42
    L10:
        if (r12.regionMatches(r13, "::", 0, 2) == false) goto L17;
        if (r5 != (-1)) goto L12;
        r4 = r4 + 2;
        r5 = r4;
        if (r8 == r14) goto L42;
        r6 = r8;
        goto L29
    L12:
        return null;
    L6:
        return null;
    L42:
        if (r4 == 16) goto L50;
        if (r5 != (-1)) goto L45;
        return null;
    L45:
        int r15 = r4 - r5;
        System.arraycopy(r3, r5, r3, 16 - r15, r15);
        Arrays.fill(r3, r5, (16 - r4) + r5, (byte) 0);
    L50:
        return InetAddress.getByAddress(r3);
    L49:
        throw new AssertionError();
    }

    private static boolean a(String r7, int r8, int r9, byte[] r10, int r11) {
        int r3 = r11;
    L4:
        if (r8 >= r9) goto L32;
        if (r3 == r10.length) goto L7;
        if (r3 != r11) goto L10;
    L13:
        int r4 = r8;
        int r5 = 0;
    L14:
        if (r4 >= r9) goto L28;
        char r6 = r7.charAt(r4);
        if (r6 < '0') goto L28;
        if (r6 > '9') goto L28;
        if (r5 != 0) goto L23;
        if (r8 == r4) goto L23;
        return false;
    L23:
        r5 = ((r5 * 10) + r6) - 48;
        if (r5 > 255) goto L25;
        r4 = r4 + 1;
        goto L14
    L25:
        return false;
    L28:
        if ((r4 - r8) == 0) goto L29;
        r10[r3] = (byte) r5;
        r3 = r3 + 1;
        r8 = r4;
        goto L4
    L29:
        return false;
    L10:
        if (r7.charAt(r8) != '.') goto L11;
        r8 = r8 + 1;
        goto L13
    L11:
        return false;
    L7:
        return false;
    L32:
        if (r3 == (r11 + 4)) goto L34;
        return false;
    L34:
        return true;
    }

    private static String a(byte[] r8) {
        int r3 = -1;
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
    L4:
        if (r5 >= r8.length) goto L18;
        int r7 = r5;
    L6:
        if (r7 >= 16) goto L12;
        if (r8[r7] != 0) goto L12;
        if (r8[r7 + 1] != 0) goto L12;
        r7 = r7 + 2;
    L12:
        int r9 = r7 - r5;
        if (r9 <= r6) goto L17;
        if (r9 < 4) goto L17;
        r3 = r5;
        r6 = r9;
    L17:
        r5 = r7 + 2;
        goto L4
    L18:
        com.mbridge.msdk.thrid.okio.c r10 = new com.mbridge.msdk.thrid.okio.c();
    L20:
        if (r4 >= r8.length) goto L30;
        if (r4 == r3) goto L23;
        if (r4 <= 0) goto L28;
        r10.c(58);
    L28:
        r10.i(((r8[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (r8[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        r4 = r4 + 2;
        goto L20
    L23:
        r10.c(58);
        r4 = r4 + r6;
        if (r4 != 16) goto L20;
        r10.c(58);
        goto L20
    L30:
        return r10.p();
    }

    public static X509TrustManager a() {
        TrustManagerFactory r3 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());     // Catch: GeneralSecurityException -> L10
        r3.init(null);     // Catch: GeneralSecurityException -> L10
        TrustManager[] r4 = r3.getTrustManagers();     // Catch: GeneralSecurityException -> L10
        if (r4.length != 1) goto L9;
        TrustManager r5 = r4[0];     // Catch: GeneralSecurityException -> L10
        if ((r5 instanceof X509TrustManager) == false) goto L9;
        return (X509TrustManager) r5;
    L9:
        throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(r4));     // Catch: GeneralSecurityException -> L10
    L10:
        e = move-exception;
        throw a("No System TLS", e);
    }
}
