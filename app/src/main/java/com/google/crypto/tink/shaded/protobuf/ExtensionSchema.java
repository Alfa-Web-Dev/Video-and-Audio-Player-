package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.FieldSet.FieldDescriptorLite;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@CheckReturnValue
abstract class ExtensionSchema<T extends FieldSet.FieldDescriptorLite<T>> {
    ExtensionSchema() {
    }

    abstract int a(Map.Entry r3);

    abstract Object b(ExtensionRegistryLite r3, MessageLite r4, int r5);

    abstract FieldSet c(Object r3);

    abstract FieldSet d(Object r3);

    abstract boolean e(MessageLite r3);

    abstract void f(Object r3);

    abstract Object g(Object r3, Reader r4, Object r5, ExtensionRegistryLite r6, FieldSet r7, Object r8, UnknownFieldSchema r9);

    abstract void h(Reader r3, Object r4, ExtensionRegistryLite r5, FieldSet r6);

    abstract void i(ByteString r3, Object r4, ExtensionRegistryLite r5, FieldSet r6);

    abstract void j(Writer r3, Map.Entry r4);
}
