package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes4.dex */
@CheckReturnValue
final class ListFieldSchemas {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ListFieldSchema f40558a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ListFieldSchema f40559b = null;

    static {
        f40558a = c();
        f40559b = new ListFieldSchemaLite();
    }

    static ListFieldSchema a() {
        return f40558a;
    }

    static ListFieldSchema b() {
        return f40559b;
    }

    private static ListFieldSchema c() {
        if (Android.f39998b == false) goto L8;
        return null;
    L8:
        return (ListFieldSchema) Class.forName("com.google.crypto.tink.shaded.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
    L7:
        return null;
    }
}
