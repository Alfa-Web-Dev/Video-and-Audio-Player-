package com.vungle.ads.internal.util;

import android.content.Context;
import android.os.StatFs;
import java.io.File;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002¨\u0006\u0005"}, d2 = {"Lcom/vungle/ads/internal/util/PathProvider;", "", "Ljava/io/File;", "getCleverCacheDir", "getVmDir", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public final class PathProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f81443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f81444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f81445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f81446d;

    public PathProvider(Context r4) {
        Intrinsics.h(r4, "context");
        this.f81443a = r4;
        File r3 = new File(r4.getNoBackupFilesDir(), "vungle_cache");
        this.f81444b = r3;
        File r5 = new File(r3, "adAssets");
        this.f81445c = r5;
        File r6 = new File(r3, "clever_cache");
        this.f81446d = r6;
        Iterator r7 = CollectionsKt.q(new File[]{r3, r5, r6}).iterator();
    L4:
        if (r7.hasNext() == false) goto L8;
        File r8 = (File) r7.next();
        if (r8.exists() == true) goto L4;
        r8.mkdirs();
        goto L4
    }

    public final File a() {
        File r3 = this.f81443a.getNoBackupFilesDir();
        Intrinsics.g(r3, "context.noBackupFilesDir");
        return r3;
    }

    public final File b(String r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.length() == 0) goto L12;
        File r4 = new File(getVmDir(), r3);
        if (r4.exists() == true) goto L9;
        r4.mkdirs();
    L9:
        return r4;
    L12:
        return null;
    }

    public final File c() {
        if (this.f81444b.exists() == true) goto L6;
        this.f81444b.mkdirs();
    L6:
        return this.f81444b;
    }

    @NotNull
    public final File getCleverCacheDir() {
        if (this.f81446d.exists() == true) goto L6;
        this.f81446d.mkdirs();
    L6:
        return this.f81446d;
    }

    @NotNull
    public final File getVmDir() {
        if (this.f81445c.exists() == true) goto L6;
        this.f81445c.mkdirs();
    L6:
        return this.f81445c;
    }

    public static long a(String r3) {
        Intrinsics.h(r3, "path");
        return new StatFs(r3).getAvailableBytes();
    L5:
        e = move-exception;
        boolean r4 = v.f81488a;
        StringBuilder r5 = com.iab.omid.library.vungle.internal.l.a("Failed to get available bytes ");
        r5.append(e.getMessage());
        u.c("PathProvider", r5.toString());
        return -1;
    }

    public final File b() {
        Intrinsics.h("unclosed_ad", "name");
        return new File(a(), "unclosed_ad");
    }
}
