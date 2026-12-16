package com.google.android.play.core.splitcompat;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Log;
import com.google.android.play.core.splitinstall.internal.zzbk;
import java.io.File;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class zza {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zze f34654a;

    public zza(zze r3) {
        this.f34654a = r3;
    }

    public static final int b(AssetManager r3, File r4) {
        int r5 = ((Integer) zzbk.d(r3, "addAssetPath", Integer.class, String.class, r4.getPath())).intValue();
        Log.d("SplitCompat", "addAssetPath completed with " + r5);
        return r5;
    }

    public final synchronized void a(Context r3, Set r4) {
        monitor-enter(this);
        AssetManager r5 = r3.getAssets();     // Catch: Throwable -> L8
        Iterator r6 = r4.iterator();     // Catch: Throwable -> L8
    L5:
        if (r6.hasNext() == false) goto L10;
        b(r5, (File) r6.next());     // Catch: Throwable -> L8
        goto L5
    L10:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
