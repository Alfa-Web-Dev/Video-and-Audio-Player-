package com.google.protobuf;

/* JADX INFO: loaded from: classes5.dex */
final class ExtensionRegistryFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Class f45227a = null;

    static {
        f45227a = e();
    }

    public static ExtensionRegistryLite a() {
        ExtensionRegistryLite r3 = c("newInstance");
        if (r3 == null) goto L6;
        return r3;
    L6:
        return new ExtensionRegistryLite();
    }

    public static ExtensionRegistryLite b() {
        ExtensionRegistryLite r3 = c("getEmptyRegistry");
        if (r3 == null) goto L6;
        return r3;
    L6:
        return ExtensionRegistryLite.EMPTY_REGISTRY_LITE;
    }

    private static final ExtensionRegistryLite c(String r3) {
        Class r4 = f45227a;
        if (r4 != null) goto L8;
        return null;
    L8:
        return (ExtensionRegistryLite) r4.getDeclaredMethod(r3, null).invoke(null, null);
    L7:
        return null;
    }

    static boolean d(ExtensionRegistryLite r3) {
        Class r4 = f45227a;
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.isAssignableFrom(r3.getClass()) == false) goto L10;
        return true;
    L10:
        return false;
    }

    static Class e() {
        return Class.forName("com.google.protobuf.ExtensionRegistry");
    L4:
        return null;
    }
}
