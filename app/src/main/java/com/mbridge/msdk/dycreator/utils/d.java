package com.mbridge.msdk.dycreator.utils;

import android.text.TextUtils;
import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(View r3, com.mbridge.msdk.dycreator.viewdata.base.a r4) {
        if (r3 != 0) goto L28;
    L27:
        return true;
    L28:
    L25:
        e = move-exception;
        e.printStackTrace();
        goto L27
    L5:
        if ((r3 instanceof InterBase) == false) goto L27;
        if (r4 == null) goto L27;
        String r5 = ((InterBase) r3).getActionDes();     // Catch: Exception -> L25
        if (TextUtils.isEmpty(r5) == true) goto L27;
        String[] r6 = r5.split("\\|");     // Catch: Exception -> L25
        if (r6 == null) goto L27;
        if (r6.length < 2) goto L27;
        if (TextUtils.isEmpty(r6[0]) == true) goto L27;
        if (r6[0].startsWith("click") == false) goto L27;
        if (TextUtils.isEmpty(r6[1]) == true) goto L27;
        if (r6[1].equals("alecfc") == false) goto L27;
        if (r4.getEffectData() == null) goto L27;
        return r4.getEffectData().isClickScreen();
    }

    public static void a(String r3, View r4, boolean r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        if ((r4 instanceof InterBase) == true) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r3) == true) goto L29;
        String[] r6 = r3.split("\\|");     // Catch: Exception -> L22
        if (r6 != null) goto L10;
        return;
    L10:
        if (r6.length >= 2) goto L12;
        return;
    L12:
        if (TextUtils.isEmpty(r6[0]) == false) goto L14;
        return;
    L14:
        if (r6[0].startsWith("visible") == true) goto L16;
        return;
    L16:
        if (TextUtils.isEmpty(r6[1]) == false) goto L18;
        return;
    L18:
        if (r6[1].equals("parent") == false) goto L35;
        if (r5 == false) goto L36;
        r4.setVisibility(8);     // Catch: Exception -> L22
        return;
    L36:
        return;
    L35:
        return;
    L22:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    public static Object a(Object r3, String r4) {
        Method r5 = r3.getClass().getMethod(r4, null);     // Catch: Exception -> L7 NoSuchMethodException -> L9
        if (r5 != null) goto L20;
    L17:
        return null;
    L20:
        return r5.invoke(r3, null);
    L11:
        if ((r3 instanceof com.mbridge.msdk.dycreator.viewdata.base.a) == false) goto L13;
        r5 = ((com.mbridge.msdk.dycreator.viewdata.base.a) r3).getBindData().getClass().getMethod(r4, null);     // Catch: Exception -> L7
    L13:
        if (r5 == null) goto L17;
        return r5.invoke(((com.mbridge.msdk.dycreator.viewdata.base.a) r3).getBindData(), null);
    L7:
        e = move-exception;
        e.printStackTrace();
    L9:
        r5 = null;
        goto L11
    }

    public static String a(boolean r3, int r4, String r5, String r6) {
        if (TextUtils.isEmpty(r5) == false) goto L6;
        r5 = "";
    L6:
        if (TextUtils.isEmpty(r6) == true) goto L15;
        if (r6.contains("zh") == false) goto L15;
        if (r3 == false) goto L13;
        return r5 + r4 + CmcdData.STREAMING_FORMAT_SS;
    L13:
        return r4 + "s " + r5;
    L15:
        return r5 + " " + r4 + CmcdData.STREAMING_FORMAT_SS;
    }
}
