package com.unity3d.ads;

import androidx.annotation.RestrictTo;
import com.unity3d.ads.core.data.model.ShowConfigurationInternal;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class UnityAdsShowOptions extends UnityAdsBaseOptions {

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ShowConfigurationInternal showConfiguration;

    public UnityAdsShowOptions() {
        this.showConfiguration = null;
    }
}
