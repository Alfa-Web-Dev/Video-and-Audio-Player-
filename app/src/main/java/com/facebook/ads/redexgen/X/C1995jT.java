package com.facebook.ads.redexgen.X;

import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1995jT<T> implements InvocationHandler {
    public static byte[] A02;
    public static String[] A03;
    public ClassLoader A00;
    public T A01;

    public static String A02(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A03[2].length() != 16) goto L6;
        String[] r9 = A03;
        r9[6] = "7LVLxstLm7VGVuwpoPddR";
        r9[5] = "O4Ajby3FQpCfAUdim7NmB";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 40);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A03() {
        A02 = new byte[]{-20, -5, -12};
    }

    static {
        A03 = new String[]{"HJBbstbFgkhP2Es2YC6tj0WPrL", "4IOUVAMDExjQBHSpAfoXSYCtPyIaCI88", "z5PEOWpVsYBM96D6", "SPmK69spxohqfCa0SsQ", "2TZuMIK", "01EkjjI8QhZqdiHuXsMGI", "efeA7FnPjHODjVcAjRmk7", "pSZyNCg"};
        A03();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.jT != com.facebook.ads.internal.apiimp.AdApiProxy$ProxyInvocationHandler<T> */
    public C1995jT(T impl, ClassLoader r3) {
        this.A01 = impl;
        this.A00 = r3;
    }

    public static Object A00(ClassLoader r5, Method r6) {
        Class<?> r3 = r6.getReturnType();
        Object result = Void.TYPE;
        if (r3.equals(result) == false) goto L7;
        return null;
    L7:
        if (r3.isPrimitive() == false) goto L10;
        Object result2 = Array.newInstance(r6.getReturnType(), 1);
        return Array.get(result2, 0);
    L10:
        if (r3.equals(String.class) == false) goto L13;
        return A02(0, 0, 23);
    L13:
        if (r3.isInterface() == true) goto L18;
        return null;
    L18:
        return Proxy.newProxyInstance(r5, new Class[]{r3}, new C1994jS(r5));
    }

    public static /* synthetic */ Object A01(ClassLoader r3, Method r4) {
        return A00(r3, r4);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.jT != com.facebook.ads.internal.apiimp.AdApiProxy$ProxyInvocationHandler<T> */
    public final T A04() {
        return this.A01;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.jT != com.facebook.ads.internal.apiimp.AdApiProxy$ProxyInvocationHandler<T> */
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object r8, Method r9, Object[] r10) {
        return r9.invoke(this.A01, r10);
    L3:
        t = move-exception;
        if ((t instanceof InvocationTargetException) == false) goto L8;
        Throwable r3 = ((InvocationTargetException) t).getTargetException();
        if ((r3 instanceof C1790g6) == false) goto L8;
        throw new IllegalStateException(r3.getMessage());
    L8:
        Object r6 = A00(this.A00, r9);
        C0951Hb r4 = AbstractC2096l9.A00();
        if (r4 == null) goto L17;
        InterfaceC2127le r5 = r4.A08();
        int r7 = AbstractC2128lf.A0O;
        C2129lg r11 = new C2129lg(t);
        r5.ABz(A02(0, 3, 99), r7, r11);
        return r6;
    L17:
        return r6;
    }
}
