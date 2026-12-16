package com.mbridge.msdk.tracker.network;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.v0;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class t<T> implements Comparable<t<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f57079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f57080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile p f57081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f57082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, String> f57083e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f57084f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f57085g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f57086h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f57087i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f57088j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f57089k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private v.a f57090l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Integer f57091m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private u f57092n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f57093o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f57094p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f57095q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f57096r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f57097s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private x f57098t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private b.a f57099u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f57100v;

    public static final enum a extends Enum<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f57101a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f57102b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f57103c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f57104d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ a[] f57105e = null;

        static {
            f57101a = new a("LOW", 0);
            f57102b = new a("NORMAL", 1);
            f57103c = new a("HIGH", 2);
            f57104d = new a("IMMEDIATE", 3);
            f57105e = d();
        }

        private a(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ a[] d() {
            return new a[]{f57101a, f57102b, f57103c, f57104d};
        }

        public static a valueOf(String r3) {
            return (a) Enum.valueOf(a.class, r3);
        }

        public static a[] values() {
            return (a[]) f57105e.clone();
        }
    }

    public t(int r3, String r4) {
        this(r3, r4, 0);
    }

    private static int b(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L10;
        Uri r4 = Uri.parse(r3);
        if (r4 == null) goto L12;
        String r5 = r4.getHost();
        if (r5 != null) goto L9;
        return 0;
    L9:
        return r5.hashCode();
    L12:
        return 0;
    L10:
        return 0;
    }

    public final boolean A() {
        return this.f57097s;
    }

    public final boolean B() {
        return this.f57096r;
    }

    protected abstract v<T> a(q r3);

    protected abstract void a(T r3);

    public void a(String r3) {
    }

    protected b0 c(b0 r3) {
        return r3;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object r3) {
        return a((t) r3);
    }

    public b.a d() {
        return this.f57099u;
    }

    public String e() {
        if (TextUtils.isEmpty(this.f57080b) == true) goto L7;
        return this.f57080b;
    L7:
        if (this.f57079a != null) goto L9;
        this.f57079a = new com.mbridge.msdk.tracker.network.toolbox.e();
    L9:
        String r3 = this.f57079a.a(this);
        this.f57080b = r3;
        return r3;
    }

    public Map<String, String> f() {
        return Collections.EMPTY_MAP;
    }

    public int g() {
        return this.f57084f;
    }

    public p h() {
        return this.f57081c;
    }

    protected Map<String, String> i() {
        return null;
    }

    protected String j() {
        return "UTF-8";
    }

    public int k() {
        return this.f57086h;
    }

    public a l() {
        return a.f57102b;
    }

    public long m() {
        return this.f57100v;
    }

    public long n() {
        return SystemClock.elapsedRealtime() - this.f57082d;
    }

    public x o() {
        return this.f57098t;
    }

    public String p() {
        return this.f57087i;
    }

    public final int q() {
        x r3 = o();
        if (r3 != null) goto L7;
        return 30000;
    L7:
        return r3.b();
    }

    public final long r() {
        x r3 = o();
        if (r3 != null) goto L5;
        return 30000;
    L5:
        long r4 = r3.a();
        if (r4 >= 0) goto L8;
        return 30000;
    L8:
        return r4;
    }

    public int s() {
        return this.f57088j;
    }

    public String t() {
        return this.f57085g;
    }

    public String toString() {
        String r3 = "0x" + Integer.toHexString(s());
        StringBuilder r4 = new StringBuilder();
        if (v() == false) goto L5;
        String r5 = "[X] ";
    L6:
        r4.append(r5);
        r4.append(t());
        r4.append(" ");
        r4.append(r3);
        r4.append(" ");
        r4.append(l());
        r4.append(" ");
        r4.append(this.f57091m);
        return r4.toString();
    L5:
        r5 = "[ ] ";
        goto L6
    }

    public boolean u() {
        Object r3 = this.f57089k;
        monitor-enter(r3);
        boolean r4 = this.f57095q;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public boolean v() {
        Object r3 = this.f57089k;
        monitor-enter(r3);
        boolean r4 = this.f57094p;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public void w() {
        Object r3 = this.f57089k;
        monitor-enter(r3);
        this.f57095q = true;     // Catch: Throwable -> L8
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    void x() {
        Object r3 = this.f57089k;
        monitor-enter(r3);
        monitor-exit(r3);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public boolean y() {
        return true;
    }

    public final boolean z() {
        return this.f57093o;
    }

    public t(int r3, String r4, int r5) {
        this(r3, r4, r5, "un_known");
    }

    public boolean a() {
        return false;
    }

    void c(String r3) {
        u r4 = this.f57092n;
        if (r4 == null) goto L6;
        r4.c(this);
        return;
    }

    public String d(String r3) {
        if (this.f57083e != null) goto L5;
    L9:
        return "";
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L9;
        return this.f57083e.get(r3);
    }

    public t(int r3, String r4, int r5, String r6) {
        this.f57089k = new Object();
        this.f57093o = false;
        this.f57094p = false;
        this.f57095q = false;
        this.f57096r = false;
        this.f57097s = false;
        this.f57099u = null;
        this.f57100v = 0;
        this.f57084f = r3;
        this.f57085g = r4;
        this.f57086h = r5;
        this.f57087i = r6;
        a(new e());
        this.f57088j = b(r4);
        this.f57082d = SystemClock.elapsedRealtime();
    }

    public void a(v.a r3) {
        this.f57090l = r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t<?> a(x r3) {
        this.f57098t = r3;
        return this;
    }

    public String c() {
        return "application/x-www-form-urlencoded; charset=" + j();
    }

    void a(int r3) {
        u r4 = this.f57092n;
        if (r4 == null) goto L6;
        r4.a(this, r3);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final t<?> b(int r3) {
        this.f57091m = Integer.valueOf(r3);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final t<?> c(boolean r3) {
        this.f57096r = r3;
        return this;
    }

    public byte[] b() {
        Map<String, String> r3 = i();
        if (r3 != null) goto L5;
    L8:
        this.f57100v = 0;
        return null;
    L5:
        if (r3.size() <= 0) goto L8;
        byte[] r4 = a(r3, j());
        this.f57100v = r4.length;
        return r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t<?> a(u r3) {
        this.f57092n = r3;
        return this;
    }

    private byte[] a(Map<String, String> r7, String r8) {
        StringBuilder r3 = new StringBuilder();
        Iterator<Map.Entry<String, String>> r4 = r7.entrySet().iterator();     // Catch: UnsupportedEncodingException -> L12
        int r5 = 0;
    L5:
        if (r4.hasNext() == false) goto L19;
        Map.Entry<String, String> r6 = r4.next();     // Catch: UnsupportedEncodingException -> L12
        r5 = r5 + 1;     // Catch: UnsupportedEncodingException -> L12
        if (r6.getKey() == null) goto L5;
        r3.append(URLEncoder.encode(r6.getKey(), r8));     // Catch: UnsupportedEncodingException -> L12
        r3.append('=');     // Catch: UnsupportedEncodingException -> L12
        if (r6.getValue() != null) goto L14;
        String r9 = "";
    L15:
        r3.append(URLEncoder.encode(r9, r8));     // Catch: UnsupportedEncodingException -> L12
        if (r5 > (r7.size() - 1)) goto L5;
        r3.append('&');     // Catch: UnsupportedEncodingException -> L12
        goto L5
    L14:
        r9 = r6.getValue();     // Catch: UnsupportedEncodingException -> L12
        goto L15
    L19:
        if (r7.containsKey("rk") == false) goto L27;
        if (r7.containsKey("erk") == false) goto L27;
        if ("1".equals(r7.get("erk")) == false) goto L27;
        return ("p=" + URLEncoder.encode(v0.b(r3.toString(), "ebmclXzZOhtU2sRlZxGL8A"), r8)).getBytes(r8);
    L27:
        return r3.toString().getBytes(r8);
    L12:
        e = move-exception;
        throw new RuntimeException("Encoding not supported: " + r8, e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final t<?> b(boolean r3) {
        this.f57097s = r3;
        return this;
    }

    public void b(b0 r3) {
        Object r4 = this.f57089k;
        monitor-enter(r4);
        v.a r5 = this.f57090l;     // Catch: Throwable -> L9
        monitor-exit(r4);     // Catch: Throwable -> L9
        if (r5 == null) goto L14;
        r5.a(r3);
        return;
    L14:
        return;
    L9:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final t<?> a(boolean r3) {
        this.f57093o = r3;
        return this;
    }

    void a(v<?> r3) {
        Object r4 = this.f57089k;
        monitor-enter(r4);
        monitor-exit(r4);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void a(p r3) {
        this.f57081c = r3;
    }

    public void a(String r3, String r4) {
        if (this.f57083e != null) goto L6;
        this.f57083e = new HashMap();
    L6:
        if (TextUtils.isEmpty(r3) == false) goto L8;
        return;
    L8:
        if (TextUtils.isEmpty(r4) == true) goto L16;
        this.f57083e.put(r3, r4);     // Catch: Exception -> L12
        return;
    L17:
        return;
    }

    public int a(t<T> r3) {
        a r4 = l();
        a r5 = r3.l();
        if (r4 != r5) goto L7;
        return this.f57091m.intValue() - r3.f57091m.intValue();
    L7:
        return r5.ordinal() - r4.ordinal();
    }
}
