package com.mbridge.msdk.config.dynamic.baseview;

import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ComponentProgressBar extends ProgressBar implements com.mbridge.msdk.config.dynamic.baseview.inter.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f52523a;

    public ComponentProgressBar(Context r3) {
        super(r3);
        this.f52523a = "ComponentProgressBar";
    }

    private static int a(AttributeSet r5) {
        if (r5 != null) goto L5;
        return R.style.Widget.ProgressBar;
    L5:
        int r3 = r5.getAttributeCount();
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L37;
        String r6 = r5.getAttributeName(r4);
        if (TextUtils.isEmpty(r6) == true) goto L36;
        if (r6.equals("style") == false) goto L36;
        String r7 = r5.getAttributeValue(r4);
        if (r7.contains("Horizontal") == true) goto L14;
        if (r7.contains("Large") == true) goto L18;
        if (r7.contains("Small") == true) goto L22;
        if (r7.contains("Large.Inverse") == true) goto L26;
        if (r7.contains("Small.Inverse") == true) goto L30;
        if (r7.contains("Inverse") == false) goto L36;
        return R.style.Widget.ProgressBar.Inverse;
    L30:
        return R.style.Widget.ProgressBar.Small.Inverse;
    L26:
        return R.style.Widget.ProgressBar.Large.Inverse;
    L22:
        return R.style.Widget.ProgressBar.Small;
    L18:
        return R.style.Widget.ProgressBar.Large;
    L14:
        return R.style.Widget.ProgressBar.Horizontal;
    L36:
        r4 = r4 + 1;
        goto L6
    L37:
        return R.style.Widget.ProgressBar;
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.inter.a
    public void setXmlData(Map<String, Object> r3) {
        if (r3 == null) goto L15;
        String r4 = String.valueOf(r3.get("data"));     // Catch: Exception -> L8
        if (TextUtils.isEmpty(r4) == true) goto L10;
        setProgress(Integer.parseInt(r4));     // Catch: Exception -> L8
        return;
    L10:
        return;
    L8:
        e = move-exception;
        q0.b("ComponentProgressBar", "setXmlData异常: " + e.getMessage());
        return;
    }

    @Override // com.mbridge.msdk.config.dynamic.baseview.inter.a
    public void updateBindData(String r3, Object r4) {
        setProgress(Integer.parseInt(String.valueOf(r4)));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        q0.b("ComponentProgressBar", th.getMessage());
    }

    public ComponentProgressBar(Context r3, AttributeSet r4) {
        super(r3, null, a(r4));
        this.f52523a = "ComponentProgressBar";
    }
}
