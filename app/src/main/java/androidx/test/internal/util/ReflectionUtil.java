package androidx.test.internal.util;

import android.util.Log;
import androidx.annotation.RestrictTo;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
@Deprecated
public class ReflectionUtil {
    private static final String TAG = "ReflectionUtil";

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static class ReflectionException extends Exception {
        ReflectionException(Exception r3) {
            super("Reflective call failed", r3);
        }
    }

    public static class ReflectionParams {
        final Class<?> type;
        final Object value;

        public ReflectionParams(Class<?> r3, Object r4) {
            this.type = r3;
            this.value = r4;
        }

        public static Class<?>[] getTypes(ReflectionParams[] r3) {
            Class<?>[] r4 = new Class[r3.length];
            int r5 = 0;
        L4:
            if (r5 >= r3.length) goto L6;
            r4[r5] = r3[r5].type;
            r5 = r5 + 1;
            goto L4
        L6:
            return r4;
        }

        public static Object[] getValues(ReflectionParams[] r3) {
            Object[] r4 = new Object[r3.length];
            int r5 = 0;
        L4:
            if (r5 >= r3.length) goto L6;
            r4[r5] = r3[r5].value;
            r5 = r5 + 1;
            goto L4
        L6:
            return r4;
        }
    }

    public ReflectionUtil() {
    }

    public static Object callStaticMethod(String r3, String r4, ReflectionParams... r5) throws ReflectionException {
        return callStaticMethod(Class.forName(r3), r4, r5);
    L4:
        e = move-exception;
        throw new ReflectionException(e);
    }

    public static Object callStaticMethod(Class<?> r3, String r4, ReflectionParams... r5) throws ReflectionException {
        Log.d(TAG, "Attempting to reflectively call: " + r4);
        Class<?>[] r6 = ReflectionParams.getTypes(r5);     // Catch: NoSuchMethodException -> L5 IllegalAccessException -> L8 InvocationTargetException -> L11
        Object[] r7 = ReflectionParams.getValues(r5);     // Catch: NoSuchMethodException -> L5 IllegalAccessException -> L8 InvocationTargetException -> L11
        Method r8 = r3.getDeclaredMethod(r4, r6);     // Catch: NoSuchMethodException -> L5 IllegalAccessException -> L8 InvocationTargetException -> L11
        r8.setAccessible(true);     // Catch: NoSuchMethodException -> L5 IllegalAccessException -> L8 InvocationTargetException -> L11
        return r8.invoke(null, r7);
    L8:
        e = move-exception;
        throw new ReflectionException(e);
    L5:
        e = move-exception;
        throw new ReflectionException(e);
    L11:
        e = move-exception;
        throw new ReflectionException(e);
    }
}
