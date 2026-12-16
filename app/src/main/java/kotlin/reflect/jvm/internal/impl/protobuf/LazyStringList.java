package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface LazyStringList extends ProtocolStringList {
    void B0(ByteString r3);

    ByteString getByteString(int r3);

    List getUnderlyingElements();

    LazyStringList getUnmodifiableView();
}
