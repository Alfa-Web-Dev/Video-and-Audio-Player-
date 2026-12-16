package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzlz {
    public zzlz() {
    }

    static zzlr zzb(Class r11) {
        ClassLoader r3 = zzlz.class.getClassLoader();
        if (r11.equals(zzlr.class) == false) goto L6;
        String r4 = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
    L58:
    L29:
        Iterator r5 = ServiceLoader.load(zzlz.class, r3).iterator();
        ArrayList r6 = new ArrayList();
    L31:
        if (r5.hasNext() == false) goto L37;
        r6.add((zzlr) r11.cast(((zzlz) r5.next()).zza()));     // Catch: ServiceConfigurationError -> L34
    L34:
        e = move-exception;
        Logger.getLogger(zzlm.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(r11.getSimpleName()), e);
        goto L31
    L37:
        if (r6.size() != 1) goto L41;
        return (zzlr) r6.get(0);
    L41:
        if (r6.size() != 0) goto L61;
        return null;
    L61:
        return (zzlr) r11.getMethod("combine", new Class[]{Collection.class}).invoke(null, new Object[]{r6});
    L48:
        e = move-exception;
        throw new IllegalStateException(e);
    L51:
        e = move-exception;
        throw new IllegalStateException(e);
    L45:
        e = move-exception;
        throw new IllegalStateException(e);
    L59:
    L12:
        return (zzlr) r11.cast(((zzlz) Class.forName(r4, true, r3).getConstructor(null).newInstance(null)).zza());
    L15:
        e = move-exception;
        throw new IllegalStateException(e);     // Catch: ClassNotFoundException -> L29
    L13:
        e = move-exception;
        throw new IllegalStateException(e);     // Catch: ClassNotFoundException -> L29
    L17:
        e = move-exception;
        throw new IllegalStateException(e);     // Catch: ClassNotFoundException -> L29
    L19:
        e = move-exception;
        throw new IllegalStateException(e);     // Catch: ClassNotFoundException -> L29
    L6:
        if (r11.getPackage().equals(zzlz.class.getPackage()) == false) goto L55;
        r4 = String.format("%s.BlazeGenerated%sLoader", new Object[]{r11.getPackage().getName(), r11.getSimpleName()});
        goto L58
    L55:
        throw new IllegalArgumentException(r11.getName());
    }

    protected abstract zzlr zza();
}
