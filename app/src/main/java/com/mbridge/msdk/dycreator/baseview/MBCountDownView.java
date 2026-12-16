package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.util.AttributeSet;
import com.mbridge.msdk.util.timer.b;

/* JADX INFO: loaded from: classes5.dex */
public class MBCountDownView extends MBTextView {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f52866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MBCountDownView f52867g;

    public MBCountDownView(Context r3) {
        super(r3);
        this.f52867g = this;
    }

    static /* synthetic */ MBCountDownView a(MBCountDownView r3) {
        return r3.f52867g;
    }

    static /* synthetic */ b b(MBCountDownView r3) {
        return r3.f52866f;
    }

    public void initView(final String r4, final String r5, int r6) {
        this.f52866f = new b().b(r6 * 1000).a(1000).a(new AnonymousClass1(this, r5, r4));
    }

    @Override // com.mbridge.msdk.dycreator.baseview.MBTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        b r3 = this.f52866f;
        if (r3 == null) goto L6;
        r3.c();
        return;
    }

    @Override // com.mbridge.msdk.dycreator.baseview.MBTextView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b r3 = this.f52866f;
        if (r3 == null) goto L6;
        r3.a();
        return;
    }

    public MBCountDownView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.f52867g = this;
    }

    public MBCountDownView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.f52867g = this;
    }
}
