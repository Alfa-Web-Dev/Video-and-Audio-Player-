package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class ResolvableApiException extends ApiException {
    public ResolvableApiException(@NonNull Status r3) {
        super(r3);
    }

    @NonNull
    public PendingIntent getResolution() {
        return getStatus().getResolution();
    }

    public void startResolutionForResult(@NonNull Activity r3, int r4) throws IntentSender.SendIntentException {
        getStatus().startResolutionForResult(r3, r4);
    }
}
