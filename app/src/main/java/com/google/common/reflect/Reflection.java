package com.google.common.reflect;

import com.google.common.base.Preconditions;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
public final class Reflection {
    public static Object a(Class r3, InvocationHandler r4) {
        Preconditions.t(r4);
        Preconditions.l(r3.isInterface(), "%s is not an interface", r3);
        return r3.cast(Proxy.newProxyInstance(r3.getClassLoader(), new Class[]{r3}, r4));
    }
}
