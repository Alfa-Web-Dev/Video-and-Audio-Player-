package com.rocks.systemcompat;

import android.app.Dialog;
import android.os.Build;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import androidx.appcompat.app.j;
import androidx.appcompat.widget.t;
import androidx.media3.common.PlaybackException;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class DialogBackCompat {
    private DialogBackCompat() {
    }

    public static void setOnBackPressed(@NonNull Dialog r3, @NonNull Runnable r4) {
        if (Build.VERSION.SDK_INT < 33) goto L6;
        OnBackInvokedDispatcher r5 = a.a(r3);
        Objects.requireNonNull(r4);
        j.a(r5, PlaybackException.CUSTOM_ERROR_CODE_BASE, new t(r4));
        return;
    }
}
