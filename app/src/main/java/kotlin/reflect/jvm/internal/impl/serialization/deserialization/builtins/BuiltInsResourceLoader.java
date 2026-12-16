package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class BuiltInsResourceLoader {
    public BuiltInsResourceLoader() {
    }

    public final InputStream a(String r3) {
        Intrinsics.h(r3, "path");
        ClassLoader r4 = BuiltInsResourceLoader.class.getClassLoader();
        if (r4 == null) goto L5;
        URL r5 = r4.getResource(r3);
        if (r5 != null) goto L10;
        return null;
    L10:
        URLConnection r6 = r5.openConnection();
        r6.setUseCaches(false);
        return r6.getInputStream();
    L5:
        return ClassLoader.getSystemResourceAsStream(r3);
    }
}
