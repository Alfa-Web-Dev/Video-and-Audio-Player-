package com.mbridge.msdk.config.dynamic.baseview.cusview;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.mbridge.msdk.config.dynamic.baseview.ComponentRelativeLayout;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class XMLView extends ComponentRelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, View> f52607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.config.component.style.inter.a f52608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f52609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected com.mbridge.msdk.config.dynamic.baseview.touch.a f52610d;

    public XMLView(Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        this.f52607a = new HashMap();
        this.f52609c = "";
        this.f52610d = new com.mbridge.msdk.config.dynamic.baseview.touch.a();
        a();
    }

    private void a() {
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent r4) {
        int r3 = r4.getAction();     // Catch: Exception -> L12
        if (r3 != 0) goto L5;
        this.f52610d.c();     // Catch: Exception -> L12
        this.f52610d.d(r4);     // Catch: Exception -> L12
    L21:
    L20:
        return super.dispatchTouchEvent(r4);
    L5:
        if (r3 != 1) goto L7;
        this.f52610d.f(r4);     // Catch: Exception -> L12
        goto L21
    L7:
        if (r3 != 2) goto L9;
        this.f52610d.e(r4);     // Catch: Exception -> L12
        goto L21
    L9:
        if (r3 != 3) goto L21;
        this.f52610d.c(r4);     // Catch: Exception -> L12
    L12:
        e = move-exception;
        q0.b("RenderView", "处理触摸事件异常: " + e.getMessage());
        goto L20
    }

    public Map<String, View> getRenderMap() {
        return this.f52607a;
    }

    public String getSelfTag() {
        return this.f52609c;
    }

    public com.mbridge.msdk.config.dynamic.baseview.touch.a getTouchEventData() {
        return this.f52610d;
    }

    public com.mbridge.msdk.config.component.style.inter.a getXmlViewActionListener() {
        return this.f52608b;
    }

    public void setRenderMap(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        this.f52609c = SameMD5.getMD5(r3);
    }

    public void setXmlViewActionListener(com.mbridge.msdk.config.component.style.inter.a r3) {
        this.f52608b = r3;
    }

    public void updateTouchView(View r3) {
        com.mbridge.msdk.config.dynamic.baseview.touch.a r4 = this.f52610d;
        if (r4 == null) goto L6;
        r4.c(r3);
        return;
    }
}
