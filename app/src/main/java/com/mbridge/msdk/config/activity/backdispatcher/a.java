package com.mbridge.msdk.config.activity.backdispatcher;

import android.os.Build;
import android.util.Log;
import android.view.Window;
import android.window.OnBackInvokedCallback;
import androidx.appcompat.app.h;
import androidx.appcompat.app.j;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    OnBackInvokedCallback f51801a;

    public a() {
    }

    public void a(Window r3, final b r4) {
        if (Build.VERSION.SDK_INT < 33) goto L14;
        if (r3 == null) goto L15;
        if (r4 == null) goto L16;
        this.f51801a = new d(r4);     // Catch: Throwable -> L10
        j.a(c.a(r3), 0, this.f51801a);     // Catch: Throwable -> L10
        return;
    L10:
        Log.e("MBOnBackInvokedCallback", "registerOnBackInvokedCallback error");
        return;
    L16:
        return;
    L15:
        return;
    }

    public void a(Window r3) {
        if (Build.VERSION.SDK_INT < 33) goto L12;
        if (r3 == null) goto L13;
        h.a(c.a(r3), this.f51801a);     // Catch: Throwable -> L8
        this.f51801a = null;     // Catch: Throwable -> L8
        return;
    L8:
        Log.e("MBOnBackInvokedCallback", "unregisterOnBackInvokedCallback error");
        return;
    L13:
        return;
    }
}
