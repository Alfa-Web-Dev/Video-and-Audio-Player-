package com.apm.insight;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface ICrashCallback {
    void onCrash(@NonNull CrashType r3, @Nullable String r4, @Nullable Thread r5);
}
