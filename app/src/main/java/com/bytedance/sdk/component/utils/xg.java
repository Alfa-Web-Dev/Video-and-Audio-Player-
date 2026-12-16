package com.bytedance.sdk.component.utils;

import android.content.Context;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class xg {
    private static final HashMap<Class<?>, Class<?>> lej = null;
    private static Map<String, Method> nf;
    public static final Class<?>[] qam = null;

    static {
        nf = new HashMap();
        HashMap<Class<?>, Class<?>> r3 = new HashMap();
        lej = r3;
        r3.put(Boolean.TYPE, Boolean.class);
        r3.put(Byte.TYPE, Byte.class);
        r3.put(Character.TYPE, Character.class);
        r3.put(Short.TYPE, Short.class);
        r3.put(Integer.TYPE, Integer.class);
        r3.put(Long.TYPE, Long.class);
        r3.put(Double.TYPE, Double.class);
        r3.put(Float.TYPE, Float.class);
        r3.put(Void.TYPE, Void.class);
        qam = new Class[0];
    }

    public static int qam(Context r3, float r4) {
        return (int) ((r4 * r3.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int qam(Context r3) {
        return r3.getResources().getDisplayMetrics().widthPixels;
    }
}
