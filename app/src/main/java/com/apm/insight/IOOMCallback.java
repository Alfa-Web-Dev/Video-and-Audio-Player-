package com.apm.insight;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface IOOMCallback {
    void onCrash(@NonNull CrashType r3, @Nullable Throwable r4, @Nullable Thread r5, long r6);
}
