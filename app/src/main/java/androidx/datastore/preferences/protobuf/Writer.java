package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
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

    FieldOrder fieldOrder();

    void writeBool(int r3, boolean r4) throws IOException;

    void writeBoolList(int r3, List<Boolean> r4, boolean r5) throws IOException;

    void writeBytes(int r3, ByteString r4) throws IOException;

    void writeBytesList(int r3, List<ByteString> r4) throws IOException;

    void writeDouble(int r3, double r4) throws IOException;

    void writeDoubleList(int r3, List<Double> r4, boolean r5) throws IOException;

    @Deprecated
    void writeEndGroup(int r3) throws IOException;

    void writeEnum(int r3, int r4) throws IOException;

    void writeEnumList(int r3, List<Integer> r4, boolean r5) throws IOException;

    void writeFixed32(int r3, int r4) throws IOException;

    void writeFixed32List(int r3, List<Integer> r4, boolean r5) throws IOException;

    void writeFixed64(int r3, long r4) throws IOException;

    void writeFixed64List(int r3, List<Long> r4, boolean r5) throws IOException;

    void writeFloat(int r3, float r4) throws IOException;

    void writeFloatList(int r3, List<Float> r4, boolean r5) throws IOException;

    @Deprecated
    void writeGroup(int r3, Object r4) throws IOException;

    @Deprecated
    void writeGroup(int r3, Object r4, Schema r5) throws IOException;

    @Deprecated
    void writeGroupList(int r3, List<?> r4) throws IOException;

    @Deprecated
    void writeGroupList(int r3, List<?> r4, Schema r5) throws IOException;

    void writeInt32(int r3, int r4) throws IOException;

    void writeInt32List(int r3, List<Integer> r4, boolean r5) throws IOException;

    void writeInt64(int r3, long r4) throws IOException;

    void writeInt64List(int r3, List<Long> r4, boolean r5) throws IOException;

    <K, V> void writeMap(int r3, MapEntryLite.Metadata<K, V> r4, Map<K, V> r5) throws IOException;

    void writeMessage(int r3, Object r4) throws IOException;

    void writeMessage(int r3, Object r4, Schema r5) throws IOException;

    void writeMessageList(int r3, List<?> r4) throws IOException;

    void writeMessageList(int r3, List<?> r4, Schema r5) throws IOException;

    void writeMessageSetItem(int r3, Object r4) throws IOException;

    void writeSFixed32(int r3, int r4) throws IOException;

    void writeSFixed32List(int r3, List<Integer> r4, boolean r5) throws IOException;

    void writeSFixed64(int r3, long r4) throws IOException;

    void writeSFixed64List(int r3, List<Long> r4, boolean r5) throws IOException;

    void writeSInt32(int r3, int r4) throws IOException;

    void writeSInt32List(int r3, List<Integer> r4, boolean r5) throws IOException;

    void writeSInt64(int r3, long r4) throws IOException;

    void writeSInt64List(int r3, List<Long> r4, boolean r5) throws IOException;

    @Deprecated
    void writeStartGroup(int r3) throws IOException;

    void writeString(int r3, String r4) throws IOException;

    void writeStringList(int r3, List<String> r4) throws IOException;

    void writeUInt32(int r3, int r4) throws IOException;

    void writeUInt32List(int r3, List<Integer> r4, boolean r5) throws IOException;

    void writeUInt64(int r3, long r4) throws IOException;

    void writeUInt64List(int r3, List<Long> r4, boolean r5) throws IOException;
}
