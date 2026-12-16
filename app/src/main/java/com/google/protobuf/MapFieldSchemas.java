package com.google.protobuf;

/* JADX INFO: loaded from: classes5.dex */
@CheckReturnValue
final class MapFieldSchemas {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final MapFieldSchema f45319a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final MapFieldSchema f45320b = null;

    static {
        f45319a = c();
        f45320b = new MapFieldSchemaLite();
    }

    static MapFieldSchema a() {
        return f45319a;
    }

    static MapFieldSchema b() {
        return f45320b;
    }

    private static MapFieldSchema c() {
        return (MapFieldSchema) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
    L5:
        return null;
    }
}
