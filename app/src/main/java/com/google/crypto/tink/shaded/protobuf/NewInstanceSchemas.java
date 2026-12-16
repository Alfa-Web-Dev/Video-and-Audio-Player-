package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes4.dex */
@CheckReturnValue
final class NewInstanceSchemas {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final NewInstanceSchema f40607a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final NewInstanceSchema f40608b = null;

    static {
        f40607a = c();
        f40608b = new NewInstanceSchemaLite();
    }

    static NewInstanceSchema a() {
        return f40607a;
    }

    static NewInstanceSchema b() {
        return f40608b;
    }

    private static NewInstanceSchema c() {
        if (Android.f39998b == false) goto L8;
        return null;
    L8:
        return (NewInstanceSchema) Class.forName("com.google.crypto.tink.shaded.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
    L7:
        return null;
    }
}
