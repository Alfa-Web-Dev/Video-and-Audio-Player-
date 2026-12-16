package com.mbridge.msdk.config.dynamic.baseview.cusview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.mbridge.msdk.config.dynamic.baseview.ComponentLinearLayout;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class StarLevelLayoutView extends ComponentLinearLayout {
    public StarLevelLayoutView(Context r3, AttributeSet r4) {
        super(r3, r4);
    }

    public void setRating(int r8) {
        removeAllViews();     // Catch: Exception -> L11
        if (r8 != 0) goto L6;
        r8 = 5;
    L6:
        int r3 = i0.a(com.mbridge.msdk.foundation.controller.c.n().d(), "mbridge_demo_star_sel", "drawable");     // Catch: Exception -> L11
        int r4 = i0.a(com.mbridge.msdk.foundation.controller.c.n().d(), "mbridge_demo_star_nor", "drawable");     // Catch: Exception -> L11
        int r5 = 0;
    L7:
        if (r5 >= 5) goto L16;
        ImageView r6 = new ImageView(getContext());     // Catch: Exception -> L11
        ViewGroup.LayoutParams r7 = new LinearLayout.LayoutParams(-2, -2);     // Catch: Exception -> L11
        if (r5 >= r8) goto L13;
        r6.setImageResource(r3);     // Catch: Exception -> L11
    L14:
        addView(r6, r7);     // Catch: Exception -> L11
        r5 = r5 + 1;
        goto L7
    L13:
        r6.setImageResource(r4);     // Catch: Exception -> L11
        goto L14
    L16:
        return;
    L11:
        e = move-exception;
        q0.b("StarLevelLayoutView", e.getMessage());
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.ComponentLinearLayout, com.mbridge.msdk.config.dynamic.baseview.inter.a
    public void setXmlData(Map<String, Object> r3) {
        super.setXmlData(r3);
        String r4 = String.valueOf(r3.get("data"));     // Catch: Throwable -> L8
        if (r4.equals("null") == false) goto L6;
        return;
    L6:
        setRating(Math.toIntExact(Math.round(Double.parseDouble(r4))));     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        q0.b("StarLevelLayoutView", th.getMessage(), th);
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.ComponentLinearLayout, com.mbridge.msdk.config.dynamic.baseview.inter.a
    public void updateBindData(String r3, Object r4) {
        if (r4 == null) goto L14;
        String r5 = String.valueOf(r4);     // Catch: Throwable -> L9
        if (r5.equals("null") == false) goto L7;
        return;
    L7:
        setRating(Math.toIntExact(Math.round(Double.parseDouble(r5))));     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        q0.b("StarLevelLayoutView", th.getMessage(), th);
        return;
    }
}
