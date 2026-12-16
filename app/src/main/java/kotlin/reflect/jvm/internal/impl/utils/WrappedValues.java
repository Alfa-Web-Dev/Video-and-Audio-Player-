package kotlin.reflect.jvm.internal.impl.utils;

/* JADX INFO: loaded from: classes7.dex */
public class WrappedValues {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f90653a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f90654b;

    private static final class ThrowableWrapper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Throwable f90655a;

        /* synthetic */ ThrowableWrapper(Throwable r3, AnonymousClass1 r4) {
            this(r3);
        }

        private static /* synthetic */ void a(int r7) {
            if (r7 == 1) goto L5;
            String r3 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        L7:
            if (r7 == 1) goto L9;
            int r4 = 3;
        L10:
            Object[] r5 = new Object[r4];
            if (r7 == 1) goto L13;
            r5[0] = "throwable";
        L14:
            if (r7 == 1) goto L16;
            r5[1] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues$ThrowableWrapper";
        L17:
            if (r7 == 1) goto L19;
            r5[2] = "<init>";
        L19:
            String r6 = String.format(r3, r5);
            if (r7 == 1) goto L23;
            throw new IllegalArgumentException(r6);
        L23:
            throw new IllegalStateException(r6);
        L16:
            r5[1] = "getThrowable";
            goto L17
        L13:
            r5[0] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues$ThrowableWrapper";
            goto L14
        L9:
            r4 = 2;
            goto L10
        L5:
            r3 = "@NotNull method %s.%s must not return null";
            goto L7
        }

        public Throwable b() {
            Throwable r3 = this.f90655a;
            if (r3 != null) goto L5;
            a(1);
        L5:
            return r3;
        }

        public String toString() {
            return this.f90655a.toString();
        }

        private ThrowableWrapper(Throwable r3) {
            if (r3 != null) goto L4;
            a(0);
        L4:
            this.f90655a = r3;
        }
    }

    public static class WrappedProcessCanceledException extends RuntimeException {
        public WrappedProcessCanceledException(Throwable r3) {
            super("Rethrow stored exception", r3);
        }
    }

    static {
        f90653a = new AnonymousClass1();
        f90654b = false;
    }

    private static /* synthetic */ void a(int r8) {
        if (r8 == 1) goto L6;
        if (r8 == 2) goto L6;
        String r3 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
    L8:
        if (r8 == 1) goto L11;
        if (r8 == 2) goto L11;
        int r4 = 3;
    L12:
        Object[] r5 = new Object[r4];
        if (r8 == 1) goto L18;
        if (r8 == 2) goto L18;
        if (r8 == 3) goto L17;
        r5[0] = "value";
    L19:
        if (r8 == 1) goto L22;
        if (r8 == 2) goto L22;
        r5[1] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues";
    L23:
        if (r8 == 1) goto L31;
        if (r8 == 2) goto L31;
        if (r8 != 3) goto L27;
        r5[2] = "escapeThrowable";
        goto L31
    L27:
        if (r8 == 4) goto L29;
        r5[2] = "unescapeNull";
        goto L31
    L29:
        r5[2] = "unescapeExceptionOrNull";
    L31:
        String r6 = String.format(r3, r5);
        if (r8 == 1) goto L36;
        if (r8 == 2) goto L36;
        throw new IllegalArgumentException(r6);
    L36:
        throw new IllegalStateException(r6);
    L22:
        r5[1] = "escapeNull";
        goto L23
    L17:
        r5[0] = "throwable";
    L18:
        r5[0] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues";
    L11:
        r4 = 2;
    L6:
        r3 = "@NotNull method %s.%s must not return null";
        goto L8
    }

    public static Object b(Object r3) {
        if (r3 != null) goto L6;
        r3 = f90653a;
        if (r3 != null) goto L6;
        a(1);
    L6:
        return r3;
    }

    public static Object c(Throwable r3) {
        if (r3 != null) goto L5;
        a(3);
    L5:
        return new ThrowableWrapper(r3, null);
    }

    public static Object d(Object r3) {
        if (r3 != null) goto L5;
        a(4);
    L5:
        return e(f(r3));
    }

    public static Object e(Object r3) {
        if (r3 != null) goto L5;
        a(0);
    L5:
        if (r3 != f90653a) goto L8;
        return null;
    L8:
        return r3;
    }

    public static Object f(Object r3) {
        if ((r3 instanceof ThrowableWrapper) == false) goto L12;
        Throwable r4 = ((ThrowableWrapper) r3).b();
        if (f90654b == false) goto L11;
        if (ExceptionUtilsKt.a(r4) == false) goto L11;
        throw new WrappedProcessCanceledException(r4);
    L11:
        throw ExceptionUtilsKt.b(r4);
    L12:
        return r3;
    }
}
