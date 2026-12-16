package cz.msebera.android.httpclient.util;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class ExceptionUtils {
    private static final Method INIT_CAUSE_METHOD = null;

    static {
        INIT_CAUSE_METHOD = getInitCauseMethod();
    }

    private ExceptionUtils() {
    }

    private static Method getInitCauseMethod() {
        return Throwable.class.getMethod("initCause", new Class[]{Throwable.class});
    L5:
        return null;
    }

    public static void initCause(Throwable r3, Throwable r4) {
        Method r5 = INIT_CAUSE_METHOD;
        if (r5 == null) goto L9;
        r5.invoke(r3, new Object[]{r4});     // Catch: Exception -> L6
        return;
    L10:
        return;
    }
}
