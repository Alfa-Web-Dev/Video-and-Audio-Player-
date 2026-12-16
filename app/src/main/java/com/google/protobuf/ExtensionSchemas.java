package com.google.protobuf;

/* JADX INFO: loaded from: classes5.dex */
@CheckReturnValue
final class ExtensionSchemas {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ExtensionSchema f45232a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExtensionSchema f45233b = null;

    static {
        f45232a = new ExtensionSchemaLite();
        f45233b = c();
    }

    static ExtensionSchema a() {
        ExtensionSchema r3 = f45233b;
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static ExtensionSchema b() {
        return f45232a;
    }

    private static ExtensionSchema c() {
        return (ExtensionSchema) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
    L5:
        return null;
    }
}
