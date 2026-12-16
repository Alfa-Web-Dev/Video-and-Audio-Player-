package androidx.datastore.preferences.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface Parser<MessageType> {
    MessageType parseDelimitedFrom(InputStream r3) throws InvalidProtocolBufferException;

    MessageType parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException;

    MessageType parseFrom(ByteString r3) throws InvalidProtocolBufferException;

    MessageType parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException;

    MessageType parseFrom(CodedInputStream r3) throws InvalidProtocolBufferException;

    MessageType parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException;

    MessageType parseFrom(InputStream r3) throws InvalidProtocolBufferException;

    MessageType parseFrom(InputStream r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException;

    MessageType parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException;

    MessageType parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException;

    MessageType parseFrom(byte[] r3) throws InvalidProtocolBufferException;

    MessageType parseFrom(byte[] r3, int r4, int r5) throws InvalidProtocolBufferException;

    MessageType parseFrom(byte[] r3, int r4, int r5, ExtensionRegistryLite r6) throws InvalidProtocolBufferException;

    MessageType parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException;

    MessageType parsePartialDelimitedFrom(InputStream r3) throws InvalidProtocolBufferException;

    MessageType parsePartialDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException;

    MessageType parsePartialFrom(ByteString r3) throws InvalidProtocolBufferException;

    MessageType parsePartialFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException;

    MessageType parsePartialFrom(CodedInputStream r3) throws InvalidProtocolBufferException;

    MessageType parsePartialFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException;

    MessageType parsePartialFrom(InputStream r3) throws InvalidProtocolBufferException;

    MessageType parsePartialFrom(InputStream r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException;

    MessageType parsePartialFrom(byte[] r3) throws InvalidProtocolBufferException;

    MessageType parsePartialFrom(byte[] r3, int r4, int r5) throws InvalidProtocolBufferException;

    MessageType parsePartialFrom(byte[] r3, int r4, int r5, ExtensionRegistryLite r6) throws InvalidProtocolBufferException;

    MessageType parsePartialFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException;
}
