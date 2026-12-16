package com.bumptech.glide.manager;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.RequiresApi;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(26)
final class FirstFrameWaiter implements FrameWaiter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Set f25327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile boolean f25328b;

    FirstFrameWaiter() {
        this.f25327a = Collections.newSetFromMap(new WeakHashMap());
    }

    static void b(View r3, ViewTreeObserver.OnDrawListener r4) {
        r3.getViewTreeObserver().removeOnDrawListener(r4);
    }

    @Override // com.bumptech.glide.manager.FrameWaiter
    public void a(Activity r3) {
        if (this.f25328b == false) goto L6;
        return;
    L6:
        if (this.f25327a.add(r3) == true) goto L8;
        return;
    L8:
        final View r4 = r3.getWindow().getDecorView();
        r4.getViewTreeObserver().addOnDrawListener(new AnonymousClass1(this, r4));
    }
}
