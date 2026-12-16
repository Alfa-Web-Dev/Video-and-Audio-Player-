package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    private DuplicateTaskCompletionException(String r3, @Nullable Throwable r4) {
        super(r3, r4);
    }

    @NonNull
    public static IllegalStateException of(@NonNull Task<?> r3) {
        if (r3.isComplete() == false) goto L5;
        Exception r4 = r3.getException();
        if (r4 == null) goto L10;
        String r5 = "failure";
    L17:
        return new DuplicateTaskCompletionException("Complete with: ".concat(r5), r4);
    L10:
        if (r3.isSuccessful() == false) goto L13;
        r5 = "result ".concat(String.valueOf(r3.getResult()));
        goto L17
    L13:
        if (r3.isCanceled() == false) goto L15;
        r5 = "cancellation";
        goto L17
    L15:
        r5 = "unknown issue";
        goto L17
    L5:
        return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
    }
}
