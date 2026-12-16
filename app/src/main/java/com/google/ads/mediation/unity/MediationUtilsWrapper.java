package com.google.ads.mediation.unity;

import android.content.Context;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.MediationUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\t¨\u0006\n"}, d2 = {"Lcom/google/ads/mediation/unity/MediationUtilsWrapper;", "", "()V", "findClosestSize", "Lcom/google/android/gms/ads/AdSize;", "context", "Landroid/content/Context;", "adSize", "potentials", "", "unity_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MediationUtilsWrapper {
    public MediationUtilsWrapper() {
    }

    @Nullable
    public final AdSize findClosestSize(@NotNull Context r3, @NotNull AdSize r4, @NotNull List<AdSize> r5) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "adSize");
        Intrinsics.h(r5, "potentials");
        return MediationUtils.findClosestSize(r3, r4, r5);
    }
}
