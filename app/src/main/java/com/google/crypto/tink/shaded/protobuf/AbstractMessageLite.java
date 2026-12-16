package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractMessageLite;
import com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractMessageLite<MessageType extends AbstractMessageLite<MessageType, BuilderType>, BuilderType extends Builder<MessageType, BuilderType>> implements MessageLite {
    protected int memoizedHashCode;

    public static abstract class Builder<MessageType extends AbstractMessageLite<MessageType, BuilderType>, BuilderType extends Builder<MessageType, BuilderType>> implements MessageLite.Builder {

        static final class LimitedInputStream extends FilterInputStream {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f39989a;

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() {
                return Math.min(super.available(), this.f39989a);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() {
                if (this.f39989a > 0) goto L6;
                return -1;
            L6:
                int r3 = super.read();
                if (r3 < 0) goto L9;
                this.f39989a--;
            L9:
                return r3;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long r3) {
                int r4 = (int) super.skip(Math.min(r3, this.f39989a));
                if (r4 < 0) goto L6;
                this.f39989a -= r4;
            L6:
                return r4;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] r3, int r4, int r5) {
                int r6 = this.f39989a;
                if (r6 > 0) goto L6;
                return -1;
            L6:
                int r7 = super.read(r3, r4, Math.min(r5, r6));
                if (r7 < 0) goto L9;
                this.f39989a -= r7;
            L9:
                return r7;
            }
        }

        public Builder() {
        }

        private String e(String r4) {
            return "Reading " + getClass().getName() + " from a " + r4 + " threw an IOException (should never happen).";
        }

        protected static UninitializedMessageException m(MessageLite r3) {
            return new UninitializedMessageException(r3);
        }

        public abstract Builder c();

        public /* bridge */ /* synthetic */ Object clone() {
            return c();
        }

        protected abstract Builder f(AbstractMessageLite r3);

        public Builder g(CodedInputStream r3) {
            return h(r3, ExtensionRegistryLite.b());
        }

        public abstract Builder h(CodedInputStream r3, ExtensionRegistryLite r4);

        public Builder i(MessageLite r3) {
            if (getDefaultInstanceForType().getClass().isInstance(r3) == false) goto L7;
            return f((AbstractMessageLite) r3);
        L7:
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }

        public Builder j(byte[] r3) {
            return l(r3, 0, r3.length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder
        public /* bridge */ /* synthetic */ MessageLite.Builder k(CodedInputStream r3, ExtensionRegistryLite r4) {
            return h(r3, r4);
        }

        public Builder l(byte[] r3, int r4, int r5) {
            CodedInputStream r6 = CodedInputStream.m(r3, r4, r5);     // Catch: IOException -> L4 InvalidProtocolBufferException -> L6
            g(r6);     // Catch: IOException -> L4 InvalidProtocolBufferException -> L6
            r6.a(0);     // Catch: IOException -> L4 InvalidProtocolBufferException -> L6
            return this;
        L6:
            e = move-exception;
            throw e;
        L4:
            e = move-exception;
            throw new RuntimeException(e("byte array"), e);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder
        public /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(byte[] r3) {
            return j(r3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.MessageLite.Builder
        public /* bridge */ /* synthetic */ MessageLite.Builder p(MessageLite r3) {
            return i(r3);
        }
    }

    protected interface InternalOneOfEnum {
    }

    public AbstractMessageLite() {
        this.memoizedHashCode = 0;
    }

    private String d(String r4) {
        return "Serializing " + getClass().getName() + " to a " + r4 + " threw an IOException (should never happen).";
    }

    int a() {
        throw new UnsupportedOperationException();
    }

    int c(Schema r3) {
        int r4 = a();
        if (r4 != (-1)) goto L6;
        int r5 = r3.getSerializedSize(this);
        f(r5);
        return r5;
    L6:
        return r4;
    }

    UninitializedMessageException e() {
        return new UninitializedMessageException(this);
    }

    void f(int r3) {
        throw new UnsupportedOperationException();
    }

    public byte[] g() {
        byte[] r3 = new byte[getSerializedSize()];     // Catch: IOException -> L4
        CodedOutputStream r4 = CodedOutputStream.f0(r3);     // Catch: IOException -> L4
        b(r4);     // Catch: IOException -> L4
        r4.k();     // Catch: IOException -> L4
        return r3;
    L4:
        e = move-exception;
        throw new RuntimeException(d("byte array"), e);
    }

    public void h(OutputStream r3) {
        CodedOutputStream r4 = CodedOutputStream.e0(r3, CodedOutputStream.I(getSerializedSize()));
        b(r4);
        r4.b0();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.MessageLite
    public ByteString toByteString() {
        ByteString.CodedBuilder r3 = ByteString.G(getSerializedSize());     // Catch: IOException -> L4
        b(r3.b());     // Catch: IOException -> L4
        return r3.a();
    L4:
        e = move-exception;
        throw new RuntimeException(d("ByteString"), e);
    }
}
