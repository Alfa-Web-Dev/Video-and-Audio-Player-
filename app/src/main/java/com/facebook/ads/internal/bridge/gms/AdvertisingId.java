package com.facebook.ads.internal.bridge.gms;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.infer.annotation.Nullsafe;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class AdvertisingId {
    private final String mId;
    private final boolean mLimitAdTracking;

    public AdvertisingId(String r3, boolean r4) {
        this.mId = r3;
        this.mLimitAdTracking = r4;
    }

    @Nullable
    @SuppressLint({"CatchGeneralException"})
    public static AdvertisingId getAdvertisingIdInfoDirectly(Context r3) {
        AdvertisingIdClient.Info r4 = AdvertisingIdClient.getAdvertisingIdInfo(r3);     // Catch: Throwable -> L8
        if (r4 == null) goto L6;
        return new AdvertisingId(r4.getId(), r4.isLimitAdTrackingEnabled());
    L6:
        return null;
    L11:
        return null;
    }

    public String getId() {
        return this.mId;
    }

    public boolean isLimitAdTracking() {
        return this.mLimitAdTracking;
    }
}
