package com.mbridge.msdk.config.dynamic.baseview;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import com.mbridge.msdk.config.dynamic.baseview.cusview.XMLView;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ComponentButton extends Button implements com.mbridge.msdk.config.dynamic.baseview.inter.a, com.mbridge.msdk.config.dynamic.baseview.inter.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f52519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f52520b;
    public XMLView xmlView;

    public ComponentButton(Context r3, AttributeSet r4) {
        super(r3);
    }

    public static /* synthetic */ void a(ComponentButton r3, View r4) {
        r3.a(r4);
    }

    private Map<String, Object> getDataMap() {
        HashMap r3 = new HashMap();
        if (this.f52520b == false) goto L5;
        String r4 = "1";
    L6:
        r3.put("selected", r4);
        r3.put("text", getText().toString());
        return r3;
    L5:
        r4 = "0";
        goto L6
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.inter.b
    public Map<String, Object> getOutData() {
        if (TextUtils.isEmpty(this.f52519a) == false) goto L5;
        return null;
    L5:
        Object r3 = getTag();
        if (r3 != null) goto L8;
        return null;
    L8:
        HashMap r4 = new HashMap();
        r4.put(String.valueOf(r3), getDataMap());
        this.f52520b = false;
        return r4;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.xmlView = com.mbridge.msdk.config.dynamic.utils.d.a(this);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        q0.b("MBButton", "onAttachedToWindow异常: " + e.getMessage());
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setOutDataScope(String r3) {
        this.f52519a = r3;
    }

    public void setViewClickListener() {
        setOnClickListener(new a(this));
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.inter.a
    public void setXmlData(Map<String, Object> r4) {
        if (r4 == null) goto L21;
        String r3 = String.valueOf(r4.get("clickable"));     // Catch: Exception -> L10
        if (TextUtils.isEmpty(r3) == true) goto L13;
        if (r3.equals("true") == false) goto L13;
        setViewClickListener();     // Catch: Exception -> L10
    L13:
        if ((r4.get("saveContent") instanceof String) == false) goto L20;
        setOutDataScope("saveContent");     // Catch: Exception -> L10
        return;
    L20:
        return;
    L10:
        e = move-exception;
        q0.b("MBButton", "setXmlData异常: " + e.getMessage());
        return;
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.inter.a
    public void updateBindData(String r3, Object r4) {
    L6:
        e = move-exception;
        q0.b("MBButton", "updateBindData异常: " + e.getMessage());
        return;
    L3:
        if ((r4 instanceof String) == false) goto L8;
        setText(String.valueOf(r4));     // Catch: Exception -> L6
        return;
    }

    private /* synthetic */ void a(View r4) {
        XMLView r3 = this.xmlView;
        if (r3 == null) goto L5;
        r3.updateTouchView(r4);
    L5:
        this.f52520b = true;
        Map<String, Object> r5 = getDataMap();
        r5.put("property", getDataMap());
        com.mbridge.msdk.config.dynamic.utils.f.a(this.xmlView, r4.getTag(), r5);
    }
}
