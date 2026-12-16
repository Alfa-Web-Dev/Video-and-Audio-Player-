package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class ListFieldSchemaLite implements ListFieldSchema {
    ListFieldSchemaLite() {
    }

    static <E> Internal.ProtobufList<E> getProtobufList(Object r3, long r4) {
        return (Internal.ProtobufList) UnsafeUtil.getObject(r3, r4);
    }

    @Override // androidx.datastore.preferences.protobuf.ListFieldSchema
    public void makeImmutableListAt(Object r3, long r4) {
        getProtobufList(r3, r4).makeImmutable();
    }

    @Override // androidx.datastore.preferences.protobuf.ListFieldSchema
    public <E> void mergeListsAt(Object r5, Object r6, long r7) {
        Internal.ProtobufList r3 = getProtobufList(r5, r7);
        Internal.ProtobufList r8 = getProtobufList(r6, r7);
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
        UnsafeUtil.putObject(r5, r7, r8);
    }

    @Override // androidx.datastore.preferences.protobuf.ListFieldSchema
    public <L> List<L> mutableListAt(Object r3, long r4) {
        Internal.ProtobufList r5 = getProtobufList(r3, r4);
        if (r5.isModifiable() == true) goto L10;
        int r6 = r5.size();
        if (r6 != 0) goto L7;
        int r7 = 10;
    L8:
        Internal.ProtobufList r8 = r5.mutableCopyWithCapacity(r7);
        UnsafeUtil.putObject(r3, r4, r8);
        return r8;
    L7:
        r7 = r6 * 2;
        goto L8
    L10:
        return r5;
    }
}
