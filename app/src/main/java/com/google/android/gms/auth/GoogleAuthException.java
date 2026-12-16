package com.google.android.gms.auth;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class GoogleAuthException extends Exception {
    public GoogleAuthException() {
    }

    public GoogleAuthException(@Nullable String r3) {
        super(r3);
    }

    public GoogleAuthException(@Nullable String r3, @NonNull Throwable r4) {
        super(r3, r4);
    }

    public GoogleAuthException(@NonNull Throwable r3) {
        super(r3);
    }
}
