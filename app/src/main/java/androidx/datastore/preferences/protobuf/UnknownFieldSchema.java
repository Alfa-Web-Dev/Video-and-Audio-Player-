package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
abstract class UnknownFieldSchema<T, B> {
    static final int DEFAULT_RECURSION_LIMIT = 100;
    private static volatile int recursionLimit = 100;

    static {
    }

    UnknownFieldSchema() {
    }

    private final void mergeFrom(B r3, Reader r4, int r5) throws IOException {
    L3:
        if (r4.getFieldNumber() == Integer.MAX_VALUE) goto L6;
        if (mergeOneFieldFrom(r3, r4, r5) == true) goto L3;
        return;
    }

    abstract void addFixed32(B r3, int r4, int r5);

    abstract void addFixed64(B r3, int r4, long r5);

    abstract void addGroup(B r3, int r4, T r5);

    abstract void addLengthDelimited(B r3, int r4, ByteString r5);

    abstract void addVarint(B r3, int r4, long r5);

    abstract B getBuilderFromMessage(Object r3);

    abstract T getFromMessage(Object r3);

    abstract int getSerializedSize(T r3);

    abstract int getSerializedSizeAsMessageSet(T r3);

    abstract void makeImmutable(Object r3);

    abstract T merge(T r3, T r4);

    final boolean mergeOneFieldFrom(B r6, Reader r7, int r8) throws IOException {
        int r3 = r7.getTag();
        int r4 = WireFormat.getTagFieldNumber(r3);
        int r5 = WireFormat.getTagWireType(r3);
        if (r5 == 0) goto L32;
        if (r5 != 1) goto L6;
        addFixed64(r6, r4, r7.readFixed64());
        return true;
    L6:
        if (r5 != 2) goto L8;
        addLengthDelimited(r6, r4, r7.readBytes());
        return true;
    L8:
        if (r5 == 3) goto L18;
        if (r5 != 4) goto L11;
        return false;
    L11:
        if (r5 != 5) goto L15;
        addFixed32(r6, r4, r7.readFixed32());
        return true;
    L15:
        throw InvalidProtocolBufferException.invalidWireType();
    L18:
        B r9 = newBuilder();
        int r10 = WireFormat.makeTag(r4, 4);
        int r11 = r8 + 1;
        if (r11 >= recursionLimit) goto L27;
        mergeFrom(r9, r7, r11);
        if (r10 != r7.getTag()) goto L25;
        addGroup(r6, r4, toImmutable(r9));
        return true;
    L25:
        throw InvalidProtocolBufferException.invalidEndTag();
    L27:
        throw InvalidProtocolBufferException.recursionLimitExceeded();
    L32:
        addVarint(r6, r4, r7.readInt64());
        return true;
    }

    abstract B newBuilder();

    abstract void setBuilderToMessage(Object r3, B r4);

    public void setRecursionLimit(int r3) {
        recursionLimit = r3;
    }

    abstract void setToMessage(Object r3, T r4);

    abstract boolean shouldDiscardUnknownFields(Reader r3);

    abstract T toImmutable(B r3);

    abstract void writeAsMessageSetTo(T r3, Writer r4) throws IOException;

    abstract void writeTo(T r3, Writer r4) throws IOException;
}
