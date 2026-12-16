package com.google.common.reflect;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
public abstract class AbstractInvocationHandler implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object[] f37906a = null;

    static {
        f37906a = new Object[0];
    }

    private static boolean b(Object r3, Class r4) {
        if (r4.isInstance(r3) == false) goto L5;
        return true;
    L5:
        if (Proxy.isProxyClass(r3.getClass()) == true) goto L7;
        return false;
    L7:
        if (Arrays.equals(r3.getClass().getInterfaces(), r4.getInterfaces()) == true) goto L14;
        return false;
    L14:
        return true;
    }

    protected abstract Object a(Object r3, Method r4, Object[] r5);

    public boolean equals(Object r3) {
        return super.equals(r3);
    }

    public int hashCode() {
        return super.hashCode();
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object r5, Method r6, Object[] r7) {
        if (r7 != null) goto L5;
        r7 = f37906a;
    L5:
        if (r7.length == 0) goto L7;
    L10:
        boolean r3 = true;
        if (r7.length != 1) goto L32;
        if (r6.getName().equals("equals") == false) goto L32;
        if (r6.getParameterTypes()[0] != Object.class) goto L32;
        Object r8 = r7[0];
        if (r8 == null) goto L19;
        if (r5 != r8) goto L24;
        return Boolean.TRUE;
    L24:
        if (b(r8, r5.getClass()) == true) goto L26;
    L28:
        r3 = false;
    L30:
        return Boolean.valueOf(r3);
    L26:
        if (equals(Proxy.getInvocationHandler(r8)) == false) goto L28;
    L19:
        return Boolean.FALSE;
    L32:
        if (r7.length != 0) goto L38;
        if (r6.getName().equals(InAppPurchaseConstants.METHOD_TO_STRING) == false) goto L38;
        return toString();
    L38:
        return a(r5, r6, r7);
    L7:
        if (r6.getName().equals("hashCode") == false) goto L10;
        return Integer.valueOf(hashCode());
    }

    public String toString() {
        return super.toString();
    }
}
