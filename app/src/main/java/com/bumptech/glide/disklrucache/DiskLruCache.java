package com.bumptech.glide.disklrucache;

import android.os.Build;
import android.os.StrictMode;
import cz.msebera.android.httpclient.message.TokenParser;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class DiskLruCache implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f24446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f24447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f24448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final File f24449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f24450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f24451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f24452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f24453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Writer f24454i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final LinkedHashMap f24455j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f24456k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f24457l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final ThreadPoolExecutor f24458m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Callable f24459n;

    private static final class DiskLruCacheThreadFactory implements ThreadFactory {
        private DiskLruCacheThreadFactory() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable r3) {
            monitor-enter(this);
            Thread r4 = new Thread(r3, "glide-disk-lru-cache-thread");     // Catch: Throwable -> L6
            r4.setPriority(1);     // Catch: Throwable -> L6
            monitor-exit(this);
            return r4;
        L6:
            th = move-exception;
            throw th;
        }

        /* synthetic */ DiskLruCacheThreadFactory(AnonymousClass1 r3) {
            this();
        }
    }

    public final class Editor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Entry f24461a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f24462b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f24463c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DiskLruCache f24464d;

        /* synthetic */ Editor(DiskLruCache r3, Entry r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ Entry c(Editor r3) {
            return r3.f24461a;
        }

        static /* synthetic */ boolean[] d(Editor r3) {
            return r3.f24462b;
        }

        public void a() {
            DiskLruCache.e(this.f24464d, this, false);
        }

        public void b() {
            if (this.f24463c == true) goto L9;
            a();     // Catch: IOException -> L6
            return;
        L10:
            return;
        }

        public void e() {
            DiskLruCache.e(this.f24464d, this, true);
            this.f24463c = true;
        }

        public File f(int r4) {
            DiskLruCache r3 = this.f24464d;
            monitor-enter(r3);
        L9:
            th = move-exception;
            throw th;
        L5:
            if (Entry.g(this.f24461a) != this) goto L15;
            if (Entry.e(this.f24461a) == true) goto L11;
            this.f24462b[r4] = true;     // Catch: Throwable -> L9
        L11:
            File r5 = this.f24461a.k(r4);     // Catch: Throwable -> L9
            DiskLruCache.d(this.f24464d).mkdirs();     // Catch: Throwable -> L9
            monitor-exit(r3);     // Catch: Throwable -> L9
            return r5;
        L15:
            throw new IllegalStateException();     // Catch: Throwable -> L9
        }

        private Editor(DiskLruCache r3, Entry r4) {
            this.f24464d = r3;
            this.f24461a = r4;
            if (Entry.e(r4) == false) goto L5;
            boolean[] r5 = null;
        L6:
            this.f24462b = r5;
            return;
        L5:
            r5 = new boolean[DiskLruCache.b(r3)];
            goto L6
        }
    }

    private final class Entry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f24465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f24466b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        File[] f24467c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        File[] f24468d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f24469e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Editor f24470f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f24471g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ DiskLruCache f24472h;

        /* synthetic */ Entry(DiskLruCache r3, String r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ long[] a(Entry r3) {
            return r3.f24466b;
        }

        static /* synthetic */ String b(Entry r3) {
            return r3.f24465a;
        }

        static /* synthetic */ long c(Entry r3) {
            return r3.f24471g;
        }

        static /* synthetic */ long d(Entry r3, long r4) {
            r3.f24471g = r4;
            return r4;
        }

        static /* synthetic */ boolean e(Entry r3) {
            return r3.f24469e;
        }

        static /* synthetic */ boolean f(Entry r3, boolean r4) {
            r3.f24469e = r4;
            return r4;
        }

        static /* synthetic */ Editor g(Entry r3) {
            return r3.f24470f;
        }

        static /* synthetic */ Editor h(Entry r3, Editor r4) {
            r3.f24470f = r4;
            return r4;
        }

        static /* synthetic */ void i(Entry r3, String[] r4) {
            r3.n(r4);
        }

        private IOException m(String[] r4) {
            throw new IOException("unexpected journal line: " + Arrays.toString(r4));
        }

        private void n(String[] r5) {
            if (r5.length != DiskLruCache.b(this.f24472h)) goto L13;
            int r3 = 0;
        L14:
            if (r3 >= r5.length) goto L9;
            this.f24466b[r3] = Long.parseLong(r5[r3]);     // Catch: NumberFormatException -> L10
            r3 = r3 + 1;
            goto L14
        L9:
            return;
        L11:
            throw m(r5);
        L13:
            throw m(r5);
        }

        public File j(int r3) {
            return this.f24467c[r3];
        }

        public File k(int r3) {
            return this.f24468d[r3];
        }

        public String l() {
            StringBuilder r3 = new StringBuilder();
            long[] r4 = this.f24466b;
            int r5 = r4.length;
            int r6 = 0;
        L3:
            if (r6 >= r5) goto L6;
            long r7 = r4[r6];
            r3.append(TokenParser.SP);
            r3.append(r7);
            r6 = r6 + 1;
            goto L3
        L6:
            return r3.toString();
        }

        private Entry(DiskLruCache r7, String r8) {
            this.f24472h = r7;
            this.f24465a = r8;
            this.f24466b = new long[DiskLruCache.b(r7)];
            this.f24467c = new File[DiskLruCache.b(r7)];
            this.f24468d = new File[DiskLruCache.b(r7)];
            StringBuilder r3 = new StringBuilder(r8);
            r3.append('.');
            int r9 = r3.length();
            int r4 = 0;
        L4:
            if (r4 >= DiskLruCache.b(r7)) goto L6;
            r3.append(r4);
            this.f24467c[r4] = new File(DiskLruCache.d(r7), r3.toString());
            r3.append(".tmp");
            this.f24468d[r4] = new File(DiskLruCache.d(r7), r3.toString());
            r3.setLength(r9);
            r4 = r4 + 1;
            goto L4
        }
    }

    public final class Value {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f24473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f24474b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long[] f24475c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final File[] f24476d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ DiskLruCache f24477e;

        /* synthetic */ Value(DiskLruCache r3, String r4, long r5, File[] r6, long[] r7, AnonymousClass1 r8) {
            this(r3, r4, r5, r6, r7);
        }

        public File a(int r3) {
            return this.f24476d[r3];
        }

        private Value(DiskLruCache r3, String r4, long r5, File[] r6, long[] r7) {
            this.f24477e = r3;
            this.f24473a = r4;
            this.f24474b = r5;
            this.f24476d = r6;
            this.f24475c = r7;
        }
    }

    private DiskLruCache(File r17, int r18, int r19, long r20) {
        this.f24453h = 0;
        this.f24455j = new LinkedHashMap(0, 0.75f, true);
        this.f24457l = 0;
        this.f24458m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new DiskLruCacheThreadFactory(null));
        this.f24459n = new AnonymousClass1(this);
        this.f24446a = r17;
        this.f24450e = r18;
        this.f24447b = new File(r17, "journal");
        this.f24448c = new File(r17, "journal.tmp");
        this.f24449d = new File(r17, "journal.bkp");
        this.f24452g = r19;
        this.f24451f = r20;
    }

    private boolean B() {
        int r3 = this.f24456k;
        if (r3 >= 2000) goto L5;
        return false;
    L5:
        if (r3 < this.f24455j.size()) goto L10;
        return true;
    L10:
        return false;
    }

    public static DiskLruCache D(File r10, int r11, int r12, long r13) {
        if (r13 <= 0) goto L22;
        if (r12 <= 0) goto L20;
        File r3 = new File(r10, "journal.bkp");
        if (r3.exists() == false) goto L11;
        File r4 = new File(r10, "journal");
        if (r4.exists() == false) goto L10;
        r3.delete();
        goto L11
    L10:
        O(r3, r4, false);
    L11:
        DiskLruCache r5 = new DiskLruCache(r10, r11, r12, r13);
        if (r5.f24447b.exists() == true) goto L23;
    L17:
        r10.mkdirs();
        DiskLruCache r6 = new DiskLruCache(r10, r11, r12, r13);
        r6.K();
        return r6;
    L23:
        r5.I();     // Catch: IOException -> L15
        r5.H();     // Catch: IOException -> L15
        return r5;
    L15:
        e = move-exception;
        System.out.println("DiskLruCache " + r10 + " is corrupt: " + e.getMessage() + ", removing");
        r5.n();
        goto L17
    L20:
        throw new IllegalArgumentException("valueCount <= 0");
    L22:
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private void H() {
        p(this.f24448c);
        Iterator r3 = this.f24455j.values().iterator();
    L4:
        if (r3.hasNext() == false) goto L15;
        Entry r4 = (Entry) r3.next();
        int r5 = 0;
        if (Entry.g(r4) == null) goto L8;
        Entry.h(r4, null);
    L12:
        if (r5 >= this.f24452g) goto L14;
        p(r4.j(r5));
        p(r4.k(r5));
        r5 = r5 + 1;
        goto L12
    L14:
        r3.remove();
    L8:
        if (r5 >= this.f24452g) goto L4;
        this.f24453h += Entry.a(r4)[r5];
        r5 = r5 + 1;
        goto L8
    }

    private void I() {
        StrictLineReader r3 = new StrictLineReader(new FileInputStream(this.f24447b), Util.f24484a);
        String r4 = r3.k();     // Catch: Throwable -> L16
        String r5 = r3.k();     // Catch: Throwable -> L16
        String r6 = r3.k();     // Catch: Throwable -> L16
        String r7 = r3.k();     // Catch: Throwable -> L16
        String r8 = r3.k();     // Catch: Throwable -> L16
        if ("libcore.io.DiskLruCache".equals(r4) == false) goto L25;
        if ("1".equals(r5) == false) goto L25;
        if (Integer.toString(this.f24450e).equals(r6) == false) goto L25;
        if (Integer.toString(this.f24452g).equals(r7) == false) goto L25;
        if ("".equals(r8) == false) goto L25;
        int r9 = 0;
    L28:
        J(r3.k());     // Catch: Throwable -> L16 EOFException -> L18
        r9 = r9 + 1;
        goto L28
    L18:
        this.f24456k = r9 - this.f24455j.size();     // Catch: Throwable -> L16
        if (r3.h() == false) goto L21;
        K();     // Catch: Throwable -> L16
    L22:
        Util.a(r3);
        return;
    L21:
        this.f24454i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f24447b, true), Util.f24484a));     // Catch: Throwable -> L16
    L25:
        throw new IOException("unexpected journal header: [" + r4 + ", " + r5 + ", " + r7 + ", " + r8 + "]");     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        Util.a(r3);
        throw th;
    }

    private void J(String r9) {
        int r3 = r9.indexOf(32);
        if (r3 == (-1)) goto L38;
        int r4 = r3 + 1;
        int r5 = r9.indexOf(32, r4);
        if (r5 != (-1)) goto L12;
        String r6 = r9.substring(r4);
        if (r3 == 6) goto L9;
    L13:
        Entry r7 = (Entry) this.f24455j.get(r6);
        AnonymousClass1 r8 = null;
        if (r7 != null) goto L17;
        r7 = new Entry(this, r6, r8);
        this.f24455j.put(r6, r7);
    L17:
        if (r5 == (-1)) goto L23;
        if (r3 != 5) goto L23;
        if (r9.startsWith("CLEAN") == false) goto L23;
        String[] r10 = r9.substring(r5 + 1).split(" ");
        Entry.f(r7, true);
        Entry.h(r7, null);
        Entry.i(r7, r10);
        return;
    L23:
        if (r5 != (-1)) goto L29;
        if (r3 != 5) goto L29;
        if (r9.startsWith("DIRTY") == false) goto L29;
        Entry.h(r7, new Editor(this, r7, r8));
        return;
    L29:
        if (r5 != (-1)) goto L36;
        if (r3 != 4) goto L36;
        if (r9.startsWith("READ") == false) goto L36;
        return;
    L36:
        throw new IOException("unexpected journal line: " + r9);
    L9:
        if (r9.startsWith("REMOVE") == false) goto L13;
        this.f24455j.remove(r6);
        return;
    L12:
        r6 = r9.substring(r4, r5);
        goto L13
    L38:
        throw new IOException("unexpected journal line: " + r9);
    }

    private synchronized void K() {
        monitor-enter(this);
        Writer r3 = this.f24454i;     // Catch: Throwable -> L6
        if (r3 == null) goto L8;
        l(r3);     // Catch: Throwable -> L6
    L8:
        BufferedWriter r4 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f24448c), Util.f24484a));     // Catch: Throwable -> L6
        r4.write("libcore.io.DiskLruCache");     // Catch: Throwable -> L15
        r4.write("\n");     // Catch: Throwable -> L15
        r4.write("1");     // Catch: Throwable -> L15
        r4.write("\n");     // Catch: Throwable -> L15
        r4.write(Integer.toString(this.f24450e));     // Catch: Throwable -> L15
        r4.write("\n");     // Catch: Throwable -> L15
        r4.write(Integer.toString(this.f24452g));     // Catch: Throwable -> L15
        r4.write("\n");     // Catch: Throwable -> L15
        r4.write("\n");     // Catch: Throwable -> L15
        Iterator r5 = this.f24455j.values().iterator();     // Catch: Throwable -> L15
    L10:
        if (r5.hasNext() == false) goto L19;
        Entry r6 = (Entry) r5.next();     // Catch: Throwable -> L15
        if (Entry.g(r6) != null) goto L14;
        r4.write("CLEAN " + Entry.b(r6) + r6.l() + '\n');     // Catch: Throwable -> L15
        goto L10
    L14:
        r4.write("DIRTY " + Entry.b(r6) + '\n');     // Catch: Throwable -> L15
        goto L10
    L19:
        l(r4);     // Catch: Throwable -> L6
        if (this.f24447b.exists() == false) goto L22;
        O(this.f24447b, this.f24449d, true);     // Catch: Throwable -> L6
    L22:
        O(this.f24448c, this.f24447b, false);     // Catch: Throwable -> L6
        this.f24449d.delete();     // Catch: Throwable -> L6
        this.f24454i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f24447b, true), Util.f24484a));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L15:
        th = move-exception;
        l(r4);     // Catch: Throwable -> L6
        throw th;     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    private static void O(File r3, File r4, boolean r5) {
        if (r5 == false) goto L5;
        p(r4);
    L5:
        if (r3.renameTo(r4) == false) goto L8;
        return;
    L8:
        throw new IOException();
    }

    private void U() {
    L3:
        if (this.f24453h <= this.f24451f) goto L5;
        M((String) ((Map.Entry) this.f24455j.entrySet().iterator().next()).getKey());
        goto L3
    }

    static /* synthetic */ Writer a(DiskLruCache r3) {
        return r3.f24454i;
    }

    static /* synthetic */ int b(DiskLruCache r3) {
        return r3.f24452g;
    }

    static /* synthetic */ void c(DiskLruCache r3) {
        r3.U();
    }

    static /* synthetic */ File d(DiskLruCache r3) {
        return r3.f24446a;
    }

    static /* synthetic */ void e(DiskLruCache r3, Editor r4, boolean r5) {
        r3.m(r4, r5);
    }

    static /* synthetic */ boolean g(DiskLruCache r3) {
        return r3.B();
    }

    static /* synthetic */ void h(DiskLruCache r3) {
        r3.K();
    }

    static /* synthetic */ int j(DiskLruCache r3, int r4) {
        r3.f24456k = r4;
        return r4;
    }

    private void k() {
        if (this.f24454i == null) goto L6;
        return;
    L6:
        throw new IllegalStateException("cache is closed");
    }

    private static void l(Writer r3) {
        if (Build.VERSION.SDK_INT >= 26) goto L6;
        r3.close();
        return;
    L6:
        StrictMode.ThreadPolicy r4 = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(a.a(new StrictMode.ThreadPolicy.Builder(r4)).build());
        r3.close();     // Catch: Throwable -> L10
        StrictMode.setThreadPolicy(r4);
        return;
    L10:
        th = move-exception;
        StrictMode.setThreadPolicy(r4);
        throw th;
    }

    private synchronized void m(Editor r10, boolean r11) {
        monitor-enter(this);
        Entry r3 = Editor.c(r10);     // Catch: Throwable -> L19
        if (Entry.g(r3) != r10) goto L47;
        int r4 = 0;
        if (r11 == false) goto L25;
        if (Entry.e(r3) == true) goto L25;
        int r5 = 0;
    L11:
        if (r5 >= this.f24452g) goto L25;
        if (Editor.d(r10)[r5] == false) goto L22;
        if (r3.k(r5).exists() == false) goto L16;
        r5 = r5 + 1;
        goto L11
    L16:
        r10.a();     // Catch: Throwable -> L19
        monitor-exit(this);
        return;
    L22:
        r10.a();     // Catch: Throwable -> L19
        throw new IllegalStateException("Newly created entry didn't create value for index " + r5);     // Catch: Throwable -> L19
    L25:
        if (r4 >= this.f24452g) goto L33;
        File r12 = r3.k(r4);     // Catch: Throwable -> L19
        if (r11 == true) goto L29;
        p(r12);     // Catch: Throwable -> L19
    L32:
        r4 = r4 + 1;     // Catch: Throwable -> L19
        goto L25
    L29:
        if (r12.exists() == false) goto L32;
        File r6 = r3.j(r4);     // Catch: Throwable -> L19
        r12.renameTo(r6);     // Catch: Throwable -> L19
        long r7 = Entry.a(r3)[r4];     // Catch: Throwable -> L19
        long r8 = r6.length();     // Catch: Throwable -> L19
        Entry.a(r3)[r4] = r8;     // Catch: Throwable -> L19
        this.f24453h = (this.f24453h - r7) + r8;     // Catch: Throwable -> L19
        goto L32
    L33:
        this.f24456k++;     // Catch: Throwable -> L19
        Entry.h(r3, null);     // Catch: Throwable -> L19
        if ((Entry.e(r3) | r11) == false) goto L38;
        Entry.f(r3, true);     // Catch: Throwable -> L19
        this.f24454i.append("CLEAN");     // Catch: Throwable -> L19
        this.f24454i.append(TokenParser.SP);     // Catch: Throwable -> L19
        this.f24454i.append(Entry.b(r3));     // Catch: Throwable -> L19
        this.f24454i.append(r3.l());     // Catch: Throwable -> L19
        this.f24454i.append('\n');     // Catch: Throwable -> L19
        if (r11 == false) goto L39;
        long r13 = this.f24457l;     // Catch: Throwable -> L19
        this.f24457l = 1 + r13;     // Catch: Throwable -> L19
        Entry.d(r3, r13);     // Catch: Throwable -> L19
    L39:
        t(this.f24454i);     // Catch: Throwable -> L19
        if (this.f24453h <= this.f24451f) goto L42;
    L43:
        this.f24458m.submit(this.f24459n);     // Catch: Throwable -> L19
    L44:
        monitor-exit(this);
        return;
    L42:
        if (B() == false) goto L44;
    L38:
        this.f24455j.remove(Entry.b(r3));     // Catch: Throwable -> L19
        this.f24454i.append("REMOVE");     // Catch: Throwable -> L19
        this.f24454i.append(TokenParser.SP);     // Catch: Throwable -> L19
        this.f24454i.append(Entry.b(r3));     // Catch: Throwable -> L19
        this.f24454i.append('\n');     // Catch: Throwable -> L19
        goto L39
    L47:
        throw new IllegalStateException();     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }

    private static void p(File r3) {
        if (r3.exists() == true) goto L5;
        return;
    L5:
        if (r3.delete() == false) goto L8;
        return;
    L8:
        throw new IOException();
    }

    private synchronized Editor r(String r6, long r7) {
        monitor-enter(this);
        k();     // Catch: Throwable -> L10
        Entry r3 = (Entry) this.f24455j.get(r6);     // Catch: Throwable -> L10
        AnonymousClass1 r4 = null;
        if (r7 == (-1)) goto L14;
        if (r3 != null) goto L8;
    L12:
        monitor-exit(this);
        return null;
    L8:
        if (Entry.c(r3) != r7) goto L12;
    L14:
        if (r3 != null) goto L17;
        r3 = new Entry(this, r6, r4);     // Catch: Throwable -> L10
        this.f24455j.put(r6, r3);     // Catch: Throwable -> L10
    L20:
        Editor r8 = new Editor(this, r3, r4);     // Catch: Throwable -> L10
        Entry.h(r3, r8);     // Catch: Throwable -> L10
        this.f24454i.append("DIRTY");     // Catch: Throwable -> L10
        this.f24454i.append(TokenParser.SP);     // Catch: Throwable -> L10
        this.f24454i.append(r6);     // Catch: Throwable -> L10
        this.f24454i.append('\n');     // Catch: Throwable -> L10
        t(this.f24454i);     // Catch: Throwable -> L10
        monitor-exit(this);
        return r8;
    L17:
        if (Entry.g(r3) == null) goto L20;
        monitor-exit(this);
        return null;
    L10:
        th = move-exception;
        throw th;
    }

    private static void t(Writer r3) {
        if (Build.VERSION.SDK_INT >= 26) goto L6;
        r3.flush();
        return;
    L6:
        StrictMode.ThreadPolicy r4 = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(a.a(new StrictMode.ThreadPolicy.Builder(r4)).build());
        r3.flush();     // Catch: Throwable -> L10
        StrictMode.setThreadPolicy(r4);
        return;
    L10:
        th = move-exception;
        StrictMode.setThreadPolicy(r4);
        throw th;
    }

    public synchronized boolean M(String r8) {
        monitor-enter(this);
        k();     // Catch: Throwable -> L17
        Entry r3 = (Entry) this.f24455j.get(r8);     // Catch: Throwable -> L17
        int r4 = 0;
        if (r3 != null) goto L6;
    L25:
        monitor-exit(this);
        return false;
    L6:
        if (Entry.g(r3) != null) goto L25;
    L9:
        if (r4 >= this.f24452g) goto L20;
        File r5 = r3.j(r4);     // Catch: Throwable -> L17
        if (r5.exists() == false) goto L19;
        if (r5.delete() == true) goto L19;
        throw new IOException("failed to delete " + r5);     // Catch: Throwable -> L17
    L19:
        this.f24453h -= Entry.a(r3)[r4];     // Catch: Throwable -> L17
        Entry.a(r3)[r4] = 0;     // Catch: Throwable -> L17
        r4 = r4 + 1;     // Catch: Throwable -> L17
        goto L9
    L20:
        this.f24456k++;     // Catch: Throwable -> L17
        this.f24454i.append("REMOVE");     // Catch: Throwable -> L17
        this.f24454i.append(TokenParser.SP);     // Catch: Throwable -> L17
        this.f24454i.append(r8);     // Catch: Throwable -> L17
        this.f24454i.append('\n');     // Catch: Throwable -> L17
        this.f24455j.remove(r8);     // Catch: Throwable -> L17
        if (B() == false) goto L23;
        this.f24458m.submit(this.f24459n);     // Catch: Throwable -> L17
    L23:
        monitor-exit(this);
        return true;
    L17:
        th = move-exception;
        throw th;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.f24454i != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        Iterator r3 = new ArrayList(this.f24455j.values()).iterator();     // Catch: Throwable -> L13
    L9:
        if (r3.hasNext() == false) goto L15;
        Entry r4 = (Entry) r3.next();     // Catch: Throwable -> L13
        if (Entry.g(r4) == null) goto L9;
        Entry.g(r4).a();     // Catch: Throwable -> L13
        goto L9
    L15:
        U();     // Catch: Throwable -> L13
        l(this.f24454i);     // Catch: Throwable -> L13
        this.f24454i = null;     // Catch: Throwable -> L13
        monitor-exit(this);
    }

    public void n() {
        close();
        Util.b(this.f24446a);
    }

    public Editor q(String r3) {
        return r(r3, -1);
    }

    public synchronized Value y(String r9) {
        monitor-enter(this);
        k();     // Catch: Throwable -> L33
        Entry r3 = (Entry) this.f24455j.get(r9);     // Catch: Throwable -> L33
        if (r3 != null) goto L9;
        monitor-exit(this);
        return null;
    L9:
        if (Entry.e(r3) == true) goto L12;
        monitor-exit(this);
        return null;
    L12:
        File[] r4 = r3.f24467c;     // Catch: Throwable -> L33
        int r5 = r4.length;     // Catch: Throwable -> L33
        int r6 = 0;
    L14:
        if (r6 >= r5) goto L22;
    L20:
        th = move-exception;
        Throwable r10 = th;
    L35:
        monitor-exit(this);     // Catch: Throwable -> L31
        throw r10;
    L16:
        if (r4[r6].exists() == false) goto L17;
        r6 = r6 + 1;
        goto L14
    L17:
        monitor-exit(this);
        return null;
    L22:
        this.f24456k++;     // Catch: Throwable -> L33
        this.f24454i.append("READ");     // Catch: Throwable -> L33
        this.f24454i.append(TokenParser.SP);     // Catch: Throwable -> L33
        this.f24454i.append(r9);     // Catch: Throwable -> L33
        this.f24454i.append('\n');     // Catch: Throwable -> L33
        if (B() == false) goto L26;
        this.f24458m.submit(this.f24459n);     // Catch: Throwable -> L20
    L26:
        Value r7 = new Value(this, r9, Entry.c(r3), r3.f24467c, Entry.a(r3), null);     // Catch: Throwable -> L31
        monitor-exit(this);
        return r7;
    L31:
        th = th;
    L32:
        r10 = th;
    L33:
        th = th;
        goto L32
    }
}
