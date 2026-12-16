package androidx.test.internal.platform.reflect;

import androidx.annotation.RestrictTo;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ReflectiveField<T> {
    private final String className;
    private final Class<?> clazz;
    private Field field;
    private final String fieldName;
    private boolean initialized;

    public ReflectiveField(String r3, String r4) {
        this.initialized = false;
        this.clazz = null;
        this.className = r3;
        this.fieldName = r4;
    }

    private Class<?> getClazz() throws ClassNotFoundException {
        Class<?> r3 = this.clazz;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return Class.forName(this.className);
    }

    private synchronized void initIfNecessary() throws ClassNotFoundException, NoSuchFieldException {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.initialized == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        Field r3 = getClazz().getDeclaredField(this.fieldName);     // Catch: Throwable -> L10
        this.field = r3;     // Catch: Throwable -> L10
        r3.setAccessible(true);     // Catch: Throwable -> L10
        this.initialized = true;     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    public T get(Object r3) throws ReflectionException {
        initIfNecessary();     // Catch: IllegalAccessException -> L4 NoSuchFieldException -> L6 ClassNotFoundException -> L8
        return (T) this.field.get(r3);
    L8:
        e = move-exception;
        throw new ReflectionException(e);
    L4:
        e = move-exception;
        throw new ReflectionException(e);
    L6:
        e = move-exception;
        throw new ReflectionException(e);
    }

    public ReflectiveField(Class<?> r3, String r4) {
        this.initialized = false;
        this.clazz = r3;
        this.className = null;
        this.fieldName = r4;
    }
}
