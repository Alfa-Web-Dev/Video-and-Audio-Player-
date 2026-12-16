package com.google.firebase;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public class FirebaseException extends Exception {
    @Deprecated
    protected FirebaseException() {
    }

    public FirebaseException(String r3) {
        Preconditions.checkNotEmpty(r3, "Detail message must not be empty");
        super(r3);
    }

    public FirebaseException(String r3, Throwable r4) {
        Preconditions.checkNotEmpty(r3, "Detail message must not be empty");
        super(r3, r4);
    }
}
