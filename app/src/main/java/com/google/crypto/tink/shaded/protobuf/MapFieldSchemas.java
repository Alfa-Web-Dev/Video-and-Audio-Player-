package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes4.dex */
@CheckReturnValue
final class MapFieldSchemas {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final MapFieldSchema f40579a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final MapFieldSchema f40580b = null;

    static {
        f40579a = c();
        f40580b = new MapFieldSchemaLite();
    }

    static MapFieldSchema a() {
        return f40579a;
    }

    static MapFieldSchema b() {
        return f40580b;
    }

    private static MapFieldSchema c() {
        if (Android.f39998b == false) goto L8;
        return null;
    L8:
        return (MapFieldSchema) Class.forName("com.google.crypto.tink.shaded.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
    L7:
        return null;
    }
}
