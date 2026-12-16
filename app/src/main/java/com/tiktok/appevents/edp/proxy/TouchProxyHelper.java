package com.tiktok.appevents.edp.proxy;

import android.view.View;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class TouchProxyHelper {
    public TouchProxyHelper() {
    }

    public static void proxy(WeakReference<View> r3, ITouchListener r4) {
        if (r4 == null) goto L17;
        View r5 = r3.get();     // Catch: Throwable -> L12
        if (r5 == null) goto L15;
        Method r6 = View.class.getDeclaredMethod("getListenerInfo", null);     // Catch: Throwable -> L12
        r6.setAccessible(true);     // Catch: Throwable -> L12
        Object r7 = r6.invoke(r5, null);     // Catch: Throwable -> L12
        Field r8 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnTouchListener");     // Catch: Throwable -> L12
        r8.setAccessible(true);     // Catch: Throwable -> L12
        View.OnTouchListener r9 = (View.OnTouchListener) r8.get(r7);     // Catch: Throwable -> L12
        if ((r9 instanceof ProxyOnTouchListener) == true) goto L16;
        r8.set(r7, new ProxyOnTouchListener(r4, r9));     // Catch: Throwable -> L12
        return;
    L16:
        return;
    L15:
        return;
    L18:
        return;
    }
}
