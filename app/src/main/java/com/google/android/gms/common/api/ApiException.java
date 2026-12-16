package com.google.android.gms.common.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class ApiException extends Exception {

    @NonNull
    @Deprecated
    protected final Status mStatus;

    public ApiException(@NonNull Status r6) {
        int r3 = r6.getStatusCode();
        if (r6.getStatusMessage() == null) goto L5;
        String r4 = r6.getStatusMessage();
    L6:
        int r5 = String.valueOf(r3).length();
        StringBuilder r7 = new StringBuilder((r5 + 2) + String.valueOf(r4).length());
        r7.append(r3);
        r7.append(": ");
        r7.append(r4);
        super(r7.toString());
        this.mStatus = r6;
        return;
    L5:
        r4 = "";
        goto L6
    }

    @NonNull
    public Status getStatus() {
        return this.mStatus;
    }

    public int getStatusCode() {
        return this.mStatus.getStatusCode();
    }

    @Nullable
    @Deprecated
    public String getStatusMessage() {
        return this.mStatus.getStatusMessage();
    }
}
