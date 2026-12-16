package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public interface Parser<MessageType> {
    Object a(InputStream r3, ExtensionRegistryLite r4);

    Object b(InputStream r3, ExtensionRegistryLite r4);

    Object c(ByteString r3, ExtensionRegistryLite r4);

    Object d(CodedInputStream r3, ExtensionRegistryLite r4);
}
