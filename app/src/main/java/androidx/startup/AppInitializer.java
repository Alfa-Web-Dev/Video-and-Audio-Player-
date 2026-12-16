package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.tracing.Trace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class AppInitializer {
    private static final String SECTION_NAME = "Startup";
    private static volatile AppInitializer sInstance;
    private static final Object sLock = null;

    @NonNull
    final Context mContext;

    @NonNull
    final Set<Class<? extends Initializer<?>>> mDiscovered;

    @NonNull
    final Map<Class<?>, Object> mInitialized;

    static {
        sLock = new Object();
    }

    AppInitializer(@NonNull Context r3) {
        this.mContext = r3.getApplicationContext();
        this.mDiscovered = new HashSet();
        this.mInitialized = new HashMap();
    }

    @NonNull
    public static AppInitializer getInstance(@NonNull Context r3) {
        if (sInstance != null) goto L16;
        Object r4 = sLock;
        monitor-enter(r4);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (sInstance != null) goto L11;
        sInstance = new AppInitializer(r3);     // Catch: Throwable -> L9
    L11:
        monitor-exit(r4);     // Catch: Throwable -> L9
    L16:
        return sInstance;
    }

    static void setDelegate(@NonNull AppInitializer r3) {
        Object r4 = sLock;
        monitor-enter(r4);
        sInstance = r3;     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    void discoverAndInitialize() {
        Trace.beginSection(SECTION_NAME);     // Catch: Throwable -> L5 PackageManager.NameNotFoundException -> L7
        ComponentName r3 = new ComponentName(this.mContext.getPackageName(), InitializationProvider.class.getName());     // Catch: Throwable -> L5 PackageManager.NameNotFoundException -> L7
        discoverAndInitialize(this.mContext.getPackageManager().getProviderInfo(r3, 128).metaData);     // Catch: Throwable -> L5 PackageManager.NameNotFoundException -> L7
        Trace.endSection();
        return;
    L5:
        th = move-exception;
        Trace.endSection();
        throw th;
    L7:
        e = move-exception;
        throw new StartupException(e);     // Catch: Throwable -> L5
    }

    @NonNull
    <T> T doInitialize(@NonNull Class<? extends Initializer<?>> r3) {
        Object r4 = sLock;
        monitor-enter(r4);
        T r5 = (T) this.mInitialized.get(r3);
        if (r5 != null) goto L9;
        r5 = (T) doInitialize(r3, new HashSet());
    L9:
        monitor-exit(r4);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    @NonNull
    public <T> T initializeComponent(@NonNull Class<? extends Initializer<T>> r3) {
        return (T) doInitialize(r3);
    }

    public boolean isEagerlyInitialized(@NonNull Class<? extends Initializer<?>> r3) {
        return this.mDiscovered.contains(r3);
    }

    @NonNull
    private <T> T doInitialize(@NonNull Class<? extends Initializer<?>> r5, @NonNull Set<Class<?>> r6) {
        if (Trace.isEnabled() == false) goto L8;
        Trace.beginSection(r5.getSimpleName());     // Catch: Throwable -> L5
    L5:
        th = move-exception;
        Trace.endSection();
        throw th;
    L8:
        if (r6.contains(r5) == true) goto L31;
        if (this.mInitialized.containsKey(r5) == true) goto L27;
        r6.add(r5);     // Catch: Throwable -> L5
        Initializer<?> r3 = r5.getDeclaredConstructor(null).newInstance(null);     // Catch: Throwable -> L21
        List<Class<? extends Initializer<?>>> r4 = r3.dependencies();     // Catch: Throwable -> L21
        if (r4.isEmpty() == true) goto L23;
        Iterator<Class<? extends Initializer<?>>> r7 = r4.iterator();     // Catch: Throwable -> L21
    L17:
        if (r7.hasNext() == false) goto L23;
        Class<? extends Initializer<?>> r8 = r7.next();     // Catch: Throwable -> L21
        if (this.mInitialized.containsKey(r8) == true) goto L17;
        doInitialize(r8, r6);     // Catch: Throwable -> L21
    L23:
        T r9 = (T) r3.create(this.mContext);
        r6.remove(r5);     // Catch: Throwable -> L21
        this.mInitialized.put(r5, r9);     // Catch: Throwable -> L21
    L28:
        Trace.endSection();
        return r9;
    L21:
        th = move-exception;
        throw new StartupException(th);     // Catch: Throwable -> L5
    L27:
        r9 = (T) this.mInitialized.get(r5);
        goto L28
    L31:
        throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", new Object[]{r5.getName()}));     // Catch: Throwable -> L5
    }

    void discoverAndInitialize(@Nullable Bundle r6) {
        String r3 = this.mContext.getString(R.string.androidx_startup);
        if (r6 != null) goto L22;
        return;
    L22:
        HashSet r4 = new HashSet();     // Catch: ClassNotFoundException -> L12
        Iterator<String> r5 = r6.keySet().iterator();     // Catch: ClassNotFoundException -> L12
    L6:
        if (r5.hasNext() == false) goto L14;
        String r7 = r5.next();     // Catch: ClassNotFoundException -> L12
        if (r3.equals(r6.getString(r7, null)) == false) goto L6;
        Class<?> r8 = Class.forName(r7);     // Catch: ClassNotFoundException -> L12
        if (Initializer.class.isAssignableFrom(r8) == false) goto L6;
        this.mDiscovered.add((Class<? extends Initializer<?>>) r8);     // Catch: ClassNotFoundException -> L12
        goto L6
    L14:
        Iterator<Class<? extends Initializer<?>>> r9 = this.mDiscovered.iterator();     // Catch: ClassNotFoundException -> L12
    L15:
        if (r9.hasNext() == false) goto L32;
        doInitialize(r9.next(), r4);     // Catch: ClassNotFoundException -> L12
        goto L15
    L32:
        return;
    L12:
        e = move-exception;
        throw new StartupException(e);
    }
}
