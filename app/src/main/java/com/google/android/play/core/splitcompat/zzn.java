package com.google.android.play.core.splitcompat;

import android.os.Build;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes4.dex */
public final class zzn {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f34674b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zze f34675a;

    static {
        f34674b = Pattern.compile("lib/([^/]+)/(.*\\.so)$");
    }

    zzn(zze r3) {
        this.f34675a = r3;
    }

    static /* bridge */ /* synthetic */ Set a(zzn r3, Set r4, zzt r5, ZipFile r6) {
        HashSet r7 = new HashSet();
        r3.f(r5, r4, new zzj(r3, r7, r5, r6));
        return r7;
    }

    static /* bridge */ /* synthetic */ void d(zzn r3, zzt r4, Set r5, zzl r6) {
        r3.f(r4, r5, r6);
    }

    private static void e(zzt r10, zzk r11) {
        ZipFile r3 = new ZipFile(r10.a());     // Catch: IOException -> L30
        String r12 = r10.b();     // Catch: IOException -> L12
        HashMap r4 = new HashMap();     // Catch: IOException -> L12
        Enumeration<? extends ZipEntry> r5 = r3.entries();     // Catch: IOException -> L12
    L6:
        if (r5.hasMoreElements() == false) goto L15;
        ZipEntry r6 = r5.nextElement();     // Catch: IOException -> L12
        String r7 = r6.getName();     // Catch: IOException -> L12
        Matcher r8 = f34674b.matcher(r7);     // Catch: IOException -> L12
        if (r8.matches() == false) goto L6;
        String r9 = r8.group(1);     // Catch: IOException -> L12
        String r13 = r8.group(2);     // Catch: IOException -> L12
        Log.d("SplitCompat", String.format("NativeLibraryExtractor: split '%s' has native library '%s' for ABI '%s'", new Object[]{r12, r13, r9}));     // Catch: IOException -> L12
        Set r14 = (Set) r4.get(r9);     // Catch: IOException -> L12
        if (r14 != null) goto L14;
        r14 = new HashSet();     // Catch: IOException -> L12
        r4.put(r9, r14);     // Catch: IOException -> L12
    L14:
        r14.add(new zzm(r6, r13));     // Catch: IOException -> L12
        goto L6
    L15:
        HashMap r15 = new HashMap();     // Catch: IOException -> L12
        String[] r16 = Build.SUPPORTED_ABIS;     // Catch: IOException -> L12
        int r17 = r16.length;     // Catch: IOException -> L12
        int r18 = 0;
    L16:
        if (r18 >= r17) goto L28;
        String r19 = r16[r18];     // Catch: IOException -> L12
        if (r4.containsKey(r19) == false) goto L26;
        Log.d("SplitCompat", String.format("NativeLibraryExtractor: there are native libraries for supported ABI %s; will use this ABI", new Object[]{r19}));     // Catch: IOException -> L12
        Iterator r20 = ((Set) r4.get(r19)).iterator();     // Catch: IOException -> L12
    L21:
        if (r20.hasNext() == false) goto L27;
        zzm r21 = (zzm) r20.next();     // Catch: IOException -> L12
        if (r15.containsKey(r21.f34672a) == true) goto L24;
        r15.put(r21.f34672a, r21);     // Catch: IOException -> L12
        Log.d("SplitCompat", String.format("NativeLibraryExtractor: using library %s for ABI %s", new Object[]{r21.f34672a, r19}));     // Catch: IOException -> L12
        goto L21
    L24:
        Log.d("SplitCompat", String.format("NativeLibraryExtractor: skipping library %s for ABI %s; already present for a better ABI", new Object[]{r21.f34672a, r19}));     // Catch: IOException -> L12
    L27:
        r18 = r18 + 1;     // Catch: IOException -> L12
        goto L16
    L26:
        Log.d("SplitCompat", String.format("NativeLibraryExtractor: there are no native libraries for supported ABI %s", new Object[]{r19}));     // Catch: IOException -> L12
        goto L27
    L28:
        r11.a(r3, new HashSet(r15.values()));     // Catch: IOException -> L12
        r3.close();     // Catch: IOException -> L12
        return;
    L12:
        e = e;
    L32:
        if (r3 != null) goto L38;
    L37:
        throw e;
    L38:
        r3.close();     // Catch: IOException -> L35
    L35:
        e = move-exception;
        zzf.a(e, e);
    L30:
        e = e;
        r3 = null;
        goto L32
    }

    private final void f(zzt r9, Set r10, zzl r11) {
        Iterator r12 = r10.iterator();
    L4:
        if (r12.hasNext() == false) goto L13;
        zzm r3 = (zzm) r12.next();
        File r4 = this.f34675a.c(r9.b(), r3.f34672a);
        boolean r5 = false;
        if (r4.exists() == false) goto L12;
        if (r4.length() != r3.f34673b.getSize()) goto L12;
        if (zze.p(r4) == false) goto L12;
        r5 = true;
    L12:
        r11.a(r3, r4, r5);
        goto L4
    }

    final Set b(zzt r4) {
        AtomicBoolean r3 = new AtomicBoolean(true);
        HashSet r5 = new HashSet();
        e(r4, new zzh(this, r4, r5, r3));
        if (r3.get() == false) goto L5;
        return r5;
    L5:
        return null;
    }

    final Set c() {
        Log.d("SplitCompat", "NativeLibraryExtractor: synchronizing native libraries");
        Set r3 = this.f34675a.j();
        Iterator r4 = this.f34675a.h().iterator();
    L4:
        if (r4.hasNext() == false) goto L12;
        String r5 = (String) r4.next();
        Iterator r6 = r3.iterator();
    L7:
        if (r6.hasNext() == false) goto L11;
        if (((zzt) r6.next()).b().equals(r5) == false) goto L7;
    L11:
        Log.i("SplitCompat", String.format("NativeLibraryExtractor: extracted split '%s' has no corresponding split; deleting", new Object[]{r5}));
        this.f34675a.n(r5);
        goto L4
    L12:
        HashSet r7 = new HashSet();
        Iterator r8 = r3.iterator();
    L14:
        if (r8.hasNext() == false) goto L22;
        zzt r9 = (zzt) r8.next();
        HashSet r10 = new HashSet();
        e(r9, new zzi(this, r10, r9));
        Iterator r11 = this.f34675a.i(r9.b()).iterator();
    L17:
        if (r11.hasNext() == false) goto L21;
        File r12 = (File) r11.next();
        if (r10.contains(r12) == true) goto L17;
        Log.i("SplitCompat", String.format("NativeLibraryExtractor: file '%s' found in split '%s' that is not in the split file '%s'; removing", new Object[]{r12.getAbsolutePath(), r9.b(), r9.a().getAbsolutePath()}));
        this.f34675a.o(r12);
        goto L17
    L21:
        r7.addAll(r10);
        goto L14
    L22:
        return r7;
    }
}
