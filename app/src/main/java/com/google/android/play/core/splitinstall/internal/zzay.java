package com.google.android.play.core.splitinstall.internal;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class zzay implements zzan {
    public static void c(ClassLoader r5, Set r6, zzax r7) {
        if (r6.isEmpty() == false) goto L5;
        return;
    L5:
        HashSet r3 = new HashSet();
        Iterator r8 = r6.iterator();
    L7:
        if (r8.hasNext() == false) goto L9;
        r3.add(((File) r8.next()).getParentFile());
        goto L7
    L9:
        Object r9 = zzat.c(r5);
        zzbj r10 = zzbk.b(r9, "nativeLibraryDirectories", List.class);
        monitor-enter(com.google.android.play.core.splitinstall.zzn.class);
        ArrayList r4 = new ArrayList((Collection) r10.a());     // Catch: Throwable -> L29
        r3.removeAll(r4);     // Catch: Throwable -> L29
        r4.addAll(r3);     // Catch: Throwable -> L29
        r10.c(r4);     // Catch: Throwable -> L29
        monitor-exit(com.google.android.play.core.splitinstall.zzn.class);     // Catch: Throwable -> L29
        ArrayList r11 = new ArrayList();
        Object[] r12 = r7.a(r9, new ArrayList(r3), null, r11);
        if (r11.isEmpty() == true) goto L22;
        zzbh r13 = new zzbh("Error in makePathElements");
        int r14 = r11.size();
        int r15 = 0;
    L16:
        if (r15 >= r14) goto L20;
        IOException r16 = (IOException) r11.get(r15);
        Throwable.class.getDeclaredMethod("addSuppressed", new Class[]{Throwable.class}).invoke(r13, new Object[]{r16});     // Catch: Exception -> L32
    L19:
        r15 = r15 + 1;
        goto L16
    L20:
        throw r13;
    L22:
        monitor-enter(com.google.android.play.core.splitinstall.zzn.class);
        zzbk.a(r9, "nativeLibraryPathElements", Object.class).e(Arrays.asList(r12));     // Catch: Throwable -> L26
        monitor-exit(com.google.android.play.core.splitinstall.zzn.class);     // Catch: Throwable -> L26
        return;
    L26:
        th = move-exception;
        throw th;
    L29:
        th = move-exception;
        throw th;
    }

    public static boolean d(ClassLoader r7, File r8, File r9, boolean r10, String r11) {
        return zzat.e(r7, r8, r9, r10, new zzav(), "zip", new zzaq());
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzan
    public final void a(ClassLoader r3, Set r4) {
        c(r3, r4, new zzaw());
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzan
    public final boolean b(ClassLoader r3, File r4, File r5, boolean r6) {
        return d(r3, r4, r5, r6, "zip");
    }
}
