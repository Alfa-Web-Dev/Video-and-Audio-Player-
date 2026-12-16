package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
final class MapFieldSchemaLite implements MapFieldSchema {
    MapFieldSchemaLite() {
    }

    private static <K, V> int getSerializedSizeLite(int r3, Object r4, Object r5) {
        MapFieldLite r6 = (MapFieldLite) r4;
        MapEntryLite r7 = (MapEntryLite) r5;
        int r8 = 0;
        if (r6.isEmpty() == false) goto L5;
        return 0;
    L5:
        Iterator<Map.Entry<K, V>> r9 = r6.entrySet().iterator();
    L7:
        if (r9.hasNext() == false) goto L9;
        Map.Entry<K, V> r10 = r9.next();
        r8 = r8 + r7.computeMessageSize(r3, r10.getKey(), r10.getValue());
        goto L7
    L9:
        return r8;
    }

    private static <K, V> MapFieldLite<K, V> mergeFromLite(Object r3, Object r4) {
        MapFieldLite<K, V> r5 = (MapFieldLite) r3;
        MapFieldLite<K, V> r6 = (MapFieldLite) r4;
        if (r6.isEmpty() == false) goto L5;
    L8:
        return r5;
    L5:
        if (r5.isMutable() == true) goto L7;
        r5 = r5.mutableCopy();
    L7:
        r5.mergeFrom(r6);
        goto L8
    }

    @Override // androidx.datastore.preferences.protobuf.MapFieldSchema
    public Map<?, ?> forMapData(Object r3) {
        return (MapFieldLite) r3;
    }

    @Override // androidx.datastore.preferences.protobuf.MapFieldSchema
    public MapEntryLite.Metadata<?, ?> forMapMetadata(Object r3) {
        return ((MapEntryLite) r3).getMetadata();
    }

    @Override // androidx.datastore.preferences.protobuf.MapFieldSchema
    public Map<?, ?> forMutableMapData(Object r3) {
        return (MapFieldLite) r3;
    }

    @Override // androidx.datastore.preferences.protobuf.MapFieldSchema
    public int getSerializedSize(int r3, Object r4, Object r5) {
        return getSerializedSizeLite(r3, r4, r5);
    }

    @Override // androidx.datastore.preferences.protobuf.MapFieldSchema
    public boolean isImmutable(Object r3) {
        return !((MapFieldLite) r3).isMutable();
    }

    @Override // androidx.datastore.preferences.protobuf.MapFieldSchema
    public Object mergeFrom(Object r3, Object r4) {
        return mergeFromLite(r3, r4);
    }

    @Override // androidx.datastore.preferences.protobuf.MapFieldSchema
    public Object newMapField(Object r3) {
        return MapFieldLite.emptyMapField().mutableCopy();
    }

    @Override // androidx.datastore.preferences.protobuf.MapFieldSchema
    public Object toImmutable(Object r3) {
        ((MapFieldLite) r3).makeImmutable();
        return r3;
    }
}
