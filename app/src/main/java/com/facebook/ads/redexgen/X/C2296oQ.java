package com.facebook.ads.redexgen.X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2296oQ extends RelativeLayout {
    public final Paint A00;
    public final RectF A01;

    public C2296oQ(C0952Hc r4, String r5) {
        super(r4);
        float r3 = r4.getResources().getDisplayMetrics().density;
        TextView textView = new TextView(r4);
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        textView.setTextSize(16.0f);
        textView.setText(r5);
        textView.setTypeface(Typeface.defaultFromStyle(1));
        setGravity(17);
        float density = 6.0f * r3;
        int r6 = (int) density;
        textView.setPadding(r6, r6, r6, r6);
        addView(textView);
        this.A00 = new Paint();
        this.A00.setStyle(Paint.Style.FILL);
        this.A00.setColor(-1);
        this.A01 = new RectF();
        AbstractC2428qc.A0O(this, 0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas r6) {
        float r4 = getContext().getResources().getDisplayMetrics().density;
        this.A01.set(0.0f, 0.0f, getWidth(), getHeight());
        r6.drawRoundRect(this.A01, r4 * 10.0f, 10.0f * r4, this.A00);
        super.onDraw(r6);
    }
}
