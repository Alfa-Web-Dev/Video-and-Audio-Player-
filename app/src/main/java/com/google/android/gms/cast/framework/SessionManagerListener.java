package com.google.android.gms.cast.framework;

import androidx.annotation.NonNull;
import com.google.android.gms.cast.framework.Session;

/* JADX INFO: loaded from: classes3.dex */
public interface SessionManagerListener<T extends Session> {
    void onSessionEnded(@NonNull T r3, int r4);

    void onSessionEnding(@NonNull T r3);

    void onSessionResumeFailed(@NonNull T r3, int r4);

    void onSessionResumed(@NonNull T r3, boolean r4);

    void onSessionResuming(@NonNull T r3, @NonNull String r4);

    void onSessionStartFailed(@NonNull T r3, int r4);

    void onSessionStarted(@NonNull T r3, @NonNull String r4);

    void onSessionStarting(@NonNull T r3);

    void onSessionSuspended(@NonNull T r3, int r4);
}
