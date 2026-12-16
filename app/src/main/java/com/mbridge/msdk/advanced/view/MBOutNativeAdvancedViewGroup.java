package com.mbridge.msdk.advanced.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.mbridge.msdk.advanced.middle.c;

/* JADX INFO: loaded from: classes5.dex */
public class MBOutNativeAdvancedViewGroup extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f51603a;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f51604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MBOutNativeAdvancedViewGroup f51605b;

        a(MBOutNativeAdvancedViewGroup r3, int r4) {
            this.f51605b = r3;
            this.f51604a = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MBOutNativeAdvancedViewGroup.a(this.f51605b) == null) goto L6;
            MBOutNativeAdvancedViewGroup.a(this.f51605b).i(this.f51604a);
            return;
        }
    }

    public MBOutNativeAdvancedViewGroup(Context r3) {
        super(r3);
    }

    static /* synthetic */ c a(MBOutNativeAdvancedViewGroup r3) {
        return r3.f51603a;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f51603a == null) goto L8;
        a(1);
        if (getVisibility() != 0) goto L9;
        a(2);
        return;
    L9:
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c r3 = this.f51603a;
        if (r3 == null) goto L6;
        r3.f(1);
        return;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NonNull View r3, int r4) {
        super.onVisibilityChanged(r3, r4);
        if (r4 != 0) goto L8;
        a(2);
        if (getParent() == null) goto L12;
        a(1);
        return;
    L12:
        return;
    L8:
        c r5 = this.f51603a;
        if (r5 == null) goto L13;
        r5.f(2);
        return;
    }

    public void setProvider(c r3) {
        this.f51603a = r3;
    }

    public MBOutNativeAdvancedViewGroup(Context r3, AttributeSet r4) {
        super(r3, r4);
    }

    private void a(int r4) {
        postDelayed(new a(this, r4), 200);
    }

    public MBOutNativeAdvancedViewGroup(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
    }
}
