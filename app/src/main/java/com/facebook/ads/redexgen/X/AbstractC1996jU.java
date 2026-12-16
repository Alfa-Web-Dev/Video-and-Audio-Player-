package com.facebook.ads.redexgen.X;

import java.lang.reflect.Proxy;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1996jU {
    public static <T> T A00(T impl, Class<T> clazz) {
        ClassLoader r3 = impl.getClass().getClassLoader();
        return clazz.cast(Proxy.newProxyInstance(r3, new Class[]{clazz}, new C1995jT(impl, r3)));
    }
}
