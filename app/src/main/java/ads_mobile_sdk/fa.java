package ads_mobile_sdk;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class fa implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ha f4421a;

    public fa(ha r3) {
        this.f4421a = r3;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r3) {
        this.f4421a.a(r3);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r3) {
        this.f4421a.c(r3);
    }
}
