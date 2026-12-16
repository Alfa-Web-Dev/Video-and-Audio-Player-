package kotlin.jvm.internal;

import java.util.Arrays;
import kotlin.KotlinNullPointerException;
import kotlin.SinceKotlin;
import kotlin.UninitializedPropertyAccessException;

/* JADX INFO: loaded from: classes7.dex */
public class Intrinsics {

    @SinceKotlin
    public static class Kotlin {
    }

    public static boolean a(Float r3, float r4) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.floatValue() != r4) goto L9;
        return true;
    L9:
        return false;
    }

    public static boolean b(Float r3, Float r4) {
        if (r3 != null) goto L7;
        if (r4 != null) goto L6;
        return true;
    L6:
        return false;
    L7:
        if (r4 != null) goto L9;
    L11:
        return false;
    L9:
        if (r3.floatValue() != r4.floatValue()) goto L11;
        return true;
    }

    public static boolean c(Object r3, Object r4) {
        if (r3 != null) goto L9;
        if (r4 != null) goto L6;
        return true;
    L6:
        return false;
    L9:
        return r3.equals(r4);
    }

    public static void d(Object r3, String r4) {
        if (r3 == null) goto L5;
        return;
    L5:
        throw ((IllegalStateException) o(new IllegalStateException(r4 + " must not be null")));
    }

    public static void e(Object r3) {
        if (r3 != null) goto L5;
        q();
        return;
    }

    public static void f(Object r3, String r4) {
        if (r3 != null) goto L5;
        r(r4);
        return;
    }

    public static void g(Object r3, String r4) {
        if (r3 == null) goto L5;
        return;
    L5:
        throw ((NullPointerException) o(new NullPointerException(r4 + " must not be null")));
    }

    public static void h(Object r3, String r4) {
        if (r3 != null) goto L5;
        u(r4);
        return;
    }

    public static void i(Object r3, String r4) {
        if (r3 != null) goto L5;
        t(r4);
        return;
    }

    public static int j(int r3, int r4) {
        if (r3 >= r4) goto L5;
        return -1;
    L5:
        if (r3 != r4) goto L8;
        return 0;
    L8:
        return 1;
    }

    public static int k(long r3, long r4) {
        if (r3 >= r4) goto L6;
        return -1;
    L6:
        if (r3 != r4) goto L9;
        return 0;
    L9:
        return 1;
    }

    private static String l(String r4) {
        StackTraceElement[] r3 = Thread.currentThread().getStackTrace();
        String r5 = Intrinsics.class.getName();
        int r6 = 0;
    L4:
        if (r3[r6].getClassName().equals(r5) == true) goto L7;
        r6 = r6 + 1;
    L7:
        if (r3[r6].getClassName().equals(r5) == false) goto L9;
        r6 = r6 + 1;
        goto L7
    L9:
        StackTraceElement r7 = r3[r6];
        return "Parameter specified as non-null is null: method " + r7.getClassName() + "." + r7.getMethodName() + ", parameter " + r4;
    }

    public static void m() {
        v();
    }

    public static void n(int r3, String r4) {
        v();
    }

    private static Throwable o(Throwable r3) {
        return p(r3, Intrinsics.class.getName());
    }

    static Throwable p(Throwable r5, String r6) {
        StackTraceElement[] r3 = r5.getStackTrace();
        int r4 = r3.length;
        int r7 = -1;
        int r8 = 0;
    L3:
        if (r8 >= r4) goto L8;
        if (r6.equals(r3[r8].getClassName()) == false) goto L7;
        r7 = r8;
    L7:
        r8 = r8 + 1;
        goto L3
    L8:
        r5.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(r3, r7 + 1, r4));
        return r5;
    }

    public static void q() {
        throw ((NullPointerException) o(new NullPointerException()));
    }

    public static void r(String r3) {
        throw ((NullPointerException) o(new NullPointerException(r3)));
    }

    public static void s() {
        throw ((KotlinNullPointerException) o(new KotlinNullPointerException()));
    }

    private static void t(String r3) {
        throw ((IllegalArgumentException) o(new IllegalArgumentException(l(r3))));
    }

    private static void u(String r3) {
        throw ((NullPointerException) o(new NullPointerException(l(r3))));
    }

    public static void v() {
        w("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    public static void w(String r3) {
        throw new UnsupportedOperationException(r3);
    }

    public static void x(String r3) {
        throw ((UninitializedPropertyAccessException) o(new UninitializedPropertyAccessException(r3)));
    }

    public static void y(String r3) {
        x("lateinit property " + r3 + " has not been initialized");
    }
}
