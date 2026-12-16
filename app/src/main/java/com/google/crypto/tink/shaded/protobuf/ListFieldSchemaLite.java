package com.google.crypto.tink.shaded.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class ListFieldSchemaLite implements ListFieldSchema {
    ListFieldSchemaLite() {
    }

    static Internal.ProtobufList a(Object r3, long r4) {
        return (Internal.ProtobufList) UnsafeUtil.H(r3, r4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
    public void makeImmutableListAt(Object r3, long r4) {
        a(r3, r4).makeImmutable();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
    public void mergeListsAt(Object r5, Object r6, long r7) {
        Internal.ProtobufList r3 = a(r5, r7);
        Internal.ProtobufList r8 = a(r6, r7);
        int r4 = r3.size();
        int r9 = r8.size();
        if (r4 <= 0) goto L9;
        if (r9 <= 0) goto L9;
        if (r3.isModifiable() == true) goto L8;
        r3 = r3.mutableCopyWithCapacity(r9 + r4);
    L8:
        r3.addAll(r8);
    L9:
        if (r4 <= 0) goto L11;
        r8 = r3;
    L11:
        UnsafeUtil.Y(r5, r7, r8);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
    public List mutableListAt(Object r3, long r4) {
        Internal.ProtobufList r5 = a(r3, r4);
        if (r5.isModifiable() == true) goto L10;
        int r6 = r5.size();
        if (r6 != 0) goto L7;
        int r7 = 10;
    L8:
        Internal.ProtobufList r8 = r5.mutableCopyWithCapacity(r7);
        UnsafeUtil.Y(r3, r4, r8);
        return r8;
    L7:
        r7 = r6 * 2;
        goto L8
    L10:
        return r5;
    }
}
