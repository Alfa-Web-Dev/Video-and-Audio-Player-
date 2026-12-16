package com.mbridge.msdk.config.dynamic.baseview;

import android.animation.Animator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.mbridge.msdk.config.dynamic.baseview.cusview.XMLView;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ComponentTextView extends TextView implements com.mbridge.msdk.config.dynamic.baseview.inter.a, com.mbridge.msdk.config.dynamic.baseview.inter.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Animator f52524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f52525b;
    public XMLView xmlView;

    public ComponentTextView(@NonNull Context r3, AttributeSet r4) {
        super(r3);
    }

    public static /* synthetic */ void a(ComponentTextView r3, View r4) {
        r3.a(r4);
    }

    private void b() {
        Animator r3 = this.f52524a;
        if (r3 == null) goto L11;
        r3.cancel();     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        q0.b("MBTextView", "停止动画失败: " + e.getMessage());
        return;
    }

    private Map<String, Object> getDataMap() {
        HashMap r3 = new HashMap();
        r3.put("text", getText().toString());
        return r3;
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.inter.b
    public Map<String, Object> getOutData() {
        if (TextUtils.isEmpty(this.f52525b) == false) goto L5;
        return null;
    L5:
        Object r3 = getTag();
        if (r3 != null) goto L8;
        return null;
    L8:
        HashMap r4 = new HashMap();
        r4.put(String.valueOf(r3), getDataMap());
        return r4;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.xmlView = com.mbridge.msdk.config.dynamic.utils.d.a(this);     // Catch: Exception -> L5
        a();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        q0.b("MBTextView", "onAttachedToWindow异常: " + e.getMessage());
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        q0.b("MBTextView", "onDetachedFromWindow异常: " + e.getMessage());
    }

    public void setOutDataScope(String r3) {
        this.f52525b = r3;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence r3, TextView.BufferType r4) {
        super.setText(r3, r4);
    }

    public void setViewClickListener() {
        setOnClickListener(new k(this));
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.inter.a
    public void setXmlData(Map<String, Object> r4) {
        if (r4 == null) goto L24;
        String r3 = String.valueOf(r4.get("clickable"));     // Catch: Exception -> L10
        if (TextUtils.isEmpty(r3) == false) goto L8;
    L12:
        Object r5 = r4.get("data");     // Catch: Exception -> L10
        if ((r5 instanceof String) == false) goto L16;
        setText(String.valueOf(r5));     // Catch: Exception -> L10
    L16:
        if ((r4.get("saveContent") instanceof String) == false) goto L23;
        setOutDataScope("saveContent");     // Catch: Exception -> L10
        return;
    L23:
        return;
    L8:
        if (r3.equals("true") == false) goto L12;
        setViewClickListener();     // Catch: Exception -> L10
    L10:
        e = move-exception;
        q0.b("MBTextView", "setXmlData异常: " + e.getMessage());
        return;
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.inter.a
    public void updateBindData(String r3, Object r4) {
    L6:
        e = move-exception;
        q0.b("MBTextView", "updateBindData异常: " + e.getMessage());
        return;
    L3:
        if ((r4 instanceof String) == false) goto L8;
        setText(String.valueOf(r4));     // Catch: Exception -> L6
        return;
    }

    private void a() {
        Animator r3 = this.f52524a;
        if (r3 == null) goto L11;
        r3.start();     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        q0.b("MBTextView", "启动动画失败: " + e.getMessage());
        return;
    }

    private /* synthetic */ void a(View r4) {
        XMLView r3 = this.xmlView;
        if (r3 == null) goto L5;
        r3.updateTouchView(r4);
    L5:
        Map<String, Object> r5 = getDataMap();
        r5.put("property", getDataMap());
        com.mbridge.msdk.config.dynamic.utils.f.a(this.xmlView, r4.getTag(), r5);
    }
}
