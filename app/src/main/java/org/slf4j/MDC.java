package org.slf4j;

import java.io.Closeable;
import java.util.Map;
import org.slf4j.helpers.NOPMDCAdapter;
import org.slf4j.helpers.Util;
import org.slf4j.impl.StaticMDCBinder;
import org.slf4j.spi.MDCAdapter;

/* JADX INFO: loaded from: classes4.dex */
public class MDC {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static MDCAdapter f99672a;

    /* JADX INFO: renamed from: org.slf4j.MDC$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class MDCCloseable implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f99673a;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            MDC.d(this.f99673a);
        }
    }

    static {
        f99672a = a();     // Catch: Exception -> L4 NoClassDefFoundError -> L6
        return;
    L4:
        e = move-exception;
        Util.d("MDC binding unsuccessful.", e);
        return;
    L6:
        e = move-exception;
        f99672a = new NOPMDCAdapter();
        String r3 = e.getMessage();
        if (r3 != null) goto L10;
    L13:
        throw e;
    L10:
        if (r3.contains("StaticMDCBinder") == false) goto L13;
        Util.c("Failed to load class \"org.slf4j.impl.StaticMDCBinder\".");
        Util.c("Defaulting to no-operation MDCAdapter implementation.");
        Util.c("See http://www.slf4j.org/codes.html#no_static_mdc_binder for further details.");
    }

    private static MDCAdapter a() {
        return StaticMDCBinder.getSingleton().getMDCA();
    L5:
        return StaticMDCBinder.SINGLETON.getMDCA();
    }

    public static void b() {
        MDCAdapter r3 = f99672a;
        if (r3 == null) goto L7;
        r3.clear();
        return;
    L7:
        throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
    }

    public static Map c() {
        MDCAdapter r3 = f99672a;
        if (r3 == null) goto L7;
        return r3.a();
    L7:
        throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
    }

    public static void d(String r3) {
        if (r3 == null) goto L10;
        MDCAdapter r4 = f99672a;
        if (r4 == null) goto L8;
        r4.remove(r3);
        return;
    L8:
        throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
    L10:
        throw new IllegalArgumentException("key parameter cannot be null");
    }

    public static void e(Map r3) {
        MDCAdapter r4 = f99672a;
        if (r4 == null) goto L7;
        r4.b(r3);
        return;
    L7:
        throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
    }
}
