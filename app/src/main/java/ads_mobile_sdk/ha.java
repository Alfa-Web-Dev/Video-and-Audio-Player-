package ads_mobile_sdk;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class ha {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c94 f6059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ga f6060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public fa f6061c;

    public ha() {
        this.f6059a = new c94(null);
    }

    public final void a(View r3) {
        if (this.f6060b != null) goto L14;
        this.f6060b = new ga();
        r3.getViewTreeObserver().addOnWindowFocusChangeListener(this.f6060b);
        if (r3.hasWindowFocus() == false) goto L15;
        li2.a().getClass();
        y9 r4 = y9.f18871d;
        boolean r5 = r4.a();
        if (r4.f11091b == r5) goto L16;
        r4.f11091b = r5;
        if (r4.f11090a == false) goto L17;
        r4.a(r5);
        mo r6 = r4.f11092c;
        if (r6 == null) goto L18;
        r6.a(r5);
        return;
    L18:
        return;
    L17:
        return;
    L16:
        return;
    L15:
        return;
    }

    public final void b(View r3) {
        a();
        if (r3 == null) goto L10;
        this.f6059a = new c94(r3);
        fa r4 = new fa(this);
        this.f6061c = r4;
        r3.addOnAttachStateChangeListener(r4);
        if (r3.isAttachedToWindow() == false) goto L9;
        a(r3);
        return;
    L9:
        return;
    }

    public final void c(View r3) {
        if (this.f6060b != null) goto L5;
        return;
    L5:
        if (r3.getViewTreeObserver().isAlive() == false) goto L7;
        r3.getViewTreeObserver().removeOnWindowFocusChangeListener(this.f6060b);
    L7:
        this.f6060b = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        View r3 = (View) this.f6059a.get();
        if (r3 == null) goto L8;
        fa r4 = this.f6061c;
        if (r4 == null) goto L7;
        r3.removeOnAttachStateChangeListener(r4);
        this.f6061c = null;
    L7:
        c(r3);
    L8:
        this.f6059a.clear();
    }
}
