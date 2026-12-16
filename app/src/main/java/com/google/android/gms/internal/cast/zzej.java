package com.google.android.gms.internal.cast;

import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;

/* JADX INFO: loaded from: classes3.dex */
final class zzej {
    private static final Interpolator zza = null;
    private static final Interpolator zzb = null;
    private static final Interpolator zzc = null;

    static {
        zza = PathInterpolatorCompat.create(0.0f, 0.0f, 0.2f, 1.0f);
        zzb = PathInterpolatorCompat.create(0.4f, 0.0f, 1.0f, 1.0f);
        zzc = PathInterpolatorCompat.create(0.4f, 0.0f, 0.2f, 1.0f);
    }

    static /* bridge */ /* synthetic */ Interpolator zza() {
        return zzb;
    }

    static /* bridge */ /* synthetic */ Interpolator zzb() {
        return zzc;
    }

    static /* bridge */ /* synthetic */ Interpolator zzc() {
        return zza;
    }
}
