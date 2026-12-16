package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.AbstractMessageLite;
import com.google.crypto.tink.shaded.protobuf.CodedInputStream;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.Internal;
import com.google.crypto.tink.shaded.protobuf.MessageLite;
import com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder;
import com.google.crypto.tink.shaded.protobuf.Parser;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class Keyset extends GeneratedMessageLite<Keyset, Builder> implements KeysetOrBuilder {
    private static final Keyset DEFAULT_INSTANCE = null;
    public static final int KEY_FIELD_NUMBER = 2;
    private static volatile Parser<Keyset> PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private Internal.ProtobufList<Key> key_;
    private int primaryKeyId_;

    /* JADX INFO: renamed from: com.google.crypto.tink.proto.Keyset$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39922a = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f39922a = r3;
            r3[GeneratedMessageLite.MethodToInvoke.f40470d.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f39922a[GeneratedMessageLite.MethodToInvoke.f40471e.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f39922a[GeneratedMessageLite.MethodToInvoke.f40469c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f39922a[GeneratedMessageLite.MethodToInvoke.f40472f.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f39922a[GeneratedMessageLite.MethodToInvoke.f40473g.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f39922a[GeneratedMessageLite.MethodToInvoke.f40467a.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f39922a[GeneratedMessageLite.MethodToInvoke.f40468b.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class Builder extends GeneratedMessageLite.Builder<Keyset, Builder> implements KeysetOrBuilder {
        /* synthetic */ Builder(x1 r3) {
            this();
        }

        public Builder B(Key r3) {
            r();
            Keyset.T((Keyset) this.f40456b, r3);
            return this;
        }

        public Builder C(int r3) {
            r();
            Keyset.U((Keyset) this.f40456b, r3);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder
        public /* bridge */ /* synthetic */ MessageLite build() {
            return super.n();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder
        public /* bridge */ /* synthetic */ MessageLite buildPartial() {
            return super.o();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
            return super.q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        public /* bridge */ /* synthetic */ Object clone() {
            return super.q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        protected /* bridge */ /* synthetic */ AbstractMessageLite.Builder f(AbstractMessageLite r3) {
            return super.u((GeneratedMessageLite) r3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        public /* bridge */ /* synthetic */ MessageLite getDefaultInstanceForType() {
            return super.t();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        public /* bridge */ /* synthetic */ AbstractMessageLite.Builder h(CodedInputStream r3, ExtensionRegistryLite r4) {
            return super.v(r3, r4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder
        public /* bridge */ /* synthetic */ MessageLite.Builder k(CodedInputStream r3, ExtensionRegistryLite r4) {
            return super.v(r3, r4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
        public /* bridge */ /* synthetic */ AbstractMessageLite.Builder l(byte[] r3, int r4, int r5) {
            return super.x(r3, r4, r5);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder
        public /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(byte[] r3) {
            return super.j(r3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder
        public /* bridge */ /* synthetic */ MessageLite.Builder p(MessageLite r3) {
            return super.i(r3);
        }

        private Builder() {
            super(Keyset.V());
        }
    }

    public static final class Key extends GeneratedMessageLite<Key, Builder> implements KeyOrBuilder {
        private static final Key DEFAULT_INSTANCE = null;
        public static final int KEY_DATA_FIELD_NUMBER = 1;
        public static final int KEY_ID_FIELD_NUMBER = 3;
        public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
        private static volatile Parser<Key> PARSER = null;
        public static final int STATUS_FIELD_NUMBER = 2;
        private int bitField0_;
        private KeyData keyData_;
        private int keyId_;
        private int outputPrefixType_;
        private int status_;

        public static final class Builder extends GeneratedMessageLite.Builder<Key, Builder> implements KeyOrBuilder {
            /* synthetic */ Builder(x1 r3) {
                this();
            }

            public Builder B(KeyData.Builder r3) {
                r();
                Key.T((Key) this.f40456b, (KeyData) r3.n());
                return this;
            }

            public Builder C(KeyData r3) {
                r();
                Key.T((Key) this.f40456b, r3);
                return this;
            }

            public Builder D(int r3) {
                r();
                Key.U((Key) this.f40456b, r3);
                return this;
            }

            public Builder E(OutputPrefixType r3) {
                r();
                Key.V((Key) this.f40456b, r3);
                return this;
            }

            public Builder F(KeyStatusType r3) {
                r();
                Key.W((Key) this.f40456b, r3);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite build() {
                return super.n();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite buildPartial() {
                return super.o();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder c() {
                return super.q();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ Object clone() {
                return super.q();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
            protected /* bridge */ /* synthetic */ AbstractMessageLite.Builder f(AbstractMessageLite r3) {
                return super.u((GeneratedMessageLite) r3);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
            public /* bridge */ /* synthetic */ MessageLite getDefaultInstanceForType() {
                return super.t();
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder h(CodedInputStream r3, ExtensionRegistryLite r4) {
                return super.v(r3, r4);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite.Builder k(CodedInputStream r3, ExtensionRegistryLite r4) {
                return super.v(r3, r4);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder
            public /* bridge */ /* synthetic */ AbstractMessageLite.Builder l(byte[] r3, int r4, int r5) {
                return super.x(r3, r4, r5);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite.Builder mergeFrom(byte[] r3) {
                return super.j(r3);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.AbstractMessageLite.Builder, com.google.crypto.tink.shaded.protobuf.MessageLite.Builder
            public /* bridge */ /* synthetic */ MessageLite.Builder p(MessageLite r3) {
                return super.i(r3);
            }

            private Builder() {
                super(Key.X());
            }
        }

        static {
            Key r3 = new Key();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.Q(Key.class, r3);
        }

        private Key() {
        }

        static /* bridge */ /* synthetic */ void T(Key r3, KeyData r4) {
            r3.d0(r4);
        }

        static /* bridge */ /* synthetic */ void U(Key r3, int r4) {
            r3.e0(r4);
        }

        static /* bridge */ /* synthetic */ void V(Key r3, OutputPrefixType r4) {
            r3.f0(r4);
        }

        static /* bridge */ /* synthetic */ void W(Key r3, KeyStatusType r4) {
            r3.g0(r4);
        }

        static /* bridge */ /* synthetic */ Key X() {
            return DEFAULT_INSTANCE;
        }

        public static Builder c0() {
            return (Builder) DEFAULT_INSTANCE.r();
        }

        private void d0(KeyData r3) {
            r3.getClass();
            this.keyData_ = r3;
            this.bitField0_ |= 1;
        }

        private void e0(int r3) {
            this.keyId_ = r3;
        }

        private void f0(OutputPrefixType r3) {
            this.outputPrefixType_ = r3.getNumber();
        }

        private void g0(KeyStatusType r3) {
            this.status_ = r3.getNumber();
        }

        public KeyData Y() {
            KeyData r3 = this.keyData_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return KeyData.X();
        }

        public int Z() {
            return this.keyId_;
        }

        public OutputPrefixType a0() {
            OutputPrefixType r3 = OutputPrefixType.f(this.outputPrefixType_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return OutputPrefixType.f39947h;
        }

        public KeyStatusType b0() {
            KeyStatusType r3 = KeyStatusType.f(this.status_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return KeyStatusType.f39915f;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
        public /* bridge */ /* synthetic */ MessageLite getDefaultInstanceForType() {
            return super.x();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
            return super.G();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
        protected final Object t(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            x1 r6 = null;
            switch(AnonymousClass1.f39922a[r3.ordinal()]) {
                case 1: goto L28;
                case 2: goto L26;
                case 3: goto L23;
                case 4: goto L22;
                case 5: goto L7;
                case 6: goto L6;
                default: goto L4;
            };
        L4:
            throw null;
        L7:
            Parser<Key> r7 = PARSER;
            if (r7 == null) goto L10;
            return r7;
        L10:
            monitor-enter(Key.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L14
            if (r8 != null) goto L16;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L14
            PARSER = r8;     // Catch: Throwable -> L14
        L16:
            monitor-exit(Key.class);     // Catch: Throwable -> L14
            return r8;
        L14:
            th = move-exception;
            throw th;
        L23:
            Key r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.H(r9, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\u000b\u0004\f", new Object[]{"bitField0_", "keyData_", "status_", "keyId_", "outputPrefixType_"});
        L6:
            return (byte) 1;
        L22:
            return DEFAULT_INSTANCE;
        L26:
            return new Builder(r6);
        L28:
            return new Key();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLite
        public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
            return super.S();
        }
    }

    public interface KeyOrBuilder extends MessageLiteOrBuilder {
    }

    static {
        Keyset r3 = new Keyset();
        DEFAULT_INSTANCE = r3;
        GeneratedMessageLite.Q(Keyset.class, r3);
    }

    private Keyset() {
        this.key_ = GeneratedMessageLite.v();
    }

    static /* bridge */ /* synthetic */ void T(Keyset r3, Key r4) {
        r3.W(r4);
    }

    static /* bridge */ /* synthetic */ void U(Keyset r3, int r4) {
        r3.e0(r4);
    }

    static /* bridge */ /* synthetic */ Keyset V() {
        return DEFAULT_INSTANCE;
    }

    private void W(Key r3) {
        r3.getClass();
        X();
        this.key_.add(r3);
    }

    private void X() {
        Internal.ProtobufList<Key> r3 = this.key_;
        if (r3.isModifiable() == true) goto L6;
        this.key_ = GeneratedMessageLite.F(r3);
        return;
    }

    public static Builder b0() {
        return (Builder) DEFAULT_INSTANCE.r();
    }

    public static Keyset c0(InputStream r3, ExtensionRegistryLite r4) {
        return (Keyset) GeneratedMessageLite.L(DEFAULT_INSTANCE, r3, r4);
    }

    public static Keyset d0(byte[] r3, ExtensionRegistryLite r4) {
        return (Keyset) GeneratedMessageLite.M(DEFAULT_INSTANCE, r3, r4);
    }

    private void e0(int r3) {
        this.primaryKeyId_ = r3;
    }

    public int Y() {
        return this.key_.size();
    }

    public List Z() {
        return this.key_;
    }

    public int a0() {
        return this.primaryKeyId_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLiteOrBuilder
    public /* bridge */ /* synthetic */ MessageLite getDefaultInstanceForType() {
        return super.x();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLite
    public /* bridge */ /* synthetic */ MessageLite.Builder newBuilderForType() {
        return super.G();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite
    protected final Object t(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
        x1 r6 = null;
        switch(AnonymousClass1.f39922a[r3.ordinal()]) {
            case 1: goto L28;
            case 2: goto L26;
            case 3: goto L23;
            case 4: goto L22;
            case 5: goto L7;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        throw null;
    L7:
        Parser<Keyset> r7 = PARSER;
        if (r7 == null) goto L10;
        return r7;
    L10:
        monitor-enter(Keyset.class);
        Parser r8 = PARSER;     // Catch: Throwable -> L14
        if (r8 != null) goto L16;
        r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L14
        PARSER = r8;     // Catch: Throwable -> L14
    L16:
        monitor-exit(Keyset.class);     // Catch: Throwable -> L14
        return r8;
    L14:
        th = move-exception;
        throw th;
    L23:
        Keyset r9 = DEFAULT_INSTANCE;
        return GeneratedMessageLite.H(r9, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "key_", Key.class});
    L6:
        return (byte) 1;
    L22:
        return DEFAULT_INSTANCE;
    L26:
        return new Builder(r6);
    L28:
        return new Keyset();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLite
    public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
        return super.S();
    }
}
