package androidx.test.internal.util;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.test.internal.platform.ServiceLoaderWrapper;
import androidx.test.internal.platform.ThreadChecker;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class Checks {

    private static class ThreadCheckerSingleton {
        private static final ThreadChecker INSTANCE = null;

        static {
            INSTANCE = (ThreadChecker) ServiceLoaderWrapper.loadSingleService(ThreadChecker.class, new a());
        }

        private ThreadCheckerSingleton() {
        }

        public static /* synthetic */ ThreadChecker a() {
            return new AnonymousClass1();
        }

        static /* synthetic */ ThreadChecker access$000() {
            return INSTANCE;
        }
    }

    private Checks() {
    }

    public static void checkArgument(boolean r3) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException();
    }

    public static void checkMainThread() {
        ThreadCheckerSingleton.access$000().checkMainThread();
    }

    public static void checkNotMainThread() {
        ThreadCheckerSingleton.access$000().checkNotMainThread();
    }

    @NonNull
    @CanIgnoreReturnValue
    public static <T> T checkNotNull(T r3) {
        r3.getClass();
        return r3;
    }

    public static void checkState(boolean r3) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException();
    }

    private static String format(String r6, Object... r7) {
        String r8 = String.valueOf(r6);
        StringBuilder r3 = new StringBuilder(r8.length() + (r7.length * 16));
        int r4 = 0;
        int r5 = 0;
    L4:
        if (r4 >= r7.length) goto L9;
        int r9 = r8.indexOf("%s", r5);
        if (r9 == (-1)) goto L9;
        r3.append(r8.substring(r5, r9));
        r3.append(r7[r4]);
        r5 = r9 + 2;
        r4 = r4 + 1;
    L9:
        r3.append(r8.substring(r5));
        if (r4 >= r7.length) goto L17;
        r3.append(" [");
        int r10 = r4 + 1;
        r3.append(r7[r4]);
    L13:
        if (r10 >= r7.length) goto L15;
        r3.append(", ");
        r3.append(r7[r10]);
        r10 = r10 + 1;
        goto L13
    L15:
        r3.append(']');
    L17:
        return r3.toString();
    }

    public static void checkArgument(boolean r3, Object r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.valueOf(r4));
    }

    @NonNull
    @CanIgnoreReturnValue
    public static <T> T checkNotNull(T r3, Object r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException(String.valueOf(r4));
    }

    public static void checkState(boolean r3, Object r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(String.valueOf(r4));
    }

    public static void checkArgument(boolean r3, String r4, Object... r5) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(format(r4, r5));
    }

    @NonNull
    @CanIgnoreReturnValue
    public static <T> T checkNotNull(T r3, String r4, Object... r5) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException(format(r4, r5));
    }

    public static void checkState(boolean r3, String r4, Object... r5) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(format(r4, r5));
    }
}
