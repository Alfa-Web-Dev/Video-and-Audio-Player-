package org.apache.http.util;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes7.dex */
public final class ExceptionUtils {
    private static final Method INIT_CAUSE_METHOD = null;
    static /* synthetic */ Class class$java$lang$Throwable;

    static {
        INIT_CAUSE_METHOD = getInitCauseMethod();
    }

    private ExceptionUtils() {
    }

    static /* synthetic */ Class class$(String r3) {
        return Class.forName(r3);
    L4:
        e = move-exception;
        throw new NoClassDefFoundError(e.getMessage());
    }

    private static Method getInitCauseMethod() {
        Class r3 = class$java$lang$Throwable;     // Catch: NoSuchMethodException -> L11
        if (r3 != null) goto L6;
        r3 = class$("java.lang.Throwable");     // Catch: NoSuchMethodException -> L11
        class$java$lang$Throwable = r3;     // Catch: NoSuchMethodException -> L11
    L6:
        Class<?>[] r4 = {r3};     // Catch: NoSuchMethodException -> L11
        Class r5 = class$java$lang$Throwable;     // Catch: NoSuchMethodException -> L11
        if (r5 != null) goto L9;
        r5 = class$("java.lang.Throwable");     // Catch: NoSuchMethodException -> L11
        class$java$lang$Throwable = r5;     // Catch: NoSuchMethodException -> L11
    L9:
        return r5.getMethod("initCause", r4);
    L11:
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
