package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
interface ListFieldSchema {
    void makeImmutableListAt(Object r3, long r4);

    <L> void mergeListsAt(Object r3, Object r4, long r5);

    <L> List<L> mutableListAt(Object r3, long r4);
}
