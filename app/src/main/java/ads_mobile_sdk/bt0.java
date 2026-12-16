package ads_mobile_sdk;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class bt0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile a f1506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile bt0 f1507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile bt0 f1508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final bt0 f1509f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f1510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<b, z11.c<?, ?>> f1511b;

    public static final enum a extends Enum<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f1512a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f1513b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ a[] f1514c = null;

        static {
            f1512a = new a("EAGER", 0);
            f1513b = new a("LAZY_VERIFY_ON_ACCESS", 1);
            f1514c = d();
        }

        private a(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ a[] d() {
            return new a[]{f1512a, f1513b};
        }

        public static a[] values() {
            return (a[]) f1514c.clone();
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f1515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f1516b;

        public b(Object r3, int r4) {
            this.f1515a = r3;
            this.f1516b = r4;
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof b) == true) goto L5;
            return false;
        L5:
            b r5 = (b) r4;
            if (this.f1515a == r5.f1515a) goto L8;
        L11:
            return false;
        L8:
            if (this.f1516b != r5.f1516b) goto L11;
            return true;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f1515a) * 65535) + this.f1516b;
        }
    }

    static {
        f1506c = a.f1512a;
        f1509f = new bt0(true);
    }

    public bt0(boolean r3) {
        this.f1510a = -1;
        this.f1511b = Collections.EMPTY_MAP;
    }

    public static bt0 b() {
        bt0 r3 = f1508e;
        if (r3 == null) goto L6;
        return r3;
    L6:
        monitor-enter(bt0.class);
        bt0 r4 = f1508e;     // Catch: Throwable -> L11
        if (r4 == null) goto L14;
        monitor-exit(bt0.class);     // Catch: Throwable -> L11
        return r4;
    L14:
        if (dj.f2832b == false) goto L16;
        bt0 r5 = d();     // Catch: Throwable -> L11
    L17:
        f1508e = r5;     // Catch: Throwable -> L11
        monitor-exit(bt0.class);     // Catch: Throwable -> L11
        return r5;
    L16:
        r5 = zs0.b();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public static bt0 d() {
        return x11.a(bt0.class);
    }

    public <ContainingType extends g02> z11.c<ContainingType, ?> a(ContainingType r3, int r4) {
        at0.a(this.f1511b.get(new b(r3, r4)));
        return null;
    }

    public boolean c() {
        byte r3 = this.f1510a;
        if (r3 != 1) goto L6;
        return true;
    L6:
        if (r3 != 0) goto L9;
        return false;
    L9:
        if (f1506c != a.f1513b) goto L11;
        return true;
    L11:
        return false;
    }

    public static bt0 a() {
        if (dj.f2832b == true) goto L5;
        bt0 r3 = f1507d;
        if (r3 == null) goto L9;
        return r3;
    L9:
        monitor-enter(bt0.class);
        bt0 r4 = f1507d;     // Catch: Throwable -> L13
        if (r4 != null) goto L15;
        r4 = zs0.a();     // Catch: Throwable -> L13
        f1507d = r4;     // Catch: Throwable -> L13
    L15:
        monitor-exit(bt0.class);     // Catch: Throwable -> L13
        return r4;
    L13:
        th = move-exception;
        throw th;
    L5:
        return f1509f;
    }
}
