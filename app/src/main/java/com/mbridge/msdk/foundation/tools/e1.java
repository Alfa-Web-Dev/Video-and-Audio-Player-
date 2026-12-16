package com.mbridge.msdk.foundation.tools;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes5.dex */
public class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f54156a = false;

    static {
    }

    private static int a(View r3, ViewGroup r4) {
        int r5 = 0;
    L4:
        if (r5 >= r4.getChildCount()) goto L9;
        if (r4.getChildAt(r5) == r3) goto L7;
        r5 = r5 + 1;
        goto L4
    L7:
        return r5;
    L9:
        return -1;
    }

    private static boolean a(View r4, View r5, float r6) {
        Rect r3 = new Rect();
        r4.getGlobalVisibleRect(r3);
        Rect r7 = new Rect();
        r5.getGlobalVisibleRect(r7);
        Rect r8 = new Rect();
        if (r8.setIntersect(r3, r7) == false) goto L22;
        int r9 = r8.width() * r8.height();
        int r10 = r3.width() * r3.height();
        int r11 = r4.getMeasuredWidth() * r4.getMeasuredHeight();
        if (r6 != 0.0f) goto L11;
        if (r10 < r11) goto L10;
        if (r9 >= r11) goto L10;
        return false;
    L10:
        return true;
    L11:
        float r12 = r11 * r6;
        float r13 = r9;
        if (r13 < r12) goto L14;
        return true;
    L14:
        int r14 = r10 - r9;
        if ((r9 + r14) < r11) goto L20;
        if (r13 <= r12) goto L18;
        return true;
    L18:
        return false;
    L20:
        if (r14 > r12) goto L22;
        return true;
    L22:
        return false;
    }

    private static boolean a(View r5, ViewGroup r6, float r7) {
        int r3 = 0;
    L4:
        if (r3 >= r6.getChildCount()) goto L26;
        q0.b("ViewUtils", "View Judge : Start Loop");
        View r4 = r6.getChildAt(r3);
        if (r4.getVisibility() != 0) goto L24;
        if (a(r5, r4, r7) == false) goto L24;
        if ((r4 instanceof WebView) == false) goto L16;
        if (r4.getVisibility() != 0) goto L16;
        q0.b("ViewUtils", "View Judge : View Covered by WebView.");
        f54156a = true;
    L16:
        if (a(r4) == false) goto L19;
        q0.b("ViewUtils", "View Judge : View Covered and Cover ViewGroup is not transparent.");
        f54156a = true;
    L19:
        if (f54156a == true) goto L26;
        if ((r4 instanceof ViewGroup) == false) goto L24;
        a(r5, (ViewGroup) r4, r7);
    L24:
        r3 = r3 + 1;
    L26:
        return f54156a;
    }

    public static boolean a(View r10, int r11) {
        if (r10 != null) goto L6;
        return true;
    L6:
        if (r10.getVisibility() == 0) goto L9;
        q0.b("ViewUtils", "View Judge : View's not visible.");
        return true;
    L9:
        float r3 = 0.5f;
        if (r10.getAlpha() >= 0.5f) goto L14;
        q0.b("ViewUtils", "View Judge : View's alpha must set up 50%.");
        return true;
    L14:
        if (r10.getParent() != null) goto L18;
        q0.b("ViewUtils", "View Judge : view has no parent");
        return true;
    L18:
        if (r10.getParent() != null) goto L20;
    L25:
        Rect r4 = new Rect();
        boolean r5 = r10.getGlobalVisibleRect(r4);
        if (r11 != 1) goto L29;
        r3 = 0.0f;
    L29:
        if (((r4.bottom - r4.top) * (r4.right - r4.left)) <= ((r10.getMeasuredHeight() * r10.getMeasuredWidth()) * r3)) goto L31;
        boolean r12 = true;
    L32:
        if (r5 == false) goto L35;
        if (r12 == false) goto L35;
        boolean r6 = true;
    L36:
        q0.b("ViewUtils", "View Judge : partVisible is " + r5 + " halfPercentVisible is " + r12);
        StringBuilder r13 = new StringBuilder();
        r13.append("View Judge : totalViewVisible is ");
        r13.append(r6);
        q0.b("ViewUtils", r13.toString());
        if (r6 == true) goto L39;
        return true;
    L39:
        View r14 = r10;
    L41:
        if ((r14.getParent() instanceof ViewGroup) == false) goto L63;
        ViewGroup r7 = (ViewGroup) r14.getParent();
        int r15 = a(r14, r7);
        int r8 = r15 + 1;
    L44:
        if (r8 >= r7.getChildCount()) goto L62;
        View r9 = r7.getChildAt(r8);
        if (r9.getVisibility() != 0) goto L61;
        boolean r16 = a(r10, r9, r3);
        q0.b("ViewUtils", "View Judge : " + r15 + "  intersects " + r16 + " currentParent " + r7 + "currentView " + r9);
        if (r16 == false) goto L61;
        if ((r9 instanceof ViewGroup) == false) goto L58;
        ViewGroup r17 = (ViewGroup) r9;
        if (r17.getChildCount() <= 0) goto L58;
        q0.b("ViewUtils", "View Judge : Covered by ViewGroup.");
        boolean r18 = a(r10, r17, r3);
        f54156a = false;
        if (r18 == false) goto L61;
        return true;
    L58:
        if (a(r9) == false) goto L61;
        q0.b("ViewUtils", "View Judge : View Covered and Cover View is not transparent.");
        return true;
    L61:
        r8 = r8 + 1;
        goto L44
    L62:
        r14 = r7;
        goto L41
    L63:
        q0.b("ViewUtils", "View Judge : Well done, View is not covered.");
        return false;
    L35:
        r6 = false;
        goto L36
    L31:
        r12 = false;
        goto L32
    L20:
        if ((r10.getParent() instanceof ViewGroup) == false) goto L25;
        if (((ViewGroup) r10.getParent()).getVisibility() == 0) goto L25;
        q0.b("ViewUtils", "View Judge : View's container is not visible.");
        return true;
    }

    public static boolean a(View r4) {
        if (r4 != null) goto L6;
        return true;
    L6:
        if ((r4.getTag() instanceof String) == false) goto L11;
        if ("mb_wm".equals(r4.getTag()) == false) goto L11;
        return false;
    L11:
        if (r4.getAlpha() > 0.5f) goto L14;
        return false;
    L14:
        if (r4.getBackground() != null) goto L16;
        return true;
    L16:
        if (r4.getBackground().getAlpha() <= 127) goto L18;
        return true;
    L18:
        return false;
    }
}
