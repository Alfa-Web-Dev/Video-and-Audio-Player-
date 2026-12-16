package com.google.android.gms.dynamite;

import dalvik.system.PathClassLoader;

/* JADX INFO: loaded from: classes3.dex */
final class zzd extends PathClassLoader {
    zzd(String r3, ClassLoader r4) {
        super(r3, r4);
    }

    @Override // java.lang.ClassLoader
    protected final Class loadClass(String r3, boolean r4) throws ClassNotFoundException {
        if (r3.startsWith("java.") == true) goto L9;
        if (r3.startsWith("android.") == true) goto L9;
        return findClass(r3);
    L9:
        return super.loadClass(r3, r4);
    }
}
