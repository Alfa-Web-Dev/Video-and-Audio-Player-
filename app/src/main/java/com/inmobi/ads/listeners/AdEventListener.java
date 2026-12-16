package com.inmobi.ads.listeners;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public abstract class AdEventListener<T> {
    public AdEventListener() {
    }

    public void onAdClicked(@NonNull T r3, Map<Object, Object> r4) {
    }

    public void onAdFetchSuccessful(@NonNull T r3, @NonNull AdMetaInfo r4) {
    }

    public void onAdImpression(@NonNull T r3) {
    }

    public void onAdLoadFailed(@NonNull T r3, @NonNull InMobiAdRequestStatus r4) {
    }

    public void onAdLoadSucceeded(@NonNull T r3, @NonNull AdMetaInfo r4) {
    }

    public void onRequestPayloadCreated(byte[] r3) {
    }

    public void onRequestPayloadCreationFailed(@NonNull InMobiAdRequestStatus r3) {
    }
}
