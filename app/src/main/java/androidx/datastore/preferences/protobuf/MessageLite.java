package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
public interface MessageLite extends MessageLiteOrBuilder {

    public interface Builder extends MessageLiteOrBuilder, Cloneable {
        MessageLite build();

        MessageLite buildPartial();

        @CanIgnoreReturnValue
        Builder clear();

        Builder clone();

        boolean mergeDelimitedFrom(InputStream r3) throws IOException;

        boolean mergeDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException;

        @CanIgnoreReturnValue
        Builder mergeFrom(ByteString r3) throws InvalidProtocolBufferException;

        @CanIgnoreReturnValue
        Builder mergeFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException;

        @CanIgnoreReturnValue
        Builder mergeFrom(CodedInputStream r3) throws IOException;

        @CanIgnoreReturnValue
        Builder mergeFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException;

        @CanIgnoreReturnValue
        Builder mergeFrom(MessageLite r3);

        @CanIgnoreReturnValue
        Builder mergeFrom(InputStream r3) throws IOException;

        @CanIgnoreReturnValue
        Builder mergeFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException;

        @CanIgnoreReturnValue
        Builder mergeFrom(byte[] r3) throws InvalidProtocolBufferException;

        @CanIgnoreReturnValue
        Builder mergeFrom(byte[] r3, int r4, int r5) throws InvalidProtocolBufferException;

        @CanIgnoreReturnValue
        Builder mergeFrom(byte[] r3, int r4, int r5, ExtensionRegistryLite r6) throws InvalidProtocolBufferException;

        @CanIgnoreReturnValue
        Builder mergeFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException;
    }

    Parser<? extends MessageLite> getParserForType();

    int getSerializedSize();

    Builder newBuilderForType();

    Builder toBuilder();

    byte[] toByteArray();

    ByteString toByteString();

    void writeDelimitedTo(OutputStream r3) throws IOException;

    void writeTo(CodedOutputStream r3) throws IOException;

    void writeTo(OutputStream r3) throws IOException;
}
