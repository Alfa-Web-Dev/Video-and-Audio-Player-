package ads_mobile_sdk;

import java.nio.ByteBuffer;
import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public abstract class rk1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f13845a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ByteBuffer f13846b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c00 f13847c = null;

    public interface a {
        int getNumber();
    }

    public interface b {
        boolean a(int r3);
    }

    public interface c extends f<Integer> {
        @Override // ads_mobile_sdk.rk1.f
        c a(int r3);

        void b(int r3);

        int c(int r3);
    }

    public static class d<T> extends AbstractList<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f13848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a<T> f13849b;

        public interface a<T> {
            Object a(int r3);
        }

        public d(c r3, a<T> r4) {
            this.f13848a = r3;
            this.f13849b = r4;
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int r3) {
            return (T) this.f13849b.a(this.f13848a.c(r3));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f13848a.size();
        }
    }

    public interface e extends f<Long> {
        @Override // ads_mobile_sdk.rk1.f
        e a(int r3);

        void a(long r3);
    }

    public interface f<E> extends List<E>, RandomAccess {
        f a(int r3);

        void a();

        boolean b();
    }

    static {
        byte[] r3 = new byte[0];
        f13845a = r3;
        f13846b = ByteBuffer.wrap(r3);
        f13847c = c00.a(r3);
    }

    public static int a(long r3) {
        return (int) (r3 ^ (r3 >>> 32));
    }

    public static int a(boolean r3) {
        if (r3 == false) goto L5;
        return 1231;
    L5:
        return 1237;
    }

    public static <T> T a(T r3) {
        r3.getClass();
        return r3;
    }

    public static <T> T a(T r3, String r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException(r4);
    }

    public static int a(byte[] r3) {
        return a(r3, 0, r3.length);
    }

    public static int a(byte[] r3, int r4, int r5) {
        int r6 = a(r5, r3, r4, r5);
        if (r6 != 0) goto L6;
        return 1;
    L6:
        return r6;
    }

    public static int a(int r3, byte[] r4, int r5, int r6) {
        int r7 = r5;
    L4:
        if (r7 >= (r5 + r6)) goto L6;
        r3 = (r3 * 31) + r4[r7];
        r7 = r7 + 1;
        goto L4
    L6:
        return r3;
    }

    public static int a() {
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
