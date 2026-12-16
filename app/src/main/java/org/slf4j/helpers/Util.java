package org.slf4j.helpers;

/* JADX INFO: loaded from: classes4.dex */
public final class Util {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ClassContextSecurityManager f99718a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f99719b = false;

    /* JADX INFO: renamed from: org.slf4j.helpers.Util$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class ClassContextSecurityManager extends SecurityManager {
        private ClassContextSecurityManager() {
        }

        @Override // java.lang.SecurityManager
        protected Class[] getClassContext() {
            return super.getClassContext();
        }

        /* synthetic */ ClassContextSecurityManager(AnonymousClass1 r3) {
            this();
        }
    }

    static {
    }

    public static Class a() {
        ClassContextSecurityManager r3 = b();
        if (r3 != null) goto L6;
        return null;
    L6:
        Class[] r4 = r3.getClassContext();
        String r5 = Util.class.getName();
        int r6 = 0;
    L8:
        if (r6 >= r4.length) goto L14;
        if (r5.equals(r4[r6].getName()) == true) goto L14;
        r6 = r6 + 1;
    L14:
        if (r6 >= r4.length) goto L20;
        int r7 = r6 + 2;
        if (r7 >= r4.length) goto L20;
        return r4[r7];
    L20:
        throw new IllegalStateException("Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen");
    }

    private static ClassContextSecurityManager b() {
        ClassContextSecurityManager r3 = f99718a;
        if (r3 == null) goto L6;
        return r3;
    L6:
        if (f99719b == false) goto L9;
        return null;
    L9:
        ClassContextSecurityManager r4 = e();
        f99718a = r4;
        f99719b = true;
        return r4;
    }

    public static final void c(String r3) {
        System.err.println("SLF4J: " + r3);
    }

    public static final void d(String r3, Throwable r4) {
        System.err.println(r3);
        System.err.println("Reported exception:");
        r4.printStackTrace();
    }

    private static ClassContextSecurityManager e() {
        return new ClassContextSecurityManager(null);
    L5:
        return null;
    }

    public static boolean f(String r3) {
        String r4 = g(r3);
        if (r4 != null) goto L7;
        return false;
    L7:
        return r4.equalsIgnoreCase("true");
    }

    public static String g(String r3) {
        if (r3 == null) goto L8;
        return System.getProperty(r3);
    L5:
        return null;
    L8:
        throw new IllegalArgumentException("null input");
    }
}
