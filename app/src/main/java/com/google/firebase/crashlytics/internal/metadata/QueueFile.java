package com.google.firebase.crashlytics.internal.metadata;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
class QueueFile implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Logger f42231g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RandomAccessFile f42232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f42233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f42234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Element f42235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Element f42236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final byte[] f42237f;

    static class Element {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final Element f42241c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f42242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f42243b;

        static {
            f42241c = new Element(0, 0);
        }

        Element(int r3, int r4) {
            this.f42242a = r3;
            this.f42243b = r4;
        }

        public String toString() {
            return getClass().getSimpleName() + "[position = " + this.f42242a + ", length = " + this.f42243b + "]";
        }
    }

    private final class ElementInputStream extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f42244a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f42245b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ QueueFile f42246c;

        /* synthetic */ ElementInputStream(QueueFile r3, Element r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        @Override // java.io.InputStream
        public int read(byte[] r3, int r4, int r5) {
            QueueFile.b(r3, "buffer");
            if ((r4 | r5) < 0) goto L15;
            if (r5 > (r3.length - r4)) goto L15;
            int r6 = this.f42245b;
            if (r6 <= 0) goto L12;
            if (r5 <= r6) goto L10;
            r5 = r6;
        L10:
            QueueFile.c(this.f42246c, this.f42244a, r3, r4, r5);
            this.f42244a = QueueFile.a(this.f42246c, this.f42244a + r5);
            this.f42245b -= r5;
            return r5;
        L12:
            return -1;
        L15:
            throw new ArrayIndexOutOfBoundsException();
        }

        private ElementInputStream(QueueFile r3, Element r4) {
            this.f42246c = r3;
            this.f42244a = QueueFile.a(r3, r4.f42242a + 4);
            this.f42245b = r4.f42243b;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.f42245b != 0) goto L6;
            return -1;
        L6:
            QueueFile.d(this.f42246c).seek(this.f42244a);
            int r3 = QueueFile.d(this.f42246c).read();
            this.f42244a = QueueFile.a(this.f42246c, this.f42244a + 1);
            this.f42245b--;
            return r3;
        }
    }

    public interface ElementReader {
        void a(InputStream r3, int r4);
    }

    static {
        f42231g = Logger.getLogger(QueueFile.class.getName());
    }

    public QueueFile(File r3) {
        this.f42237f = new byte[16];
        if (r3.exists() == true) goto L5;
        l(r3);
    L5:
        this.f42232a = p(r3);
        r();
    }

    private void D(int r5, byte[] r6, int r7, int r8) {
        int r9 = K(r5);
        int r3 = r9 + r8;
        int r4 = this.f42233b;
        if (r3 > r4) goto L6;
        this.f42232a.seek(r9);
        this.f42232a.readFully(r6, r7, r8);
        return;
    L6:
        int r10 = r4 - r9;
        this.f42232a.seek(r9);
        this.f42232a.readFully(r6, r7, r10);
        this.f42232a.seek(16);
        this.f42232a.readFully(r6, r7 + r10, r8 - r10);
    }

    private void H(int r5, byte[] r6, int r7, int r8) {
        int r9 = K(r5);
        int r3 = r9 + r8;
        int r4 = this.f42233b;
        if (r3 > r4) goto L6;
        this.f42232a.seek(r9);
        this.f42232a.write(r6, r7, r8);
        return;
    L6:
        int r10 = r4 - r9;
        this.f42232a.seek(r9);
        this.f42232a.write(r6, r7, r10);
        this.f42232a.seek(16);
        this.f42232a.write(r6, r7 + r10, r8 - r10);
    }

    private void I(int r4) {
        this.f42232a.setLength(r4);
        this.f42232a.getChannel().force(true);
    }

    private int K(int r3) {
        int r4 = this.f42233b;
        if (r3 >= r4) goto L6;
        return r3;
    L6:
        return (r3 + 16) - r4;
    }

    private void M(int r3, int r4, int r5, int r6) {
        U(this.f42237f, new int[]{r3, r4, r5, r6});
        this.f42232a.seek(0);
        this.f42232a.write(this.f42237f);
    }

    private static void O(byte[] r3, int r4, int r5) {
        r3[r4] = (byte) (r5 >> 24);
        r3[r4 + 1] = (byte) (r5 >> 16);
        r3[r4 + 2] = (byte) (r5 >> 8);
        r3[r4 + 3] = (byte) r5;
    }

    private static void U(byte[] r4, int... r5) {
        int r3 = r5.length;
        int r6 = 0;
        int r7 = 0;
    L3:
        if (r6 >= r3) goto L5;
        O(r4, r7, r5[r6]);
        r7 = r7 + 4;
        r6 = r6 + 1;
        goto L3
    }

    static /* synthetic */ int a(QueueFile r3, int r4) {
        return r3.K(r4);
    }

    static /* synthetic */ Object b(Object r3, String r4) {
        return n(r3, r4);
    }

    static /* synthetic */ void c(QueueFile r3, int r4, byte[] r5, int r6, int r7) {
        r3.D(r4, r5, r6, r7);
    }

    static /* synthetic */ RandomAccessFile d(QueueFile r3) {
        return r3.f42232a;
    }

    private void j(int r9) {
        int r10 = r9 + 4;
        int r3 = y();
        if (r3 < r10) goto L5;
        return;
    L5:
        int r4 = this.f42233b;
    L6:
        r3 = r3 + r4;
        r4 = r4 << 1;
        if (r3 < r10) goto L6;
        I(r4);
        Element r11 = this.f42236e;
        int r12 = K((r11.f42242a + 4) + r11.f42243b);
        if (r12 >= this.f42235d.f42242a) goto L15;
        FileChannel r5 = this.f42232a.getChannel();
        r5.position(this.f42233b);
        long r6 = r12 - 4;
        if (r5.transferTo(16, r6, r5) == r6) goto L15;
        throw new AssertionError("Copied insufficient number of bytes!");
    L15:
        int r13 = this.f42236e.f42242a;
        int r7 = this.f42235d.f42242a;
        if (r13 >= r7) goto L18;
        int r8 = (this.f42233b + r13) - 16;
        M(r4, this.f42234c, r7, r8);
        this.f42236e = new Element(r8, this.f42236e.f42243b);
    L19:
        this.f42233b = r4;
        return;
    L18:
        M(r4, this.f42234c, r7, r13);
        goto L19
    }

    private static void l(File r5) {
        File r3 = new File(r5.getPath() + ".tmp");
        RandomAccessFile r4 = p(r3);
        r4.setLength(4096);     // Catch: Throwable -> L9
        r4.seek(0);     // Catch: Throwable -> L9
        byte[] r6 = new byte[16];     // Catch: Throwable -> L9
        U(r6, new int[]{4096, 0, 0, 0});     // Catch: Throwable -> L9
        r4.write(r6);     // Catch: Throwable -> L9
        r4.close();
        if (r3.renameTo(r5) == false) goto L8;
        return;
    L8:
        throw new IOException("Rename failed!");
    L9:
        th = move-exception;
        r4.close();
        throw th;
    }

    private static Object n(Object r3, String r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException(r4);
    }

    private static RandomAccessFile p(File r3) {
        return new RandomAccessFile(r3, "rwd");
    }

    private Element q(int r4) {
        if (r4 == 0) goto L4;
        this.f42232a.seek(r4);
        return new Element(r4, this.f42232a.readInt());
    L4:
        return Element.f42241c;
    }

    private void r() {
        this.f42232a.seek(0);
        this.f42232a.readFully(this.f42237f);
        int r3 = t(this.f42237f, 0);
        this.f42233b = r3;
        if (r3 > this.f42232a.length()) goto L7;
        this.f42234c = t(this.f42237f, 4);
        int r4 = t(this.f42237f, 8);
        int r5 = t(this.f42237f, 12);
        this.f42235d = q(r4);
        this.f42236e = q(r5);
        return;
    L7:
        throw new IOException("File is truncated. Expected length: " + this.f42233b + ", Actual length: " + this.f42232a.length());
    }

    private static int t(byte[] r3, int r4) {
        return ((((r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) + ((r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) + ((r3[r4 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) + (r3[r4 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    }

    private int y() {
        return this.f42233b - J();
    }

    public synchronized void B() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (m() == true) goto L14;
        if (this.f42234c != 1) goto L10;
        h();     // Catch: Throwable -> L8
    L11:
        monitor-exit(this);
        return;
    L10:
        Element r3 = this.f42235d;     // Catch: Throwable -> L8
        int r4 = K((r3.f42242a + 4) + r3.f42243b);     // Catch: Throwable -> L8
        D(r4, this.f42237f, 0, 4);     // Catch: Throwable -> L8
        int r5 = t(this.f42237f, 0);     // Catch: Throwable -> L8
        M(this.f42233b, this.f42234c - 1, r4, this.f42236e.f42242a);     // Catch: Throwable -> L8
        this.f42234c--;     // Catch: Throwable -> L8
        this.f42235d = new Element(r4, r5);     // Catch: Throwable -> L8
        goto L11
    L14:
        throw new NoSuchElementException();     // Catch: Throwable -> L8
    }

    public int J() {
        if (this.f42234c != 0) goto L5;
        return 16;
    L5:
        Element r3 = this.f42236e;
        int r4 = r3.f42242a;
        int r5 = this.f42235d.f42242a;
        if (r4 < r5) goto L10;
        return (((r4 - r5) + 4) + r3.f42243b) + 16;
    L10:
        return (((r4 + 4) + r3.f42243b) + this.f42233b) - r5;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        monitor-enter(this);
        this.f42232a.close();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void e(byte[] r3) {
        g(r3, 0, r3.length);
    }

    public synchronized void g(byte[] r7, int r8, int r9) {
        monitor-enter(this);
        n(r7, "buffer");     // Catch: Throwable -> L14
        if ((r8 | r9) < 0) goto L23;
        if (r9 > (r7.length - r8)) goto L23;
        j(r9);     // Catch: Throwable -> L14
        boolean r3 = m();     // Catch: Throwable -> L14
        if (r3 == false) goto L10;
        int r4 = 16;
    L11:
        Element r5 = new Element(r4, r9);     // Catch: Throwable -> L14
        O(this.f42237f, 0, r9);     // Catch: Throwable -> L14
        H(r5.f42242a, this.f42237f, 0, 4);     // Catch: Throwable -> L14
        H(r5.f42242a + 4, r7, r8, r9);     // Catch: Throwable -> L14
        if (r3 == false) goto L16;
        int r10 = r5.f42242a;     // Catch: Throwable -> L14
    L17:
        M(this.f42233b, this.f42234c + 1, r10, r5.f42242a);     // Catch: Throwable -> L14
        this.f42236e = r5;     // Catch: Throwable -> L14
        this.f42234c++;     // Catch: Throwable -> L14
        if (r3 == false) goto L20;
        this.f42235d = r5;     // Catch: Throwable -> L14
    L20:
        monitor-exit(this);
        return;
    L16:
        r10 = this.f42235d.f42242a;     // Catch: Throwable -> L14
        goto L17
    L10:
        Element r6 = this.f42236e;     // Catch: Throwable -> L14
        r4 = K((r6.f42242a + 4) + r6.f42243b);     // Catch: Throwable -> L14
    L23:
        throw new IndexOutOfBoundsException();     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    public synchronized void h() {
        monitor-enter(this);
        M(4096, 0, 0, 0);     // Catch: Throwable -> L7
        this.f42234c = 0;     // Catch: Throwable -> L7
        Element r3 = Element.f42241c;     // Catch: Throwable -> L7
        this.f42235d = r3;     // Catch: Throwable -> L7
        this.f42236e = r3;     // Catch: Throwable -> L7
        if (this.f42233b <= 4096) goto L9;
        I(4096);     // Catch: Throwable -> L7
    L9:
        this.f42233b = 4096;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized void k(ElementReader r5) {
        monitor-enter(this);
        int r3 = this.f42235d.f42242a;     // Catch: Throwable -> L8
        int r4 = 0;
    L5:
        if (r4 >= this.f42234c) goto L10;
        Element r6 = q(r3);     // Catch: Throwable -> L8
        r5.a(new ElementInputStream(this, r6, null), r6.f42243b);     // Catch: Throwable -> L8
        r3 = K((r6.f42242a + 4) + r6.f42243b);     // Catch: Throwable -> L8
        r4 = r4 + 1;
        goto L5
    L10:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized boolean m() {
        monitor-enter(this);
        if (this.f42234c != 0) goto L6;
        boolean r3 = true;
    L7:
        monitor-exit(this);
        return r3;
    L6:
        r3 = false;
    L9:
        th = move-exception;
        throw th;
    }

    public String toString() {
        final StringBuilder r3 = new StringBuilder();
        r3.append(getClass().getSimpleName());
        r3.append('[');
        r3.append("fileLength=");
        r3.append(this.f42233b);
        r3.append(", size=");
        r3.append(this.f42234c);
        r3.append(", first=");
        r3.append(this.f42235d);
        r3.append(", last=");
        r3.append(this.f42236e);
        r3.append(", element lengths=[");
        k(new AnonymousClass1(this, r3));     // Catch: IOException -> L5
    L7:
        r3.append("]]");
        return r3.toString();
    L5:
        e = move-exception;
        f42231g.log(Level.WARNING, "read error", e);
        goto L7
    }
}
