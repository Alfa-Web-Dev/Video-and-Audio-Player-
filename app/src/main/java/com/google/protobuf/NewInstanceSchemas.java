package com.google.protobuf;

/* JADX INFO: loaded from: classes5.dex */
@CheckReturnValue
final class NewInstanceSchemas {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final NewInstanceSchema f45348a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final NewInstanceSchema f45349b = null;

    static {
        f45348a = c();
        f45349b = new NewInstanceSchemaLite();
    }

    static NewInstanceSchema a() {
        return f45348a;
    }

    static NewInstanceSchema b() {
        return f45349b;
    }

    private static NewInstanceSchema c() {
        return (NewInstanceSchema) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
    L5:
        return null;
    }
}
