package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MapEntryLite<K, V> {
    private static final int KEY_FIELD_NUMBER = 1;
    private static final int VALUE_FIELD_NUMBER = 2;
    private final K key;
    private final Metadata<K, V> metadata;
    private final V value;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.MapEntryLite$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType = null;

        static {
            int[] r3 = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = r3;
            r3[WireFormat.FieldType.MESSAGE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.GROUP.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    static class Metadata<K, V> {
        public final K defaultKey;
        public final V defaultValue;
        public final WireFormat.FieldType keyType;
        public final WireFormat.FieldType valueType;

        public Metadata(WireFormat.FieldType r3, K r4, WireFormat.FieldType r5, V r6) {
            this.keyType = r3;
            this.defaultKey = r4;
            this.valueType = r5;
            this.defaultValue = r6;
        }
    }

    private MapEntryLite(WireFormat.FieldType r3, K r4, WireFormat.FieldType r5, V r6) {
        this.metadata = new Metadata(r3, r4, r5, r6);
        this.key = r4;
        this.value = r6;
    }

    static <K, V> int computeSerializedSize(Metadata<K, V> r3, K r4, V r5) {
        return FieldSet.computeElementSize(r3.keyType, 1, r4) + FieldSet.computeElementSize(r3.valueType, 2, r5);
    }

    public static <K, V> MapEntryLite<K, V> newDefaultInstance(WireFormat.FieldType r3, K r4, WireFormat.FieldType r5, V r6) {
        return new MapEntryLite(r3, r4, r5, r6);
    }

    static <T> T parseField(CodedInputStream r3, ExtensionRegistryLite r4, WireFormat.FieldType r5, T r6) throws IOException {
        int r7 = AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[r5.ordinal()];
        if (r7 != 1) goto L5;
        MessageLite.Builder r8 = ((MessageLite) r6).toBuilder();
        r3.readMessage(r8, r4);
        return (T) r8.buildPartial();
    L5:
        if (r7 == 2) goto L13;
        if (r7 == 3) goto L11;
        return (T) FieldSet.readPrimitiveField(r3, r5, true);
    L11:
        throw new RuntimeException("Groups are not allowed in maps.");
    L13:
        return (T) Integer.valueOf(r3.readEnum());
    }

    static <K, V> void writeTo(CodedOutputStream r3, Metadata<K, V> r4, K r5, V r6) throws IOException {
        FieldSet.writeElement(r3, r4.keyType, 1, r5);
        FieldSet.writeElement(r3, r4.valueType, 2, r6);
    }

    public int computeMessageSize(int r3, K r4, V r5) {
        return CodedOutputStream.computeTagSize(r3) + CodedOutputStream.computeLengthDelimitedFieldSize(computeSerializedSize(this.metadata, r4, r5));
    }

    public K getKey() {
        return this.key;
    }

    Metadata<K, V> getMetadata() {
        return this.metadata;
    }

    public V getValue() {
        return this.value;
    }

    public Map.Entry<K, V> parseEntry(ByteString r3, ExtensionRegistryLite r4) throws IOException {
        return parseEntry(r3.newCodedInput(), this.metadata, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void parseInto(MapFieldLite<K, V> r7, CodedInputStream r8, ExtensionRegistryLite r9) throws IOException {
        int r3 = r8.pushLimit(r8.readRawVarint32());
        Metadata<K, V> r4 = this.metadata;
        Object r5 = r4.defaultKey;
        Object r6 = r4.defaultValue;
    L3:
        int r10 = r8.readTag();
        if (r10 == 0) goto L14;
        if (r10 == WireFormat.makeTag(1, this.metadata.keyType.getWireType())) goto L8;
        if (r10 == WireFormat.makeTag(2, this.metadata.valueType.getWireType())) goto L11;
        if (r8.skipField(r10) == true) goto L3;
    L11:
        r6 = parseField(r8, r9, this.metadata.valueType, r6);
        goto L3
    L8:
        r5 = parseField(r8, r9, this.metadata.keyType, r5);
    L14:
        r8.checkLastTagWas(0);
        r8.popLimit(r3);
        r7.put(r5, r6);
    }

    public void serializeTo(CodedOutputStream r3, int r4, K r5, V r6) throws IOException {
        r3.writeTag(r4, 2);
        r3.writeUInt32NoTag(computeSerializedSize(this.metadata, r5, r6));
        writeTo(r3, this.metadata, r5, r6);
    }

    static <K, V> Map.Entry<K, V> parseEntry(CodedInputStream r5, Metadata<K, V> r6, ExtensionRegistryLite r7) throws IOException {
        Object r3 = r6.defaultKey;
        Object r4 = r6.defaultValue;
    L3:
        int r8 = r5.readTag();
        if (r8 == 0) goto L15;
        if (r8 == WireFormat.makeTag(1, r6.keyType.getWireType())) goto L8;
        if (r8 == WireFormat.makeTag(2, r6.valueType.getWireType())) goto L11;
        if (r5.skipField(r8) == true) goto L3;
    L11:
        r4 = parseField(r5, r7, r6.valueType, r4);
        goto L3
    L8:
        r3 = parseField(r5, r7, r6.keyType, r3);
    L15:
        return new AbstractMap.SimpleImmutableEntry(r3, r4);
    }

    private MapEntryLite(Metadata<K, V> r3, K r4, V r5) {
        this.metadata = r3;
        this.key = r4;
        this.value = r5;
    }
}
