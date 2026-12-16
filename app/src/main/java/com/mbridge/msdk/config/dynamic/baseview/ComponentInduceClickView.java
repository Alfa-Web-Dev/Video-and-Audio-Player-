package com.mbridge.msdk.config.dynamic.baseview;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.config.dynamic.baseview.cusview.XMLView;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ComponentInduceClickView extends FrameLayout implements com.mbridge.msdk.config.dynamic.baseview.inter.a {
    public XMLView xmlView;

    public ComponentInduceClickView(@NonNull Context r3, @Nullable AttributeSet r4) {
        super(r3);
    }

    public static /* synthetic */ void a(ComponentInduceClickView r3, View r4) {
        r3.a(r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.xmlView = com.mbridge.msdk.config.dynamic.utils.d.a(this);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        q0.b("MBInduceClickView", "onAttachedToWindow异常: " + e.getMessage());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setViewClickListener() {
        setOnClickListener(new f(this));
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.inter.a
    public void setXmlData(Map<String, Object> r3) {
        if (r3 == null) goto L18;
        String r4 = String.valueOf(r3.get("clickable"));     // Catch: Exception -> L10
        if (TextUtils.isEmpty(r4) == false) goto L7;
        return;
    L7:
        if (r4.equals("true") == false) goto L17;
        setViewClickListener();     // Catch: Exception -> L10
        return;
    L17:
        return;
    L10:
        e = move-exception;
        q0.b("MBInduceClickView", "setXmlData异常: " + e.getMessage());
        return;
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.inter.a
    public void updateBindData(String r3, Object r4) {
    }

    private /* synthetic */ void a(View r3) {
        XMLView r4 = this.xmlView;
        if (r4 == null) goto L5;
        r4.updateTouchView(r3);
    L5:
        com.mbridge.msdk.config.dynamic.utils.f.a(this.xmlView, r3.getTag(), null);
    }
}
