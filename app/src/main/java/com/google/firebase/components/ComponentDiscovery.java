package com.google.firebase.components;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ComponentDiscovery<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f41815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RegistrarNameRetriever f41816b;

    /* JADX INFO: renamed from: com.google.firebase.components.ComponentDiscovery$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class MetadataRegistrarNameRetriever implements RegistrarNameRetriever<Context> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f41817a;

        /* synthetic */ MetadataRegistrarNameRetriever(Class r3, AnonymousClass1 r4) {
            this(r3);
        }

        private Bundle b(Context r6) {
            PackageManager r3 = r6.getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L13
            if (r3 != null) goto L7;
            Log.w("ComponentDiscovery", "Context has no PackageManager.");     // Catch: PackageManager.NameNotFoundException -> L13
            return null;
        L7:
            ServiceInfo r7 = r3.getServiceInfo(new ComponentName(r6, this.f41817a), 128);     // Catch: PackageManager.NameNotFoundException -> L13
            if (r7 != null) goto L12;
            Log.w("ComponentDiscovery", this.f41817a + " has no service info.");     // Catch: PackageManager.NameNotFoundException -> L13
            return null;
        L12:
            return r7.metaData;
        L13:
            Log.w("ComponentDiscovery", "Application info not found.");
            return null;
        }

        @Override // com.google.firebase.components.ComponentDiscovery.RegistrarNameRetriever
        public /* bridge */ /* synthetic */ List a(Object r3) {
            return c((Context) r3);
        }

        public List c(Context r6) {
            Bundle r7 = b(r6);
            if (r7 != null) goto L6;
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            return Collections.EMPTY_LIST;
        L6:
            ArrayList r3 = new ArrayList();
            Iterator<String> r4 = r7.keySet().iterator();
        L8:
            if (r4.hasNext() == false) goto L14;
            String r5 = r4.next();
            if ("com.google.firebase.components.ComponentRegistrar".equals(r7.get(r5)) == false) goto L8;
            if (r5.startsWith("com.google.firebase.components:") == false) goto L8;
            r3.add(r5.substring(31));
            goto L8
        L14:
            return r3;
        }

        private MetadataRegistrarNameRetriever(Class r3) {
            this.f41817a = r3;
        }
    }

    @VisibleForTesting
    interface RegistrarNameRetriever<T> {
        List a(Object r3);
    }

    ComponentDiscovery(Object r3, RegistrarNameRetriever r4) {
        this.f41815a = r3;
        this.f41816b = r4;
    }

    public static /* synthetic */ ComponentRegistrar a(String r3) {
        return d(r3);
    }

    public static ComponentDiscovery c(Context r3, Class r4) {
        return new ComponentDiscovery(r3, new MetadataRegistrarNameRetriever(r4, null));
    }

    private static ComponentRegistrar d(String r6) {
        Class<?> r3 = Class.forName(r6);     // Catch: InvocationTargetException -> L7 NoSuchMethodException -> L9 InstantiationException -> L11 IllegalAccessException -> L13 ClassNotFoundException -> L25
        if (ComponentRegistrar.class.isAssignableFrom(r3) == false) goto L16;
        return (ComponentRegistrar) r3.getDeclaredConstructor(null).newInstance(null);
    L16:
        throw new InvalidRegistrarException(String.format("Class %s is not an instance of %s", new Object[]{r6, "com.google.firebase.components.ComponentRegistrar"}));     // Catch: InvocationTargetException -> L7 NoSuchMethodException -> L9 InstantiationException -> L11 IllegalAccessException -> L13 ClassNotFoundException -> L25
    L25:
        Log.w("ComponentDiscovery", String.format("Class %s is not an found.", new Object[]{r6}));
        return null;
    L13:
        e = move-exception;
        throw new InvalidRegistrarException(String.format("Could not instantiate %s.", new Object[]{r6}), e);
    L11:
        e = move-exception;
        throw new InvalidRegistrarException(String.format("Could not instantiate %s.", new Object[]{r6}), e);
    L9:
        e = move-exception;
        throw new InvalidRegistrarException(String.format("Could not instantiate %s", new Object[]{r6}), e);
    L7:
        e = move-exception;
        throw new InvalidRegistrarException(String.format("Could not instantiate %s", new Object[]{r6}), e);
    }

    public List b() {
        ArrayList r3 = new ArrayList();
        Iterator r4 = this.f41816b.a(this.f41815a).iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        final String r5 = (String) r4.next();
        r3.add(new c(r5));
        goto L4
    L6:
        return r3;
    }
}
