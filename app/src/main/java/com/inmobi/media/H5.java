package com.inmobi.media;

import cz.msebera.android.httpclient.message.TokenParser;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class H5 implements Closeable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Pattern f46679p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final A5 f46680q = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadPoolExecutor f46681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f46682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f46683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f46684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final File f46685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f46686f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final F5 f46687g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f46688h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashMap f46689i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f46690j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f46691k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public BufferedWriter f46692l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f46693m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f46694n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final B5 f46695o;

    static {
        f46679p = Pattern.compile("[a-z0-9_-]{1,64}");
        f46680q = new A5();
    }

    public H5(File r8, long r9, F5 r11) {
        this.f46681a = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());
        this.f46689i = new LinkedHashMap(0, 0.75f, true);
        this.f46691k = 0;
        this.f46694n = 0;
        this.f46695o = new B5(this);
        this.f46682b = r8;
        this.f46686f = 1;
        this.f46683c = new File(r8, "journal");
        this.f46684d = new File(r8, "journal.tmp");
        this.f46685e = new File(r8, "journal.bkp");
        this.f46688h = 2;
        this.f46690j = r9;
        this.f46687g = r11;
    }

    public final void a() {
        File r3 = this.f46684d;
        if (r3.exists() == true) goto L5;
    L9:
        Iterator r4 = this.f46689i.values().iterator();
    L11:
        if (r4.hasNext() == false) goto L36;
        E5 r5 = (E5) r4.next();
        int r6 = 0;
        if (r5.f46477d == null) goto L15;
        r5.f46477d = null;
    L19:
        if (r6 >= this.f46688h) goto L35;
        File r7 = r5.a(r6);
        if (r7.exists() == true) goto L23;
    L27:
        File r8 = r5.b(r6);
        if (r8.exists() == false) goto L34;
        if (r8.delete() == true) goto L34;
        throw new IOException();
    L34:
        r6 = r6 + 1;
        goto L19
    L23:
        if (r7.delete() == true) goto L27;
        throw new IOException();
    L35:
        r4.remove();
    L15:
        if (r6 >= this.f46688h) goto L11;
        this.f46691k += r5.f46475b[r6];
        r6 = r6 + 1;
        goto L15
    L36:
        return;
    L5:
        if (r3.delete() == true) goto L9;
        throw new IOException();
    }

    public final void b() {
        Gj r3 = new Gj(new FileInputStream(this.f46683c), AbstractC2817bl.f47990a);
        String r4 = r3.a();     // Catch: Throwable -> L16
        String r5 = r3.a();     // Catch: Throwable -> L16
        String r6 = r3.a();     // Catch: Throwable -> L16
        String r7 = r3.a();     // Catch: Throwable -> L16
        String r8 = r3.a();     // Catch: Throwable -> L16
        if ("libcore.io.DiskLruCache".equals(r4) == false) goto L22;
        if ("1".equals(r5) == false) goto L22;
        if (Integer.toString(this.f46686f).equals(r6) == false) goto L22;
        if (Integer.toString(this.f46688h).equals(r7) == false) goto L22;
        if ("".equals(r8) == false) goto L22;
        int r9 = 0;
    L25:
        c(r3.a());     // Catch: Throwable -> L16 EOFException -> L18
        r9 = r9 + 1;
        goto L25
    L18:
        this.f46693m = r9 - this.f46689i.size();     // Catch: Throwable -> L16
        AbstractC2817bl.a(r3);
        return;
    L22:
        throw new IOException("unexpected journal header: [" + r4 + ", " + r5 + ", " + r7 + ", " + r8 + "]");     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        AbstractC2817bl.a(r3);
        throw th;
    }

    public final void c(String r8) {
        int r3 = r8.indexOf(32);
        if (r3 == (-1)) goto L47;
        int r4 = r3 + 1;
        int r5 = r8.indexOf(32, r4);
        if (r5 != (-1)) goto L12;
        String r6 = r8.substring(r4);
        if (r3 == 6) goto L9;
    L13:
        E5 r7 = (E5) this.f46689i.get(r6);
        if (r7 != null) goto L17;
        r7 = new E5(this, r6);
        this.f46689i.put(r6, r7);
    L17:
        if (r5 == (-1)) goto L32;
        if (r3 != 5) goto L32;
        if (r8.startsWith("CLEAN") == false) goto L32;
        String[] r9 = r8.substring(r5 + 1).split(" ");
        r7.f46476c = true;
        r7.f46477d = null;
        if (r9.length != r7.f46478e.f46688h) goto L31;
        int r10 = 0;
    L48:
        if (r10 >= r9.length) goto L51;
        r7.f46475b[r10] = Long.parseLong(r9[r10]);     // Catch: NumberFormatException -> L28
        r10 = r10 + 1;
        goto L48
    L51:
        return;
    L29:
        throw new IOException("unexpected journal line: " + Arrays.toString(r9));
    L31:
        throw new IOException("unexpected journal line: " + Arrays.toString(r9));
    L32:
        if (r5 != (-1)) goto L38;
        if (r3 != 5) goto L38;
        if (r8.startsWith("DIRTY") == false) goto L38;
        r7.f46477d = new D5(this, r7);
        return;
    L38:
        if (r5 != (-1)) goto L45;
        if (r3 != 4) goto L45;
        if (r8.startsWith("READ") == false) goto L45;
        return;
    L45:
        throw new IOException("unexpected journal line: ".concat(r8));
    L9:
        if (r8.startsWith("REMOVE") == false) goto L13;
        this.f46689i.remove(r6);
        return;
    L12:
        r6 = r8.substring(r4, r5);
        goto L13
    L47:
        throw new IOException("unexpected journal line: ".concat(r8));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.f46692l != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        Iterator r3 = new ArrayList(this.f46689i.values()).iterator();     // Catch: Throwable -> L13
    L9:
        if (r3.hasNext() == false) goto L16;
        D5 r4 = ((E5) r3.next()).f46477d;     // Catch: Throwable -> L13
        if (r4 == null) goto L9;
        r4.f46414d.a(r4, false);     // Catch: Throwable -> L13
    L16:
        if (this.f46691k <= this.f46690j) goto L18;
        d((String) ((Map.Entry) this.f46689i.entrySet().iterator().next()).getKey());     // Catch: Throwable -> L13
        goto L16
    L18:
        this.f46692l.close();     // Catch: Throwable -> L13
        this.f46692l = null;     // Catch: Throwable -> L13
        monitor-exit(this);
    }

    public final synchronized void d(String r8) {
        monitor-enter(this);
    L23:
        th = move-exception;
        throw th;
    L4:
        if (this.f46692l == null) goto L46;
        if (f46679p.matcher(r8).matches() == false) goto L44;
        E5 r3 = (E5) this.f46689i.get(r8);     // Catch: Throwable -> L23
        if (r3 != null) goto L10;
    L41:
        monitor-exit(this);
        return;
    L10:
        if (r3.f46477d != null) goto L41;
        int r4 = 0;
    L14:
        if (r4 >= this.f46688h) goto L34;
        File r5 = r3.a(r4);     // Catch: Throwable -> L23
        if (this.f46687g == null) goto L27;
        Intrinsics.h(r5, "file");     // Catch: Throwable -> L23
        if (r8 == null) goto L27;
        if (r4 != 0) goto L27;
        String r6 = "";
        String r7 = AbstractC2817bl.a(new InputStreamReader(new FileInputStream(r5), AbstractC2817bl.f47991b));     // Catch: Throwable -> L23 Exception -> L49
        Intrinsics.g(r7, "readFully(...)");     // Catch: Throwable -> L23 Exception -> L49
        r6 = r7;
    L25:
        Map r9 = MapsKt.p(new Pair[]{TuplesKt.a("urlKey", r8), TuplesKt.a("url", r6)});     // Catch: Throwable -> L23
        Wj r10 = Wj.f47662a;     // Catch: Throwable -> L23
        Wj.b("ResourceDiskCacheFileEvicted", r9, EnumC2790ak.f47917a);     // Catch: Throwable -> L23
    L27:
        if (r5.exists() == false) goto L33;
        if (r5.delete() == true) goto L33;
        throw new IOException("failed to delete " + r5);     // Catch: Throwable -> L23
    L33:
        long r11 = this.f46691k;     // Catch: Throwable -> L23
        long[] r12 = r3.f46475b;     // Catch: Throwable -> L23
        this.f46691k = r11 - r12[r4];     // Catch: Throwable -> L23
        r12[r4] = 0;     // Catch: Throwable -> L23
        r4 = r4 + 1;     // Catch: Throwable -> L23
        goto L14
    L34:
        this.f46693m++;     // Catch: Throwable -> L23
        this.f46692l.append("REMOVE " + r8 + '\n');     // Catch: Throwable -> L23
        this.f46689i.remove(r8);     // Catch: Throwable -> L23
        int r13 = this.f46693m;     // Catch: Throwable -> L23
        if (r13 >= 2000) goto L37;
    L39:
        monitor-exit(this);
        return;
    L37:
        if (r13 < this.f46689i.size()) goto L39;
        this.f46681a.submit(this.f46695o);     // Catch: Throwable -> L23
        goto L39
    L44:
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + r8 + "\"");     // Catch: Throwable -> L23
    L46:
        throw new IllegalStateException("cache is closed");     // Catch: Throwable -> L23
    }

    public final D5 a(String r5) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.f46692l == null) goto L23;
        if (f46679p.matcher(r5).matches() == false) goto L21;
        E5 r3 = (E5) this.f46689i.get(r5);     // Catch: Throwable -> L10
        if (r3 != null) goto L13;
        r3 = new E5(this, r5);     // Catch: Throwable -> L10
        this.f46689i.put(r5, r3);     // Catch: Throwable -> L10
    L17:
        D5 r4 = new D5(this, r3);     // Catch: Throwable -> L10
        r3.f46477d = r4;     // Catch: Throwable -> L10
        this.f46692l.write("DIRTY " + r5 + '\n');     // Catch: Throwable -> L10
        this.f46692l.flush();     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        return r4;
    L13:
        if (r3.f46477d == null) goto L17;
        monitor-exit(this);
        return null;
    L21:
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + r5 + "\"");     // Catch: Throwable -> L10
    L23:
        throw new IllegalStateException("cache is closed");     // Catch: Throwable -> L10
    }

    public final synchronized G5 b(String r8) {
        monitor-enter(this);
    L22:
        th = move-exception;
        throw th;
    L4:
        if (this.f46692l == null) goto L46;
        if (f46679p.matcher(r8).matches() == false) goto L44;
        E5 r3 = (E5) this.f46689i.get(r8);     // Catch: Throwable -> L22
        if (r3 != null) goto L13;
        monitor-exit(this);
        return null;
    L13:
        if (r3.f46476c == true) goto L16;
        monitor-exit(this);
        return null;
    L16:
        InputStream[] r4 = new InputStream[this.f46688h];     // Catch: Throwable -> L22
        int r5 = 0;
        int r6 = 0;
    L49:
        if (r6 >= this.f46688h) goto L24;
        r4[r6] = new FileInputStream(r3.a(r6));     // Catch: Throwable -> L22 FileNotFoundException -> L32
        r6 = r6 + 1;
        goto L49
        goto L33
    L24:
        this.f46693m++;     // Catch: Throwable -> L22
        this.f46692l.append("READ " + r8 + '\n');     // Catch: Throwable -> L22
        int r9 = this.f46693m;     // Catch: Throwable -> L22
        if (r9 >= 2000) goto L27;
    L29:
        G5 r10 = new G5(r4);     // Catch: Throwable -> L22
        monitor-exit(this);
        return r10;
    L27:
        if (r9 < this.f46689i.size()) goto L29;
        this.f46681a.submit(this.f46695o);     // Catch: Throwable -> L22
    L33:
        if (this.f46687g == null) goto L36;
        Intrinsics.h(r8, "key");     // Catch: Throwable -> L22
        Map r11 = MapsKt.p(new Pair[]{TuplesKt.a("urlKey", r8)});     // Catch: Throwable -> L22
        Wj r7 = Wj.f47662a;     // Catch: Throwable -> L22
        Wj.b("ResourceDiskCacheFileMissing", r11, EnumC2790ak.f47917a);     // Catch: Throwable -> L22
    L36:
        if (r5 >= this.f46688h) goto L42;
        InputStream r12 = r4[r5];     // Catch: Throwable -> L22
        if (r12 == null) goto L42;
        AbstractC2817bl.a(r12);     // Catch: Throwable -> L22
        r5 = r5 + 1;
    L42:
        return null;
    L44:
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + r8 + "\"");     // Catch: Throwable -> L22
    L46:
        throw new IllegalStateException("cache is closed");     // Catch: Throwable -> L22
    }

    public final synchronized void c() {
        monitor-enter(this);
        BufferedWriter r3 = this.f46692l;     // Catch: Throwable -> L6
        if (r3 == null) goto L8;
        r3.close();     // Catch: Throwable -> L6
    L8:
        BufferedWriter r4 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f46684d), AbstractC2817bl.f47990a));     // Catch: Throwable -> L6
        r4.write("libcore.io.DiskLruCache");     // Catch: Throwable -> L15
        r4.write("\n");     // Catch: Throwable -> L15
        r4.write("1");     // Catch: Throwable -> L15
        r4.write("\n");     // Catch: Throwable -> L15
        r4.write(Integer.toString(this.f46686f));     // Catch: Throwable -> L15
        r4.write("\n");     // Catch: Throwable -> L15
        r4.write(Integer.toString(this.f46688h));     // Catch: Throwable -> L15
        r4.write("\n");     // Catch: Throwable -> L15
        r4.write("\n");     // Catch: Throwable -> L15
        Iterator r5 = this.f46689i.values().iterator();     // Catch: Throwable -> L15
    L10:
        if (r5.hasNext() == false) goto L22;
        E5 r6 = (E5) r5.next();     // Catch: Throwable -> L15
        if (r6.f46477d != null) goto L14;
        StringBuilder r7 = new StringBuilder();     // Catch: Throwable -> L15
        r7.append("CLEAN ");     // Catch: Throwable -> L15
        r7.append(r6.f46474a);     // Catch: Throwable -> L15
        StringBuilder r8 = new StringBuilder();     // Catch: Throwable -> L15
        long[] r9 = r6.f46475b;     // Catch: Throwable -> L15
        int r10 = r9.length;     // Catch: Throwable -> L15
        int r11 = 0;
    L18:
        if (r11 >= r10) goto L20;
        long r12 = r9[r11];     // Catch: Throwable -> L15
        r8.append(TokenParser.SP);     // Catch: Throwable -> L15
        r8.append(r12);     // Catch: Throwable -> L15
        r11 = r11 + 1;     // Catch: Throwable -> L15
        goto L18
    L20:
        r7.append(r8.toString());     // Catch: Throwable -> L15
        r7.append('\n');     // Catch: Throwable -> L15
        r4.write(r7.toString());     // Catch: Throwable -> L15
        goto L10
    L14:
        r4.write("DIRTY " + r6.f46474a + '\n');     // Catch: Throwable -> L15
        goto L10
    L22:
        r4.close();     // Catch: Throwable -> L6
        if (this.f46683c.exists() == false) goto L37;
        File r13 = this.f46683c;     // Catch: Throwable -> L6
        File r14 = this.f46685e;     // Catch: Throwable -> L6
        if (r14.exists() == false) goto L32;
        if (r14.delete() == true) goto L32;
        throw new IOException();     // Catch: Throwable -> L6
    L32:
        if (r13.renameTo(r14) == true) goto L37;
        throw new IOException();     // Catch: Throwable -> L6
    L37:
        if (this.f46684d.renameTo(this.f46683c) == false) goto L42;
        this.f46685e.delete();     // Catch: Throwable -> L6
        this.f46692l = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f46683c, true), AbstractC2817bl.f47990a));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L42:
        throw new IOException();     // Catch: Throwable -> L6
    L15:
        th = move-exception;
        r4.close();     // Catch: Throwable -> L6
        throw th;     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void a(D5 r10, boolean r11) {
        monitor-enter(this);
        E5 r3 = r10.f46411a;     // Catch: Throwable -> L19
        if (r3.f46477d != r10) goto L62;
        int r4 = 0;
        if (r11 == true) goto L8;
    L24:
        int r12 = 0;
    L26:
        if (r12 >= this.f46688h) goto L40;
        File r5 = r3.b(r12);     // Catch: Throwable -> L19
        if (r11 == false) goto L33;
        if (r5.exists() == false) goto L39;
        File r6 = r3.a(r12);     // Catch: Throwable -> L19
        r5.renameTo(r6);     // Catch: Throwable -> L19
        long r7 = r3.f46475b[r12];     // Catch: Throwable -> L19
        long r8 = r6.length();     // Catch: Throwable -> L19
        r3.f46475b[r12] = r8;     // Catch: Throwable -> L19
        this.f46691k = (this.f46691k - r7) + r8;     // Catch: Throwable -> L19
    L39:
        r12 = r12 + 1;     // Catch: Throwable -> L19
        goto L26
    L33:
        if (r5.exists() == false) goto L39;
        if (r5.delete() == true) goto L39;
        throw new IOException();     // Catch: Throwable -> L19
    L40:
        this.f46693m++;     // Catch: Throwable -> L19
        r3.f46477d = null;     // Catch: Throwable -> L19
        if ((r3.f46476c | r11) == false) goto L48;
        r3.f46476c = true;     // Catch: Throwable -> L19
        BufferedWriter r13 = this.f46692l;     // Catch: Throwable -> L19
        StringBuilder r9 = new StringBuilder("CLEAN ");     // Catch: Throwable -> L19
        r9.append(r3.f46474a);     // Catch: Throwable -> L19
        StringBuilder r14 = new StringBuilder();     // Catch: Throwable -> L19
        long[] r15 = r3.f46475b;     // Catch: Throwable -> L19
        int r16 = r15.length;     // Catch: Throwable -> L19
    L43:
        if (r4 >= r16) goto L45;
        long r17 = r15[r4];     // Catch: Throwable -> L19
        r14.append(TokenParser.SP);     // Catch: Throwable -> L19
        r14.append(r17);     // Catch: Throwable -> L19
        r4 = r4 + 1;     // Catch: Throwable -> L19
        goto L43
    L45:
        r9.append(r14.toString());     // Catch: Throwable -> L19
        r9.append('\n');     // Catch: Throwable -> L19
        r13.write(r9.toString());     // Catch: Throwable -> L19
        if (r11 == false) goto L49;
        this.f46694n++;     // Catch: Throwable -> L19
    L49:
        this.f46692l.flush();     // Catch: Throwable -> L19
        if (this.f46691k > this.f46690j) goto L58;
        int r18 = this.f46693m;     // Catch: Throwable -> L19
        if (r18 >= 2000) goto L54;
    L56:
        monitor-exit(this);
        return;
    L54:
        if (r18 < this.f46689i.size()) goto L56;
    L58:
        this.f46681a.submit(this.f46695o);     // Catch: Throwable -> L19
        monitor-exit(this);
        return;
    L48:
        this.f46689i.remove(r3.f46474a);     // Catch: Throwable -> L19
        this.f46692l.write("REMOVE " + r3.f46474a + '\n');     // Catch: Throwable -> L19
        goto L49
    L8:
        if (r3.f46476c == true) goto L24;
        int r19 = 0;
    L11:
        if (r19 >= this.f46688h) goto L24;
        if (r10.f46412b[r19] == false) goto L22;
        if (r3.b(r19).exists() == false) goto L16;
        r19 = r19 + 1;
        goto L11
    L16:
        r10.f46414d.a(r10, false);     // Catch: Throwable -> L19
        monitor-exit(this);
        return;
    L22:
        r10.f46414d.a(r10, false);     // Catch: Throwable -> L19
        throw new IllegalStateException("Newly created entry didn't create value for index " + r19);     // Catch: Throwable -> L19
    L62:
        throw new IllegalStateException("CurrentEditor of Entry didn't match with CurrentEditor instance.");     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }
}
