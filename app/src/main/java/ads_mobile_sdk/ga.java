package ads_mobile_sdk;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class ga implements ViewTreeObserver.OnWindowFocusChangeListener {
    public ga() {
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean r3) {
        li2.a().getClass();
        y9 r4 = y9.f18871d;
        boolean r5 = r4.a();
        if (r4.f11091b == r5) goto L10;
        r4.f11091b = r5;
        if (r4.f11090a == false) goto L11;
        r4.a(r5);
        mo r6 = r4.f11092c;
        if (r6 == null) goto L12;
        r6.a(r5);
        return;
    L12:
        return;
    L11:
        return;
    }
}
