package androidx.test.internal.platform.reflect;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ReflectiveMethod<T> {
    private final String className;
    private final Class<?> clazz;
    private boolean initialized;
    private Method method;
    private final String methodName;
    private final Class<?>[] paramTypes;

    public ReflectiveMethod(String r3, String r4, Class<?>... r5) {
        this.initialized = false;
        this.className = r3;
        this.clazz = null;
        this.paramTypes = r5;
        this.methodName = r4;
    }

    @NonNull
    private Class<?> getClazz() throws ClassNotFoundException {
        Class<?> r3 = this.clazz;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return Class.forName(this.className);
    }

    private synchronized void initIfNecessary() throws ClassNotFoundException, NoSuchMethodException {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.initialized == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        Method r3 = getClazz().getDeclaredMethod(this.methodName, this.paramTypes);     // Catch: Throwable -> L10
        this.method = r3;     // Catch: Throwable -> L10
        r3.setAccessible(true);     // Catch: Throwable -> L10
        this.initialized = true;     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    public T invoke(Object r3, Object... r4) throws ReflectionException {
        initIfNecessary();     // Catch: IllegalAccessException -> L4 NoSuchMethodException -> L6 InvocationTargetException -> L8 ClassNotFoundException -> L10
        return (T) this.method.invoke(r3, r4);
    L10:
        e = move-exception;
        throw new ReflectionException(e);
    L4:
        e = move-exception;
        throw new ReflectionException(e);
    L6:
        e = move-exception;
        throw new ReflectionException(e);
    L8:
        e = move-exception;
        throw new ReflectionException(e);
    }

    public T invokeStatic(Object... r3) throws ReflectionException {
        return invoke(null, r3);
    }

    public ReflectiveMethod(Class<?> r3, String r4, Class<?>... r5) {
        this.initialized = false;
        this.className = null;
        this.clazz = r3;
        this.paramTypes = r5;
        this.methodName = r4;
    }
}
