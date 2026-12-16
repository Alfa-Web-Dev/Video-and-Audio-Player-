package gatewayprotocol.v1;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public final class PiiOuterClass {

    /* JADX INFO: renamed from: gatewayprotocol.v1.PiiOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81879a = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f81879a = r3;
            r3[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f81879a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f81879a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f81879a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f81879a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f81879a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f81879a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class Pii extends GeneratedMessageLite<Pii, Builder> implements PiiOrBuilder {
        public static final int ADVERTISING_ID_FIELD_NUMBER = 1;
        public static final int APPSET_ID_FIELD_NUMBER = 5;
        private static final Pii DEFAULT_INSTANCE = null;
        public static final int FID_FIELD_NUMBER = 4;
        public static final int OPEN_ADVERTISING_TRACKING_ID_FIELD_NUMBER = 3;
        private static volatile Parser<Pii> PARSER = null;
        public static final int VENDOR_ID_FIELD_NUMBER = 2;
        private ByteString advertisingId_;
        private String appsetId_;
        private int bitField0_;
        private String fid_;
        private ByteString openAdvertisingTrackingId_;
        private ByteString vendorId_;

        public static final class Builder extends GeneratedMessageLite.Builder<Pii, Builder> implements PiiOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearAdvertisingId() {
                copyOnWrite();
                Pii.access$200((Pii) this.instance);
                return this;
            }

            public Builder clearAppsetId() {
                copyOnWrite();
                Pii.access$1100((Pii) this.instance);
                return this;
            }

            public Builder clearFid() {
                copyOnWrite();
                Pii.access$800((Pii) this.instance);
                return this;
            }

            public Builder clearOpenAdvertisingTrackingId() {
                copyOnWrite();
                Pii.access$600((Pii) this.instance);
                return this;
            }

            public Builder clearVendorId() {
                copyOnWrite();
                Pii.access$400((Pii) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.PiiOuterClass.PiiOrBuilder
            public ByteString getAdvertisingId() {
                return ((Pii) this.instance).getAdvertisingId();
            }

            @Override // gatewayprotocol.v1.PiiOuterClass.PiiOrBuilder
            public String getAppsetId() {
                return ((Pii) this.instance).getAppsetId();
            }

            @Override // gatewayprotocol.v1.PiiOuterClass.PiiOrBuilder
            public ByteString getAppsetIdBytes() {
                return ((Pii) this.instance).getAppsetIdBytes();
            }

            @Override // gatewayprotocol.v1.PiiOuterClass.PiiOrBuilder
            public String getFid() {
                return ((Pii) this.instance).getFid();
            }

            @Override // gatewayprotocol.v1.PiiOuterClass.PiiOrBuilder
            public ByteString getFidBytes() {
                return ((Pii) this.instance).getFidBytes();
            }

            @Override // gatewayprotocol.v1.PiiOuterClass.PiiOrBuilder
            public ByteString getOpenAdvertisingTrackingId() {
                return ((Pii) this.instance).getOpenAdvertisingTrackingId();
            }

            @Override // gatewayprotocol.v1.PiiOuterClass.PiiOrBuilder
            public ByteString getVendorId() {
                return ((Pii) this.instance).getVendorId();
            }

            @Override // gatewayprotocol.v1.PiiOuterClass.PiiOrBuilder
            public boolean hasAppsetId() {
                return ((Pii) this.instance).hasAppsetId();
            }

            @Override // gatewayprotocol.v1.PiiOuterClass.PiiOrBuilder
            public boolean hasFid() {
                return ((Pii) this.instance).hasFid();
            }

            public Builder setAdvertisingId(ByteString r3) {
                copyOnWrite();
                Pii.access$100((Pii) this.instance, r3);
                return this;
            }

            public Builder setAppsetId(String r3) {
                copyOnWrite();
                Pii.access$1000((Pii) this.instance, r3);
                return this;
            }

            public Builder setAppsetIdBytes(ByteString r3) {
                copyOnWrite();
                Pii.access$1200((Pii) this.instance, r3);
                return this;
            }

            public Builder setFid(String r3) {
                copyOnWrite();
                Pii.access$700((Pii) this.instance, r3);
                return this;
            }

            public Builder setFidBytes(ByteString r3) {
                copyOnWrite();
                Pii.access$900((Pii) this.instance, r3);
                return this;
            }

            public Builder setOpenAdvertisingTrackingId(ByteString r3) {
                copyOnWrite();
                Pii.access$500((Pii) this.instance, r3);
                return this;
            }

            public Builder setVendorId(ByteString r3) {
                copyOnWrite();
                Pii.access$300((Pii) this.instance, r3);
                return this;
            }

            private Builder() {
                super(Pii.access$000());
            }
        }

        static {
            Pii r3 = new Pii();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(Pii.class, r3);
        }

        private Pii() {
            ByteString r3 = ByteString.EMPTY;
            this.advertisingId_ = r3;
            this.vendorId_ = r3;
            this.openAdvertisingTrackingId_ = r3;
            this.fid_ = "";
            this.appsetId_ = "";
        }

        static /* synthetic */ Pii access$000() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$100(Pii r3, ByteString r4) {
            r3.setAdvertisingId(r4);
        }

        static /* synthetic */ void access$1000(Pii r3, String r4) {
            r3.setAppsetId(r4);
        }

        static /* synthetic */ void access$1100(Pii r3) {
            r3.clearAppsetId();
        }

        static /* synthetic */ void access$1200(Pii r3, ByteString r4) {
            r3.setAppsetIdBytes(r4);
        }

        static /* synthetic */ void access$200(Pii r3) {
            r3.clearAdvertisingId();
        }

        static /* synthetic */ void access$300(Pii r3, ByteString r4) {
            r3.setVendorId(r4);
        }

        static /* synthetic */ void access$400(Pii r3) {
            r3.clearVendorId();
        }

        static /* synthetic */ void access$500(Pii r3, ByteString r4) {
            r3.setOpenAdvertisingTrackingId(r4);
        }

        static /* synthetic */ void access$600(Pii r3) {
            r3.clearOpenAdvertisingTrackingId();
        }

        static /* synthetic */ void access$700(Pii r3, String r4) {
            r3.setFid(r4);
        }

        static /* synthetic */ void access$800(Pii r3) {
            r3.clearFid();
        }

        static /* synthetic */ void access$900(Pii r3, ByteString r4) {
            r3.setFidBytes(r4);
        }

        private void clearAdvertisingId() {
            this.advertisingId_ = getDefaultInstance().getAdvertisingId();
        }

        private void clearAppsetId() {
            this.bitField0_ &= -3;
            this.appsetId_ = getDefaultInstance().getAppsetId();
        }

        private void clearFid() {
            this.bitField0_ &= -2;
            this.fid_ = getDefaultInstance().getFid();
        }

        private void clearOpenAdvertisingTrackingId() {
            this.openAdvertisingTrackingId_ = getDefaultInstance().getOpenAdvertisingTrackingId();
        }

        private void clearVendorId() {
            this.vendorId_ = getDefaultInstance().getVendorId();
        }

        public static Pii getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Pii parseDelimitedFrom(InputStream r3) throws IOException {
            return (Pii) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static Pii parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (Pii) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<Pii> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setAdvertisingId(ByteString r3) {
            r3.getClass();
            this.advertisingId_ = r3;
        }

        private void setAppsetId(String r3) {
            r3.getClass();
            this.bitField0_ |= 2;
            this.appsetId_ = r3;
        }

        private void setAppsetIdBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.appsetId_ = r3.toStringUtf8();
            this.bitField0_ |= 2;
        }

        private void setFid(String r3) {
            r3.getClass();
            this.bitField0_ |= 1;
            this.fid_ = r3;
        }

        private void setFidBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.fid_ = r3.toStringUtf8();
            this.bitField0_ |= 1;
        }

        private void setOpenAdvertisingTrackingId(ByteString r3) {
            r3.getClass();
            this.openAdvertisingTrackingId_ = r3;
        }

        private void setVendorId(ByteString r3) {
            r3.getClass();
            this.vendorId_ = r3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r7, Object r8, Object r9) {
            AnonymousClass1 r10 = null;
            switch(AnonymousClass1.f81879a[r7.ordinal()]) {
                case 1: goto L30;
                case 2: goto L28;
                case 3: goto L25;
                case 4: goto L24;
                case 5: goto L9;
                case 6: goto L8;
                case 7: goto L6;
                default: goto L5;
            };
        L6:
            return null;
        L9:
            Parser<Pii> r11 = PARSER;
            if (r11 == null) goto L12;
            return r11;
        L12:
            monitor-enter(Pii.class);
            Parser r12 = PARSER;     // Catch: Throwable -> L16
            if (r12 != null) goto L18;
            r12 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r12;     // Catch: Throwable -> L16
        L18:
            monitor-exit(Pii.class);     // Catch: Throwable -> L16
            return r12;
        L16:
            th = move-exception;
            throw th;
        L25:
            Pii r13 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r13, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\n\u0002\n\u0003\n\u0004ለ\u0000\u0005ለ\u0001", new Object[]{"bitField0_", "advertisingId_", "vendorId_", "openAdvertisingTrackingId_", "fid_", "appsetId_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r10);
        L30:
            return new Pii();
        }

        @Override // gatewayprotocol.v1.PiiOuterClass.PiiOrBuilder
        public ByteString getAdvertisingId() {
            return this.advertisingId_;
        }

        @Override // gatewayprotocol.v1.PiiOuterClass.PiiOrBuilder
        public String getAppsetId() {
            return this.appsetId_;
        }

        @Override // gatewayprotocol.v1.PiiOuterClass.PiiOrBuilder
        public ByteString getAppsetIdBytes() {
            return ByteString.copyFromUtf8(this.appsetId_);
        }

        @Override // gatewayprotocol.v1.PiiOuterClass.PiiOrBuilder
        public String getFid() {
            return this.fid_;
        }

        @Override // gatewayprotocol.v1.PiiOuterClass.PiiOrBuilder
        public ByteString getFidBytes() {
            return ByteString.copyFromUtf8(this.fid_);
        }

        @Override // gatewayprotocol.v1.PiiOuterClass.PiiOrBuilder
        public ByteString getOpenAdvertisingTrackingId() {
            return this.openAdvertisingTrackingId_;
        }

        @Override // gatewayprotocol.v1.PiiOuterClass.PiiOrBuilder
        public ByteString getVendorId() {
            return this.vendorId_;
        }

        @Override // gatewayprotocol.v1.PiiOuterClass.PiiOrBuilder
        public boolean hasAppsetId() {
            if ((this.bitField0_ & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.PiiOuterClass.PiiOrBuilder
        public boolean hasFid() {
            if ((this.bitField0_ & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        public static Builder newBuilder(Pii r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static Pii parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (Pii) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Pii parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (Pii) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Pii parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (Pii) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Pii parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (Pii) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Pii parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (Pii) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Pii parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (Pii) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Pii parseFrom(InputStream r3) throws IOException {
            return (Pii) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Pii parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (Pii) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Pii parseFrom(CodedInputStream r3) throws IOException {
            return (Pii) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Pii parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (Pii) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface PiiOrBuilder extends MessageLiteOrBuilder {
        ByteString getAdvertisingId();

        String getAppsetId();

        ByteString getAppsetIdBytes();

        String getFid();

        ByteString getFidBytes();

        ByteString getOpenAdvertisingTrackingId();

        ByteString getVendorId();

        boolean hasAppsetId();

        boolean hasFid();
    }

    static {
    }

    private PiiOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite r3) {
    }
}
