package com.google.crypto.tink.shaded.protobuf;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@CheckReturnValue
interface MapFieldSchema {
    Map forMapData(Object r3);

    MapEntryLite.Metadata forMapMetadata(Object r3);

    Map forMutableMapData(Object r3);

    int getSerializedSize(int r3, Object r4, Object r5);

    boolean isImmutable(Object r3);

    Object mergeFrom(Object r3, Object r4);

    Object newMapField(Object r3);

    Object toImmutable(Object r3);
}
