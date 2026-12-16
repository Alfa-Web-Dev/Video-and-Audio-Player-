package com.mbridge.msdk.config.dynamic.utils;

import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.mbridge.msdk.config.dynamic.baseview.cusview.XMLView;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    public static XMLView a(View r4) {
        XMLView r3 = null;
        ViewParent r5 = r4.getParent();     // Catch: Exception -> L17
    L4:
        if (r5 == null) goto L21;
        if ((r5 instanceof View) == false) goto L19;
        View r6 = (View) r5;     // Catch: Exception -> L17
        if ((r6 instanceof XMLView) == false) goto L19;
        XMLView r7 = (XMLView) r6;     // Catch: Exception -> L17
    L14:
        e = e;
        r3 = r7;
    L22:
        e.printStackTrace();
        return r3;
    L11:
        if ((r4.getTag() instanceof String) == false) goto L16;
        r7.getRenderMap().put(r4.getTag().toString(), r4);     // Catch: Exception -> L14
        return r7;
    L16:
        return r7;
    L19:
        r5 = r5.getParent();     // Catch: Exception -> L17
        goto L4
    L21:
        return null;
    L17:
        e = e;
        goto L22
    }

    public static XMLView a(ViewGroup r4, String r5) {
        XMLView r3 = null;
        if (r4 != null) goto L21;
    L20:
        return r3;
    L21:
    L15:
        e = move-exception;
        q0.b("ComponentUtil", e.getMessage());
        goto L20
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L20;
        int r6 = 0;
    L8:
        if (r6 >= r4.getChildCount()) goto L18;
        View r7 = r4.getChildAt(r6);     // Catch: Exception -> L15
        if ((r7 instanceof XMLView) == false) goto L17;
        if (r5.equals(((XMLView) r7).getSelfTag()) == false) goto L17;
        r3 = (XMLView) r7;     // Catch: Exception -> L15
    L17:
        r6 = r6 + 1;
        goto L8
    L18:
        return r3;
    }

    public static <T extends View> T a(ViewGroup r5, Class<T> r6) {
        T r3 = null;
        if (r5 != null) goto L27;
    L26:
        return null;
    L27:
    L13:
        e = move-exception;
        q0.b("ComponentUtil", e.getMessage(), e);
        goto L26
    L5:
        if (r5.getChildCount() <= 0) goto L26;
        int r4 = 0;
        int r7 = 0;
    L8:
        if (r7 >= r5.getChildCount()) goto L17;
        View r8 = r5.getChildAt(r7);     // Catch: Exception -> L13
        if (r6.isInstance(r8) == true) goto L12;
        r7 = r7 + 1;     // Catch: Exception -> L13
        goto L8
    L12:
        return r6.cast(r8);
    L17:
        if (r4 >= r5.getChildCount()) goto L24;
        View r9 = r5.getChildAt(r4);     // Catch: Exception -> L13
        if ((r9 instanceof ViewGroup) == false) goto L23;
        r3 = (T) a((ViewGroup) r9, r6);
        if (r3 == null) goto L23;
        return r3;
    L23:
        r4 = r4 + 1;
        goto L17
    L24:
        return r3;
    }

    public static Map<String, Object> a(ViewGroup r3) {
        HashMap r4 = new HashMap();
        a(r3, r4);
        return r4;
    }

    private static void a(ViewGroup r6, Map<String, Object> r7) {
        if (r6 == null) goto L34;
        if (r7 == null) goto L35;
        int r3 = 0;
    L29:
        if (r3 >= r6.getChildCount()) goto L36;
        KeyEvent.Callback r4 = r6.getChildAt(r3);     // Catch: Exception -> L19
        if ((r4 instanceof com.mbridge.msdk.config.dynamic.baseview.inter.b) == false) goto L22;
        Map<String, Object> r5 = ((com.mbridge.msdk.config.dynamic.baseview.inter.b) r4).getOutData();     // Catch: Exception -> L17
        if (r5 == null) goto L22;
        if (r5.isEmpty() == true) goto L22;
        r7.putAll(r5);     // Catch: Exception -> L17
    L17:
        e = move-exception;
        q0.b("ComponentUtil", "Error getting out data from child view: " + e.getMessage());     // Catch: Exception -> L19
    L22:
        if ((r4 instanceof ViewGroup) == false) goto L24;
        a((ViewGroup) r4, r7);     // Catch: Exception -> L19
    L24:
        r3 = r3 + 1;
        goto L29
    L36:
        return;
    L19:
        e = move-exception;
        q0.b("ComponentUtil", "Error collecting out data from view group: " + e.getMessage());
        return;
    L35:
        return;
    }

    public static Object a(String r5, String r6, View r7, com.mbridge.msdk.config.dynamic.binddata.wrapper.a r8) {
        if (TextUtils.isEmpty(r6) == false) goto L5;
        return r6;
    L5:
        Context r3 = com.mbridge.msdk.foundation.controller.c.n().d();
        if (r6.startsWith("$") == false) goto L10;
        com.mbridge.msdk.config.dynamic.binddata.a.a(r5, r6, r7, r8);
        return com.mbridge.msdk.config.component.common.express.c.a(r6, r8);
    L10:
        if (r6.startsWith("@+id/") == false) goto L14;
        return Integer.valueOf(r6.substring(5).hashCode());
    L14:
        if (r6.startsWith("#") == false) goto L18;
        return Integer.valueOf(com.mbridge.msdk.config.dynamic.c.a().e(r6));
    L18:
        if (r6.startsWith("@color/") == false) goto L22;
        return Integer.valueOf(com.mbridge.msdk.config.dynamic.c.a().b(r6));
    L22:
        if (r6.startsWith("@drawable/") == false) goto L30;
        return Integer.valueOf(r3.getResources().getIdentifier(r6.substring(10), "drawable", r3.getPackageName()));
    L26:
        e = move-exception;
        q0.b("ComponentUtil", e.getMessage());
        return 0;
    L30:
        if (r6.startsWith("@dimen/") == false) goto L43;
        int r9 = r3.getResources().getIdentifier(r6.substring(7), "dimen", r3.getPackageName());     // Catch: Exception -> L36
        if (r9 != 0) goto L35;
        q0.b("ComponentUtil", "Invalid dimen resource: " + r6);     // Catch: Exception -> L36
        return 0;
    L35:
        return Integer.valueOf(r3.getResources().getDimensionPixelSize(r9));
    L36:
        e = move-exception;
        q0.b("ComponentUtil", "Error getting dimen resource: " + r6 + ", " + e.getMessage());
        return 0;
    L43:
        if (r6.endsWith("dp") == false) goto L50;
        return Integer.valueOf(com.mbridge.msdk.dycreator.utils.e.a(r3, Integer.parseInt(r6.substring(0, r6.length() - 2))));
    L46:
        e = move-exception;
        q0.b("ComponentUtil", "Error parsing dp value: " + r6 + ", " + e.getMessage());
        return 0;
    L50:
        if (r6.endsWith("dip") == false) goto L57;
        return Integer.valueOf(com.mbridge.msdk.dycreator.utils.e.a(r3, Integer.parseInt(r6.substring(0, r6.length() - 3))));
    L53:
        e = move-exception;
        q0.b("ComponentUtil", "Error parsing dp value: " + r6 + ", " + e.getMessage());
        return 0;
    L57:
        if (r6.endsWith("sp") == false) goto L64;
        return Integer.valueOf(com.mbridge.msdk.dycreator.utils.e.b(r3, Integer.parseInt(r6.substring(0, r6.length() - 2))));
    L60:
        e = move-exception;
        q0.b("ComponentUtil", "Error parsing sp value: " + r6 + ", " + e.getMessage());
        return 0;
    L64:
        if (r6.endsWith("px") == false) goto L71;
        return Integer.valueOf(Math.round(Float.parseFloat(r6.substring(0, r6.length() - 2))));
    L67:
        e = move-exception;
        q0.b("ComponentUtil", "Error parsing px value: " + r6 + ", " + e.getMessage());
        return 0;
    L71:
        if (r6.endsWith("pt") == false) goto L78;
        return Integer.valueOf(com.mbridge.msdk.dycreator.utils.e.d(r3, Float.parseFloat(r6.substring(0, r6.length() - 2))));
    L74:
        e = move-exception;
        q0.b("ComponentUtil", "Error parsing pt value: " + r6 + ", " + e.getMessage());
        return 0;
    L78:
        if (r6.endsWith("mm") == false) goto L85;
        return Integer.valueOf(com.mbridge.msdk.dycreator.utils.e.c(r3, Float.parseFloat(r6.substring(0, r6.length() - 2))));
    L81:
        e = move-exception;
        q0.b("ComponentUtil", "Error parsing mm value: " + r6 + ", " + e.getMessage());
        return 0;
    L85:
        if (r6.endsWith("in") == false) goto L92;
        return Integer.valueOf(com.mbridge.msdk.dycreator.utils.e.b(r3, Float.parseFloat(r6.substring(0, r6.length() - 2))));
    L88:
        e = move-exception;
        q0.b("ComponentUtil", "Error parsing in value: " + r6 + ", " + e.getMessage());
        return 0;
    L92:
        if (r6.startsWith("@string/") == true) goto L105;
    L97:
        return r6;
    L105:
        return r3.getString(r3.getResources().getIdentifier(r6.substring(8), TypedValues.Custom.S_STRING, r3.getPackageName()));
    L96:
        q0.b("ComponentUtil", "Invalid string resource: " + r6);
        goto L97
    }
}
