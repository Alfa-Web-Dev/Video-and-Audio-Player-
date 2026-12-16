package com.mbridge.msdk.mbsignalcommon.mapping;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.q0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    public static class a<C> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected Class<C> f54935a;

        public a(Class<C> r3) {
            this.f54935a = r3;
        }

        public C0283b a(String r4, Class<?>... r5) throws com.mbridge.msdk.mbsignalcommon.mapping.a {
            return new C0283b(this.f54935a, r4, r5, 0);
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.mapping.b$b, reason: collision with other inner class name */
    public static class C0283b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Method f54936a;

        C0283b(Class<?> r5, String r6, Class<?>[] r7, int r8) throws com.mbridge.msdk.mbsignalcommon.mapping.a {
            Method r3 = null;
            if (r5 != null) goto L7;
            this.f54936a = null;
            return;
        L7:
            if (r5 == Object.class) goto L28;
            if (r5 == null) goto L28;
            r3 = r5.getDeclaredMethod(r6, r7);     // Catch: Throwable -> L11 Exception -> L13 SecurityException -> L15 NoSuchMethodException -> L21
        L21:
            e = move-exception;
            if (MBridgeConstans.DEBUG == false) goto L27;
            if (r5.getSuperclass() != Object.class) goto L27;
            e.printStackTrace();     // Catch: Throwable -> L11 Exception -> L13
        L27:
            r5 = r5.getSuperclass();     // Catch: Throwable -> L11 Exception -> L13
        L15:
            e = move-exception;
        L11:
            th = move-exception;
            this.f54936a = r3;
            throw th;
        L13:
            e = move-exception;
            com.mbridge.msdk.mbsignalcommon.mapping.a r9 = new com.mbridge.msdk.mbsignalcommon.mapping.a(e);     // Catch: Throwable -> L11
            r9.a(r5);     // Catch: Throwable -> L11
            r9.a(r6);     // Catch: Throwable -> L11
            b.a(r9);     // Catch: Throwable -> L11
            this.f54936a = r3;
            return;
        L17:
            if (MBridgeConstans.DEBUG == false) goto L27;
            if (r5.getSuperclass() != Object.class) goto L27;
            e.printStackTrace();     // Catch: Throwable -> L11 Exception -> L13
        L28:
            if (r3 == null) goto L39;
            if (r8 > 0) goto L31;
        L33:
            r3.setAccessible(true);     // Catch: Throwable -> L11 Exception -> L13
        L31:
            if ((r3.getModifiers() & r8) == r8) goto L33;
            b.a(new com.mbridge.msdk.mbsignalcommon.mapping.a(r3 + " does not match modifiers: " + r8));     // Catch: Throwable -> L11 Exception -> L13
        L39:
            this.f54936a = r3;
        }

        public Object a(Object r3, Object... r4) throws IllegalArgumentException, InvocationTargetException {
            Method r5 = this.f54936a;
            if (r5 != null) goto L10;
            return null;
        L10:
            return r5.invoke(r3, r4);
        L7:
            e = move-exception;
            q0.a("MappingedMethod", "invoke error:" + e.getMessage());
            return null;
        }

        public Method a() {
            return this.f54936a;
        }
    }

    static /* synthetic */ void a(com.mbridge.msdk.mbsignalcommon.mapping.a r3) throws com.mbridge.msdk.mbsignalcommon.mapping.a {
        b(r3);
    }

    public static <T> a<T> a(ClassLoader r3, String r4) throws com.mbridge.msdk.mbsignalcommon.mapping.a {
        return new a(r3.loadClass(r4));
    L4:
        e = move-exception;
        b(new com.mbridge.msdk.mbsignalcommon.mapping.a(e));
        return new a(null);
    }

    private static void b(com.mbridge.msdk.mbsignalcommon.mapping.a r3) throws com.mbridge.msdk.mbsignalcommon.mapping.a {
        throw r3;
    }
}
