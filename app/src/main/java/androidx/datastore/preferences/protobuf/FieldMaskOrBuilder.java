package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface FieldMaskOrBuilder extends MessageLiteOrBuilder {
    String getPaths(int r3);

    ByteString getPathsBytes(int r3);

    int getPathsCount();

    List<String> getPathsList();
}
