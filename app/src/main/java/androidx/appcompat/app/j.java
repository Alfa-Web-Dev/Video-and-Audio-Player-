package androidx.appcompat.app;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class j {
    public static /* bridge */ /* synthetic */ void a(OnBackInvokedDispatcher r3, int r4, OnBackInvokedCallback r5) {
        r3.registerOnBackInvokedCallback(r4, r5);
    }
}
