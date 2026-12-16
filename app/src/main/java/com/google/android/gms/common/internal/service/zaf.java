package com.google.android.gms.common.internal.service;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;

/* JADX INFO: loaded from: classes3.dex */
public final class zaf {
    public zaf() {
    }

    public final PendingResult zaa(GoogleApiClient r3) {
        return r3.execute(new zad(this, r3));
    }
}
