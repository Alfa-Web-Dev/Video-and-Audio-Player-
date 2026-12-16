package com.bumptech.glide.module;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class ManifestParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f25378a;

    public ManifestParser(Context r3) {
        this.f25378a = r3;
    }

    private ApplicationInfo a() {
        return this.f25378a.getPackageManager().getApplicationInfo(this.f25378a.getPackageName(), 128);
    }

    private static GlideModule c(String r3) {
        Class<?> r4 = Class.forName(r3);     // Catch: ClassNotFoundException -> L24
        Object r5 = null;
        r5 = r4.getDeclaredConstructor(null).newInstance(null);     // Catch: InvocationTargetException -> L6 NoSuchMethodException -> L8 IllegalAccessException -> L10 InstantiationException -> L12
    L19:
        if ((r5 instanceof GlideModule) == false) goto L23;
        return (GlideModule) r5;
    L23:
        throw new RuntimeException("Expected instanceof GlideModule, but found: " + r5);
    L10:
        e = move-exception;
        d(r4, e);
    L12:
        e = move-exception;
        d(r4, e);
    L8:
        e = move-exception;
        d(r4, e);
    L6:
        e = move-exception;
        d(r4, e);
    L24:
        e = move-exception;
        throw new IllegalArgumentException("Unable to find GlideModule implementation", e);
    }

    private static void d(Class r3, Exception r4) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + r3, r4);
    }

    public List b() {
        if (Log.isLoggable("ManifestParser", 3) == false) goto L5;
        Log.d("ManifestParser", "Loading Glide modules");
    L5:
        ArrayList r3 = new ArrayList();
        ApplicationInfo r4 = a();     // Catch: PackageManager.NameNotFoundException -> L14
        if (r4 == null) goto L29;
        if (r4.metaData == null) goto L29;
        if (Log.isLoggable("ManifestParser", 2) == false) goto L16;
        Log.v("ManifestParser", "Got app info metadata: " + r4.metaData);     // Catch: PackageManager.NameNotFoundException -> L14
    L16:
        Iterator<String> r5 = r4.metaData.keySet().iterator();     // Catch: PackageManager.NameNotFoundException -> L14
    L18:
        if (r5.hasNext() == false) goto L25;
        String r6 = r5.next();     // Catch: PackageManager.NameNotFoundException -> L14
        if ("GlideModule".equals(r4.metaData.get(r6)) == false) goto L18;
        r3.add(c(r6));     // Catch: PackageManager.NameNotFoundException -> L14
        if (Log.isLoggable("ManifestParser", 3) == false) goto L18;
        Log.d("ManifestParser", "Loaded Glide module: " + r6);     // Catch: PackageManager.NameNotFoundException -> L14
        goto L18
    L25:
        if (Log.isLoggable("ManifestParser", 3) == false) goto L35;
        Log.d("ManifestParser", "Finished loading Glide modules");     // Catch: PackageManager.NameNotFoundException -> L14
        return r3;
    L35:
        return r3;
    L29:
        if (Log.isLoggable("ManifestParser", 3) == false) goto L35;
        Log.d("ManifestParser", "Got null app info metadata");     // Catch: PackageManager.NameNotFoundException -> L14
        return r3;
    L14:
        e = move-exception;
        if (Log.isLoggable("ManifestParser", 6) == false) goto L35;
        Log.e("ManifestParser", "Failed to parse glide modules", e);
        goto L35
    }
}
