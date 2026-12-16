package com.google.android.gms.internal.cast;

import androidx.mediarouter.media.MediaRouter;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
final class zzx implements Comparator {
    public static final zzx zza = null;

    static {
        zza = new zzx();
    }

    zzx() {
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object r3, Object r4) {
        return ((MediaRouter.RouteInfo) r3).getName().compareToIgnoreCase(((MediaRouter.RouteInfo) r4).getName());
    }
}
