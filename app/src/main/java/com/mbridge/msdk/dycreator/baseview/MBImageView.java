package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.engine.b;
import com.mbridge.msdk.dycreator.engine.c;
import com.mbridge.msdk.dycreator.utils.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.l;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class MBImageView extends ImageView implements InterBase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, Boolean> f52884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f52885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, String> f52886c;

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.baseview.MBImageView$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f52887a = null;

        static {
            int[] r3 = new int[c.values().length];
            f52887a = r3;
            r3[c.f53261b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            f52887a[c.f53263c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            f52887a[c.P.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public MBImageView(Context r3, AttributeSet r4) {
        super(r3);
        this.f52885b = "";
        if (r3 == null) goto L8;
        if (r4 == null) goto L8;
        this.f52886c = com.mbridge.msdk.dycreator.utils.c.a(r3, r4);     // Catch: Exception -> L6
    L6:
        e = move-exception;
        q0.b("MBImageView", e.getMessage());
        return;
    L8:
        a.a(this, r4);     // Catch: Exception -> L6
        setLayoutParams(generateLayoutParams(r3, r4));     // Catch: Exception -> L6
        com.mbridge.msdk.dycreator.utils.c.a(this.f52886c, this);     // Catch: Exception -> L6
    }

    public ViewGroup.LayoutParams generateLayoutParams(Context r11, AttributeSet r12) {
        ViewGroup.LayoutParams r13 = new ViewGroup.LayoutParams(-1, -1);
        HashMap<String, c> r3 = b.a().c();
        int r4 = r12.getAttributeCount();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L43;
        c r6 = r3.get(r12.getAttributeName(r5));
        if (r6 == null) goto L42;
        int r7 = AnonymousClass1.f52887a[r6.ordinal()];
        if (r7 != 1) goto L10;
        String r8 = r12.getAttributeValue(r5);
        if (r8.startsWith("f") == false) goto L35;
    L41:
        r13.width = -1;
        goto L42
    L35:
        if (r8.startsWith(CmcdData.OBJECT_TYPE_MANIFEST) == true) goto L41;
        if (r8.startsWith("wrap") == false) goto L40;
        r13.width = -2;
        goto L42
    L40:
        r13.width = b.a().a(r8);
        goto L42
    L10:
        if (r7 != 2) goto L12;
        String r9 = r12.getAttributeValue(r5);
        if (r9.startsWith("f") == false) goto L25;
    L31:
        r13.height = -1;
        goto L42
    L25:
        if (r9.startsWith(CmcdData.OBJECT_TYPE_MANIFEST) == true) goto L31;
        if (r9.startsWith("wrap") == false) goto L30;
        r13.height = -2;
        goto L42
    L30:
        r13.height = b.a().a(r9);
        goto L42
    L12:
        if (r7 != 3) goto L42;
        String r10 = r12.getAttributeValue(r5);
        if (TextUtils.isEmpty(r10) == true) goto L42;
        if (r10.equals("invisible") == false) goto L20;
        setVisibility(4);
        goto L42
    L20:
        if (r10.equalsIgnoreCase("gone") == false) goto L42;
        setVisibility(8);
    L42:
        r5 = r5 + 1;
        goto L3
    L43:
        return r13;
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getActionDes() {
        Map<String, String> r3 = this.f52886c;
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.containsKey("mbridgeAction") == true) goto L7;
        return "";
    L7:
        return this.f52886c.get("mbridgeAction");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getBindDataDes() {
        Map<String, String> r3 = this.f52886c;
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.containsKey("mbridgeData") == true) goto L7;
        return "";
    L7:
        return this.f52886c.get("mbridgeData");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getEffectDes() {
        Map<String, String> r3 = this.f52886c;
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.containsKey("mbridgeEffect") == true) goto L7;
        return "";
    L7:
        return this.f52886c.get("mbridgeEffect");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getReportDes() {
        Map<String, String> r3 = this.f52886c;
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.containsKey("mbridgeReport") == true) goto L7;
        return "";
    L7:
        return this.f52886c.get("mbridgeReport");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getStrategyDes() {
        Map<String, String> r3 = this.f52886c;
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.containsKey("mbridgeStrategy") == true) goto L7;
        return "";
    L7:
        return this.f52886c.get("mbridgeStrategy");
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Map<String, Boolean> r3 = this.f52884a;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.containsKey("mbridgeAttached") == true) goto L7;
        return;
    L7:
        if (this.f52884a.get("mbridgeAttached").booleanValue() == false) goto L12;
        new l.b("mbridgeAttached").a().b(this.f52885b);
        return;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Map<String, Boolean> r3 = this.f52884a;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.containsKey("mbridgeDetached") == true) goto L7;
        return;
    L7:
        if (this.f52884a.get("mbridgeDetached").booleanValue() == false) goto L12;
        new l.b("mbridgeDetached").a().b(this.f52885b);
        return;
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public void setDynamicReport(String r3, CampaignEx r4) {
        this.f52884a = com.mbridge.msdk.dycreator.utils.c.a(r3);
        if (r4 == null) goto L6;
        this.f52885b = r4.getCampaignUnitId();
        return;
    }
}
