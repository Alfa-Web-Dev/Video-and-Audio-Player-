package com.mbridge.msdk.config.component.common.express.operator;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.parts.c f51906a;

    public p(com.mbridge.msdk.config.component.common.express.operator.parts.c r3) {
        this.f51906a = r3;
    }

    public com.mbridge.msdk.config.component.common.express.operator.parts.a a(String r12, Object r13, List<Object> r14) {
        if (TextUtils.isEmpty(r12) == true) goto L76;
        if (r14 == null) goto L76;
        if (r14.isEmpty() == true) goto L76;
        if (r12.equals(com.mbridge.msdk.config.component.common.util.c.b("879")) == false) goto L74;
        Object r3 = "";
        if (r14.get(0) == null) goto L13;
        String r15 = r14.get(0).toString();
    L15:
        if (r14.size() < 2) goto L29;
        Object r4 = r14.get(1);
        if ((r4 instanceof Integer) == false) goto L19;
        int r5 = ((Integer) r4).intValue();
    L24:
        if (r14.size() != 3) goto L28;
        Object r16 = r14.get(2);
        if ((r16 instanceof String) == false) goto L28;
        String r17 = String.valueOf(r16);
    L31:
        if (TextUtils.isEmpty(r15) == false) goto L35;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L35:
        if (r5 != 1) goto L55;
        SharedPreferences r6 = PreferenceManager.getDefaultSharedPreferences(com.mbridge.msdk.foundation.controller.c.n().d());     // Catch: Exception -> L77
        switch(r17.hashCode()) {
            case -1838656495: goto L51;
            case 72655: goto L49;
            case 2342524: goto L46;
            case 66988604: goto L43;
            case 782694408: goto L40;
            default: goto L52;
        };     // Catch: Exception -> L77
    L51:
        r17.equals("STRING");     // Catch: Exception -> L77
    L52:
        r3 = r6.getString(r15, "");     // Catch: Exception -> L77
        goto L72
    L40:
        if (r17.equals("BOOLEAN") == false) goto L52;
        r3 = Boolean.valueOf(r6.getBoolean(r15, false));     // Catch: Exception -> L77
        goto L72
    L43:
        if (r17.equals("FLOAT") == false) goto L52;
        r3 = Float.valueOf(r6.getFloat(r15, 0.0f));     // Catch: Exception -> L77
        goto L72
    L46:
        if (r17.equals("LONG") == false) goto L52;
        r3 = Long.valueOf(r6.getLong(r15, 0));     // Catch: Exception -> L77
        goto L72
    L49:
        if (r17.equals("INT") == false) goto L52;
        r3 = Integer.valueOf(r6.getInt(r15, 0));     // Catch: Exception -> L77
    L72:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r3);
    L55:
        switch(r17.hashCode()) {
            case -1838656495: goto L69;
            case 72655: goto L67;
            case 2342524: goto L64;
            case 66988604: goto L61;
            case 782694408: goto L58;
            default: goto L70;
        };
    L69:
        r17.equals("STRING");
    L70:
        r3 = com.mbridge.msdk.config.component.common.util.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(r15, "");
        goto L72
    L58:
        if (r17.equals("BOOLEAN") == false) goto L70;
        r3 = Boolean.valueOf(com.mbridge.msdk.config.component.common.util.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(r15, false));
        goto L72
    L61:
        if (r17.equals("FLOAT") == false) goto L70;
        r3 = Float.valueOf(com.mbridge.msdk.config.component.common.util.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(r15, 0.0f));
        goto L72
    L64:
        if (r17.equals("LONG") == false) goto L70;
        r3 = Long.valueOf(com.mbridge.msdk.config.component.common.util.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(r15, 0));
        goto L72
    L67:
        if (r17.equals("INT") == false) goto L70;
        r3 = Integer.valueOf(com.mbridge.msdk.config.component.common.util.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).a(r15, 0));
    L28:
        r17 = "STRING";
        goto L31
    L19:
        if (r4 != null) goto L80;
    L22:
        r5 = 1;
        goto L24
    L80:
        r5 = Integer.parseInt(r4.toString());     // Catch: NumberFormatException -> L78
    L29:
        r17 = "STRING";
        r5 = 1;
        goto L31
    L13:
        r15 = "";
        goto L15
    L74:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    L76:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    }
}
