package androidx.appcompat.widget;

import android.window.OnBackInvokedCallback;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f20354a;

    public /* synthetic */ t(Runnable r3) {
        this.f20354a = r3;
    }

    public final void onBackInvoked() {
        this.f20354a.run();
    }
}
