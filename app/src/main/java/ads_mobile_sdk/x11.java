package ads_mobile_sdk;

import ads_mobile_sdk.bt0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class x11<T extends bt0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f18001a = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";

    public static <T extends bt0> T a(Class<T> r10) {
        ClassLoader r3 = x11.class.getClassLoader();
        if (r10.equals(bt0.class) == true) goto L37;
    L11:
        Iterator r4 = ServiceLoader.load(x11.class, r3).iterator();
        ArrayList r5 = new ArrayList();
    L13:
        if (r4.hasNext() == false) goto L15;
        at0.a(r4.next());     // Catch: ServiceConfigurationError -> L28
        throw null;
    L28:
        e = move-exception;
        Logger.getLogger(e00.class.getName()).log(Level.SEVERE, "Unable to load " + r10.getSimpleName(), e);
        goto L13
    L15:
        if (r5.size() != 1) goto L19;
        return (T) r5.get(0);
    L19:
        if (r5.size() != 0) goto L35;
        return null;
    L35:
        return (T) r10.getMethod("combine", new Class[]{Collection.class}).invoke(null, new Object[]{r5});
    L23:
        e = move-exception;
        throw new IllegalStateException(e);
    L37:
        at0.a(Class.forName(f18001a, true, r3).getConstructor(null).newInstance(null));     // Catch: ReflectiveOperationException -> L8
        throw null;
    L8:
        e = move-exception;
        throw new IllegalStateException(e);     // Catch: ClassNotFoundException -> L30
    }
}
