package androidx.test.internal.platform;

import android.os.StrictMode;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class ServiceLoaderWrapper {

    public interface Factory<T> {
        T create();
    }

    private ServiceLoaderWrapper() {
    }

    public static <T> List<T> loadService(Class<T> r3) {
        StrictMode.ThreadPolicy r4 = StrictMode.allowThreadDiskReads();
        ArrayList r5 = new ArrayList();
        Iterator r6 = ServiceLoader.load(r3).iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r5.add(r6.next());
        goto L4
    L6:
        StrictMode.setThreadPolicy(r4);
        return r5;
    }

    public static <T> T loadSingleService(Class<T> r3, Factory<T> r4) {
        T r5 = (T) loadSingleServiceOrNull(r3);
        if (r5 == null) goto L5;
        return r5;
    L5:
        return r4.create();
    }

    public static <T> T loadSingleServiceOrNull(Class<T> r4) {
        List r3 = loadService(r4);
        String r5 = null;
        if (r3.isEmpty() == false) goto L6;
        return null;
    L6:
        if (r3.size() == 1) goto L8;
        Iterator r6 = r3.iterator();
    L11:
        if (r6.hasNext() == false) goto L18;
        Object r7 = r6.next();
        if (r5 == null) goto L15;
        String r8 = r5 + ", ";
    L16:
        r5 = r8 + r7.getClass().getName();
        goto L11
    L15:
        r8 = ": ";
        goto L16
    L18:
        throw new IllegalStateException("Found more than one implementation for " + r4.getName() + r5);
    L8:
        return (T) r3.get(0);
    }
}
