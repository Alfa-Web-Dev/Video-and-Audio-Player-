package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.FilterInputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractMessageLite implements MessageLite {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f89388a;

    public static abstract class Builder<BuilderType extends Builder> implements MessageLite.Builder {

        static final class LimitedInputStream extends FilterInputStream {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f89389a;

            LimitedInputStream(InputStream r3, int r4) {
                super(r3);
                this.f89389a = r4;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() {
                return Math.min(super.available(), this.f89389a);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() {
                if (this.f89389a > 0) goto L6;
                return -1;
            L6:
                int r3 = super.read();
                if (r3 < 0) goto L9;
                this.f89389a--;
            L9:
                return r3;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long r3) {
                long r4 = super.skip(Math.min(r3, this.f89389a));
                if (r4 < 0) goto L5;
                this.f89389a = (int) (((long) this.f89389a) - r4);
            L5:
                return r4;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] r3, int r4, int r5) {
                int r6 = this.f89389a;
                if (r6 > 0) goto L6;
                return -1;
            L6:
                int r7 = super.read(r3, r4, Math.min(r5, r6));
                if (r7 < 0) goto L9;
                this.f89389a -= r7;
            L9:
                return r7;
            }
        }

        public Builder() {
        }

        protected static UninitializedMessageException f(MessageLite r3) {
            return new UninitializedMessageException(r3);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder
        public /* bridge */ /* synthetic */ MessageLite.Builder a(CodedInputStream r3, ExtensionRegistryLite r4) {
            return e(r3, r4);
        }

        public abstract Builder c();

        public /* bridge */ /* synthetic */ Object clone() {
            return c();
        }

        public abstract Builder e(CodedInputStream r3, ExtensionRegistryLite r4);
    }

    public AbstractMessageLite() {
        this.f89388a = 0;
    }

    UninitializedMessageException d() {
        return new UninitializedMessageException(this);
    }

    public void f(OutputStream r3) {
        int r4 = getSerializedSize();
        CodedOutputStream r5 = CodedOutputStream.J(r3, CodedOutputStream.u(CodedOutputStream.v(r4) + r4));
        r5.o0(r4);
        b(r5);
        r5.I();
    }
}
