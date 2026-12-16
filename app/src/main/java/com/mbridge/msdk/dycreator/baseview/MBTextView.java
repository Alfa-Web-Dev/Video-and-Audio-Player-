package com.mbridge.msdk.dycreator.baseview;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.baseview.inter.InterEffect;
import com.mbridge.msdk.dycreator.engine.b;
import com.mbridge.msdk.dycreator.engine.c;
import com.mbridge.msdk.dycreator.utils.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.l;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class MBTextView extends TextView implements InterBase, InterEffect {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f52957a;
    public AttributeSet attrs;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Animator f52958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, String> f52959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, Boolean> f52960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f52961e;

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.baseview.MBTextView$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f52962a = null;

        static {
            int[] r3 = new int[c.values().length];
            f52962a = r3;
            r3[c.f53261b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            f52962a[c.f53263c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public MBTextView(Context r3) {
        super(r3);
        this.f52957a = false;
        this.f52961e = "";
    }

    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet r12) {
        ViewGroup.LayoutParams r3 = new ViewGroup.LayoutParams(-1, -1);
        HashMap r4 = b.a().b();
        int r5 = r12.getAttributeCount();
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L33;
        c r7 = (c) r4.get(r12.getAttributeName(r6));
        if (r7 == null) goto L32;
        int r8 = AnonymousClass1.f52962a[r7.ordinal()];
        if (r8 != 1) goto L10;
        String r9 = r12.getAttributeValue(r6);
        if (r9.startsWith("f") == false) goto L25;
    L31:
        r3.width = -1;
        goto L32
    L25:
        if (r9.startsWith(CmcdData.OBJECT_TYPE_MANIFEST) == true) goto L31;
        if (r9.startsWith("wrap") == false) goto L30;
        r3.width = -2;
        goto L32
    L30:
        r3.width = b.a().a(r9);
        goto L32
    L10:
        if (r8 != 2) goto L32;
        String r10 = r12.getAttributeValue(r6);
        if (r10.startsWith("f") == false) goto L15;
    L21:
        r3.height = -1;
        goto L32
    L15:
        if (r10.startsWith(CmcdData.OBJECT_TYPE_MANIFEST) == true) goto L21;
        if (r10.startsWith("wrap") == false) goto L20;
        r3.height = -2;
        goto L32
    L20:
        r3.height = b.a().a(r10);
    L32:
        r6 = r6 + 1;
        goto L3
    L33:
        return r3;
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getActionDes() {
        Map<String, String> r3 = this.f52959c;
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.containsKey("mbridgeAction") == true) goto L7;
        return "";
    L7:
        return this.f52959c.get("mbridgeAction");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getBindDataDes() {
        Map<String, String> r3 = this.f52959c;
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.containsKey("mbridgeData") == true) goto L7;
        return "";
    L7:
        return this.f52959c.get("mbridgeData");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getEffectDes() {
        Map<String, String> r3 = this.f52959c;
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.containsKey("mbridgeEffect") == true) goto L7;
        return "";
    L7:
        return this.f52959c.get("mbridgeEffect");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getReportDes() {
        Map<String, String> r3 = this.f52959c;
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.containsKey("mbridgeReport") == true) goto L7;
        return "";
    L7:
        return this.f52959c.get("mbridgeReport");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getStrategyDes() {
        Map<String, String> r3 = this.f52959c;
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.containsKey("mbridgeStrategy") == true) goto L7;
        return "";
    L7:
        return this.f52959c.get("mbridgeStrategy");
    }

    @Override // android.view.View
    public boolean isFocused() {
        if (this.f52957a == false) goto L7;
        return true;
    L7:
        return super.isFocused();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Animator r3 = this.f52958b;
        if (r3 != null) goto L16;
    L8:
        Map<String, Boolean> r4 = this.f52960d;
        if (r4 != null) goto L11;
        return;
    L11:
        if (r4.containsKey("mbridgeAttached") == true) goto L13;
        return;
    L13:
        if (this.f52960d.get("mbridgeAttached").booleanValue() == false) goto L20;
        new l.b("mbridgeAttached").a().b(this.f52961e);
        return;
    L20:
        return;
    L16:
        r3.start();     // Catch: Exception -> L6
    L6:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator r3 = this.f52958b;
        if (r3 != null) goto L16;
    L8:
        Map<String, Boolean> r4 = this.f52960d;
        if (r4 != null) goto L11;
        return;
    L11:
        if (r4.containsKey("mbridgeDetached") == true) goto L13;
        return;
    L13:
        if (this.f52960d.get("mbridgeDetached").booleanValue() == false) goto L20;
        new l.b("mbridgeDetached").a().b(this.f52961e);
        return;
    L20:
        return;
    L16:
        r3.cancel();     // Catch: Exception -> L6
    L6:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterEffect
    public void setAnimator(Animator r3) {
        this.f52958b = r3;
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public void setDynamicReport(String r3, CampaignEx r4) {
        this.f52960d = com.mbridge.msdk.dycreator.utils.c.a(r3);
        if (r4 == null) goto L6;
        this.f52961e = r4.getCampaignUnitId();
        return;
    }

    public MBTextView(Context r3, AttributeSet r4) {
        super(r3);
        this.f52957a = false;
        this.f52961e = "";
        this.attrs = r4;
        this.f52959c = com.mbridge.msdk.dycreator.utils.c.a(r3, r4);     // Catch: Exception -> L5
        a.a(this, r4);     // Catch: Exception -> L5
        setLayoutParams(generateLayoutParams(r4));     // Catch: Exception -> L5
        com.mbridge.msdk.dycreator.utils.c.a(this.f52959c, this);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        q0.b("TextView", e.getMessage());
    }

    public MBTextView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.f52957a = false;
        this.f52961e = "";
    }
}
