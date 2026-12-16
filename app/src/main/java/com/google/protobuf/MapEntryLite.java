package com.google.protobuf;

import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class MapEntryLite<K, V> {
    private static final int KEY_FIELD_NUMBER = 1;
    private static final int VALUE_FIELD_NUMBER = 2;
    private final K key;
    private final Metadata<K, V> metadata;
    private final V value;

    /* JADX INFO: renamed from: com.google.protobuf.MapEntryLite$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45314a = null;

        static {
            int[] r3 = new int[WireFormat.FieldType.values().length];
            f45314a = r3;
            r3[WireFormat.FieldType.MESSAGE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            f45314a[WireFormat.FieldType.ENUM.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            f45314a[WireFormat.FieldType.GROUP.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    static class Metadata<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WireFormat.FieldType f45315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f45316b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WireFormat.FieldType f45317c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f45318d;

        public Metadata(WireFormat.FieldType r3, Object r4, WireFormat.FieldType r5, Object r6) {
            this.f45315a = r3;
            this.f45316b = r4;
            this.f45317c = r5;
            this.f45318d = r6;
        }
    }

    private MapEntryLite(WireFormat.FieldType r3, K r4, WireFormat.FieldType r5, V r6) {
        this.metadata = new Metadata(r3, r4, r5, r6);
        this.key = r4;
        this.value = r6;
    }

    static <K, V> int computeSerializedSize(Metadata<K, V> r3, K r4, V r5) {
        return FieldSet.e(r3.f45315a, 1, r4) + FieldSet.e(r3.f45317c, 2, r5);
    }

    public static <K, V> MapEntryLite<K, V> newDefaultInstance(WireFormat.FieldType r3, K r4, WireFormat.FieldType r5, V r6) {
        return new MapEntryLite(r3, r4, r5, r6);
    }

    static <T> T parseField(CodedInputStream r3, ExtensionRegistryLite r4, WireFormat.FieldType r5, T r6) throws IOException {
        int r7 = AnonymousClass1.f45314a[r5.ordinal()];
        if (r7 != 1) goto L5;
        MessageLite.Builder r8 = ((MessageLite) r6).toBuilder();
        r3.readMessage(r8, r4);
        return (T) r8.buildPartial();
    L5:
        if (r7 == 2) goto L13;
        if (r7 == 3) goto L11;
        return (T) FieldSet.C(r3, r5, true);
    L11:
        throw new RuntimeException("Groups are not allowed in maps.");
    L13:
        return (T) Integer.valueOf(r3.readEnum());
    }

    static <K, V> void writeTo(CodedOutputStream r3, Metadata<K, V> r4, K r5, V r6) throws IOException {
        FieldSet.G(r3, r4.f45315a, 1, r5);
        FieldSet.G(r3, r4.f45317c, 2, r6);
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
        Object r5 = r4.f45316b;
        Object r6 = r4.f45318d;
    L3:
        int r10 = r8.readTag();
        if (r10 == 0) goto L14;
        if (r10 == WireFormat.makeTag(1, this.metadata.f45315a.getWireType())) goto L8;
        if (r10 == WireFormat.makeTag(2, this.metadata.f45317c.getWireType())) goto L11;
        if (r8.skipField(r10) == true) goto L3;
    L11:
        r6 = parseField(r8, r9, this.metadata.f45317c, r6);
        goto L3
    L8:
        r5 = parseField(r8, r9, this.metadata.f45315a, r5);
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
        Object r3 = r6.f45316b;
        Object r4 = r6.f45318d;
    L3:
        int r8 = r5.readTag();
        if (r8 == 0) goto L15;
        if (r8 == WireFormat.makeTag(1, r6.f45315a.getWireType())) goto L8;
        if (r8 == WireFormat.makeTag(2, r6.f45317c.getWireType())) goto L11;
        if (r5.skipField(r8) == true) goto L3;
    L11:
        r4 = parseField(r5, r7, r6.f45317c, r4);
        goto L3
    L8:
        r3 = parseField(r5, r7, r6.f45315a, r3);
    L15:
        return new AbstractMap.SimpleImmutableEntry(r3, r4);
    }

    private MapEntryLite(Metadata<K, V> r3, K r4, V r5) {
        this.metadata = r3;
        this.key = r4;
        this.value = r5;
    }
}
