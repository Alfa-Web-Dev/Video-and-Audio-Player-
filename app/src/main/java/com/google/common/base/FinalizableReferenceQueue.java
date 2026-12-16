package com.google.common.base;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.internal.Finalizer;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public class FinalizableReferenceQueue implements Closeable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Logger f35705d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Method f35706e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ReferenceQueue f35707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final PhantomReference f35708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f35709c;

    static class DecoupledLoader implements FinalizerLoader {
        DecoupledLoader() {
        }

        @Override // com.google.common.base.FinalizableReferenceQueue.FinalizerLoader
        public Class a() {
            return c(b()).loadClass("com.google.common.base.internal.Finalizer");
        L4:
            e = move-exception;
            FinalizableReferenceQueue.d().log(Level.WARNING, "Could not load Finalizer in its own class loader. Loading Finalizer in the current class loader instead. As a result, you will not be able to garbage collect this class loader. To support reclaiming this class loader, either resolve the underlying issue, or move Guava to your system class path.", e);
            return null;
        }

        URL b() {
            String r3 = "com.google.common.base.internal.Finalizer".replace('.', '/') + ".class";
            URL r4 = getClass().getClassLoader().getResource(r3);
            if (r4 == null) goto L11;
            String r5 = r4.toString();
            if (r5.endsWith(r3) == false) goto L9;
            return new URL(r4, r5.substring(0, r5.length() - r3.length()));
        L9:
            throw new IOException("Unsupported path style: " + r5);
        L11:
            throw new FileNotFoundException(r3);
        }

        URLClassLoader c(URL r3) {
            return new URLClassLoader(new URL[]{r3}, null);
        }
    }

    static class DirectLoader implements FinalizerLoader {
        DirectLoader() {
        }

        @Override // com.google.common.base.FinalizableReferenceQueue.FinalizerLoader
        public Class a() {
            int r3 = Finalizer.f35843g;     // Catch: ClassNotFoundException -> L4
            return Finalizer.class;
        L4:
            e = move-exception;
            throw new AssertionError(e);
        }
    }

    interface FinalizerLoader {
        Class a();
    }

    static class SystemLoader implements FinalizerLoader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static boolean f35710a;

        SystemLoader() {
        }

        @Override // com.google.common.base.FinalizableReferenceQueue.FinalizerLoader
        public Class a() {
            if (f35710a == false) goto L13;
            return null;
        L13:
            ClassLoader r3 = ClassLoader.getSystemClassLoader();     // Catch: SecurityException -> L10
            if (r3 != null) goto L15;
        L9:
            return null;
        L15:
            return r3.loadClass("com.google.common.base.internal.Finalizer");
        L10:
            FinalizableReferenceQueue.d().info("Not allowed to access system class loader.");
            return null;
        }
    }

    static {
        f35705d = Logger.getLogger(FinalizableReferenceQueue.class.getName());
        f35706e = j(k(new FinalizerLoader[]{new SystemLoader(), new DecoupledLoader(), new DirectLoader()}));
    }

    static /* synthetic */ Logger d() {
        return f35705d;
    }

    static Method j(Class r4) {
        return r4.getMethod("startFinalizer", new Class[]{Class.class, ReferenceQueue.class, PhantomReference.class});
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    private static Class k(FinalizerLoader... r3) {
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L9;
        Class r6 = r3[r5].a();
        if (r6 != null) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return r6;
    L9:
        throw new AssertionError();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f35708b.enqueue();
        h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    void h() {
        if (this.f35709c == true) goto L12;
    L5:
        Reference r3 = this.f35707a.poll();
        if (r3 == 0) goto L19;
        r3.clear();
        ((FinalizableReference) r3).a();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        f35705d.log(Level.SEVERE, "Error cleaning up after reference.", th);
        goto L5
    L19:
        return;
    }
}
