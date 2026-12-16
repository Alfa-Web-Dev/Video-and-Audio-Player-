package ads_mobile_sdk;

import ads_mobile_sdk.z11;
import ads_mobile_sdk.z11.a;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class z11<MessageT extends z11<MessageT, BuilderT>, BuilderT extends a<MessageT, BuilderT>> extends f<MessageT, BuilderT> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    private static final ConcurrentMap<Class<?>, Object> parserOrInstanceMap = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected h64 f19582b;
    private int memoizedSerializedSize;

    public static abstract class a<MessageT extends z11<MessageT, BuilderT>, BuilderT extends a<MessageT, BuilderT>> extends f.a<MessageT, BuilderT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MessageT f19583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected MessageT f19584b;

        public a(MessageT r3) {
            this.f19583a = r3;
            if (r3.p() == true) goto L7;
            this.f19584b = (MessageT) g();
            return;
        L7:
            throw new IllegalArgumentException("Default instance must be immutable.");
        }

        private MessageT g() {
            return (MessageT) this.f19583a.t();
        }

        @Override // ads_mobile_sdk.g02.a
        public /* bridge */ /* synthetic */ g02 a() {
            return c();
        }

        public final MessageT b() {
            MessageT r3 = (MessageT) c();
            if (r3.isInitialized() == false) goto L6;
            return r3;
        L6:
            throw f.a.a(r3);
        }

        public MessageT c() {
            if (this.f19584b.p() == false) goto L5;
            this.f19584b.q();
            return this.f19584b;
        L5:
            return this.f19584b;
        }

        public BuilderT clone() {
            BuilderT r3 = (BuilderT) f().s();
            r3.f19584b = (MessageT) c();
            return r3;
        }

        public final void d() {
            if (this.f19584b.p() == true) goto L6;
            e();
            return;
        }

        public void e() {
            MessageT r3 = (MessageT) g();
            a(r3, this.f19584b);
            this.f19584b = r3;
        }

        public MessageT f() {
            return this.f19583a;
        }

        @Override // ads_mobile_sdk.h02
        public final boolean isInitialized() {
            return z11.d(this.f19584b, false);
        }

        public BuilderT a(MessageT r3) {
            if (r3 == null) goto L9;
            if (f().getClass().isInstance(r3) == true) goto L9;
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        L9:
            if (f().equals(r3) == false) goto L11;
            return this;
        L11:
            d();
            a(this.f19584b, r3);
            return this;
        }

        /* JADX INFO: renamed from: clone, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ Object m4clone() throws CloneNotSupportedException {
            return clone();
        }

        private static <MessageT extends z11<?, ?>> void a(MessageT r3, MessageT r4) {
            k03.a().a(r3).a(r3, r4);
        }
    }

    public static class b<T extends z11<T, ?>> extends h<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T f19585b;

        public b(T r3) {
            this.f19585b = r3;
        }

        static /* bridge */ /* synthetic */ z11 d(b r3) {
            return r3.f19585b;
        }

        @Override // ads_mobile_sdk.jm2
        public /* bridge */ /* synthetic */ Object a(c00 r3, bt0 r4) throws ps1 {
            return d(r3, r4);
        }

        public T d(c00 r3, bt0 r4) throws ps1 {
            return (T) z11.a(this.f19585b, r3, r4);
        }
    }

    public static class c<ContainingType extends g02, ExtensionT> extends ys0<ContainingType, ExtensionT> {
    }

    public static final enum d extends Enum<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f19586a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f19587b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f19588c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f19589d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final d f19590e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final d f19591f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final d f19592g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final /* synthetic */ d[] f19593h = null;

        static {
            f19586a = new d("GET_MEMOIZED_IS_INITIALIZED", 0);
            f19587b = new d("SET_MEMOIZED_IS_INITIALIZED", 1);
            f19588c = new d("BUILD_MESSAGE_INFO", 2);
            f19589d = new d("NEW_MUTABLE_INSTANCE", 3);
            f19590e = new d("NEW_BUILDER", 4);
            f19591f = new d("GET_DEFAULT_INSTANCE", 5);
            f19592g = new d("GET_PARSER", 6);
            f19593h = d();
        }

        private d(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ d[] d() {
            return new d[]{f19586a, f19587b, f19588c, f19589d, f19590e, f19591f, f19592g};
        }

        public static d[] values() {
            return (d[]) f19593h.clone();
        }
    }

    static {
        parserOrInstanceMap = new ConcurrentHashMap();
    }

    public z11() {
        this.memoizedSerializedSize = -1;
        this.f19582b = h64.b();
    }

    private static <T extends z11<T, ?>> T a(T r3) throws ps1 {
        if (r3 != null) goto L4;
    L8:
        return r3;
    L4:
        if (r3.isInitialized() == true) goto L8;
        throw r3.b().a().a(r3);
    }

    private int b(mi3<?> r3) {
        if (r3 != null) goto L6;
        return k03.a().a(this).b(this);
    L6:
        return r3.b(this);
    }

    static /* bridge */ /* synthetic */ boolean d(z11 r3, boolean r4) {
        return a(r3, r4);
    }

    public static rk1.c i() {
        return qk1.e();
    }

    public static rk1.e j() {
        return mx1.e();
    }

    public static <E> rk1.f<E> k() {
        return l03.e();
    }

    public abstract Object a(d r3, Object r4, Object r5);

    public final void e() {
        this.f4197a = 0;
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L9;
        return false;
    L9:
        if (getClass() == r4.getClass()) goto L12;
        return false;
    L12:
        return k03.a().a(this).b(this, (z11) r4);
    }

    public final void f() {
        b(Integer.MAX_VALUE);
    }

    public final int g() {
        return k03.a().a(this).d(this);
    }

    @Override // ads_mobile_sdk.h02
    public /* bridge */ /* synthetic */ g02 getDefaultInstanceForType() {
        return l();
    }

    @Override // ads_mobile_sdk.g02
    public final jm2<MessageT> getParserForType() {
        return (jm2) a(d.f19592g, null, null);
    }

    @Override // ads_mobile_sdk.g02
    public int getSerializedSize() {
        return a(null);
    }

    public final <Message2T extends z11<Message2T, Builder2T>, Builder2T extends a<Message2T, Builder2T>> Builder2T h() {
        return (Builder2T) a(d.f19590e, null, null);
    }

    public int hashCode() {
        if (p() == false) goto L7;
        return g();
    L7:
        if (o() == false) goto L10;
        a(g());
    L10:
        return m();
    }

    @Override // ads_mobile_sdk.h02
    public final boolean isInitialized() {
        return a(this, true);
    }

    public final MessageT l() {
        return (MessageT) a(d.f19591f, null, null);
    }

    public final int m() {
        return this.f4197a;
    }

    public final int n() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    @Override // ads_mobile_sdk.g02
    public /* bridge */ /* synthetic */ g02.a newBuilderForType() {
        return s();
    }

    public final boolean o() {
        if (m() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean p() {
        if (this.memoizedSerializedSize >= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final void q() {
        k03.a().a(this).c(this);
        r();
    }

    public final void r() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final BuilderT s() {
        return (BuilderT) a(d.f19590e, null, null);
    }

    public final MessageT t() {
        return (MessageT) a(d.f19589d, null, null);
    }

    public String toString() {
        return i02.a(this, super.toString());
    }

    public final BuilderT u() {
        return (BuilderT) ((a) a(d.f19590e, null, null)).a(this);
    }

    public final Object d() throws Exception {
        return a(d.f19588c, null, null);
    }

    private static <T extends z11<T, ?>> T b(T r3, ev r4, bt0 r5) throws ps1 {
        c00 r6 = r4.g();
        T r7 = (T) a(r3, r6, r5);
        r6.a(0);     // Catch: ps1 -> L5
        return r7;
    L5:
        e = move-exception;
        throw e.a(r7);
    }

    @Override // ads_mobile_sdk.f
    public int a(mi3 r4) {
        if (p() == false) goto L10;
        int r5 = b(r4);
        if (r5 < 0) goto L8;
        return r5;
    L8:
        throw new IllegalStateException("serialized size must be non-negative, was " + r5);
    L10:
        if (n() != Integer.MAX_VALUE) goto L12;
        int r6 = b(r4);
        b(r6);
        return r6;
    L12:
        return n();
    }

    public void b(int r4) {
        if (r4 < 0) goto L6;
        this.memoizedSerializedSize = (r4 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        return;
    L6:
        throw new IllegalStateException("serialized size must be non-negative, was " + r4);
    }

    public static <T extends z11<T, ?>> jm2<T> b(Class<T> r4) {
        ConcurrentMap<Class<?>, Object> r3 = parserOrInstanceMap;
        Object r5 = r3.get(r4);
        if (r5 != null) goto L5;
        a(r4);
        r5 = r3.get(r4);
    L5:
        if (r5 == null) goto L16;
        if ((r5 instanceof jm2) == true) goto L9;
        b r6 = new b((z11) r5);
        if (r3.replace((Class<?>) r4, r5, r6) == false) goto L14;
        return r6;
    L14:
        return (jm2) r3.get(r4);
    L9:
        return (jm2) r5;
    L16:
        throw new IllegalStateException("Default instance cannot be null.");
    }

    public static Object a(Method r3, Object r4, Object... r5) {
        return r3.invoke(r4, r5);
    L15:
        e = move-exception;
        throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
    L4:
        e = move-exception;
        Throwable r6 = e.getCause();
        if ((r6 instanceof RuntimeException) == true) goto L14;
        if ((r6 instanceof Error) == false) goto L12;
        throw ((Error) r6);
    L12:
        throw new RuntimeException("Unexpected exception thrown by generated accessor method.", r6);
    L14:
        throw ((RuntimeException) r6);
    }

    private static final <T extends z11<T, ?>> boolean a(T r4, boolean r5) {
        Object r3 = r4.a(d.f19586a, null, null);
        if (r3 != null) goto L6;
        return true;
    L6:
        if ((r3 instanceof Byte) == false) goto L13;
        byte r6 = ((Byte) r3).byteValue();
        if (r6 != 1) goto L10;
        return true;
    L10:
        if (r6 != 0) goto L13;
        return false;
    L13:
        boolean r7 = k03.a().a(r4).a(r4);
        if (r5 == false) goto L20;
        d r8 = d.f19587b;
        if (r7 == false) goto L18;
        Object r9 = r4;
    L19:
        r4.a(r8, r9, null);
        goto L20
    L18:
        r9 = null;
    L20:
        return r7;
    }

    public static rk1.c a(rk1.c r3) {
        return r3.a(r3.size() * 2);
    }

    public static rk1.e a(rk1.e r3) {
        return r3.a(r3.size() * 2);
    }

    public static <E> rk1.f<E> a(rk1.f<E> r3) {
        return r3.a(r3.size() * 2);
    }

    public static <T extends z11<T, ?>> T a(T r3, ev r4) throws ps1 {
        return (T) a(a(r3, r4, bt0.a()));
    }

    public static <T extends z11<T, ?>> T a(T r3, ev r4, bt0 r5) throws ps1 {
        return (T) a(b(r3, r4, r5));
    }

    public static <T extends z11<T, ?>> T a(T r3, InputStream r4) throws ps1 {
        return (T) a(a(r3, c00.a(r4), bt0.a()));
    }

    public static <T extends z11<T, ?>> T a(T r3, byte[] r4) throws ps1 {
        return (T) a(a(r3, r4, 0, r4.length, bt0.a()));
    }

    public static <T extends z11<T, ?>> T a(T r3, byte[] r4, bt0 r5) throws ps1 {
        return (T) a(a(r3, r4, 0, r4.length, r5));
    }

    public static <T extends z11<T, ?>> T a(T r3, c00 r4, bt0 r5) throws ps1 {
        T r6 = (T) r3.t();
        mi3 r7 = k03.a().a(r6);     // Catch: IOException -> L5 f64 -> L7 ps1 -> L9 RuntimeException -> L11
        r7.a(r6, d00.a(r4), r5);     // Catch: IOException -> L5 f64 -> L7 ps1 -> L9 RuntimeException -> L11
        r7.c(r6);     // Catch: IOException -> L5 f64 -> L7 ps1 -> L9 RuntimeException -> L11
        return r6;
    L7:
        e = move-exception;
        throw e.a().a(r6);
    L9:
        e = e;
        if (e.a() == false) goto L29;
        e = new ps1(e);
    L29:
        throw e.a(r6);
    L5:
        e = move-exception;
        if ((e.getCause() instanceof ps1) == false) goto L22;
        throw ((ps1) e.getCause());
    L22:
        throw new ps1(e).a(r6);
    L11:
        e = move-exception;
        if ((e.getCause() instanceof ps1) == true) goto L15;
        throw e;
    L15:
        throw ((ps1) e.getCause());
    }

    private static <T extends z11<T, ?>> T a(T r6, byte[] r7, int r8, int r9, bt0 r10) throws ps1 {
        if (r9 != 0) goto L4;
        return r6;
    L4:
        T r3 = (T) r6.t();
        mi3 r4 = k03.a().a(r3);     // Catch: IOException -> L7 f64 -> L9 ps1 -> L11 IndexOutOfBoundsException -> L13
        r4.a(r3, r7, r8, r8 + r9, new vo.a(r10));     // Catch: IOException -> L7 f64 -> L9 ps1 -> L11 IndexOutOfBoundsException -> L13
        r4.c(r3);     // Catch: IOException -> L7 f64 -> L9 ps1 -> L11 IndexOutOfBoundsException -> L13
        return r3;
    L9:
        e = move-exception;
        throw e.a().a(r3);
    L11:
        e = move-exception;
        ps1 r11 = e;
        if (r11.a() == false) goto L27;
        r11 = new ps1(r11);
    L27:
        throw r11.a(r3);
    L7:
        e = move-exception;
        if ((e.getCause() instanceof ps1) == false) goto L20;
        throw ((ps1) e.getCause());
    L20:
        throw new ps1(e).a(r3);
    L14:
        throw ps1.l().a(r3);
    }

    public static <T extends z11<T, ?>> void a(Class<T> r3, T r4) {
        r4.r();
        parserOrInstanceMap.put(r3, r4);
    }

    public final void a(int r3) {
        this.f4197a = r3;
    }

    @Override // ads_mobile_sdk.g02
    public void a(e00 r3) throws IOException {
        k03.a().a(this).a(this, f00.a(r3));
    }

    public static <T extends z11<?, ?>> T a(Class<T> r4) {
        ConcurrentMap<Class<?>, Object> r3 = parserOrInstanceMap;
        Object r5 = r3.get(r4);
        if (r5 == null) goto L21;
    L9:
        if (r5 != null) goto L16;
        r5 = ((z11) p64.a(r4)).l();
        if (r5 == null) goto L14;
        r3.put(r4, r5);
        goto L16
    L14:
        throw new IllegalStateException();
    L16:
        if ((r5 instanceof z11) == false) goto L20;
        return (T) r5;
    L20:
        return (T) b.d((b) r5);
    L21:
        Class.forName(r4.getName(), true, r4.getClassLoader());     // Catch: ClassNotFoundException -> L6
        r5 = r3.get(r4);
    L6:
        e = move-exception;
        throw new IllegalStateException("Class initialization cannot fail.", e);
    }

    public static Object a(g02 r3, String r4, Object[] r5) {
        return new c63(r3, r4, r5);
    }
}
