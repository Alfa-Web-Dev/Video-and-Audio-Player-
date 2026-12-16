package com.google.protobuf;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@CheckReturnValue
interface Writer {

    public static final enum FieldOrder extends java.lang.Enum<FieldOrder> {
        private static final /* synthetic */ FieldOrder[] $VALUES = null;
        public static final FieldOrder ASCENDING = null;
        public static final FieldOrder DESCENDING = null;

        static {
            FieldOrder r3 = new FieldOrder("ASCENDING", 0);
            ASCENDING = r3;
            FieldOrder r4 = new FieldOrder("DESCENDING", 1);
            DESCENDING = r4;
            $VALUES = new FieldOrder[]{r3, r4};
        }

        private FieldOrder(String r3, int r4) {
            super(r3, r4);
        }

        public static FieldOrder valueOf(String r3) {
            return (FieldOrder) java.lang.Enum.valueOf(FieldOrder.class, r3);
        }

        public static FieldOrder[] values() {
            return (FieldOrder[]) $VALUES.clone();
        }
    }

    void a(int r3, MapEntryLite.Metadata r4, Map r5);

    void b(int r3, List r4, Schema r5);

    void c(int r3, Object r4, Schema r5);

    void d(int r3, List r4, Schema r5);

    void e(int r3, Object r4, Schema r5);

    FieldOrder fieldOrder();

    void writeBool(int r3, boolean r4);

    void writeBoolList(int r3, List r4, boolean r5);

    void writeBytes(int r3, ByteString r4);

    void writeBytesList(int r3, List r4);

    void writeDouble(int r3, double r4);

    void writeDoubleList(int r3, List r4, boolean r5);

    void writeEndGroup(int r3);

    void writeEnum(int r3, int r4);

    void writeEnumList(int r3, List r4, boolean r5);

    void writeFixed32(int r3, int r4);

    void writeFixed32List(int r3, List r4, boolean r5);

    void writeFixed64(int r3, long r4);

    void writeFixed64List(int r3, List r4, boolean r5);

    void writeFloat(int r3, float r4);

    void writeFloatList(int r3, List r4, boolean r5);

    void writeInt32(int r3, int r4);

    void writeInt32List(int r3, List r4, boolean r5);

    void writeInt64(int r3, long r4);

    void writeInt64List(int r3, List r4, boolean r5);

    void writeMessage(int r3, Object r4);

    void writeMessageSetItem(int r3, Object r4);

    void writeSFixed32(int r3, int r4);

    void writeSFixed32List(int r3, List r4, boolean r5);

    void writeSFixed64(int r3, long r4);

    void writeSFixed64List(int r3, List r4, boolean r5);

    void writeSInt32(int r3, int r4);

    void writeSInt32List(int r3, List r4, boolean r5);

    void writeSInt64(int r3, long r4);

    void writeSInt64List(int r3, List r4, boolean r5);

    void writeStartGroup(int r3);

    void writeString(int r3, String r4);

    void writeStringList(int r3, List r4);

    void writeUInt32(int r3, int r4);

    void writeUInt32List(int r3, List r4, boolean r5);

    void writeUInt64(int r3, long r4);

    void writeUInt64List(int r3, List r4, boolean r5);
}
