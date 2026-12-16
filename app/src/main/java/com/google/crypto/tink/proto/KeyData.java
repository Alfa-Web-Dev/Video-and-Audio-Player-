package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.AbstractMessageLite;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.CodedInputStream;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite;
import com.google.crypto.tink.shaded.protobuf.Internal;
import com.google.crypto.tink.shaded.protobuf.MessageLite;
import com.google.crypto.tink.shaded.protobuf.Parser;

/* JADX INFO: loaded from: classes4.dex */
public final class KeyData extends GeneratedMessageLite<KeyData, Builder> implements KeyDataOrBuilder {
    private static final KeyData DEFAULT_INSTANCE = null;
    public static final int KEY_MATERIAL_TYPE_FIELD_NUMBER = 3;
    private static volatile Parser<KeyData> PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int keyMaterialType_;
    private String typeUrl_;
    private ByteString value_;

    /* JADX INFO: renamed from: com.google.crypto.tink.proto.KeyData$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39900a = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f39900a = r3;
            r3[GeneratedMessageLite.MethodToInvoke.f40470d.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f39900a[GeneratedMessageLite.MethodToInvoke.f40471e.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f39900a[GeneratedMessageLite.MethodToInvoke.f40469c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f39900a[GeneratedMessageLite.MethodToInvoke.f40472f.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f39900a[GeneratedMessageLite.MethodToInvoke.f40473g.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f39900a[GeneratedMessageLite.MethodToInvoke.f40467a.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f39900a[GeneratedMessageLite.MethodToInvoke.f40468b.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class Builder extends GeneratedMessageLite.Builder<KeyData, Builder> implements KeyDataOrBuilder {
        /* synthetic */ Builder(u1 r3) {
            this();
        }

        public Builder B(KeyMaterialType r3) {
            r();
            KeyData.T((KeyData) this.f40456b, r3);
            return this;
        }

        public Builder C(String r3) {
            r();
            KeyData.U((KeyData) this.f40456b, r3);
            return this;
        }

        public Builder D(ByteString r3) {
            r();
            KeyData.V((KeyData) this.f40456b, r3);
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
            super(KeyData.W());
        }
    }

    public static final enum KeyMaterialType extends Enum<KeyMaterialType> implements Internal.EnumLite {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final KeyMaterialType f39901b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final KeyMaterialType f39902c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final KeyMaterialType f39903d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final KeyMaterialType f39904e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final KeyMaterialType f39905f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final KeyMaterialType f39906g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Internal.EnumLiteMap f39907h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final /* synthetic */ KeyMaterialType[] f39908i = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f39909a;

        private static final class KeyMaterialTypeVerifier implements Internal.EnumVerifier {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final Internal.EnumVerifier f39910a = null;

            static {
                f39910a = new KeyMaterialTypeVerifier();
            }

            private KeyMaterialTypeVerifier() {
            }

            @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier
            public boolean isInRange(int r3) {
                if (KeyMaterialType.f(r3) == null) goto L6;
                return true;
            L6:
                return false;
            }
        }

        static {
            f39901b = new KeyMaterialType("UNKNOWN_KEYMATERIAL", 0, 0);
            f39902c = new KeyMaterialType("SYMMETRIC", 1, 1);
            f39903d = new KeyMaterialType("ASYMMETRIC_PRIVATE", 2, 2);
            f39904e = new KeyMaterialType("ASYMMETRIC_PUBLIC", 3, 3);
            f39905f = new KeyMaterialType("REMOTE", 4, 4);
            f39906g = new KeyMaterialType("UNRECOGNIZED", 5, -1);
            f39908i = d();
            f39907h = new AnonymousClass1();
        }

        private KeyMaterialType(String r3, int r4, int r5) {
            super(r3, r4);
            this.f39909a = r5;
        }

        private static /* synthetic */ KeyMaterialType[] d() {
            return new KeyMaterialType[]{f39901b, f39902c, f39903d, f39904e, f39905f, f39906g};
        }

        public static KeyMaterialType f(int r3) {
            if (r3 == 0) goto L22;
            if (r3 == 1) goto L20;
            if (r3 == 2) goto L18;
            if (r3 == 3) goto L16;
            if (r3 == 4) goto L14;
            return null;
        L14:
            return f39905f;
        L16:
            return f39904e;
        L18:
            return f39903d;
        L20:
            return f39902c;
        L22:
            return f39901b;
        }

        public static KeyMaterialType valueOf(String r3) {
            return (KeyMaterialType) Enum.valueOf(KeyMaterialType.class, r3);
        }

        public static KeyMaterialType[] values() {
            return (KeyMaterialType[]) f39908i.clone();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == f39906g) goto L7;
            return this.f39909a;
        L7:
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    static {
        KeyData r3 = new KeyData();
        DEFAULT_INSTANCE = r3;
        GeneratedMessageLite.Q(KeyData.class, r3);
    }

    private KeyData() {
        this.typeUrl_ = "";
        this.value_ = ByteString.f40052b;
    }

    static /* bridge */ /* synthetic */ void T(KeyData r3, KeyMaterialType r4) {
        r3.c0(r4);
    }

    static /* bridge */ /* synthetic */ void U(KeyData r3, String r4) {
        r3.d0(r4);
    }

    static /* bridge */ /* synthetic */ void V(KeyData r3, ByteString r4) {
        r3.e0(r4);
    }

    static /* bridge */ /* synthetic */ KeyData W() {
        return DEFAULT_INSTANCE;
    }

    public static KeyData X() {
        return DEFAULT_INSTANCE;
    }

    public static Builder b0() {
        return (Builder) DEFAULT_INSTANCE.r();
    }

    private void c0(KeyMaterialType r3) {
        this.keyMaterialType_ = r3.getNumber();
    }

    private void d0(String r3) {
        r3.getClass();
        this.typeUrl_ = r3;
    }

    private void e0(ByteString r3) {
        r3.getClass();
        this.value_ = r3;
    }

    public KeyMaterialType Y() {
        KeyMaterialType r3 = KeyMaterialType.f(this.keyMaterialType_);
        if (r3 == null) goto L5;
        return r3;
    L5:
        return KeyMaterialType.f39906g;
    }

    public String Z() {
        return this.typeUrl_;
    }

    public ByteString a0() {
        return this.value_;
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
        u1 r6 = null;
        switch(AnonymousClass1.f39900a[r3.ordinal()]) {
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
        Parser<KeyData> r7 = PARSER;
        if (r7 == null) goto L10;
        return r7;
    L10:
        monitor-enter(KeyData.class);
        Parser r8 = PARSER;     // Catch: Throwable -> L14
        if (r8 != null) goto L16;
        r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L14
        PARSER = r8;     // Catch: Throwable -> L14
    L16:
        monitor-exit(KeyData.class);     // Catch: Throwable -> L14
        return r8;
    L14:
        th = move-exception;
        throw th;
    L23:
        KeyData r9 = DEFAULT_INSTANCE;
        return GeneratedMessageLite.H(r9, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "keyMaterialType_"});
    L6:
        return (byte) 1;
    L22:
        return DEFAULT_INSTANCE;
    L26:
        return new Builder(r6);
    L28:
        return new KeyData();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite, com.google.crypto.tink.shaded.protobuf.MessageLite
    public /* bridge */ /* synthetic */ MessageLite.Builder toBuilder() {
        return super.S();
    }
}
