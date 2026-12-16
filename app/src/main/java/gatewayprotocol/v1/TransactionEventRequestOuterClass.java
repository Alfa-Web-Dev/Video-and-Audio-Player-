package gatewayprotocol.v1;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.Timestamp;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class TransactionEventRequestOuterClass {

    /* JADX INFO: renamed from: gatewayprotocol.v1.TransactionEventRequestOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81890a = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f81890a = r3;
            r3[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f81890a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f81890a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f81890a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f81890a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f81890a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f81890a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final enum StoreKitVersion extends Enum<StoreKitVersion> implements Internal.EnumLite {
        private static final /* synthetic */ StoreKitVersion[] $VALUES = null;
        public static final StoreKitVersion STORE_KIT_VERSION_1 = null;
        public static final int STORE_KIT_VERSION_1_VALUE = 1;
        public static final StoreKitVersion STORE_KIT_VERSION_2 = null;
        public static final int STORE_KIT_VERSION_2_VALUE = 2;
        public static final StoreKitVersion STORE_KIT_VERSION_UNSPECIFIED = null;
        public static final int STORE_KIT_VERSION_UNSPECIFIED_VALUE = 0;
        public static final StoreKitVersion UNRECOGNIZED = null;
        private static final Internal.EnumLiteMap<StoreKitVersion> internalValueMap = null;
        private final int value;

        private static final class StoreKitVersionVerifier implements Internal.EnumVerifier {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final Internal.EnumVerifier f81891a = null;

            static {
                f81891a = new StoreKitVersionVerifier();
            }

            private StoreKitVersionVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int r3) {
                if (StoreKitVersion.forNumber(r3) == null) goto L6;
                return true;
            L6:
                return false;
            }
        }

        private static /* synthetic */ StoreKitVersion[] $values() {
            return new StoreKitVersion[]{STORE_KIT_VERSION_UNSPECIFIED, STORE_KIT_VERSION_1, STORE_KIT_VERSION_2, UNRECOGNIZED};
        }

        static {
            STORE_KIT_VERSION_UNSPECIFIED = new StoreKitVersion("STORE_KIT_VERSION_UNSPECIFIED", 0, 0);
            STORE_KIT_VERSION_1 = new StoreKitVersion("STORE_KIT_VERSION_1", 1, 1);
            STORE_KIT_VERSION_2 = new StoreKitVersion("STORE_KIT_VERSION_2", 2, 2);
            UNRECOGNIZED = new StoreKitVersion("UNRECOGNIZED", 3, -1);
            $VALUES = $values();
            internalValueMap = new AnonymousClass1();
        }

        private StoreKitVersion(String r3, int r4, int r5) {
            super(r3, r4);
            this.value = r5;
        }

        public static StoreKitVersion forNumber(int r3) {
            if (r3 == 0) goto L14;
            if (r3 == 1) goto L12;
            if (r3 == 2) goto L10;
            return null;
        L10:
            return STORE_KIT_VERSION_2;
        L12:
            return STORE_KIT_VERSION_1;
        L14:
            return STORE_KIT_VERSION_UNSPECIFIED;
        }

        public static Internal.EnumLiteMap<StoreKitVersion> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return StoreKitVersionVerifier.f81891a;
        }

        public static StoreKitVersion valueOf(String r3) {
            return (StoreKitVersion) Enum.valueOf(StoreKitVersion.class, r3);
        }

        public static StoreKitVersion[] values() {
            return (StoreKitVersion[]) $VALUES.clone();
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) goto L7;
            return this.value;
        L7:
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static StoreKitVersion valueOf(int r3) {
            return forNumber(r3);
        }
    }

    public static final enum StoreType extends Enum<StoreType> implements Internal.EnumLite {
        private static final /* synthetic */ StoreType[] $VALUES = null;
        public static final StoreType STORE_TYPE_APPLE_APP_STORE = null;
        public static final int STORE_TYPE_APPLE_APP_STORE_VALUE = 2;
        public static final StoreType STORE_TYPE_CUSTOM = null;
        public static final int STORE_TYPE_CUSTOM_VALUE = 1;
        public static final StoreType STORE_TYPE_GOOGLE_PLAY = null;
        public static final int STORE_TYPE_GOOGLE_PLAY_VALUE = 3;
        public static final StoreType STORE_TYPE_UNSPECIFIED = null;
        public static final int STORE_TYPE_UNSPECIFIED_VALUE = 0;
        public static final StoreType UNRECOGNIZED = null;
        private static final Internal.EnumLiteMap<StoreType> internalValueMap = null;
        private final int value;

        private static final class StoreTypeVerifier implements Internal.EnumVerifier {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final Internal.EnumVerifier f81892a = null;

            static {
                f81892a = new StoreTypeVerifier();
            }

            private StoreTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int r3) {
                if (StoreType.forNumber(r3) == null) goto L6;
                return true;
            L6:
                return false;
            }
        }

        private static /* synthetic */ StoreType[] $values() {
            return new StoreType[]{STORE_TYPE_UNSPECIFIED, STORE_TYPE_CUSTOM, STORE_TYPE_APPLE_APP_STORE, STORE_TYPE_GOOGLE_PLAY, UNRECOGNIZED};
        }

        static {
            STORE_TYPE_UNSPECIFIED = new StoreType("STORE_TYPE_UNSPECIFIED", 0, 0);
            STORE_TYPE_CUSTOM = new StoreType("STORE_TYPE_CUSTOM", 1, 1);
            STORE_TYPE_APPLE_APP_STORE = new StoreType("STORE_TYPE_APPLE_APP_STORE", 2, 2);
            STORE_TYPE_GOOGLE_PLAY = new StoreType("STORE_TYPE_GOOGLE_PLAY", 3, 3);
            UNRECOGNIZED = new StoreType("UNRECOGNIZED", 4, -1);
            $VALUES = $values();
            internalValueMap = new AnonymousClass1();
        }

        private StoreType(String r3, int r4, int r5) {
            super(r3, r4);
            this.value = r5;
        }

        public static StoreType forNumber(int r3) {
            if (r3 == 0) goto L18;
            if (r3 == 1) goto L16;
            if (r3 == 2) goto L14;
            if (r3 == 3) goto L12;
            return null;
        L12:
            return STORE_TYPE_GOOGLE_PLAY;
        L14:
            return STORE_TYPE_APPLE_APP_STORE;
        L16:
            return STORE_TYPE_CUSTOM;
        L18:
            return STORE_TYPE_UNSPECIFIED;
        }

        public static Internal.EnumLiteMap<StoreType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return StoreTypeVerifier.f81892a;
        }

        public static StoreType valueOf(String r3) {
            return (StoreType) Enum.valueOf(StoreType.class, r3);
        }

        public static StoreType[] values() {
            return (StoreType[]) $VALUES.clone();
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) goto L7;
            return this.value;
        L7:
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static StoreType valueOf(int r3) {
            return forNumber(r3);
        }
    }

    public static final class TransactionData extends GeneratedMessageLite<TransactionData, Builder> implements TransactionDataOrBuilder {
        private static final TransactionData DEFAULT_INSTANCE = null;
        public static final int EVENT_ID_FIELD_NUMBER = 3;
        public static final int JWS_REPRESENTATION_FIELD_NUMBER = 9;
        private static volatile Parser<TransactionData> PARSER = null;
        public static final int PRODUCT_FIELD_NUMBER = 5;
        public static final int PRODUCT_ID_FIELD_NUMBER = 2;
        public static final int RECEIPT_FIELD_NUMBER = 7;
        public static final int SIGNATURE_FIELD_NUMBER = 10;
        public static final int TIMESTAMP_FIELD_NUMBER = 1;
        public static final int TRANSACTION_FIELD_NUMBER = 6;
        public static final int TRANSACTION_ID_FIELD_NUMBER = 4;
        public static final int TRANSACTION_STATE_FIELD_NUMBER = 8;
        private int bitField0_;
        private ByteString eventId_;
        private String jwsRepresentation_;
        private String productId_;
        private String product_;
        private String receipt_;
        private String signature_;
        private Timestamp timestamp_;
        private String transactionId_;
        private int transactionState_;
        private String transaction_;

        public static final class Builder extends GeneratedMessageLite.Builder<TransactionData, Builder> implements TransactionDataOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearEventId() {
                copyOnWrite();
                TransactionData.access$800((TransactionData) this.instance);
                return this;
            }

            public Builder clearJwsRepresentation() {
                copyOnWrite();
                TransactionData.access$2500((TransactionData) this.instance);
                return this;
            }

            public Builder clearProduct() {
                copyOnWrite();
                TransactionData.access$1300((TransactionData) this.instance);
                return this;
            }

            public Builder clearProductId() {
                copyOnWrite();
                TransactionData.access$500((TransactionData) this.instance);
                return this;
            }

            @Deprecated
            public Builder clearReceipt() {
                copyOnWrite();
                TransactionData.access$1900((TransactionData) this.instance);
                return this;
            }

            public Builder clearSignature() {
                copyOnWrite();
                TransactionData.access$2800((TransactionData) this.instance);
                return this;
            }

            public Builder clearTimestamp() {
                copyOnWrite();
                TransactionData.access$300((TransactionData) this.instance);
                return this;
            }

            public Builder clearTransaction() {
                copyOnWrite();
                TransactionData.access$1600((TransactionData) this.instance);
                return this;
            }

            public Builder clearTransactionId() {
                copyOnWrite();
                TransactionData.access$1000((TransactionData) this.instance);
                return this;
            }

            public Builder clearTransactionState() {
                copyOnWrite();
                TransactionData.access$2300((TransactionData) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
            public ByteString getEventId() {
                return ((TransactionData) this.instance).getEventId();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
            public String getJwsRepresentation() {
                return ((TransactionData) this.instance).getJwsRepresentation();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
            public ByteString getJwsRepresentationBytes() {
                return ((TransactionData) this.instance).getJwsRepresentationBytes();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
            public String getProduct() {
                return ((TransactionData) this.instance).getProduct();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
            public ByteString getProductBytes() {
                return ((TransactionData) this.instance).getProductBytes();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
            public String getProductId() {
                return ((TransactionData) this.instance).getProductId();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
            public ByteString getProductIdBytes() {
                return ((TransactionData) this.instance).getProductIdBytes();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
            @Deprecated
            public String getReceipt() {
                return ((TransactionData) this.instance).getReceipt();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
            @Deprecated
            public ByteString getReceiptBytes() {
                return ((TransactionData) this.instance).getReceiptBytes();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
            public String getSignature() {
                return ((TransactionData) this.instance).getSignature();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
            public ByteString getSignatureBytes() {
                return ((TransactionData) this.instance).getSignatureBytes();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
            public Timestamp getTimestamp() {
                return ((TransactionData) this.instance).getTimestamp();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
            public String getTransaction() {
                return ((TransactionData) this.instance).getTransaction();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
            public ByteString getTransactionBytes() {
                return ((TransactionData) this.instance).getTransactionBytes();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
            public String getTransactionId() {
                return ((TransactionData) this.instance).getTransactionId();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
            public ByteString getTransactionIdBytes() {
                return ((TransactionData) this.instance).getTransactionIdBytes();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
            public TransactionState getTransactionState() {
                return ((TransactionData) this.instance).getTransactionState();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
            public int getTransactionStateValue() {
                return ((TransactionData) this.instance).getTransactionStateValue();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
            public boolean hasJwsRepresentation() {
                return ((TransactionData) this.instance).hasJwsRepresentation();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
            @Deprecated
            public boolean hasReceipt() {
                return ((TransactionData) this.instance).hasReceipt();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
            public boolean hasSignature() {
                return ((TransactionData) this.instance).hasSignature();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
            public boolean hasTimestamp() {
                return ((TransactionData) this.instance).hasTimestamp();
            }

            public Builder mergeTimestamp(Timestamp r3) {
                copyOnWrite();
                TransactionData.access$200((TransactionData) this.instance, r3);
                return this;
            }

            public Builder setEventId(ByteString r3) {
                copyOnWrite();
                TransactionData.access$700((TransactionData) this.instance, r3);
                return this;
            }

            public Builder setJwsRepresentation(String r3) {
                copyOnWrite();
                TransactionData.access$2400((TransactionData) this.instance, r3);
                return this;
            }

            public Builder setJwsRepresentationBytes(ByteString r3) {
                copyOnWrite();
                TransactionData.access$2600((TransactionData) this.instance, r3);
                return this;
            }

            public Builder setProduct(String r3) {
                copyOnWrite();
                TransactionData.access$1200((TransactionData) this.instance, r3);
                return this;
            }

            public Builder setProductBytes(ByteString r3) {
                copyOnWrite();
                TransactionData.access$1400((TransactionData) this.instance, r3);
                return this;
            }

            public Builder setProductId(String r3) {
                copyOnWrite();
                TransactionData.access$400((TransactionData) this.instance, r3);
                return this;
            }

            public Builder setProductIdBytes(ByteString r3) {
                copyOnWrite();
                TransactionData.access$600((TransactionData) this.instance, r3);
                return this;
            }

            @Deprecated
            public Builder setReceipt(String r3) {
                copyOnWrite();
                TransactionData.access$1800((TransactionData) this.instance, r3);
                return this;
            }

            @Deprecated
            public Builder setReceiptBytes(ByteString r3) {
                copyOnWrite();
                TransactionData.access$2000((TransactionData) this.instance, r3);
                return this;
            }

            public Builder setSignature(String r3) {
                copyOnWrite();
                TransactionData.access$2700((TransactionData) this.instance, r3);
                return this;
            }

            public Builder setSignatureBytes(ByteString r3) {
                copyOnWrite();
                TransactionData.access$2900((TransactionData) this.instance, r3);
                return this;
            }

            public Builder setTimestamp(Timestamp r3) {
                copyOnWrite();
                TransactionData.access$100((TransactionData) this.instance, r3);
                return this;
            }

            public Builder setTransaction(String r3) {
                copyOnWrite();
                TransactionData.access$1500((TransactionData) this.instance, r3);
                return this;
            }

            public Builder setTransactionBytes(ByteString r3) {
                copyOnWrite();
                TransactionData.access$1700((TransactionData) this.instance, r3);
                return this;
            }

            public Builder setTransactionId(String r3) {
                copyOnWrite();
                TransactionData.access$900((TransactionData) this.instance, r3);
                return this;
            }

            public Builder setTransactionIdBytes(ByteString r3) {
                copyOnWrite();
                TransactionData.access$1100((TransactionData) this.instance, r3);
                return this;
            }

            public Builder setTransactionState(TransactionState r3) {
                copyOnWrite();
                TransactionData.access$2200((TransactionData) this.instance, r3);
                return this;
            }

            public Builder setTransactionStateValue(int r3) {
                copyOnWrite();
                TransactionData.access$2100((TransactionData) this.instance, r3);
                return this;
            }

            private Builder() {
                super(TransactionData.access$000());
            }

            public Builder setTimestamp(Timestamp.Builder r3) {
                copyOnWrite();
                TransactionData.access$100((TransactionData) this.instance, r3.build());
                return this;
            }
        }

        static {
            TransactionData r3 = new TransactionData();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(TransactionData.class, r3);
        }

        private TransactionData() {
            this.productId_ = "";
            this.eventId_ = ByteString.EMPTY;
            this.transactionId_ = "";
            this.product_ = "";
            this.transaction_ = "";
            this.receipt_ = "";
            this.jwsRepresentation_ = "";
            this.signature_ = "";
        }

        static /* synthetic */ TransactionData access$000() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$100(TransactionData r3, Timestamp r4) {
            r3.setTimestamp(r4);
        }

        static /* synthetic */ void access$1000(TransactionData r3) {
            r3.clearTransactionId();
        }

        static /* synthetic */ void access$1100(TransactionData r3, ByteString r4) {
            r3.setTransactionIdBytes(r4);
        }

        static /* synthetic */ void access$1200(TransactionData r3, String r4) {
            r3.setProduct(r4);
        }

        static /* synthetic */ void access$1300(TransactionData r3) {
            r3.clearProduct();
        }

        static /* synthetic */ void access$1400(TransactionData r3, ByteString r4) {
            r3.setProductBytes(r4);
        }

        static /* synthetic */ void access$1500(TransactionData r3, String r4) {
            r3.setTransaction(r4);
        }

        static /* synthetic */ void access$1600(TransactionData r3) {
            r3.clearTransaction();
        }

        static /* synthetic */ void access$1700(TransactionData r3, ByteString r4) {
            r3.setTransactionBytes(r4);
        }

        static /* synthetic */ void access$1800(TransactionData r3, String r4) {
            r3.setReceipt(r4);
        }

        static /* synthetic */ void access$1900(TransactionData r3) {
            r3.clearReceipt();
        }

        static /* synthetic */ void access$200(TransactionData r3, Timestamp r4) {
            r3.mergeTimestamp(r4);
        }

        static /* synthetic */ void access$2000(TransactionData r3, ByteString r4) {
            r3.setReceiptBytes(r4);
        }

        static /* synthetic */ void access$2100(TransactionData r3, int r4) {
            r3.setTransactionStateValue(r4);
        }

        static /* synthetic */ void access$2200(TransactionData r3, TransactionState r4) {
            r3.setTransactionState(r4);
        }

        static /* synthetic */ void access$2300(TransactionData r3) {
            r3.clearTransactionState();
        }

        static /* synthetic */ void access$2400(TransactionData r3, String r4) {
            r3.setJwsRepresentation(r4);
        }

        static /* synthetic */ void access$2500(TransactionData r3) {
            r3.clearJwsRepresentation();
        }

        static /* synthetic */ void access$2600(TransactionData r3, ByteString r4) {
            r3.setJwsRepresentationBytes(r4);
        }

        static /* synthetic */ void access$2700(TransactionData r3, String r4) {
            r3.setSignature(r4);
        }

        static /* synthetic */ void access$2800(TransactionData r3) {
            r3.clearSignature();
        }

        static /* synthetic */ void access$2900(TransactionData r3, ByteString r4) {
            r3.setSignatureBytes(r4);
        }

        static /* synthetic */ void access$300(TransactionData r3) {
            r3.clearTimestamp();
        }

        static /* synthetic */ void access$400(TransactionData r3, String r4) {
            r3.setProductId(r4);
        }

        static /* synthetic */ void access$500(TransactionData r3) {
            r3.clearProductId();
        }

        static /* synthetic */ void access$600(TransactionData r3, ByteString r4) {
            r3.setProductIdBytes(r4);
        }

        static /* synthetic */ void access$700(TransactionData r3, ByteString r4) {
            r3.setEventId(r4);
        }

        static /* synthetic */ void access$800(TransactionData r3) {
            r3.clearEventId();
        }

        static /* synthetic */ void access$900(TransactionData r3, String r4) {
            r3.setTransactionId(r4);
        }

        private void clearEventId() {
            this.eventId_ = getDefaultInstance().getEventId();
        }

        private void clearJwsRepresentation() {
            this.bitField0_ &= -5;
            this.jwsRepresentation_ = getDefaultInstance().getJwsRepresentation();
        }

        private void clearProduct() {
            this.product_ = getDefaultInstance().getProduct();
        }

        private void clearProductId() {
            this.productId_ = getDefaultInstance().getProductId();
        }

        private void clearReceipt() {
            this.bitField0_ &= -3;
            this.receipt_ = getDefaultInstance().getReceipt();
        }

        private void clearSignature() {
            this.bitField0_ &= -9;
            this.signature_ = getDefaultInstance().getSignature();
        }

        private void clearTimestamp() {
            this.timestamp_ = null;
            this.bitField0_ &= -2;
        }

        private void clearTransaction() {
            this.transaction_ = getDefaultInstance().getTransaction();
        }

        private void clearTransactionId() {
            this.transactionId_ = getDefaultInstance().getTransactionId();
        }

        private void clearTransactionState() {
            this.transactionState_ = 0;
        }

        public static TransactionData getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private void mergeTimestamp(Timestamp r3) {
            r3.getClass();
            Timestamp r4 = this.timestamp_;
            if (r4 != null) goto L5;
        L7:
            this.timestamp_ = r3;
        L8:
            this.bitField0_ |= 1;
            return;
        L5:
            if (r4 == Timestamp.getDefaultInstance()) goto L7;
            this.timestamp_ = Timestamp.newBuilder(this.timestamp_).mergeFrom(r3).buildPartial();
            goto L8
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static TransactionData parseDelimitedFrom(InputStream r3) throws IOException {
            return (TransactionData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static TransactionData parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (TransactionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<TransactionData> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setEventId(ByteString r3) {
            r3.getClass();
            this.eventId_ = r3;
        }

        private void setJwsRepresentation(String r3) {
            r3.getClass();
            this.bitField0_ |= 4;
            this.jwsRepresentation_ = r3;
        }

        private void setJwsRepresentationBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.jwsRepresentation_ = r3.toStringUtf8();
            this.bitField0_ |= 4;
        }

        private void setProduct(String r3) {
            r3.getClass();
            this.product_ = r3;
        }

        private void setProductBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.product_ = r3.toStringUtf8();
        }

        private void setProductId(String r3) {
            r3.getClass();
            this.productId_ = r3;
        }

        private void setProductIdBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.productId_ = r3.toStringUtf8();
        }

        private void setReceipt(String r3) {
            r3.getClass();
            this.bitField0_ |= 2;
            this.receipt_ = r3;
        }

        private void setReceiptBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.receipt_ = r3.toStringUtf8();
            this.bitField0_ |= 2;
        }

        private void setSignature(String r3) {
            r3.getClass();
            this.bitField0_ |= 8;
            this.signature_ = r3;
        }

        private void setSignatureBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.signature_ = r3.toStringUtf8();
            this.bitField0_ |= 8;
        }

        private void setTimestamp(Timestamp r3) {
            r3.getClass();
            this.timestamp_ = r3;
            this.bitField0_ |= 1;
        }

        private void setTransaction(String r3) {
            r3.getClass();
            this.transaction_ = r3;
        }

        private void setTransactionBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.transaction_ = r3.toStringUtf8();
        }

        private void setTransactionId(String r3) {
            r3.getClass();
            this.transactionId_ = r3;
        }

        private void setTransactionIdBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.transactionId_ = r3.toStringUtf8();
        }

        private void setTransactionState(TransactionState r3) {
            this.transactionState_ = r3.getNumber();
        }

        private void setTransactionStateValue(int r3) {
            this.transactionState_ = r3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r12, Object r13, Object r14) {
            AnonymousClass1 r15 = null;
            switch(AnonymousClass1.f81890a[r12.ordinal()]) {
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
            Parser<TransactionData> r16 = PARSER;
            if (r16 == null) goto L12;
            return r16;
        L12:
            monitor-enter(TransactionData.class);
            Parser r17 = PARSER;     // Catch: Throwable -> L16
            if (r17 != null) goto L18;
            r17 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r17;     // Catch: Throwable -> L16
        L18:
            monitor-exit(TransactionData.class);     // Catch: Throwable -> L16
            return r17;
        L16:
            th = move-exception;
            throw th;
        L25:
            TransactionData r18 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r18, "\u0000\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဉ\u0000\u0002Ȉ\u0003\n\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007ለ\u0001\b\f\tለ\u0002\nለ\u0003", new Object[]{"bitField0_", "timestamp_", "productId_", "eventId_", "transactionId_", "product_", "transaction_", "receipt_", "transactionState_", "jwsRepresentation_", "signature_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r15);
        L30:
            return new TransactionData();
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
        public ByteString getEventId() {
            return this.eventId_;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
        public String getJwsRepresentation() {
            return this.jwsRepresentation_;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
        public ByteString getJwsRepresentationBytes() {
            return ByteString.copyFromUtf8(this.jwsRepresentation_);
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
        public String getProduct() {
            return this.product_;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
        public ByteString getProductBytes() {
            return ByteString.copyFromUtf8(this.product_);
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
        public String getProductId() {
            return this.productId_;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
        public ByteString getProductIdBytes() {
            return ByteString.copyFromUtf8(this.productId_);
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
        @Deprecated
        public String getReceipt() {
            return this.receipt_;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
        @Deprecated
        public ByteString getReceiptBytes() {
            return ByteString.copyFromUtf8(this.receipt_);
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
        public String getSignature() {
            return this.signature_;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
        public ByteString getSignatureBytes() {
            return ByteString.copyFromUtf8(this.signature_);
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
        public Timestamp getTimestamp() {
            Timestamp r3 = this.timestamp_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return Timestamp.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
        public String getTransaction() {
            return this.transaction_;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
        public ByteString getTransactionBytes() {
            return ByteString.copyFromUtf8(this.transaction_);
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
        public String getTransactionId() {
            return this.transactionId_;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
        public ByteString getTransactionIdBytes() {
            return ByteString.copyFromUtf8(this.transactionId_);
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
        public TransactionState getTransactionState() {
            TransactionState r3 = TransactionState.forNumber(this.transactionState_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return TransactionState.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
        public int getTransactionStateValue() {
            return this.transactionState_;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
        public boolean hasJwsRepresentation() {
            if ((this.bitField0_ & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
        @Deprecated
        public boolean hasReceipt() {
            if ((this.bitField0_ & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
        public boolean hasSignature() {
            if ((this.bitField0_ & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionDataOrBuilder
        public boolean hasTimestamp() {
            if ((this.bitField0_ & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        public static Builder newBuilder(TransactionData r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static TransactionData parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (TransactionData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static TransactionData parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (TransactionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static TransactionData parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (TransactionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static TransactionData parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (TransactionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static TransactionData parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (TransactionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static TransactionData parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (TransactionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static TransactionData parseFrom(InputStream r3) throws IOException {
            return (TransactionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static TransactionData parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (TransactionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static TransactionData parseFrom(CodedInputStream r3) throws IOException {
            return (TransactionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static TransactionData parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (TransactionData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface TransactionDataOrBuilder extends MessageLiteOrBuilder {
        ByteString getEventId();

        String getJwsRepresentation();

        ByteString getJwsRepresentationBytes();

        String getProduct();

        ByteString getProductBytes();

        String getProductId();

        ByteString getProductIdBytes();

        @Deprecated
        String getReceipt();

        @Deprecated
        ByteString getReceiptBytes();

        String getSignature();

        ByteString getSignatureBytes();

        Timestamp getTimestamp();

        String getTransaction();

        ByteString getTransactionBytes();

        String getTransactionId();

        ByteString getTransactionIdBytes();

        TransactionState getTransactionState();

        int getTransactionStateValue();

        boolean hasJwsRepresentation();

        @Deprecated
        boolean hasReceipt();

        boolean hasSignature();

        boolean hasTimestamp();
    }

    public static final class TransactionEventRequest extends GeneratedMessageLite<TransactionEventRequest, Builder> implements TransactionEventRequestOrBuilder {
        public static final int APP_STORE_FIELD_NUMBER = 3;
        public static final int CUSTOM_STORE_FIELD_NUMBER = 4;
        private static final TransactionEventRequest DEFAULT_INSTANCE = null;
        public static final int DYNAMIC_DEVICE_INFO_FIELD_NUMBER = 2;
        public static final int GOOGLE_PLAY_BILLING_LIBRARY_VERSION_FIELD_NUMBER = 8;
        public static final int ORIGIN_FIELD_NUMBER = 6;
        private static volatile Parser<TransactionEventRequest> PARSER = null;
        public static final int RECEIPT_FIELD_NUMBER = 9;
        public static final int STATIC_DEVICE_INFO_FIELD_NUMBER = 1;
        public static final int STORE_KIT_VERSION_FIELD_NUMBER = 7;
        public static final int TRANSACTION_DATA_FIELD_NUMBER = 5;
        private int appStore_;
        private int bitField0_;
        private String customStore_;
        private DynamicDeviceInfoOuterClass.DynamicDeviceInfo dynamicDeviceInfo_;
        private String googlePlayBillingLibraryVersion_;
        private int origin_;
        private ByteString receipt_;
        private StaticDeviceInfoOuterClass.StaticDeviceInfo staticDeviceInfo_;
        private int storeKitVersion_;
        private Internal.ProtobufList<TransactionData> transactionData_;

        public static final class Builder extends GeneratedMessageLite.Builder<TransactionEventRequest, Builder> implements TransactionEventRequestOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder addAllTransactionData(Iterable<? extends TransactionData> r3) {
                copyOnWrite();
                TransactionEventRequest.access$4700((TransactionEventRequest) this.instance, r3);
                return this;
            }

            public Builder addTransactionData(TransactionData r3) {
                copyOnWrite();
                TransactionEventRequest.access$4500((TransactionEventRequest) this.instance, r3);
                return this;
            }

            public Builder clearAppStore() {
                copyOnWrite();
                TransactionEventRequest.access$4000((TransactionEventRequest) this.instance);
                return this;
            }

            public Builder clearCustomStore() {
                copyOnWrite();
                TransactionEventRequest.access$4200((TransactionEventRequest) this.instance);
                return this;
            }

            public Builder clearDynamicDeviceInfo() {
                copyOnWrite();
                TransactionEventRequest.access$3700((TransactionEventRequest) this.instance);
                return this;
            }

            public Builder clearGooglePlayBillingLibraryVersion() {
                copyOnWrite();
                TransactionEventRequest.access$5700((TransactionEventRequest) this.instance);
                return this;
            }

            public Builder clearOrigin() {
                copyOnWrite();
                TransactionEventRequest.access$5200((TransactionEventRequest) this.instance);
                return this;
            }

            public Builder clearReceipt() {
                copyOnWrite();
                TransactionEventRequest.access$6000((TransactionEventRequest) this.instance);
                return this;
            }

            public Builder clearStaticDeviceInfo() {
                copyOnWrite();
                TransactionEventRequest.access$3400((TransactionEventRequest) this.instance);
                return this;
            }

            public Builder clearStoreKitVersion() {
                copyOnWrite();
                TransactionEventRequest.access$5500((TransactionEventRequest) this.instance);
                return this;
            }

            public Builder clearTransactionData() {
                copyOnWrite();
                TransactionEventRequest.access$4800((TransactionEventRequest) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
            public StoreType getAppStore() {
                return ((TransactionEventRequest) this.instance).getAppStore();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
            public int getAppStoreValue() {
                return ((TransactionEventRequest) this.instance).getAppStoreValue();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
            public String getCustomStore() {
                return ((TransactionEventRequest) this.instance).getCustomStore();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
            public ByteString getCustomStoreBytes() {
                return ((TransactionEventRequest) this.instance).getCustomStoreBytes();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
            public DynamicDeviceInfoOuterClass.DynamicDeviceInfo getDynamicDeviceInfo() {
                return ((TransactionEventRequest) this.instance).getDynamicDeviceInfo();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
            public String getGooglePlayBillingLibraryVersion() {
                return ((TransactionEventRequest) this.instance).getGooglePlayBillingLibraryVersion();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
            public ByteString getGooglePlayBillingLibraryVersionBytes() {
                return ((TransactionEventRequest) this.instance).getGooglePlayBillingLibraryVersionBytes();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
            public TransactionOrigin getOrigin() {
                return ((TransactionEventRequest) this.instance).getOrigin();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
            public int getOriginValue() {
                return ((TransactionEventRequest) this.instance).getOriginValue();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
            public ByteString getReceipt() {
                return ((TransactionEventRequest) this.instance).getReceipt();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
            public StaticDeviceInfoOuterClass.StaticDeviceInfo getStaticDeviceInfo() {
                return ((TransactionEventRequest) this.instance).getStaticDeviceInfo();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
            public StoreKitVersion getStoreKitVersion() {
                return ((TransactionEventRequest) this.instance).getStoreKitVersion();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
            public int getStoreKitVersionValue() {
                return ((TransactionEventRequest) this.instance).getStoreKitVersionValue();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
            public TransactionData getTransactionData(int r3) {
                return ((TransactionEventRequest) this.instance).getTransactionData(r3);
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
            public int getTransactionDataCount() {
                return ((TransactionEventRequest) this.instance).getTransactionDataCount();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
            public List<TransactionData> getTransactionDataList() {
                return Collections.unmodifiableList(((TransactionEventRequest) this.instance).getTransactionDataList());
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
            public boolean hasDynamicDeviceInfo() {
                return ((TransactionEventRequest) this.instance).hasDynamicDeviceInfo();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
            public boolean hasReceipt() {
                return ((TransactionEventRequest) this.instance).hasReceipt();
            }

            @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
            public boolean hasStaticDeviceInfo() {
                return ((TransactionEventRequest) this.instance).hasStaticDeviceInfo();
            }

            public Builder mergeDynamicDeviceInfo(DynamicDeviceInfoOuterClass.DynamicDeviceInfo r3) {
                copyOnWrite();
                TransactionEventRequest.access$3600((TransactionEventRequest) this.instance, r3);
                return this;
            }

            public Builder mergeStaticDeviceInfo(StaticDeviceInfoOuterClass.StaticDeviceInfo r3) {
                copyOnWrite();
                TransactionEventRequest.access$3300((TransactionEventRequest) this.instance, r3);
                return this;
            }

            public Builder removeTransactionData(int r3) {
                copyOnWrite();
                TransactionEventRequest.access$4900((TransactionEventRequest) this.instance, r3);
                return this;
            }

            public Builder setAppStore(StoreType r3) {
                copyOnWrite();
                TransactionEventRequest.access$3900((TransactionEventRequest) this.instance, r3);
                return this;
            }

            public Builder setAppStoreValue(int r3) {
                copyOnWrite();
                TransactionEventRequest.access$3800((TransactionEventRequest) this.instance, r3);
                return this;
            }

            public Builder setCustomStore(String r3) {
                copyOnWrite();
                TransactionEventRequest.access$4100((TransactionEventRequest) this.instance, r3);
                return this;
            }

            public Builder setCustomStoreBytes(ByteString r3) {
                copyOnWrite();
                TransactionEventRequest.access$4300((TransactionEventRequest) this.instance, r3);
                return this;
            }

            public Builder setDynamicDeviceInfo(DynamicDeviceInfoOuterClass.DynamicDeviceInfo r3) {
                copyOnWrite();
                TransactionEventRequest.access$3500((TransactionEventRequest) this.instance, r3);
                return this;
            }

            public Builder setGooglePlayBillingLibraryVersion(String r3) {
                copyOnWrite();
                TransactionEventRequest.access$5600((TransactionEventRequest) this.instance, r3);
                return this;
            }

            public Builder setGooglePlayBillingLibraryVersionBytes(ByteString r3) {
                copyOnWrite();
                TransactionEventRequest.access$5800((TransactionEventRequest) this.instance, r3);
                return this;
            }

            public Builder setOrigin(TransactionOrigin r3) {
                copyOnWrite();
                TransactionEventRequest.access$5100((TransactionEventRequest) this.instance, r3);
                return this;
            }

            public Builder setOriginValue(int r3) {
                copyOnWrite();
                TransactionEventRequest.access$5000((TransactionEventRequest) this.instance, r3);
                return this;
            }

            public Builder setReceipt(ByteString r3) {
                copyOnWrite();
                TransactionEventRequest.access$5900((TransactionEventRequest) this.instance, r3);
                return this;
            }

            public Builder setStaticDeviceInfo(StaticDeviceInfoOuterClass.StaticDeviceInfo r3) {
                copyOnWrite();
                TransactionEventRequest.access$3200((TransactionEventRequest) this.instance, r3);
                return this;
            }

            public Builder setStoreKitVersion(StoreKitVersion r3) {
                copyOnWrite();
                TransactionEventRequest.access$5400((TransactionEventRequest) this.instance, r3);
                return this;
            }

            public Builder setStoreKitVersionValue(int r3) {
                copyOnWrite();
                TransactionEventRequest.access$5300((TransactionEventRequest) this.instance, r3);
                return this;
            }

            public Builder setTransactionData(int r3, TransactionData r4) {
                copyOnWrite();
                TransactionEventRequest.access$4400((TransactionEventRequest) this.instance, r3, r4);
                return this;
            }

            private Builder() {
                super(TransactionEventRequest.access$3100());
            }

            public Builder addTransactionData(int r3, TransactionData r4) {
                copyOnWrite();
                TransactionEventRequest.access$4600((TransactionEventRequest) this.instance, r3, r4);
                return this;
            }

            public Builder setDynamicDeviceInfo(DynamicDeviceInfoOuterClass.DynamicDeviceInfo.Builder r3) {
                copyOnWrite();
                TransactionEventRequest.access$3500((TransactionEventRequest) this.instance, r3.build());
                return this;
            }

            public Builder setStaticDeviceInfo(StaticDeviceInfoOuterClass.StaticDeviceInfo.Builder r3) {
                copyOnWrite();
                TransactionEventRequest.access$3200((TransactionEventRequest) this.instance, r3.build());
                return this;
            }

            public Builder setTransactionData(int r3, TransactionData.Builder r4) {
                copyOnWrite();
                TransactionEventRequest.access$4400((TransactionEventRequest) this.instance, r3, r4.build());
                return this;
            }

            public Builder addTransactionData(TransactionData.Builder r3) {
                copyOnWrite();
                TransactionEventRequest.access$4500((TransactionEventRequest) this.instance, r3.build());
                return this;
            }

            public Builder addTransactionData(int r3, TransactionData.Builder r4) {
                copyOnWrite();
                TransactionEventRequest.access$4600((TransactionEventRequest) this.instance, r3, r4.build());
                return this;
            }
        }

        static {
            TransactionEventRequest r3 = new TransactionEventRequest();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(TransactionEventRequest.class, r3);
        }

        private TransactionEventRequest() {
            this.customStore_ = "";
            this.transactionData_ = GeneratedMessageLite.emptyProtobufList();
            this.googlePlayBillingLibraryVersion_ = "";
            this.receipt_ = ByteString.EMPTY;
        }

        static /* synthetic */ TransactionEventRequest access$3100() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$3200(TransactionEventRequest r3, StaticDeviceInfoOuterClass.StaticDeviceInfo r4) {
            r3.setStaticDeviceInfo(r4);
        }

        static /* synthetic */ void access$3300(TransactionEventRequest r3, StaticDeviceInfoOuterClass.StaticDeviceInfo r4) {
            r3.mergeStaticDeviceInfo(r4);
        }

        static /* synthetic */ void access$3400(TransactionEventRequest r3) {
            r3.clearStaticDeviceInfo();
        }

        static /* synthetic */ void access$3500(TransactionEventRequest r3, DynamicDeviceInfoOuterClass.DynamicDeviceInfo r4) {
            r3.setDynamicDeviceInfo(r4);
        }

        static /* synthetic */ void access$3600(TransactionEventRequest r3, DynamicDeviceInfoOuterClass.DynamicDeviceInfo r4) {
            r3.mergeDynamicDeviceInfo(r4);
        }

        static /* synthetic */ void access$3700(TransactionEventRequest r3) {
            r3.clearDynamicDeviceInfo();
        }

        static /* synthetic */ void access$3800(TransactionEventRequest r3, int r4) {
            r3.setAppStoreValue(r4);
        }

        static /* synthetic */ void access$3900(TransactionEventRequest r3, StoreType r4) {
            r3.setAppStore(r4);
        }

        static /* synthetic */ void access$4000(TransactionEventRequest r3) {
            r3.clearAppStore();
        }

        static /* synthetic */ void access$4100(TransactionEventRequest r3, String r4) {
            r3.setCustomStore(r4);
        }

        static /* synthetic */ void access$4200(TransactionEventRequest r3) {
            r3.clearCustomStore();
        }

        static /* synthetic */ void access$4300(TransactionEventRequest r3, ByteString r4) {
            r3.setCustomStoreBytes(r4);
        }

        static /* synthetic */ void access$4400(TransactionEventRequest r3, int r4, TransactionData r5) {
            r3.setTransactionData(r4, r5);
        }

        static /* synthetic */ void access$4500(TransactionEventRequest r3, TransactionData r4) {
            r3.addTransactionData(r4);
        }

        static /* synthetic */ void access$4600(TransactionEventRequest r3, int r4, TransactionData r5) {
            r3.addTransactionData(r4, r5);
        }

        static /* synthetic */ void access$4700(TransactionEventRequest r3, Iterable r4) {
            r3.addAllTransactionData(r4);
        }

        static /* synthetic */ void access$4800(TransactionEventRequest r3) {
            r3.clearTransactionData();
        }

        static /* synthetic */ void access$4900(TransactionEventRequest r3, int r4) {
            r3.removeTransactionData(r4);
        }

        static /* synthetic */ void access$5000(TransactionEventRequest r3, int r4) {
            r3.setOriginValue(r4);
        }

        static /* synthetic */ void access$5100(TransactionEventRequest r3, TransactionOrigin r4) {
            r3.setOrigin(r4);
        }

        static /* synthetic */ void access$5200(TransactionEventRequest r3) {
            r3.clearOrigin();
        }

        static /* synthetic */ void access$5300(TransactionEventRequest r3, int r4) {
            r3.setStoreKitVersionValue(r4);
        }

        static /* synthetic */ void access$5400(TransactionEventRequest r3, StoreKitVersion r4) {
            r3.setStoreKitVersion(r4);
        }

        static /* synthetic */ void access$5500(TransactionEventRequest r3) {
            r3.clearStoreKitVersion();
        }

        static /* synthetic */ void access$5600(TransactionEventRequest r3, String r4) {
            r3.setGooglePlayBillingLibraryVersion(r4);
        }

        static /* synthetic */ void access$5700(TransactionEventRequest r3) {
            r3.clearGooglePlayBillingLibraryVersion();
        }

        static /* synthetic */ void access$5800(TransactionEventRequest r3, ByteString r4) {
            r3.setGooglePlayBillingLibraryVersionBytes(r4);
        }

        static /* synthetic */ void access$5900(TransactionEventRequest r3, ByteString r4) {
            r3.setReceipt(r4);
        }

        static /* synthetic */ void access$6000(TransactionEventRequest r3) {
            r3.clearReceipt();
        }

        private void addAllTransactionData(Iterable<? extends TransactionData> r3) {
            ensureTransactionDataIsMutable();
            AbstractMessageLite.addAll(r3, this.transactionData_);
        }

        private void addTransactionData(TransactionData r3) {
            r3.getClass();
            ensureTransactionDataIsMutable();
            this.transactionData_.add(r3);
        }

        private void clearAppStore() {
            this.appStore_ = 0;
        }

        private void clearCustomStore() {
            this.customStore_ = getDefaultInstance().getCustomStore();
        }

        private void clearDynamicDeviceInfo() {
            this.dynamicDeviceInfo_ = null;
            this.bitField0_ &= -3;
        }

        private void clearGooglePlayBillingLibraryVersion() {
            this.googlePlayBillingLibraryVersion_ = getDefaultInstance().getGooglePlayBillingLibraryVersion();
        }

        private void clearOrigin() {
            this.origin_ = 0;
        }

        private void clearReceipt() {
            this.bitField0_ &= -5;
            this.receipt_ = getDefaultInstance().getReceipt();
        }

        private void clearStaticDeviceInfo() {
            this.staticDeviceInfo_ = null;
            this.bitField0_ &= -2;
        }

        private void clearStoreKitVersion() {
            this.storeKitVersion_ = 0;
        }

        private void clearTransactionData() {
            this.transactionData_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureTransactionDataIsMutable() {
            Internal.ProtobufList<TransactionData> r3 = this.transactionData_;
            if (r3.isModifiable() == true) goto L6;
            this.transactionData_ = GeneratedMessageLite.mutableCopy(r3);
            return;
        }

        public static TransactionEventRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private void mergeDynamicDeviceInfo(DynamicDeviceInfoOuterClass.DynamicDeviceInfo r3) {
            r3.getClass();
            DynamicDeviceInfoOuterClass.DynamicDeviceInfo r4 = this.dynamicDeviceInfo_;
            if (r4 != null) goto L5;
        L7:
            this.dynamicDeviceInfo_ = r3;
        L8:
            this.bitField0_ |= 2;
            return;
        L5:
            if (r4 == DynamicDeviceInfoOuterClass.DynamicDeviceInfo.getDefaultInstance()) goto L7;
            this.dynamicDeviceInfo_ = DynamicDeviceInfoOuterClass.DynamicDeviceInfo.newBuilder(this.dynamicDeviceInfo_).mergeFrom(r3).buildPartial();
            goto L8
        }

        private void mergeStaticDeviceInfo(StaticDeviceInfoOuterClass.StaticDeviceInfo r3) {
            r3.getClass();
            StaticDeviceInfoOuterClass.StaticDeviceInfo r4 = this.staticDeviceInfo_;
            if (r4 != null) goto L5;
        L7:
            this.staticDeviceInfo_ = r3;
        L8:
            this.bitField0_ |= 1;
            return;
        L5:
            if (r4 == StaticDeviceInfoOuterClass.StaticDeviceInfo.getDefaultInstance()) goto L7;
            this.staticDeviceInfo_ = StaticDeviceInfoOuterClass.StaticDeviceInfo.newBuilder(this.staticDeviceInfo_).mergeFrom(r3).buildPartial();
            goto L8
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static TransactionEventRequest parseDelimitedFrom(InputStream r3) throws IOException {
            return (TransactionEventRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static TransactionEventRequest parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (TransactionEventRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<TransactionEventRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void removeTransactionData(int r3) {
            ensureTransactionDataIsMutable();
            this.transactionData_.remove(r3);
        }

        private void setAppStore(StoreType r3) {
            this.appStore_ = r3.getNumber();
        }

        private void setAppStoreValue(int r3) {
            this.appStore_ = r3;
        }

        private void setCustomStore(String r3) {
            r3.getClass();
            this.customStore_ = r3;
        }

        private void setCustomStoreBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.customStore_ = r3.toStringUtf8();
        }

        private void setDynamicDeviceInfo(DynamicDeviceInfoOuterClass.DynamicDeviceInfo r3) {
            r3.getClass();
            this.dynamicDeviceInfo_ = r3;
            this.bitField0_ |= 2;
        }

        private void setGooglePlayBillingLibraryVersion(String r3) {
            r3.getClass();
            this.googlePlayBillingLibraryVersion_ = r3;
        }

        private void setGooglePlayBillingLibraryVersionBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.googlePlayBillingLibraryVersion_ = r3.toStringUtf8();
        }

        private void setOrigin(TransactionOrigin r3) {
            this.origin_ = r3.getNumber();
        }

        private void setOriginValue(int r3) {
            this.origin_ = r3;
        }

        private void setReceipt(ByteString r3) {
            r3.getClass();
            this.bitField0_ |= 4;
            this.receipt_ = r3;
        }

        private void setStaticDeviceInfo(StaticDeviceInfoOuterClass.StaticDeviceInfo r3) {
            r3.getClass();
            this.staticDeviceInfo_ = r3;
            this.bitField0_ |= 1;
        }

        private void setStoreKitVersion(StoreKitVersion r3) {
            this.storeKitVersion_ = r3.getNumber();
        }

        private void setStoreKitVersionValue(int r3) {
            this.storeKitVersion_ = r3;
        }

        private void setTransactionData(int r3, TransactionData r4) {
            r4.getClass();
            ensureTransactionDataIsMutable();
            this.transactionData_.set(r3, r4);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r12, Object r13, Object r14) {
            AnonymousClass1 r15 = null;
            switch(AnonymousClass1.f81890a[r12.ordinal()]) {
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
            Parser<TransactionEventRequest> r16 = PARSER;
            if (r16 == null) goto L12;
            return r16;
        L12:
            monitor-enter(TransactionEventRequest.class);
            Parser r17 = PARSER;     // Catch: Throwable -> L16
            if (r17 != null) goto L18;
            r17 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r17;     // Catch: Throwable -> L16
        L18:
            monitor-exit(TransactionEventRequest.class);     // Catch: Throwable -> L16
            return r17;
        L16:
            th = move-exception;
            throw th;
        L25:
            TransactionEventRequest r18 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r18, "\u0000\t\u0000\u0001\u0001\t\t\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\f\u0004Ȉ\u0005\u001b\u0006\f\u0007\f\bȈ\tည\u0002", new Object[]{"bitField0_", "staticDeviceInfo_", "dynamicDeviceInfo_", "appStore_", "customStore_", "transactionData_", TransactionData.class, "origin_", "storeKitVersion_", "googlePlayBillingLibraryVersion_", "receipt_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r15);
        L30:
            return new TransactionEventRequest();
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
        public StoreType getAppStore() {
            StoreType r3 = StoreType.forNumber(this.appStore_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return StoreType.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
        public int getAppStoreValue() {
            return this.appStore_;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
        public String getCustomStore() {
            return this.customStore_;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
        public ByteString getCustomStoreBytes() {
            return ByteString.copyFromUtf8(this.customStore_);
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
        public DynamicDeviceInfoOuterClass.DynamicDeviceInfo getDynamicDeviceInfo() {
            DynamicDeviceInfoOuterClass.DynamicDeviceInfo r3 = this.dynamicDeviceInfo_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return DynamicDeviceInfoOuterClass.DynamicDeviceInfo.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
        public String getGooglePlayBillingLibraryVersion() {
            return this.googlePlayBillingLibraryVersion_;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
        public ByteString getGooglePlayBillingLibraryVersionBytes() {
            return ByteString.copyFromUtf8(this.googlePlayBillingLibraryVersion_);
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
        public TransactionOrigin getOrigin() {
            TransactionOrigin r3 = TransactionOrigin.forNumber(this.origin_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return TransactionOrigin.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
        public int getOriginValue() {
            return this.origin_;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
        public ByteString getReceipt() {
            return this.receipt_;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
        public StaticDeviceInfoOuterClass.StaticDeviceInfo getStaticDeviceInfo() {
            StaticDeviceInfoOuterClass.StaticDeviceInfo r3 = this.staticDeviceInfo_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return StaticDeviceInfoOuterClass.StaticDeviceInfo.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
        public StoreKitVersion getStoreKitVersion() {
            StoreKitVersion r3 = StoreKitVersion.forNumber(this.storeKitVersion_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return StoreKitVersion.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
        public int getStoreKitVersionValue() {
            return this.storeKitVersion_;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
        public TransactionData getTransactionData(int r3) {
            return this.transactionData_.get(r3);
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
        public int getTransactionDataCount() {
            return this.transactionData_.size();
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
        public List<TransactionData> getTransactionDataList() {
            return this.transactionData_;
        }

        public TransactionDataOrBuilder getTransactionDataOrBuilder(int r3) {
            return this.transactionData_.get(r3);
        }

        public List<? extends TransactionDataOrBuilder> getTransactionDataOrBuilderList() {
            return this.transactionData_;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
        public boolean hasDynamicDeviceInfo() {
            if ((this.bitField0_ & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
        public boolean hasReceipt() {
            if ((this.bitField0_ & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.TransactionEventRequestOuterClass.TransactionEventRequestOrBuilder
        public boolean hasStaticDeviceInfo() {
            if ((this.bitField0_ & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        public static Builder newBuilder(TransactionEventRequest r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static TransactionEventRequest parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (TransactionEventRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static TransactionEventRequest parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (TransactionEventRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static TransactionEventRequest parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (TransactionEventRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        private void addTransactionData(int r3, TransactionData r4) {
            r4.getClass();
            ensureTransactionDataIsMutable();
            this.transactionData_.add(r3, r4);
        }

        public static TransactionEventRequest parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (TransactionEventRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static TransactionEventRequest parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (TransactionEventRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static TransactionEventRequest parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (TransactionEventRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static TransactionEventRequest parseFrom(InputStream r3) throws IOException {
            return (TransactionEventRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static TransactionEventRequest parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (TransactionEventRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static TransactionEventRequest parseFrom(CodedInputStream r3) throws IOException {
            return (TransactionEventRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static TransactionEventRequest parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (TransactionEventRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface TransactionEventRequestOrBuilder extends MessageLiteOrBuilder {
        StoreType getAppStore();

        int getAppStoreValue();

        String getCustomStore();

        ByteString getCustomStoreBytes();

        DynamicDeviceInfoOuterClass.DynamicDeviceInfo getDynamicDeviceInfo();

        String getGooglePlayBillingLibraryVersion();

        ByteString getGooglePlayBillingLibraryVersionBytes();

        TransactionOrigin getOrigin();

        int getOriginValue();

        ByteString getReceipt();

        StaticDeviceInfoOuterClass.StaticDeviceInfo getStaticDeviceInfo();

        StoreKitVersion getStoreKitVersion();

        int getStoreKitVersionValue();

        TransactionData getTransactionData(int r3);

        int getTransactionDataCount();

        List<TransactionData> getTransactionDataList();

        boolean hasDynamicDeviceInfo();

        boolean hasReceipt();

        boolean hasStaticDeviceInfo();
    }

    public static final enum TransactionOrigin extends Enum<TransactionOrigin> implements Internal.EnumLite {
        private static final /* synthetic */ TransactionOrigin[] $VALUES = null;
        public static final TransactionOrigin TRANSACTION_ORIGIN_HISTORICAL = null;
        public static final int TRANSACTION_ORIGIN_HISTORICAL_VALUE = 2;
        public static final TransactionOrigin TRANSACTION_ORIGIN_IAP_PLUGIN = null;
        public static final int TRANSACTION_ORIGIN_IAP_PLUGIN_VALUE = 3;
        public static final TransactionOrigin TRANSACTION_ORIGIN_LIVE_UPDATE = null;
        public static final int TRANSACTION_ORIGIN_LIVE_UPDATE_VALUE = 1;
        public static final TransactionOrigin TRANSACTION_ORIGIN_UNSPECIFIED = null;
        public static final int TRANSACTION_ORIGIN_UNSPECIFIED_VALUE = 0;
        public static final TransactionOrigin UNRECOGNIZED = null;
        private static final Internal.EnumLiteMap<TransactionOrigin> internalValueMap = null;
        private final int value;

        private static final class TransactionOriginVerifier implements Internal.EnumVerifier {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final Internal.EnumVerifier f81893a = null;

            static {
                f81893a = new TransactionOriginVerifier();
            }

            private TransactionOriginVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int r3) {
                if (TransactionOrigin.forNumber(r3) == null) goto L6;
                return true;
            L6:
                return false;
            }
        }

        private static /* synthetic */ TransactionOrigin[] $values() {
            return new TransactionOrigin[]{TRANSACTION_ORIGIN_UNSPECIFIED, TRANSACTION_ORIGIN_LIVE_UPDATE, TRANSACTION_ORIGIN_HISTORICAL, TRANSACTION_ORIGIN_IAP_PLUGIN, UNRECOGNIZED};
        }

        static {
            TRANSACTION_ORIGIN_UNSPECIFIED = new TransactionOrigin("TRANSACTION_ORIGIN_UNSPECIFIED", 0, 0);
            TRANSACTION_ORIGIN_LIVE_UPDATE = new TransactionOrigin("TRANSACTION_ORIGIN_LIVE_UPDATE", 1, 1);
            TRANSACTION_ORIGIN_HISTORICAL = new TransactionOrigin("TRANSACTION_ORIGIN_HISTORICAL", 2, 2);
            TRANSACTION_ORIGIN_IAP_PLUGIN = new TransactionOrigin("TRANSACTION_ORIGIN_IAP_PLUGIN", 3, 3);
            UNRECOGNIZED = new TransactionOrigin("UNRECOGNIZED", 4, -1);
            $VALUES = $values();
            internalValueMap = new AnonymousClass1();
        }

        private TransactionOrigin(String r3, int r4, int r5) {
            super(r3, r4);
            this.value = r5;
        }

        public static TransactionOrigin forNumber(int r3) {
            if (r3 == 0) goto L18;
            if (r3 == 1) goto L16;
            if (r3 == 2) goto L14;
            if (r3 == 3) goto L12;
            return null;
        L12:
            return TRANSACTION_ORIGIN_IAP_PLUGIN;
        L14:
            return TRANSACTION_ORIGIN_HISTORICAL;
        L16:
            return TRANSACTION_ORIGIN_LIVE_UPDATE;
        L18:
            return TRANSACTION_ORIGIN_UNSPECIFIED;
        }

        public static Internal.EnumLiteMap<TransactionOrigin> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return TransactionOriginVerifier.f81893a;
        }

        public static TransactionOrigin valueOf(String r3) {
            return (TransactionOrigin) Enum.valueOf(TransactionOrigin.class, r3);
        }

        public static TransactionOrigin[] values() {
            return (TransactionOrigin[]) $VALUES.clone();
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) goto L7;
            return this.value;
        L7:
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static TransactionOrigin valueOf(int r3) {
            return forNumber(r3);
        }
    }

    public static final enum TransactionState extends Enum<TransactionState> implements Internal.EnumLite {
        private static final /* synthetic */ TransactionState[] $VALUES = null;
        public static final TransactionState TRANSACTION_STATE_CANCELED = null;
        public static final int TRANSACTION_STATE_CANCELED_VALUE = 6;
        public static final TransactionState TRANSACTION_STATE_DEFERRED = null;
        public static final int TRANSACTION_STATE_DEFERRED_VALUE = 5;
        public static final TransactionState TRANSACTION_STATE_FAILED = null;
        public static final int TRANSACTION_STATE_FAILED_VALUE = 3;
        public static final TransactionState TRANSACTION_STATE_PENDING = null;
        public static final int TRANSACTION_STATE_PENDING_VALUE = 1;
        public static final TransactionState TRANSACTION_STATE_PURCHASED = null;
        public static final int TRANSACTION_STATE_PURCHASED_VALUE = 2;
        public static final TransactionState TRANSACTION_STATE_RESTORED = null;
        public static final int TRANSACTION_STATE_RESTORED_VALUE = 4;
        public static final TransactionState TRANSACTION_STATE_UNSPECIFIED = null;
        public static final int TRANSACTION_STATE_UNSPECIFIED_VALUE = 0;
        public static final TransactionState UNRECOGNIZED = null;
        private static final Internal.EnumLiteMap<TransactionState> internalValueMap = null;
        private final int value;

        private static final class TransactionStateVerifier implements Internal.EnumVerifier {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final Internal.EnumVerifier f81894a = null;

            static {
                f81894a = new TransactionStateVerifier();
            }

            private TransactionStateVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int r3) {
                if (TransactionState.forNumber(r3) == null) goto L6;
                return true;
            L6:
                return false;
            }
        }

        private static /* synthetic */ TransactionState[] $values() {
            return new TransactionState[]{TRANSACTION_STATE_UNSPECIFIED, TRANSACTION_STATE_PENDING, TRANSACTION_STATE_PURCHASED, TRANSACTION_STATE_FAILED, TRANSACTION_STATE_RESTORED, TRANSACTION_STATE_DEFERRED, TRANSACTION_STATE_CANCELED, UNRECOGNIZED};
        }

        static {
            TRANSACTION_STATE_UNSPECIFIED = new TransactionState("TRANSACTION_STATE_UNSPECIFIED", 0, 0);
            TRANSACTION_STATE_PENDING = new TransactionState("TRANSACTION_STATE_PENDING", 1, 1);
            TRANSACTION_STATE_PURCHASED = new TransactionState("TRANSACTION_STATE_PURCHASED", 2, 2);
            TRANSACTION_STATE_FAILED = new TransactionState("TRANSACTION_STATE_FAILED", 3, 3);
            TRANSACTION_STATE_RESTORED = new TransactionState("TRANSACTION_STATE_RESTORED", 4, 4);
            TRANSACTION_STATE_DEFERRED = new TransactionState("TRANSACTION_STATE_DEFERRED", 5, 5);
            TRANSACTION_STATE_CANCELED = new TransactionState("TRANSACTION_STATE_CANCELED", 6, 6);
            UNRECOGNIZED = new TransactionState("UNRECOGNIZED", 7, -1);
            $VALUES = $values();
            internalValueMap = new AnonymousClass1();
        }

        private TransactionState(String r3, int r4, int r5) {
            super(r3, r4);
            this.value = r5;
        }

        public static TransactionState forNumber(int r3) {
            switch(r3) {
                case 0: goto L18;
                case 1: goto L16;
                case 2: goto L14;
                case 3: goto L12;
                case 4: goto L10;
                case 5: goto L8;
                case 6: goto L6;
                default: goto L3;
            };
        L3:
            return null;
        L6:
            return TRANSACTION_STATE_CANCELED;
        L8:
            return TRANSACTION_STATE_DEFERRED;
        L10:
            return TRANSACTION_STATE_RESTORED;
        L12:
            return TRANSACTION_STATE_FAILED;
        L14:
            return TRANSACTION_STATE_PURCHASED;
        L16:
            return TRANSACTION_STATE_PENDING;
        L18:
            return TRANSACTION_STATE_UNSPECIFIED;
        }

        public static Internal.EnumLiteMap<TransactionState> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return TransactionStateVerifier.f81894a;
        }

        public static TransactionState valueOf(String r3) {
            return (TransactionState) Enum.valueOf(TransactionState.class, r3);
        }

        public static TransactionState[] values() {
            return (TransactionState[]) $VALUES.clone();
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) goto L7;
            return this.value;
        L7:
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static TransactionState valueOf(int r3) {
            return forNumber(r3);
        }
    }

    static {
    }

    private TransactionEventRequestOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite r3) {
    }
}
