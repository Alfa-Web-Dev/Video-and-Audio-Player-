package ads_mobile_sdk;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class ev implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ev f4099b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static i f4100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final f f4101d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Comparator<ev> f4102e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4103a;

    public class a implements Comparator<ev> {
        public a() {
        }

        public int a(ev r8, ev r9) {
            if (dj.b() == false) goto L5;
        L24:
            g r3 = r8.f();
            g r4 = r9.f();
        L26:
            if (r3.hasNext() == false) goto L33;
            if (r4.hasNext() == false) goto L33;
            int r5 = Integer.compare(ev.d(r3.a()), ev.d(r4.a()));
            if (r5 == 0) goto L26;
            return r5;
        L33:
            return Integer.compare(r8.size(), r9.size());
        L5:
            if ((r8 instanceof k) == false) goto L15;
            k r6 = (k) r8;
            if ((r9 instanceof k) == false) goto L11;
            return ih4.a(k.k(r6), k.k((k) r9));
        L11:
            if ((r9 instanceof e) == false) goto L24;
            e r10 = (e) r9;
            byte[] r7 = k.k(r6);
            int r11 = r7.length;
            byte[] r12 = e.k(r10);
            int r13 = e.o(r10);
            return jh4.a(r7, 0, r11, r12, r13, r13 + e.p(r10));
        L15:
            if ((r8 instanceof e) == false) goto L24;
            e r14 = (e) r8;
            if ((r9 instanceof e) == false) goto L21;
            e r15 = (e) r9;
            byte[] r16 = e.k(r14);
            int r17 = e.o(r14);
            int r18 = r17 + e.p(r14);
            byte[] r19 = e.k(r15);
            int r20 = e.o(r15);
            return jh4.a(r16, r17, r18, r19, r20, r20 + e.p(r15));
        L21:
            if ((r9 instanceof k) == false) goto L24;
            byte[] r21 = e.k(r14);
            int r22 = e.o(r14);
            int r23 = r22 + e.p(r14);
            byte[] r24 = k.k((k) r9);
            return jh4.a(r21, r22, r23, r24, 0, r24.length);
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(ev r3, ev r4) {
            return a(r3, r4);
        }
    }

    public static abstract class b implements g {
        public b() {
        }

        public final Byte b() {
            return Byte.valueOf(a());
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Byte next() {
            return b();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public static final class c extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f4104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4105b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f4106c;

        public c(byte[] r3, int r4, int r5) {
            this.f4104a = r3;
            this.f4105b = r4;
            this.f4106c = r4 + r5;
        }

        @Override // ads_mobile_sdk.ev.g
        public byte a() {
            int r3 = this.f4105b;
            if (r3 >= this.f4106c) goto L7;
            this.f4105b = r3 + 1;
            return this.f4104a[r3];
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f4105b >= this.f4106c) goto L6;
            return true;
        L6:
            return false;
        }
    }

    public static final class d implements f {
        /* synthetic */ d(kh4 r3) {
            this();
        }

        @Override // ads_mobile_sdk.ev.f
        public byte[] a(byte[] r3, int r4, int r5) {
            return Arrays.copyOfRange(r3, r4, r5 + r4);
        }

        private d() {
        }
    }

    public static final class e extends j {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final byte[] f4107f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f4108g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f4109h;

        public e(byte[] r3, int r4, int r5) {
            super(null);
            ev.a(r4, r4 + r5, r3.length);
            this.f4107f = r3;
            this.f4108g = r4;
            this.f4109h = r5;
        }

        static /* bridge */ /* synthetic */ byte[] k(e r3) {
            return r3.f4107f;
        }

        static /* bridge */ /* synthetic */ int o(e r3) {
            return r3.f4108g;
        }

        static /* bridge */ /* synthetic */ int p(e r3) {
            return r3.f4109h;
        }

        @Override // ads_mobile_sdk.ev.j
        public boolean a(ev r4, int r5, int r6) {
            if (r6 > r4.size()) goto L19;
            int r3 = r5 + r6;
            if (r3 > r4.size()) goto L17;
            if ((r4 instanceof k) == false) goto L11;
            return ev.f(this.f4107f, this.f4108g, k.k((k) r4), r5, r6);
        L11:
            if ((r4 instanceof e) == false) goto L15;
            e r7 = (e) r4;
            return ev.f(this.f4107f, this.f4108g, r7.f4107f, r7.f4108g + r5, r6);
        L15:
            return r4.b(r5, r3).equals(b(0, r6));
        L17:
            throw new IllegalArgumentException("Ran off end of other: " + r5 + ", " + r6 + ", " + r4.size());
        L19:
            throw new IllegalArgumentException("Length too large: " + r6 + size());
        }

        @Override // ads_mobile_sdk.ev
        public void b(byte[] r3, int r4, int r5, int r6) {
            System.arraycopy(this.f4107f, this.f4108g + r4, r3, r5, r6);
        }

        @Override // ads_mobile_sdk.ev
        public ByteBuffer c() {
            return ByteBuffer.wrap(this.f4107f, this.f4108g, this.f4109h).slice().asReadOnlyBuffer();
        }

        @Override // ads_mobile_sdk.ev
        public g f() {
            return new c(this.f4107f, this.f4108g, this.f4109h);
        }

        @Override // ads_mobile_sdk.ev
        public c00 g() {
            return c00.a(this.f4107f, this.f4108g, this.f4109h, true);
        }

        @Override // java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return f();
        }

        @Override // ads_mobile_sdk.ev
        public int size() {
            return this.f4109h;
        }

        @Override // ads_mobile_sdk.ev
        public boolean b(ev r3) {
            if ((r3 instanceof k) == true) goto L10;
            if ((r3 instanceof e) == true) goto L10;
            return r3.b(this);
        L10:
            return a(r3, 0, size());
        }

        @Override // ads_mobile_sdk.ev
        public int b(int r3, int r4, int r5) {
            return rk1.a(r3, this.f4107f, this.f4108g + r4, r5);
        }

        @Override // ads_mobile_sdk.ev
        public ev b(int r4, int r5) {
            int r6 = ev.a(r4, r5, this.f4109h);
            if (r6 != 0) goto L7;
            return ev.f4099b;
        L7:
            return new e(this.f4107f, this.f4108g + r4, r6);
        }

        @Override // ads_mobile_sdk.ev
        public String b(Charset r5) {
            return new String(this.f4107f, this.f4108g, this.f4109h, r5);
        }

        @Override // ads_mobile_sdk.ev
        public ev a(int r4, int r5) {
            int r6 = ev.a(r4, r5, this.f4109h);
            if (r6 != 0) goto L7;
            return ev.f4099b;
        L7:
            return new e(this.f4107f, this.f4108g + r4, r6);
        }

        @Override // ads_mobile_sdk.ev
        public void a(dv r4) throws IOException {
            r4.a(this.f4107f, this.f4108g, this.f4109h);
        }
    }

    public interface f {
        byte[] a(byte[] r3, int r4, int r5);
    }

    public interface g extends Iterator<Byte> {
        byte a();
    }

    public static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e00 f4110a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f4111b;

        /* synthetic */ h(int r3, kh4 r4) {
            this(r3);
        }

        public ev a() {
            this.f4110a.a();
            return new k(this.f4111b);
        }

        public e00 b() {
            return this.f4110a;
        }

        private h(int r3) {
            byte[] r4 = new byte[r3];
            this.f4111b = r4;
            this.f4110a = e00.b(r4);
        }
    }

    public static final enum i extends Enum<i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f4112a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final i f4113b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final i f4114c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final i f4115d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ i[] f4116e = null;

        static {
            f4112a = new i("DEFAULT", 0);
            f4113b = new i("DUAL_STATE_BYTE_STRING", 1);
            f4114c = new i("DEFERRED_DECODING_AND_CACHE", 2);
            f4115d = new i("DEFERRED_DECODING_AND_NO_CACHE", 3);
            f4116e = d();
        }

        private i(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ i[] d() {
            return new i[]{f4112a, f4113b, f4114c, f4115d};
        }

        public static i[] values() {
            return (i[]) f4116e.clone();
        }
    }

    public static abstract class j extends ev {
        /* synthetic */ j(kh4 r3) {
            this();
        }

        public abstract boolean a(ev r3, int r4, int r5);

        @Override // ads_mobile_sdk.ev
        public final int d() {
            return 0;
        }

        @Override // ads_mobile_sdk.ev
        public final boolean e() {
            return true;
        }

        private j() {
        }
    }

    public static final class k extends j {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final byte[] f4117f;

        public k(byte[] r3) {
            super(null);
            r3.getClass();
            this.f4117f = r3;
        }

        static /* bridge */ /* synthetic */ byte[] k(k r3) {
            return r3.f4117f;
        }

        @Override // ads_mobile_sdk.ev.j
        public boolean a(ev r4, int r5, int r6) {
            if (r6 > r4.size()) goto L19;
            int r3 = r5 + r6;
            if (r3 > r4.size()) goto L17;
            if ((r4 instanceof k) == false) goto L11;
            return ev.f(this.f4117f, 0, ((k) r4).f4117f, r5, r6);
        L11:
            if ((r4 instanceof e) == false) goto L15;
            e r7 = (e) r4;
            return ev.f(this.f4117f, 0, e.k(r7), e.o(r7) + r5, r6);
        L15:
            return r4.b(r5, r3).equals(b(0, r6));
        L17:
            throw new IllegalArgumentException("Ran off end of other: " + r5 + ", " + r6 + ", " + r4.size());
        L19:
            throw new IllegalArgumentException("Length too large: " + r6 + size());
        }

        @Override // ads_mobile_sdk.ev
        public void b(byte[] r3, int r4, int r5, int r6) {
            System.arraycopy(this.f4117f, r4, r3, r5, r6);
        }

        @Override // ads_mobile_sdk.ev
        public ByteBuffer c() {
            return ByteBuffer.wrap(this.f4117f).asReadOnlyBuffer();
        }

        @Override // ads_mobile_sdk.ev
        public g f() {
            byte[] r3 = this.f4117f;
            return new c(r3, 0, r3.length);
        }

        @Override // ads_mobile_sdk.ev
        public c00 g() {
            return c00.a(this.f4117f, 0, size(), true);
        }

        @Override // java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return f();
        }

        @Override // ads_mobile_sdk.ev
        public int size() {
            return this.f4117f.length;
        }

        @Override // ads_mobile_sdk.ev
        public final boolean b(ev r3) {
            if ((r3 instanceof k) == false) goto L7;
            return Arrays.equals(this.f4117f, ((k) r3).f4117f);
        L7:
            if ((r3 instanceof e) == false) goto L11;
            return a(r3, 0, size());
        L11:
            return r3.b(this);
        }

        @Override // ads_mobile_sdk.ev
        public int b(int r3, int r4, int r5) {
            return rk1.a(r3, this.f4117f, r4, r5);
        }

        @Override // ads_mobile_sdk.ev
        public ev b(int r3, int r4) {
            int r5 = ev.a(r3, r4, size());
            if (r5 != 0) goto L7;
            return ev.f4099b;
        L7:
            return new e(this.f4117f, r3, r5);
        }

        @Override // ads_mobile_sdk.ev
        public String b(Charset r3) {
            return new String(this.f4117f, r3);
        }

        @Override // ads_mobile_sdk.ev
        public ev a(int r3, int r4) {
            int r5 = ev.a(r3, r4, size());
            if (r5 != 0) goto L7;
            return ev.f4099b;
        L7:
            return new e(this.f4117f, r3, r5);
        }

        @Override // ads_mobile_sdk.ev
        public void a(dv r4) throws IOException {
            r4.a(this.f4117f, 0, size());
        }
    }

    public static final class l implements f {
        /* synthetic */ l(kh4 r3) {
            this();
        }

        @Override // ads_mobile_sdk.ev.f
        public byte[] a(byte[] r3, int r4, int r5) {
            byte[] r6 = new byte[r5];
            System.arraycopy(r3, r4, r6, 0, r5);
            return r6;
        }

        private l() {
        }
    }

    static {
        f4099b = new k(rk1.f13845a);
        f4100c = i.f4112a;
        kh4 r3 = null;
        if (dj.b() == false) goto L5;
        f r4 = new l(r3);
    L6:
        f4101d = r4;
        f4102e = new a();
        return;
    L5:
        r4 = new d(r3);
        goto L6
    }

    public ev() {
        this.f4103a = 0;
    }

    private static int a(byte r3) {
        return r3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public static ev b(byte[] r3) {
        return a(r3, false);
    L5:
        e = move-exception;
        throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
    }

    static /* bridge */ /* synthetic */ int d(byte r3) {
        return a(r3);
    }

    static /* bridge */ /* synthetic */ boolean f(byte[] r3, int r4, byte[] r5, int r6, int r7) {
        return a(r3, r4, r5, r6, r7);
    }

    private String j() {
        if (size() > 50) goto L7;
        return jy3.a(this);
    L7:
        return jy3.a(b(0, 47)) + "...";
    }

    public abstract ev a(int r3, int r4);

    public abstract void a(dv r3) throws IOException;

    public abstract int b(int r3, int r4, int r5);

    public abstract ev b(int r3, int r4);

    public abstract String b(Charset r3);

    public abstract void b(byte[] r3, int r4, int r5, int r6);

    public abstract boolean b(ev r3);

    public abstract ByteBuffer c();

    public abstract int d();

    public final ev e(int r3) {
        return a(r3, size());
    }

    public abstract boolean e();

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ev) == true) goto L8;
        return false;
    L8:
        ev r6 = (ev) r5;
        int r3 = size();
        if (r3 == r6.size()) goto L11;
        return false;
    L11:
        if (r3 != 0) goto L13;
        return true;
    L13:
        int r4 = h();
        int r7 = r6.h();
        if (r4 == 0) goto L19;
        if (r7 == 0) goto L19;
        if (r4 == r7) goto L19;
        return false;
    L19:
        return b(r6);
    }

    public abstract g f();

    public abstract c00 g();

    public final int h() {
        return this.f4103a;
    }

    public final int hashCode() {
        int r3 = this.f4103a;
        if (r3 != 0) goto L8;
        int r4 = size();
        r3 = b(r4, 0, r4);
        if (r3 != 0) goto L7;
        r3 = 1;
    L7:
        this.f4103a = r3;
    L8:
        return r3;
    }

    public final byte[] i() {
        int r3 = size();
        if (r3 == 0) goto L5;
        byte[] r4 = new byte[r3];
        b(r4, 0, 0, r3);
        return r4;
    L5:
        return rk1.f13845a;
    }

    public final boolean isEmpty() {
        if (size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public abstract int size();

    public final String toString() {
        Locale r3 = Locale.ROOT;
        return "<ByteString@" + Integer.toHexString(System.identityHashCode(this)) + " size=" + size() + " contents=\"" + j() + "\">";
    }

    private static ev a(Iterator<ev> r3, int r4) {
        if (r4 < 1) goto L9;
        if (r4 == 1) goto L6;
        int r5 = r4 >>> 1;
        return a(r3, r5).a(a(r3, r4 - r5));
    L6:
        return r3.next();
    L9:
        Locale r6 = Locale.ROOT;
        throw new IllegalArgumentException("length (" + r4 + ") must be >= 1");
    }

    public static h d(int r3) {
        return new h(r3, null);
    }

    public static ev b(byte[] r3, int r4, int r5, boolean r6) throws ps1 {
        if (r6 == false) goto L9;
        if (p74.b(r3, r4, r4 + r5) == true) goto L9;
        throw ps1.d();
    L9:
        return new e(r3, r4, r5);
    }

    public static int a(int r3, int r4, int r5) {
        int r6 = r4 - r3;
        if ((((r3 | r4) | r6) | (r5 - r4)) >= 0) goto L12;
        if (r3 < 0) goto L11;
        if (r4 >= r3) goto L9;
        throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + r3 + ", " + r4);
    L9:
        throw new IndexOutOfBoundsException("End index: " + r4 + " >= " + r5);
    L11:
        throw new IndexOutOfBoundsException("Beginning index: " + r3 + " < 0");
    L12:
        return r6;
    }

    public final ev a(ev r5) {
        if ((Integer.MAX_VALUE - size()) < r5.size()) goto L7;
        return ld3.a(this, r5);
    L7:
        throw new IllegalArgumentException("ByteString would be too long: " + size() + "+" + r5.size());
    }

    public static ev a(Iterable<ev> r3) {
        if ((r3 instanceof Collection) == true) goto L8;
        Iterator<ev> r4 = r3.iterator();
        int r5 = 0;
    L6:
        if (r4.hasNext() == false) goto L9;
        r4.next();
        r5 = r5 + 1;
    L9:
        if (r5 != 0) goto L13;
        return f4099b;
    L13:
        return a(r3.iterator(), r5);
    L8:
        r5 = ((Collection) r3).size();
        goto L9
    }

    public static ev a(byte[] r3) {
        return a(r3, 0, r3.length);
    }

    public static ev a(byte[] r3, int r4, int r5) {
        return a(r3, r4, r5, false);
    L5:
        e = move-exception;
        throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
    }

    public static ev a(byte[] r3, int r4, int r5, boolean r6) throws ps1 {
        if (r5 == 0) goto L4;
        a(r4, r4 + r5, r3.length);
        byte[] r7 = f4101d.a(r3, r4, r5);
        if (r6 == false) goto L13;
        if (p74.a(r7) == true) goto L13;
        throw ps1.d();
    L13:
        return new k(r7);
    L4:
        return f4099b;
    }

    public static ev a(String r3) {
        if (r3.isEmpty() == false) goto L7;
        return f4099b;
    L7:
        return new k(r3.getBytes(StandardCharsets.UTF_8));
    }

    @Deprecated
    public final void a(byte[] r3, int r4, int r5, int r6) {
        a(r4, r4 + r6, size());
        a(r5, r5 + r6, r3.length);
        if (r6 <= 0) goto L6;
        b(r3, r4, r5, r6);
        return;
    }

    private static ev a(InputStream r5, int r6) throws IOException {
        byte[] r3 = new byte[r6];
        int r4 = 0;
    L3:
        if (r4 >= r6) goto L8;
        int r7 = r5.read(r3, r4, r6 - r4);
        if (r7 == (-1)) goto L8;
        r4 = r4 + r7;
    L8:
        if (r4 != 0) goto L12;
        return null;
    L12:
        return a(r3, 0, r4);
    }

    public static ev a(InputStream r3) throws IOException {
        return a(r3, 256, 8192);
    }

    private static boolean a(byte[] r3, int r4, byte[] r5, int r6, int r7) {
        int r8 = r4 + r7;
        a(r4, r8, r3.length);
        a(r6, r7 + r6, r5.length);
    L3:
        if (r4 >= r8) goto L9;
        if (r3[r4] != r5[r6]) goto L6;
        r4 = r4 + 1;
        r6 = r6 + 1;
        goto L3
    L6:
        return false;
    L9:
        return true;
    }

    public final String a(Charset r3) {
        if (isEmpty() == false) goto L7;
        return "";
    L7:
        return b(r3);
    }

    public static ev a(byte[] r3, boolean r4) throws ps1 {
        if (r3.length == 0) goto L5;
        if (r4 == false) goto L13;
        if (p74.a(r3) == true) goto L13;
        throw ps1.d();
    L13:
        return new k(r3);
    L5:
        return f4099b;
    }

    public static ev a(InputStream r3, int r4, int r5) throws IOException {
        ArrayList r6 = new ArrayList();
    L3:
        ev r7 = a(r3, r4);
        if (r7 == null) goto L6;
        r6.add(r7);
        r4 = Math.min(r4 * 2, r5);
        goto L3
    L6:
        return a(r6);
    }
}
