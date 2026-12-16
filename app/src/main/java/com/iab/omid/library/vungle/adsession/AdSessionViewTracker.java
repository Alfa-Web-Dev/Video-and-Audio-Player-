package com.iab.omid.library.vungle.adsession;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.vungle.internal.i;

/* JADX INFO: loaded from: classes5.dex */
class AdSessionViewTracker {
    private View.OnAttachStateChangeListener attachChangeListener;
    private ViewTreeObserver.OnWindowFocusChangeListener focusChangeListener;
    private com.iab.omid.library.vungle.weakreference.a weakTrackedView;

    public AdSessionViewTracker() {
        this.weakTrackedView = new com.iab.omid.library.vungle.weakreference.a(null);
    }

    public static /* synthetic */ void access$000(AdSessionViewTracker r3, View r4) {
        r3.registerFocusListener(r4);
    }

    public static /* synthetic */ void access$100(AdSessionViewTracker r3, View r4) {
        r3.unregisterFocusListener(r4);
    }

    private void registerFocusListener(@NonNull View r3) {
        if (this.focusChangeListener != null) goto L8;
        this.focusChangeListener = new AnonymousClass2(this);
        r3.getViewTreeObserver().addOnWindowFocusChangeListener(this.focusChangeListener);
        if (r3.hasWindowFocus() == false) goto L9;
        i.c().d();
        return;
    L9:
        return;
    }

    private void unregisterFocusListener(@NonNull View r3) {
        if (this.focusChangeListener != null) goto L5;
        return;
    L5:
        if (r3.getViewTreeObserver().isAlive() == false) goto L7;
        r3.getViewTreeObserver().removeOnWindowFocusChangeListener(this.focusChangeListener);
    L7:
        this.focusChangeListener = null;
    }

    public void stopTracking() {
        View r3 = this.weakTrackedView.get();
        if (r3 == null) goto L8;
        View.OnAttachStateChangeListener r4 = this.attachChangeListener;
        if (r4 == null) goto L7;
        r3.removeOnAttachStateChangeListener(r4);
        this.attachChangeListener = null;
    L7:
        unregisterFocusListener(r3);
    L8:
        this.weakTrackedView.clear();
    }

    public void trackView(@Nullable View r3) {
        stopTracking();
        if (r3 == null) goto L10;
        this.weakTrackedView = new com.iab.omid.library.vungle.weakreference.a(r3);
        View.OnAttachStateChangeListener r4 = new AnonymousClass1(this);
        this.attachChangeListener = r4;
        r3.addOnAttachStateChangeListener(r4);
        if (r3.isAttachedToWindow() == false) goto L9;
        registerFocusListener(r3);
        return;
    L9:
        return;
    }
}
