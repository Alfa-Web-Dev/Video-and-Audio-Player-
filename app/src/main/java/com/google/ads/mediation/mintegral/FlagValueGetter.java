package com.google.ads.mediation.mintegral;

import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import com.unity3d.services.core.fid.Constants;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\f"}, d2 = {"Lcom/google/ads/mediation/mintegral/FlagValueGetter;", "", "<init>", "()V", "shouldRestrictMultipleAdLoads", "", "getClientSideRestrictMultipleAdLoadsFlagValue", "processMultipleAdLoadsServerParam", "", "serverParams", "Landroid/os/Bundle;", "Companion", "mintegral_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FlagValueGetter {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    public static final String KEY_FLIP_MULTIPLE_AD_LOADS_BEHAVIOR = "enable_multiple_ads_per_unit";
    private static boolean flipMultipleAdLoadsBehavior;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R$\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\b\u0010\u0003\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/google/ads/mediation/mintegral/FlagValueGetter$Companion;", "", "<init>", "()V", "KEY_FLIP_MULTIPLE_AD_LOADS_BEHAVIOR", "", "flipMultipleAdLoadsBehavior", "", "getFlipMultipleAdLoadsBehavior$annotations", "getFlipMultipleAdLoadsBehavior", "()Z", "setFlipMultipleAdLoadsBehavior", "(Z)V", "mintegral_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void getFlipMultipleAdLoadsBehavior$annotations() {
        }

        public final boolean getFlipMultipleAdLoadsBehavior() {
            return FlagValueGetter.access$getFlipMultipleAdLoadsBehavior$cp();
        }

        public final void setFlipMultipleAdLoadsBehavior(boolean r3) {
            FlagValueGetter.access$setFlipMultipleAdLoadsBehavior$cp(r3);
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public FlagValueGetter() {
    }

    public static final /* synthetic */ boolean access$getFlipMultipleAdLoadsBehavior$cp() {
        return flipMultipleAdLoadsBehavior;
    }

    public static final /* synthetic */ void access$setFlipMultipleAdLoadsBehavior$cp(boolean r3) {
        flipMultipleAdLoadsBehavior = r3;
    }

    public final boolean getClientSideRestrictMultipleAdLoadsFlagValue() {
        Method r3 = Class.forName("com.google.android.gms.ads.internal.adaptersettings.AdapterSettings").getDeclaredMethod(Constants.GET_INSTANCE, null);     // Catch: Throwable -> L5
        r3.setAccessible(true);     // Catch: Throwable -> L5
        Object r4 = r3.invoke(null, null);     // Catch: Throwable -> L5
        Method r5 = r4.getClass().getDeclaredMethod("getBoolean", new Class[]{String.class, Boolean.TYPE});     // Catch: Throwable -> L5
        r5.setAccessible(true);     // Catch: Throwable -> L5
        Object r6 = r5.invoke(r4, new Object[]{"adapter:mintegral_android_restrict_multiple_ads", Boolean.FALSE});     // Catch: Throwable -> L5
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Boolean");     // Catch: Throwable -> L5
        return ((Boolean) r6).booleanValue();
    L8:
        return false;
    }

    public final void processMultipleAdLoadsServerParam(@NotNull Bundle r3) {
        Intrinsics.h(r3, "serverParams");
        if (r3.containsKey(KEY_FLIP_MULTIPLE_AD_LOADS_BEHAVIOR) == true) goto L5;
        return;
    L5:
        if (Intrinsics.c(r3.getString(KEY_FLIP_MULTIPLE_AD_LOADS_BEHAVIOR), "true") == false) goto L9;
        flipMultipleAdLoadsBehavior = true;
        return;
    }

    public final boolean shouldRestrictMultipleAdLoads() {
        if (getClientSideRestrictMultipleAdLoadsFlagValue() == false) goto L5;
        return true;
    L5:
        if (flipMultipleAdLoadsBehavior == true) goto L11;
        return false;
    L11:
        return true;
    }
}
