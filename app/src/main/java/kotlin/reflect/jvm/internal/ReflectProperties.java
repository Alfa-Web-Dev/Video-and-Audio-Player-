package kotlin.reflect.jvm.internal;

import java.lang.ref.SoftReference;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public class ReflectProperties {

    public static class LazySoftVal<T> extends Val<T> implements Function0<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Function0 f87008b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile SoftReference f87009c;

        public LazySoftVal(Object r3, Function0 r4) {
            if (r4 != null) goto L4;
            e(0);
        L4:
            this.f87009c = null;
            this.f87008b = r4;
            if (r3 == null) goto L8;
            this.f87009c = new SoftReference(a(r3));
            return;
        }

        private static /* synthetic */ void e(int r3) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", new Object[]{"initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal", "<init>"}));
        }

        @Override // kotlin.reflect.jvm.internal.ReflectProperties.Val, kotlin.jvm.functions.Function0
        public Object invoke() {
            SoftReference r3 = this.f87009c;
            if (r3 == null) goto L8;
            Object r4 = r3.get();
            if (r4 == null) goto L8;
            return d(r4);
        L8:
            Object r5 = this.f87008b.invoke();
            this.f87009c = new SoftReference(a(r5));
            return r5;
        }
    }

    public static class LazyVal<T> extends Val<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Function0 f87010b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile Object f87011c;

        public LazyVal(Function0 r3) {
            if (r3 != null) goto L4;
            e(0);
        L4:
            this.f87011c = null;
            this.f87010b = r3;
        }

        private static /* synthetic */ void e(int r3) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", new Object[]{"initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazyVal", "<init>"}));
        }

        @Override // kotlin.reflect.jvm.internal.ReflectProperties.Val, kotlin.jvm.functions.Function0
        public Object invoke() {
            Object r3 = this.f87011c;
            if (r3 != null) goto L5;
            Object r4 = this.f87010b.invoke();
            this.f87011c = a(r4);
            return r4;
        L5:
            return d(r3);
        }
    }

    public static abstract class Val<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Object f87012a = null;

        static {
            f87012a = new AnonymousClass1();
        }

        public Val() {
        }

        protected Object a(Object r3) {
            if (r3 == null) goto L4;
            return r3;
        L4:
            return f87012a;
        }

        public final Object c(Object r3, Object r4) {
            return invoke();
        }

        protected Object d(Object r3) {
            if (r3 != f87012a) goto L6;
            return null;
        L6:
            return r3;
        }

        public abstract Object invoke();
    }

    private static /* synthetic */ void a(int r3) {
        Object[] r4 = new Object[3];
        r4[0] = "initializer";
        r4[1] = "kotlin/reflect/jvm/internal/ReflectProperties";
        if (r3 == 1) goto L6;
        if (r3 == 2) goto L6;
        r4[2] = "lazy";
    L8:
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", r4));
    L6:
        r4[2] = "lazySoft";
        goto L8
    }

    public static LazyVal b(Function0 r3) {
        if (r3 != null) goto L5;
        a(0);
    L5:
        return new LazyVal(r3);
    }

    public static LazySoftVal c(Object r3, Function0 r4) {
        if (r4 != null) goto L5;
        a(1);
    L5:
        return new LazySoftVal(r3, r4);
    }

    public static LazySoftVal d(Function0 r3) {
        if (r3 != null) goto L5;
        a(2);
    L5:
        return c(null, r3);
    }
}
