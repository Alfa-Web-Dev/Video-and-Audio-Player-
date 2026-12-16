package com.google.android.datatransport.runtime.backends;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
class MetadataBackendRegistry implements BackendRegistry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BackendFactoryProvider f33149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CreationContextFactory f33150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f33151c;

    static class BackendFactoryProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f33152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f33153b;

        BackendFactoryProvider(Context r3) {
            this.f33153b = null;
            this.f33152a = r3;
        }

        private Map a(Context r9) {
            Bundle r10 = d(r9);
            if (r10 != null) goto L6;
            Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
            return Collections.EMPTY_MAP;
        L6:
            HashMap r3 = new HashMap();
            Iterator<String> r4 = r10.keySet().iterator();
        L8:
            if (r4.hasNext() == false) goto L20;
            String r5 = r4.next();
            Object r6 = r10.get(r5);
            if ((r6 instanceof String) == false) goto L8;
            if (r5.startsWith("backend:") == false) goto L8;
            String[] r7 = ((String) r6).split(",", -1);
            int r8 = r7.length;
            int r11 = 0;
        L14:
            if (r11 >= r8) goto L8;
            String r12 = r7[r11].trim();
            if (r12.isEmpty() == true) goto L19;
            r3.put(r12, r5.substring(8));
        L19:
            r11 = r11 + 1;
            goto L14
        L20:
            return r3;
        }

        private Map c() {
            if (this.f33153b != null) goto L6;
            this.f33153b = a(this.f33152a);
        L6:
            return this.f33153b;
        }

        private static Bundle d(Context r5) {
            PackageManager r3 = r5.getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L13
            if (r3 != null) goto L7;
            Log.w("BackendRegistry", "Context has no PackageManager.");     // Catch: PackageManager.NameNotFoundException -> L13
            return null;
        L7:
            ServiceInfo r6 = r3.getServiceInfo(new ComponentName(r5, TransportBackendDiscovery.class), 128);     // Catch: PackageManager.NameNotFoundException -> L13
            if (r6 != null) goto L12;
            Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");     // Catch: PackageManager.NameNotFoundException -> L13
            return null;
        L12:
            return r6.metaData;
        L13:
            Log.w("BackendRegistry", "Application info not found.");
            return null;
        }

        BackendFactory b(String r7) {
            String r8 = (String) c().get(r7);
            if (r8 != null) goto L23;
            return null;
        L23:
            return (BackendFactory) Class.forName(r8).asSubclass(BackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        L15:
            e = move-exception;
            Log.w("BackendRegistry", String.format("Class %s is not found.", new Object[]{r8}), e);
        L22:
            return null;
        L13:
            e = move-exception;
            Log.w("BackendRegistry", String.format("Could not instantiate %s.", new Object[]{r8}), e);
        L11:
            e = move-exception;
            Log.w("BackendRegistry", String.format("Could not instantiate %s.", new Object[]{r8}), e);
        L9:
            e = move-exception;
            Log.w("BackendRegistry", String.format("Could not instantiate %s", new Object[]{r8}), e);
        L7:
            e = move-exception;
            Log.w("BackendRegistry", String.format("Could not instantiate %s", new Object[]{r8}), e);
            goto L22
        }
    }

    MetadataBackendRegistry(Context r3, CreationContextFactory r4) {
        this(new BackendFactoryProvider(r3), r4);
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendRegistry
    public synchronized TransportBackend get(String r3) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f33151c.containsKey(r3) == false) goto L10;
        TransportBackend r4 = (TransportBackend) this.f33151c.get(r3);     // Catch: Throwable -> L8
        monitor-exit(this);
        return r4;
    L10:
        BackendFactory r5 = this.f33149a.b(r3);     // Catch: Throwable -> L8
        if (r5 != null) goto L15;
        monitor-exit(this);
        return null;
    L15:
        TransportBackend r6 = r5.create(this.f33150b.a(r3));     // Catch: Throwable -> L8
        this.f33151c.put(r3, r6);     // Catch: Throwable -> L8
        monitor-exit(this);
        return r6;
    }

    MetadataBackendRegistry(BackendFactoryProvider r3, CreationContextFactory r4) {
        this.f33151c = new HashMap();
        this.f33149a = r3;
        this.f33150b = r4;
    }
}
