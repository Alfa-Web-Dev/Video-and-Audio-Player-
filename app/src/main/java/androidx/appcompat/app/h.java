package androidx.appcompat.app;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class h {
    public static /* bridge */ /* synthetic */ void a(OnBackInvokedDispatcher r3, OnBackInvokedCallback r4) {
        r3.unregisterOnBackInvokedCallback(r4);
    }
}
