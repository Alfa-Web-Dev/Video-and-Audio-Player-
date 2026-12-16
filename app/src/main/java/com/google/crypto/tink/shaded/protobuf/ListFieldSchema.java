package com.google.crypto.tink.shaded.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@CheckReturnValue
interface ListFieldSchema {
    void makeImmutableListAt(Object r3, long r4);

    void mergeListsAt(Object r3, Object r4, long r5);

    List mutableListAt(Object r3, long r4);
}
