package com.google.protobuf;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@CheckReturnValue
interface Reader {
    void a(Map r3, MapEntryLite.Metadata r4, ExtensionRegistryLite r5);

    void b(Object r3, Schema r4, ExtensionRegistryLite r5);

    void c(Object r3, Schema r4, ExtensionRegistryLite r5);

    void d(List r3, Schema r4, ExtensionRegistryLite r5);

    void e(List r3, Schema r4, ExtensionRegistryLite r5);

    Object f(Class r3, ExtensionRegistryLite r4);

    Object g(Class r3, ExtensionRegistryLite r4);

    int getFieldNumber();

    int getTag();

    boolean readBool();

    void readBoolList(List r3);

    ByteString readBytes();

    void readBytesList(List r3);

    double readDouble();

    void readDoubleList(List r3);

    int readEnum();

    void readEnumList(List r3);

    int readFixed32();

    void readFixed32List(List r3);

    long readFixed64();

    void readFixed64List(List r3);

    float readFloat();

    void readFloatList(List r3);

    int readInt32();

    void readInt32List(List r3);

    long readInt64();

    void readInt64List(List r3);

    int readSFixed32();

    void readSFixed32List(List r3);

    long readSFixed64();

    void readSFixed64List(List r3);

    int readSInt32();

    void readSInt32List(List r3);

    long readSInt64();

    void readSInt64List(List r3);

    String readString();

    void readStringList(List r3);

    void readStringListRequireUtf8(List r3);

    String readStringRequireUtf8();

    int readUInt32();

    void readUInt32List(List r3);

    long readUInt64();

    void readUInt64List(List r3);

    boolean skipField();
}
