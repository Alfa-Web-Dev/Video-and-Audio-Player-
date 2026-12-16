package com.google.android.gms.cast;

import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public interface RequestData {
    @Nullable
    JSONObject getCustomData();

    @KeepForSdk
    long getRequestId();
}
