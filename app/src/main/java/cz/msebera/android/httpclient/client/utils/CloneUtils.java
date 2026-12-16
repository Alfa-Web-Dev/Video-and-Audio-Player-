package cz.msebera.android.httpclient.client.utils;

/* JADX INFO: loaded from: classes6.dex */
public class CloneUtils {
    private CloneUtils() {
    }

    public static Object clone(Object r3) throws CloneNotSupportedException {
        return cloneObject(r3);
    }

    public static <T> T cloneObject(T r3) throws CloneNotSupportedException {
        if (r3 != null) goto L6;
        return null;
    L6:
        if ((r3 instanceof Cloneable) == false) goto L25;
        return (T) r3.getClass().getMethod("clone", null).invoke(r3, null);
    L11:
        e = move-exception;
        throw new IllegalAccessError(e.getMessage());
    L14:
        e = move-exception;
        Throwable r4 = e.getCause();
        if ((r4 instanceof CloneNotSupportedException) == false) goto L20;
        throw ((CloneNotSupportedException) r4);
    L20:
        throw new Error("Unexpected exception", r4);
    L21:
        e = move-exception;
        throw new NoSuchMethodError(e.getMessage());
    L25:
        throw new CloneNotSupportedException();
    }
}
