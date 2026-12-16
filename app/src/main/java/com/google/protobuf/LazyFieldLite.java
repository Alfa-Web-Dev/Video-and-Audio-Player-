package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class LazyFieldLite {
    private static final ExtensionRegistryLite EMPTY_REGISTRY = null;
    private ByteString delayedBytes;
    private ExtensionRegistryLite extensionRegistry;
    private volatile ByteString memoizedBytes;
    protected volatile MessageLite value;

    static {
        EMPTY_REGISTRY = ExtensionRegistryLite.getEmptyRegistry();
    }

    public LazyFieldLite(ExtensionRegistryLite r3, ByteString r4) {
        checkArguments(r3, r4);
        this.extensionRegistry = r3;
        this.delayedBytes = r4;
    }

    private static void checkArguments(ExtensionRegistryLite r3, ByteString r4) {
        if (r3 == null) goto L8;
        if (r4 == null) goto L6;
        return;
    L6:
        throw new NullPointerException("found null ByteString");
    L8:
        throw new NullPointerException("found null ExtensionRegistry");
    }

    public static LazyFieldLite fromValue(MessageLite r3) {
        LazyFieldLite r4 = new LazyFieldLite();
        r4.setValue(r3);
        return r4;
    }

    private static MessageLite mergeValueAndBytes(MessageLite r3, ByteString r4, ExtensionRegistryLite r5) {
        return r3.toBuilder().mergeFrom(r4, r5).build();
    L7:
        return r3;
    }

    public void clear() {
        this.delayedBytes = null;
        this.value = null;
        this.memoizedBytes = null;
    }

    public boolean containsDefaultInstance() {
        ByteString r3 = this.memoizedBytes;
        ByteString r4 = ByteString.EMPTY;
        if (r3 != r4) goto L5;
        return true;
    L5:
        if (this.value != null) goto L10;
        ByteString r5 = this.delayedBytes;
        if (r5 == null) goto L15;
        if (r5 == r4) goto L16;
        return false;
    L16:
        return true;
    L15:
        return true;
    L10:
        return false;
    }

    protected void ensureInitialized(MessageLite r4) {
        if (this.value != null) goto L26;
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L7:
        if (this.value == null) goto L23;
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L23:
    L17:
        this.value = r4;     // Catch: Throwable -> L10
        this.memoizedBytes = ByteString.EMPTY;     // Catch: Throwable -> L10
    L18:
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L13:
        if (this.delayedBytes == null) goto L15;
        this.value = r4.getParserForType().parseFrom(this.delayedBytes, this.extensionRegistry);     // Catch: Throwable -> L10 InvalidProtocolBufferException -> L17
        this.memoizedBytes = this.delayedBytes;     // Catch: Throwable -> L10 InvalidProtocolBufferException -> L17
    L22:
    L15:
        this.value = r4;     // Catch: Throwable -> L10 InvalidProtocolBufferException -> L17
        this.memoizedBytes = ByteString.EMPTY;     // Catch: Throwable -> L10 InvalidProtocolBufferException -> L17
        goto L22
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof LazyFieldLite) == true) goto L9;
        return false;
    L9:
        LazyFieldLite r4 = (LazyFieldLite) r3;
        MessageLite r5 = this.value;
        MessageLite r6 = r4.value;
        if (r5 != null) goto L14;
        if (r6 != null) goto L14;
        return toByteString().equals(r4.toByteString());
    L14:
        if (r5 == null) goto L18;
        if (r6 == null) goto L18;
        return r5.equals(r6);
    L18:
        if (r5 == null) goto L22;
        return r5.equals(r4.getValue(r5.getDefaultInstanceForType()));
    L22:
        return getValue(r6.getDefaultInstanceForType()).equals(r6);
    }

    public int getSerializedSize() {
        if (this.memoizedBytes != null) goto L5;
        ByteString r3 = this.delayedBytes;
        if (r3 == null) goto L11;
        return r3.size();
    L11:
        if (this.value != null) goto L13;
        return 0;
    L13:
        return this.value.getSerializedSize();
    L5:
        return this.memoizedBytes.size();
    }

    public MessageLite getValue(MessageLite r3) {
        ensureInitialized(r3);
        return this.value;
    }

    public int hashCode() {
        return 1;
    }

    public void merge(LazyFieldLite r3) {
        if (r3.containsDefaultInstance() == false) goto L6;
        return;
    L6:
        if (containsDefaultInstance() == false) goto L10;
        set(r3);
        return;
    L10:
        if (this.extensionRegistry != null) goto L12;
        this.extensionRegistry = r3.extensionRegistry;
    L12:
        ByteString r4 = this.delayedBytes;
        if (r4 == null) goto L19;
        ByteString r5 = r3.delayedBytes;
        if (r5 == null) goto L19;
        this.delayedBytes = r4.concat(r5);
        return;
    L19:
        if (this.value != null) goto L25;
        if (r3.value == null) goto L25;
        setValue(mergeValueAndBytes(r3.value, this.delayedBytes, this.extensionRegistry));
        return;
    L25:
        if (this.value != null) goto L27;
    L30:
        setValue(this.value.toBuilder().mergeFrom(r3.value).build());
        return;
    L27:
        if (r3.value != null) goto L30;
        setValue(mergeValueAndBytes(this.value, r3.delayedBytes, r3.extensionRegistry));
    }

    public void mergeFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
        if (containsDefaultInstance() == false) goto L7;
        setByteString(r3.readBytes(), r4);
        return;
    L7:
        if (this.extensionRegistry != null) goto L9;
        this.extensionRegistry = r4;
    L9:
        ByteString r5 = this.delayedBytes;
        if (r5 == null) goto L16;
        setByteString(r5.concat(r3.readBytes()), this.extensionRegistry);
        return;
    L16:
        setValue(this.value.toBuilder().mergeFrom(r3, r4).build());     // Catch: InvalidProtocolBufferException -> L15
        return;
    }

    public void set(LazyFieldLite r3) {
        this.delayedBytes = r3.delayedBytes;
        this.value = r3.value;
        this.memoizedBytes = r3.memoizedBytes;
        ExtensionRegistryLite r4 = r3.extensionRegistry;
        if (r4 == null) goto L6;
        this.extensionRegistry = r4;
        return;
    }

    public void setByteString(ByteString r3, ExtensionRegistryLite r4) {
        checkArguments(r4, r3);
        this.delayedBytes = r3;
        this.extensionRegistry = r4;
        this.value = null;
        this.memoizedBytes = null;
    }

    public MessageLite setValue(MessageLite r3) {
        MessageLite r4 = this.value;
        this.delayedBytes = null;
        this.memoizedBytes = null;
        this.value = r3;
        return r4;
    }

    public ByteString toByteString() {
        if (this.memoizedBytes != null) goto L5;
        ByteString r3 = this.delayedBytes;
        if (r3 == null) goto L9;
        return r3;
    L9:
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L11:
        if (this.memoizedBytes == null) goto L18;
        ByteString r4 = this.memoizedBytes;     // Catch: Throwable -> L15
        monitor-exit(this);     // Catch: Throwable -> L15
        return r4;
    L18:
        if (this.value != null) goto L20;
        this.memoizedBytes = ByteString.EMPTY;     // Catch: Throwable -> L15
    L21:
        ByteString r5 = this.memoizedBytes;     // Catch: Throwable -> L15
        monitor-exit(this);     // Catch: Throwable -> L15
        return r5;
    L20:
        this.memoizedBytes = this.value.toByteString();     // Catch: Throwable -> L15
        goto L21
    L5:
        return this.memoizedBytes;
    }

    void writeTo(Writer r3, int r4) throws IOException {
        if (this.memoizedBytes == null) goto L6;
        r3.writeBytes(r4, this.memoizedBytes);
        return;
    L6:
        ByteString r5 = this.delayedBytes;
        if (r5 == null) goto L11;
        r3.writeBytes(r4, r5);
        return;
    L11:
        if (this.value == null) goto L14;
        r3.writeMessage(r4, this.value);
        return;
    L14:
        r3.writeBytes(r4, ByteString.EMPTY);
    }

    public LazyFieldLite() {
    }
}
