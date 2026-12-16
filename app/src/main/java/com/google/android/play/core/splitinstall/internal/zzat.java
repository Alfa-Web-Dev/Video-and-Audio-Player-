package com.google.android.play.core.splitinstall.internal;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class zzat implements zzan {
    static Object c(ClassLoader r3) {
        return zzbk.b(r3, "pathList", Object.class).a();
    }

    static void d(ClassLoader r5, Set r6) {
        if (r6.isEmpty() == false) goto L5;
        return;
    L5:
        HashSet r3 = new HashSet();
        Iterator r7 = r6.iterator();
    L7:
        if (r7.hasNext() == false) goto L9;
        File r4 = (File) r7.next();
        Log.d("Splitcompat", "Adding native library parent directory: ".concat(String.valueOf(r4.getParentFile().getAbsolutePath())));
        r3.add(r4.getParentFile());
        goto L7
    L9:
        zzbi r8 = zzbk.a(c(r5), "nativeLibraryDirectories", File.class);
        r3.removeAll(Arrays.asList((File[]) r8.a()));
        monitor-enter(com.google.android.play.core.splitinstall.zzn.class);
        Log.d("Splitcompat", "Adding directories " + r3.size());     // Catch: Throwable -> L14
        r8.e(r3);     // Catch: Throwable -> L14
        monitor-exit(com.google.android.play.core.splitinstall.zzn.class);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    static boolean e(ClassLoader r7, File r8, File r9, boolean r10, zzas r11, String r12, zzar r13) {
        ArrayList r3 = new ArrayList();
        Object r14 = c(r7);
        zzbi r4 = zzbk.a(r14, "dexElements", Object.class);
        List r5 = Arrays.asList((Object[]) r4.a());
        ArrayList r6 = new ArrayList();
        Iterator r15 = r5.iterator();
    L4:
        if (r15.hasNext() == false) goto L7;
        r6.add((File) zzbk.b(r15.next(), r12, File.class).a());
        goto L4
    L7:
        if (r6.contains(r9) == false) goto L9;
        return true;
    L9:
        int r16 = 0;
        if (r10 == false) goto L12;
    L16:
        r4.d(Arrays.asList(r11.a(r14, new ArrayList(Collections.singleton(r9)), r8, r3)));
        if (r3.isEmpty() == true) goto L25;
        zzbh r17 = new zzbh("DexPathList.makeDexElement failed");
        int r18 = r3.size();
    L19:
        if (r16 >= r18) goto L23;
        IOException r19 = (IOException) r3.get(r16);
        Log.e("SplitCompat", "DexPathList.makeDexElement failed", r19);
        Throwable.class.getDeclaredMethod("addSuppressed", new Class[]{Throwable.class}).invoke(r17, new Object[]{r19});     // Catch: Exception -> L26
    L22:
        r16 = r16 + 1;
        goto L19
    L23:
        zzbk.a(r14, "dexElementsSuppressedExceptions", IOException.class).d(r3);
        throw r17;
    L25:
        return true;
    L12:
        if (r13.a(r14, r9, r8) == true) goto L16;
        Log.w("SplitCompat", "Should be optimized ".concat(String.valueOf(r9.getPath())));
        return false;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzan
    public final void a(ClassLoader r3, Set r4) {
        d(r3, r4);
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzan
    public final boolean b(ClassLoader r8, File r9, File r10, boolean r11) {
        return e(r8, r9, r10, r11, new zzap(), "zip", new zzaq());
    }
}
