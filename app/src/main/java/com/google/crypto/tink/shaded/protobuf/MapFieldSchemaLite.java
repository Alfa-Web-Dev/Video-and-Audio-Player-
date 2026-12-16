package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@CheckReturnValue
final class MapFieldSchemaLite implements MapFieldSchema {
    MapFieldSchemaLite() {
    }

    private static int a(int r3, Object r4, Object r5) {
        MapFieldLite r6 = (MapFieldLite) r4;
        MapEntryLite r7 = (MapEntryLite) r5;
        int r8 = 0;
        if (r6.isEmpty() == false) goto L5;
        return 0;
    L5:
        Iterator r9 = r6.entrySet().iterator();
    L7:
        if (r9.hasNext() == false) goto L9;
        Map.Entry r10 = (Map.Entry) r9.next();
        r8 = r8 + r7.a(r3, r10.getKey(), r10.getValue());
        goto L7
    L9:
        return r8;
    }

    private static MapFieldLite b(Object r3, Object r4) {
        MapFieldLite r5 = (MapFieldLite) r3;
        MapFieldLite r6 = (MapFieldLite) r4;
        if (r6.isEmpty() == false) goto L5;
    L8:
        return r5;
    L5:
        if (r5.n() == true) goto L7;
        r5 = r5.r();
    L7:
        r5.q(r6);
        goto L8
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public Map forMapData(Object r3) {
        return (MapFieldLite) r3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public MapEntryLite.Metadata forMapMetadata(Object r3) {
        return ((MapEntryLite) r3).c();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public Map forMutableMapData(Object r3) {
        return (MapFieldLite) r3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public int getSerializedSize(int r3, Object r4, Object r5) {
        return a(r3, r4, r5);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public boolean isImmutable(Object r3) {
        return !((MapFieldLite) r3).n();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public Object mergeFrom(Object r3, Object r4) {
        return b(r3, r4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public Object newMapField(Object r3) {
        return MapFieldLite.g().r();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MapFieldSchema
    public Object toImmutable(Object r3) {
        ((MapFieldLite) r3).o();
        return r3;
    }
}
