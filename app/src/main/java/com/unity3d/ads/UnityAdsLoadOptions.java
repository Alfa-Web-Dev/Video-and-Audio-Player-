package com.unity3d.ads;

import androidx.annotation.RestrictTo;
import com.unity3d.ads.core.data.model.LoadConfigurationInternal;
import com.unity3d.ads.core.domain.LegacyLoadUseCase;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class UnityAdsLoadOptions extends UnityAdsBaseOptions {
    private String AD_MARKUP;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public LoadConfigurationInternal loadConfiguration;

    public UnityAdsLoadOptions() {
        this.AD_MARKUP = LegacyLoadUseCase.KEY_AD_MARKUP;
        this.loadConfiguration = null;
    }

    public void setAdMarkup(String r3) {
        set(this.AD_MARKUP, r3);
    }
}
