package com.google.crypto.tink.shaded.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface LazyStringList extends ProtocolStringList {
    void V(ByteString r3);

    Object getRaw(int r3);

    List getUnderlyingElements();
}
