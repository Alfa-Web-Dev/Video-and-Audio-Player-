package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes4.dex */
final class ExtensionRegistryFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Class f40343a = null;

    static {
        f40343a = c();
    }

    public static ExtensionRegistryLite a() {
        ExtensionRegistryLite r3 = b("getEmptyRegistry");
        if (r3 == null) goto L6;
        return r3;
    L6:
        return ExtensionRegistryLite.f40345c;
    }

    private static final ExtensionRegistryLite b(String r3) {
        Class r4 = f40343a;
        if (r4 != null) goto L8;
        return null;
    L8:
        return (ExtensionRegistryLite) r4.getDeclaredMethod(r3, null).invoke(null, null);
    L7:
        return null;
    }

    static Class c() {
        return Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionRegistry");
    L4:
        return null;
    }
}
