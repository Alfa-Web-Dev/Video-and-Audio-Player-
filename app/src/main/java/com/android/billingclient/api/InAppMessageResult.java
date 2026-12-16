package com.android.billingclient.api;

import android.os.Bundle;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public final class InAppMessageResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23537b;

    @Retention(RetentionPolicy.SOURCE)
    public @interface InAppMessageResponseCode {
        public static final int NO_ACTION_NEEDED = 0;
        public static final int SUBSCRIPTION_STATUS_UPDATED = 1;
    }

    public InAppMessageResult(int r3, @Nullable String r4) {
        this.f23536a = 0;
        this.f23537b = null;
    }

    static InAppMessageResult a(Bundle r4) {
        if (r4 != null) goto L6;
        return new InAppMessageResult(0, null);
    L6:
        return new InAppMessageResult(com.google.android.gms.internal.play_billing.zzc.zza(r4, "InAppMessageResult"), r4.getString("IN_APP_MESSAGE_PURCHASE_TOKEN"), r4.getString("IN_APP_MESSAGE_PURCHASE_ID"));
    }

    @Nullable
    public String getPurchaseToken() {
        return this.f23537b;
    }

    public int getResponseCode() {
        return this.f23536a;
    }

    private InAppMessageResult(int r3, String r4, String r5) {
        this.f23536a = r3;
        this.f23537b = r4;
    }
}
