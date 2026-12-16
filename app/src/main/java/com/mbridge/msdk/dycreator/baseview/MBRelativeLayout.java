package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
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
public class MBRelativeLayout extends RelativeLayout implements InterBase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f52908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f52909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, String> f52910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, Boolean> f52911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f52912e;

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.baseview.MBRelativeLayout$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f52913a = null;

        static {
            int[] r3 = new int[c.values().length];
            f52913a = r3;
            r3[c.f53261b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L28
        L82:
            f52913a[c.f53263c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L29
        L60:
            f52913a[c.f53267e.ordinal()] = 3;     // Catch: NoSuchFieldError -> L30
        L76:
            f52913a[c.f53294u.ordinal()] = 4;     // Catch: NoSuchFieldError -> L31
        L84:
            f52913a[c.f53295v.ordinal()] = 5;     // Catch: NoSuchFieldError -> L32
        L62:
            f52913a[c.f53269f.ordinal()] = 6;     // Catch: NoSuchFieldError -> L33
        L68:
            f52913a[c.f53271g.ordinal()] = 7;     // Catch: NoSuchFieldError -> L34
        L98:
            f52913a[c.f53273h.ordinal()] = 8;     // Catch: NoSuchFieldError -> L35
        L54:
            f52913a[c.f53277j.ordinal()] = 9;     // Catch: NoSuchFieldError -> L36
        L88:
            f52913a[c.f53275i.ordinal()] = 10;     // Catch: NoSuchFieldError -> L37
        L92:
            f52913a[c.f53279k.ordinal()] = 11;     // Catch: NoSuchFieldError -> L38
        L72:
            f52913a[c.f53290q.ordinal()] = 12;     // Catch: NoSuchFieldError -> L39
        L80:
            f52913a[c.f53281l.ordinal()] = 13;     // Catch: NoSuchFieldError -> L40
        L58:
            f52913a[c.f53283m.ordinal()] = 14;     // Catch: NoSuchFieldError -> L41
        L66:
            f52913a[c.f53285n.ordinal()] = 15;     // Catch: NoSuchFieldError -> L42
        L96:
            f52913a[c.f53287o.ordinal()] = 16;     // Catch: NoSuchFieldError -> L43
        L52:
            f52913a[c.f53292s.ordinal()] = 17;     // Catch: NoSuchFieldError -> L44
        L86:
            f52913a[c.f53293t.ordinal()] = 18;     // Catch: NoSuchFieldError -> L45
        L90:
            f52913a[c.f53266d0.ordinal()] = 19;     // Catch: NoSuchFieldError -> L46
        L70:
            f52913a[c.f53270f0.ordinal()] = 20;     // Catch: NoSuchFieldError -> L47
        L78:
            f52913a[c.f53272g0.ordinal()] = 21;     // Catch: NoSuchFieldError -> L48
        L56:
            f52913a[c.f53264c0.ordinal()] = 22;     // Catch: NoSuchFieldError -> L49
        L64:
            f52913a[c.f53268e0.ordinal()] = 23;     // Catch: NoSuchFieldError -> L50
        L94:
            f52913a[c.f53298y.ordinal()] = 24;     // Catch: NoSuchFieldError -> L51
            return;
        }
    }

    public MBRelativeLayout(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.f52912e = "";
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet r3) {
        return generateLayoutParams(r3);
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getActionDes() {
        Map<String, String> r3 = this.f52910c;
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.containsKey("mbridgeAction") == true) goto L7;
        return "";
    L7:
        return this.f52910c.get("mbridgeAction");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getBindDataDes() {
        Map<String, String> r3 = this.f52910c;
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.containsKey("mbridgeData") == true) goto L7;
        return "";
    L7:
        return this.f52910c.get("mbridgeData");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getEffectDes() {
        Map<String, String> r3 = this.f52910c;
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.containsKey("mbridgeEffect") == true) goto L7;
        return "";
    L7:
        return this.f52910c.get("mbridgeEffect");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getReportDes() {
        Map<String, String> r3 = this.f52910c;
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.containsKey("mbridgeReport") == true) goto L7;
        return "";
    L7:
        return this.f52910c.get("mbridgeReport");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getStrategyDes() {
        Map<String, String> r3 = this.f52910c;
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.containsKey("mbridgeStrategy") == true) goto L7;
        return "";
    L7:
        return this.f52910c.get("mbridgeStrategy");
    }

    public float getxInScreen() {
        return this.f52908a;
    }

    public float getyInScreen() {
        return this.f52909b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Map<String, Boolean> r3 = this.f52911d;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.containsKey("mbridgeAttached") == true) goto L7;
        return;
    L7:
        if (this.f52911d.get("mbridgeAttached").booleanValue() == false) goto L12;
        new l.b("mbridgeAttached").a().b(this.f52912e);
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Map<String, Boolean> r3 = this.f52911d;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.containsKey("mbridgeDetached") == true) goto L7;
        return;
    L7:
        if (this.f52911d.get("mbridgeDetached").booleanValue() == false) goto L12;
        new l.b("mbridgeDetached").a().b(this.f52912e);
        return;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r3) {
        this.f52908a = r3.getRawX();
        this.f52909b = r3.getRawY();
        return super.onInterceptTouchEvent(r3);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r6, int r7, int r8, int r9, int r10) {
        int r3 = 0;
    L18:
    L12:
        e = move-exception;
        q0.b("MBRelativeLayouts", e.getMessage());
    L16:
        super.onLayout(r6, r7, r8, r9, r10);
        return;
    L4:
        if (r3 >= getChildCount()) goto L16;
        View r4 = getChildAt(r3);     // Catch: Exception -> L12
        RelativeLayout.LayoutParams r5 = (RelativeLayout.LayoutParams) r4.getLayoutParams();     // Catch: Exception -> L12
        if ((r4 instanceof MBLinearLayout) == false) goto L14;
        MBLinearLayout r11 = (MBLinearLayout) r4;     // Catch: Exception -> L12
        int r12 = 0;
    L9:
        if (r12 >= r11.getChildCount()) goto L14;
        LinearLayout.LayoutParams r13 = (LinearLayout.LayoutParams) r11.getChildAt(r12).getLayoutParams();     // Catch: Exception -> L12
        r12 = r12 + 1;
    L14:
        r3 = r3 + 1;
        goto L18
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public void setDynamicReport(String r3, CampaignEx r4) {
        this.f52911d = com.mbridge.msdk.dycreator.utils.c.a(r3);
        if (r4 == null) goto L6;
        this.f52912e = r4.getCampaignUnitId();
        return;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public RelativeLayout.LayoutParams generateLayoutParams(AttributeSet r13) {
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(0, 0);
        HashMap r4 = b.a().b();
        int r5 = r13.getAttributeCount();
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L87;
        c r7 = (c) r4.get(r13.getAttributeName(r6));
        if (r7 == null) goto L86;
        switch(AnonymousClass1.f52913a[r7.ordinal()]) {
            case 1: goto L76;
            case 2: goto L66;
            case 3: goto L64;
            case 4: goto L61;
            case 5: goto L58;
            case 6: goto L55;
            case 7: goto L51;
            case 8: goto L48;
            case 9: goto L45;
            case 10: goto L42;
            case 11: goto L39;
            case 12: goto L38;
            case 13: goto L37;
            case 14: goto L36;
            case 15: goto L35;
            case 16: goto L34;
            case 17: goto L32;
            case 18: goto L29;
            case 19: goto L25;
            case 20: goto L22;
            case 21: goto L19;
            case 22: goto L16;
            case 23: goto L14;
            case 24: goto L11;
            default: goto L86;
        };
    L16:
        String r8 = r13.getAttributeValue(r6);
        if (r8.startsWith("@+id") == false) goto L86;
        r3.addRule(8, r8.substring(5).hashCode());
        goto L86
    L19:
        String r9 = r13.getAttributeValue(r6);
        if (r9.startsWith("@+id") == false) goto L86;
        r3.addRule(7, r9.substring(5).hashCode());
        goto L86
    L22:
        String r10 = r13.getAttributeValue(r6);
        if (r10.startsWith("@+id") == false) goto L86;
        r3.addRule(5, r10.substring(5).hashCode());
        goto L86
    L25:
        String r11 = r13.getAttributeValue(r6);
        if (r11.startsWith("@+id") == false) goto L86;
        r3.addRule(6, r11.substring(5).hashCode());
        goto L86
    L34:
        r3.bottomMargin = b.a().a(r13.getAttributeValue(r6));
        goto L86
    L35:
        r3.topMargin = b.a().a(r13.getAttributeValue(r6));
        goto L86
    L36:
        r3.rightMargin = b.a().a(r13.getAttributeValue(r6));
        goto L86
    L37:
        r3.leftMargin = b.a().a(r13.getAttributeValue(r6));
        goto L86
    L38:
        int r12 = b.a().a(r13.getAttributeValue(r6));
        r3.setMargins(r12, r12, r12, r12);
        goto L86
    L39:
        String r14 = r13.getAttributeValue(r6);
        if (r14.startsWith("@+id") == false) goto L86;
        r3.addRule(17, r14.substring(5).hashCode());
        goto L86
    L42:
        String r15 = r13.getAttributeValue(r6);
        if (r15.startsWith("@+id") == false) goto L86;
        r3.addRule(1, r15.substring(5).hashCode());
        goto L86
    L45:
        String r16 = r13.getAttributeValue(r6);
        if (r16.startsWith("@+id") == false) goto L86;
        r3.addRule(0, r16.substring(5).hashCode());
        goto L86
    L48:
        String r17 = r13.getAttributeValue(r6);
        if (r17.startsWith("@+id") == false) goto L86;
        r3.addRule(2, r17.substring(5).hashCode());
        goto L86
    L51:
        String r18 = r13.getAttributeValue(r6);
        if (r18.startsWith("@+id") == false) goto L86;
        r3.addRule(3, r18.substring(5).hashCode());
        goto L86
    L66:
        String r19 = r13.getAttributeValue(r6);
        if (r19.startsWith("fill") == false) goto L69;
    L75:
        r3.height = -1;
        goto L86
    L69:
        if (r19.startsWith("match") == true) goto L75;
        if (r19.startsWith("wrap") == false) goto L74;
        r3.height = -2;
        goto L86
    L74:
        r3.height = b.a().a(r19);
        goto L86
    L76:
        String r20 = r13.getAttributeValue(r6);
        if (r20.startsWith("fill") == false) goto L79;
    L85:
        r3.width = -1;
        goto L86
    L79:
        if (r20.startsWith("match") == true) goto L85;
        if (r20.startsWith("w") == false) goto L84;
        r3.width = -2;
        goto L86
    L84:
        r3.width = b.a().a(r20);
        goto L86
    L11:
        if (r13.getAttributeBooleanValue(r6, false) == false) goto L86;
        r3.addRule(21, -1);
        goto L86
    L14:
        if (r13.getAttributeBooleanValue(r6, false) == false) goto L86;
        r3.addRule(13, -1);
        goto L86
    L29:
        if (r13.getAttributeBooleanValue(r6, false) == false) goto L86;
        r3.addRule(9, -1);
        goto L86
    L32:
        if (r13.getAttributeBooleanValue(r6, false) == false) goto L86;
        r3.addRule(11, -1);
        goto L86
    L55:
        if (r13.getAttributeBooleanValue(r6, false) == false) goto L86;
        r3.addRule(15, -1);
        goto L86
    L58:
        if (r13.getAttributeBooleanValue(r6, false) == false) goto L86;
        r3.addRule(10, -1);
        goto L86
    L61:
        if (r13.getAttributeBooleanValue(r6, false) == false) goto L86;
        r3.addRule(12, -1);
        goto L86
    L64:
        if (r13.getAttributeBooleanValue(r6, false) == false) goto L86;
        r3.addRule(14, -1);
    L86:
        r6 = r6 + 1;
        goto L3
    L87:
        return r3;
    }

    public MBRelativeLayout(Context r3, AttributeSet r4) {
        super(r3);
        this.f52912e = "";
        this.f52910c = com.mbridge.msdk.dycreator.utils.c.a(r3, r4);     // Catch: Exception -> L5
        a.a(this, r4);     // Catch: Exception -> L5
        setLayoutParams(generateLayoutParams(r4));     // Catch: Exception -> L5
        com.mbridge.msdk.dycreator.utils.c.a(this.f52910c, this);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        q0.b("MBRelativeLayouts", e.getMessage());
    }

    public MBRelativeLayout(Context r3) {
        super(r3);
        this.f52912e = "";
    }
}
