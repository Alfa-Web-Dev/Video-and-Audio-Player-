package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes4.dex */
@CheckReturnValue
final class ExtensionSchemas {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ExtensionSchema f40351a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExtensionSchema f40352b = null;

    static {
        f40351a = new ExtensionSchemaLite();
        f40352b = c();
    }

    static ExtensionSchema a() {
        ExtensionSchema r3 = f40352b;
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static ExtensionSchema b() {
        return f40351a;
    }

    private static ExtensionSchema c() {
        if (Android.f39998b == false) goto L8;
        return null;
    L8:
        return (ExtensionSchema) Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
    L7:
        return null;
    }
}
