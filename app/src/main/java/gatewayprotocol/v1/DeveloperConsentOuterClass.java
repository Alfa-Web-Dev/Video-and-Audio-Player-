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
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class DeveloperConsentOuterClass {

    /* JADX INFO: renamed from: gatewayprotocol.v1.DeveloperConsentOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81837a = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f81837a = r3;
            r3[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f81837a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f81837a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f81837a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f81837a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f81837a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f81837a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class DeveloperConsent extends GeneratedMessageLite<DeveloperConsent, Builder> implements DeveloperConsentOrBuilder {
        private static final DeveloperConsent DEFAULT_INSTANCE = null;
        public static final int OPTIONS_FIELD_NUMBER = 1;
        private static volatile Parser<DeveloperConsent> PARSER;
        private Internal.ProtobufList<DeveloperConsentOption> options_;

        public static final class Builder extends GeneratedMessageLite.Builder<DeveloperConsent, Builder> implements DeveloperConsentOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder addAllOptions(Iterable<? extends DeveloperConsentOption> r3) {
                copyOnWrite();
                DeveloperConsent.access$1500((DeveloperConsent) this.instance, r3);
                return this;
            }

            public Builder addOptions(DeveloperConsentOption r3) {
                copyOnWrite();
                DeveloperConsent.access$1300((DeveloperConsent) this.instance, r3);
                return this;
            }

            public Builder clearOptions() {
                copyOnWrite();
                DeveloperConsent.access$1600((DeveloperConsent) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.DeveloperConsentOuterClass.DeveloperConsentOrBuilder
            public DeveloperConsentOption getOptions(int r3) {
                return ((DeveloperConsent) this.instance).getOptions(r3);
            }

            @Override // gatewayprotocol.v1.DeveloperConsentOuterClass.DeveloperConsentOrBuilder
            public int getOptionsCount() {
                return ((DeveloperConsent) this.instance).getOptionsCount();
            }

            @Override // gatewayprotocol.v1.DeveloperConsentOuterClass.DeveloperConsentOrBuilder
            public List<DeveloperConsentOption> getOptionsList() {
                return Collections.unmodifiableList(((DeveloperConsent) this.instance).getOptionsList());
            }

            public Builder removeOptions(int r3) {
                copyOnWrite();
                DeveloperConsent.access$1700((DeveloperConsent) this.instance, r3);
                return this;
            }

            public Builder setOptions(int r3, DeveloperConsentOption r4) {
                copyOnWrite();
                DeveloperConsent.access$1200((DeveloperConsent) this.instance, r3, r4);
                return this;
            }

            private Builder() {
                super(DeveloperConsent.access$1100());
            }

            public Builder addOptions(int r3, DeveloperConsentOption r4) {
                copyOnWrite();
                DeveloperConsent.access$1400((DeveloperConsent) this.instance, r3, r4);
                return this;
            }

            public Builder setOptions(int r3, DeveloperConsentOption.Builder r4) {
                copyOnWrite();
                DeveloperConsent.access$1200((DeveloperConsent) this.instance, r3, r4.build());
                return this;
            }

            public Builder addOptions(DeveloperConsentOption.Builder r3) {
                copyOnWrite();
                DeveloperConsent.access$1300((DeveloperConsent) this.instance, r3.build());
                return this;
            }

            public Builder addOptions(int r3, DeveloperConsentOption.Builder r4) {
                copyOnWrite();
                DeveloperConsent.access$1400((DeveloperConsent) this.instance, r3, r4.build());
                return this;
            }
        }

        static {
            DeveloperConsent r3 = new DeveloperConsent();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(DeveloperConsent.class, r3);
        }

        private DeveloperConsent() {
            this.options_ = GeneratedMessageLite.emptyProtobufList();
        }

        static /* synthetic */ DeveloperConsent access$1100() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$1200(DeveloperConsent r3, int r4, DeveloperConsentOption r5) {
            r3.setOptions(r4, r5);
        }

        static /* synthetic */ void access$1300(DeveloperConsent r3, DeveloperConsentOption r4) {
            r3.addOptions(r4);
        }

        static /* synthetic */ void access$1400(DeveloperConsent r3, int r4, DeveloperConsentOption r5) {
            r3.addOptions(r4, r5);
        }

        static /* synthetic */ void access$1500(DeveloperConsent r3, Iterable r4) {
            r3.addAllOptions(r4);
        }

        static /* synthetic */ void access$1600(DeveloperConsent r3) {
            r3.clearOptions();
        }

        static /* synthetic */ void access$1700(DeveloperConsent r3, int r4) {
            r3.removeOptions(r4);
        }

        private void addAllOptions(Iterable<? extends DeveloperConsentOption> r3) {
            ensureOptionsIsMutable();
            AbstractMessageLite.addAll(r3, this.options_);
        }

        private void addOptions(DeveloperConsentOption r3) {
            r3.getClass();
            ensureOptionsIsMutable();
            this.options_.add(r3);
        }

        private void clearOptions() {
            this.options_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void ensureOptionsIsMutable() {
            Internal.ProtobufList<DeveloperConsentOption> r3 = this.options_;
            if (r3.isModifiable() == true) goto L6;
            this.options_ = GeneratedMessageLite.mutableCopy(r3);
            return;
        }

        public static DeveloperConsent getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static DeveloperConsent parseDelimitedFrom(InputStream r3) throws IOException {
            return (DeveloperConsent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static DeveloperConsent parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (DeveloperConsent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<DeveloperConsent> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void removeOptions(int r3) {
            ensureOptionsIsMutable();
            this.options_.remove(r3);
        }

        private void setOptions(int r3, DeveloperConsentOption r4) {
            r4.getClass();
            ensureOptionsIsMutable();
            this.options_.set(r3, r4);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            AnonymousClass1 r6 = null;
            switch(AnonymousClass1.f81837a[r3.ordinal()]) {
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
            Parser<DeveloperConsent> r7 = PARSER;
            if (r7 == null) goto L12;
            return r7;
        L12:
            monitor-enter(DeveloperConsent.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L16
            if (r8 != null) goto L18;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r8;     // Catch: Throwable -> L16
        L18:
            monitor-exit(DeveloperConsent.class);     // Catch: Throwable -> L16
            return r8;
        L16:
            th = move-exception;
            throw th;
        L25:
            DeveloperConsent r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"options_", DeveloperConsentOption.class});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r6);
        L30:
            return new DeveloperConsent();
        }

        @Override // gatewayprotocol.v1.DeveloperConsentOuterClass.DeveloperConsentOrBuilder
        public DeveloperConsentOption getOptions(int r3) {
            return this.options_.get(r3);
        }

        @Override // gatewayprotocol.v1.DeveloperConsentOuterClass.DeveloperConsentOrBuilder
        public int getOptionsCount() {
            return this.options_.size();
        }

        @Override // gatewayprotocol.v1.DeveloperConsentOuterClass.DeveloperConsentOrBuilder
        public List<DeveloperConsentOption> getOptionsList() {
            return this.options_;
        }

        public DeveloperConsentOptionOrBuilder getOptionsOrBuilder(int r3) {
            return this.options_.get(r3);
        }

        public List<? extends DeveloperConsentOptionOrBuilder> getOptionsOrBuilderList() {
            return this.options_;
        }

        public static Builder newBuilder(DeveloperConsent r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static DeveloperConsent parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (DeveloperConsent) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DeveloperConsent parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (DeveloperConsent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DeveloperConsent parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (DeveloperConsent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        private void addOptions(int r3, DeveloperConsentOption r4) {
            r4.getClass();
            ensureOptionsIsMutable();
            this.options_.add(r3, r4);
        }

        public static DeveloperConsent parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (DeveloperConsent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DeveloperConsent parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (DeveloperConsent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static DeveloperConsent parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (DeveloperConsent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DeveloperConsent parseFrom(InputStream r3) throws IOException {
            return (DeveloperConsent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static DeveloperConsent parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (DeveloperConsent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DeveloperConsent parseFrom(CodedInputStream r3) throws IOException {
            return (DeveloperConsent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static DeveloperConsent parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (DeveloperConsent) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public static final enum DeveloperConsentChoice extends Enum<DeveloperConsentChoice> implements Internal.EnumLite {
        private static final /* synthetic */ DeveloperConsentChoice[] $VALUES = null;
        public static final DeveloperConsentChoice DEVELOPER_CONSENT_CHOICE_FALSE = null;
        public static final int DEVELOPER_CONSENT_CHOICE_FALSE_VALUE = 2;
        public static final DeveloperConsentChoice DEVELOPER_CONSENT_CHOICE_TRUE = null;
        public static final int DEVELOPER_CONSENT_CHOICE_TRUE_VALUE = 1;
        public static final DeveloperConsentChoice DEVELOPER_CONSENT_CHOICE_UNSPECIFIED = null;
        public static final int DEVELOPER_CONSENT_CHOICE_UNSPECIFIED_VALUE = 0;
        public static final DeveloperConsentChoice UNRECOGNIZED = null;
        private static final Internal.EnumLiteMap<DeveloperConsentChoice> internalValueMap = null;
        private final int value;

        private static final class DeveloperConsentChoiceVerifier implements Internal.EnumVerifier {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final Internal.EnumVerifier f81838a = null;

            static {
                f81838a = new DeveloperConsentChoiceVerifier();
            }

            private DeveloperConsentChoiceVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int r3) {
                if (DeveloperConsentChoice.forNumber(r3) == null) goto L6;
                return true;
            L6:
                return false;
            }
        }

        private static /* synthetic */ DeveloperConsentChoice[] $values() {
            return new DeveloperConsentChoice[]{DEVELOPER_CONSENT_CHOICE_UNSPECIFIED, DEVELOPER_CONSENT_CHOICE_TRUE, DEVELOPER_CONSENT_CHOICE_FALSE, UNRECOGNIZED};
        }

        static {
            DEVELOPER_CONSENT_CHOICE_UNSPECIFIED = new DeveloperConsentChoice("DEVELOPER_CONSENT_CHOICE_UNSPECIFIED", 0, 0);
            DEVELOPER_CONSENT_CHOICE_TRUE = new DeveloperConsentChoice("DEVELOPER_CONSENT_CHOICE_TRUE", 1, 1);
            DEVELOPER_CONSENT_CHOICE_FALSE = new DeveloperConsentChoice("DEVELOPER_CONSENT_CHOICE_FALSE", 2, 2);
            UNRECOGNIZED = new DeveloperConsentChoice("UNRECOGNIZED", 3, -1);
            $VALUES = $values();
            internalValueMap = new AnonymousClass1();
        }

        private DeveloperConsentChoice(String r3, int r4, int r5) {
            super(r3, r4);
            this.value = r5;
        }

        public static DeveloperConsentChoice forNumber(int r3) {
            if (r3 == 0) goto L14;
            if (r3 == 1) goto L12;
            if (r3 == 2) goto L10;
            return null;
        L10:
            return DEVELOPER_CONSENT_CHOICE_FALSE;
        L12:
            return DEVELOPER_CONSENT_CHOICE_TRUE;
        L14:
            return DEVELOPER_CONSENT_CHOICE_UNSPECIFIED;
        }

        public static Internal.EnumLiteMap<DeveloperConsentChoice> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return DeveloperConsentChoiceVerifier.f81838a;
        }

        public static DeveloperConsentChoice valueOf(String r3) {
            return (DeveloperConsentChoice) Enum.valueOf(DeveloperConsentChoice.class, r3);
        }

        public static DeveloperConsentChoice[] values() {
            return (DeveloperConsentChoice[]) $VALUES.clone();
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) goto L7;
            return this.value;
        L7:
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static DeveloperConsentChoice valueOf(int r3) {
            return forNumber(r3);
        }
    }

    public static final class DeveloperConsentOption extends GeneratedMessageLite<DeveloperConsentOption, Builder> implements DeveloperConsentOptionOrBuilder {
        public static final int CUSTOM_TYPE_FIELD_NUMBER = 2;
        private static final DeveloperConsentOption DEFAULT_INSTANCE = null;
        private static volatile Parser<DeveloperConsentOption> PARSER = null;
        public static final int TYPE_FIELD_NUMBER = 1;
        public static final int VALUE_FIELD_NUMBER = 3;
        private int bitField0_;
        private String customType_;
        private int type_;
        private int value_;

        public static final class Builder extends GeneratedMessageLite.Builder<DeveloperConsentOption, Builder> implements DeveloperConsentOptionOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearCustomType() {
                copyOnWrite();
                DeveloperConsentOption.access$500((DeveloperConsentOption) this.instance);
                return this;
            }

            public Builder clearType() {
                copyOnWrite();
                DeveloperConsentOption.access$300((DeveloperConsentOption) this.instance);
                return this;
            }

            public Builder clearValue() {
                copyOnWrite();
                DeveloperConsentOption.access$900((DeveloperConsentOption) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.DeveloperConsentOuterClass.DeveloperConsentOptionOrBuilder
            public String getCustomType() {
                return ((DeveloperConsentOption) this.instance).getCustomType();
            }

            @Override // gatewayprotocol.v1.DeveloperConsentOuterClass.DeveloperConsentOptionOrBuilder
            public ByteString getCustomTypeBytes() {
                return ((DeveloperConsentOption) this.instance).getCustomTypeBytes();
            }

            @Override // gatewayprotocol.v1.DeveloperConsentOuterClass.DeveloperConsentOptionOrBuilder
            public DeveloperConsentType getType() {
                return ((DeveloperConsentOption) this.instance).getType();
            }

            @Override // gatewayprotocol.v1.DeveloperConsentOuterClass.DeveloperConsentOptionOrBuilder
            public int getTypeValue() {
                return ((DeveloperConsentOption) this.instance).getTypeValue();
            }

            @Override // gatewayprotocol.v1.DeveloperConsentOuterClass.DeveloperConsentOptionOrBuilder
            public DeveloperConsentChoice getValue() {
                return ((DeveloperConsentOption) this.instance).getValue();
            }

            @Override // gatewayprotocol.v1.DeveloperConsentOuterClass.DeveloperConsentOptionOrBuilder
            public int getValueValue() {
                return ((DeveloperConsentOption) this.instance).getValueValue();
            }

            @Override // gatewayprotocol.v1.DeveloperConsentOuterClass.DeveloperConsentOptionOrBuilder
            public boolean hasCustomType() {
                return ((DeveloperConsentOption) this.instance).hasCustomType();
            }

            public Builder setCustomType(String r3) {
                copyOnWrite();
                DeveloperConsentOption.access$400((DeveloperConsentOption) this.instance, r3);
                return this;
            }

            public Builder setCustomTypeBytes(ByteString r3) {
                copyOnWrite();
                DeveloperConsentOption.access$600((DeveloperConsentOption) this.instance, r3);
                return this;
            }

            public Builder setType(DeveloperConsentType r3) {
                copyOnWrite();
                DeveloperConsentOption.access$200((DeveloperConsentOption) this.instance, r3);
                return this;
            }

            public Builder setTypeValue(int r3) {
                copyOnWrite();
                DeveloperConsentOption.access$100((DeveloperConsentOption) this.instance, r3);
                return this;
            }

            public Builder setValue(DeveloperConsentChoice r3) {
                copyOnWrite();
                DeveloperConsentOption.access$800((DeveloperConsentOption) this.instance, r3);
                return this;
            }

            public Builder setValueValue(int r3) {
                copyOnWrite();
                DeveloperConsentOption.access$700((DeveloperConsentOption) this.instance, r3);
                return this;
            }

            private Builder() {
                super(DeveloperConsentOption.access$000());
            }
        }

        static {
            DeveloperConsentOption r3 = new DeveloperConsentOption();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(DeveloperConsentOption.class, r3);
        }

        private DeveloperConsentOption() {
            this.customType_ = "";
        }

        static /* synthetic */ DeveloperConsentOption access$000() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$100(DeveloperConsentOption r3, int r4) {
            r3.setTypeValue(r4);
        }

        static /* synthetic */ void access$200(DeveloperConsentOption r3, DeveloperConsentType r4) {
            r3.setType(r4);
        }

        static /* synthetic */ void access$300(DeveloperConsentOption r3) {
            r3.clearType();
        }

        static /* synthetic */ void access$400(DeveloperConsentOption r3, String r4) {
            r3.setCustomType(r4);
        }

        static /* synthetic */ void access$500(DeveloperConsentOption r3) {
            r3.clearCustomType();
        }

        static /* synthetic */ void access$600(DeveloperConsentOption r3, ByteString r4) {
            r3.setCustomTypeBytes(r4);
        }

        static /* synthetic */ void access$700(DeveloperConsentOption r3, int r4) {
            r3.setValueValue(r4);
        }

        static /* synthetic */ void access$800(DeveloperConsentOption r3, DeveloperConsentChoice r4) {
            r3.setValue(r4);
        }

        static /* synthetic */ void access$900(DeveloperConsentOption r3) {
            r3.clearValue();
        }

        private void clearCustomType() {
            this.bitField0_ &= -2;
            this.customType_ = getDefaultInstance().getCustomType();
        }

        private void clearType() {
            this.type_ = 0;
        }

        private void clearValue() {
            this.value_ = 0;
        }

        public static DeveloperConsentOption getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static DeveloperConsentOption parseDelimitedFrom(InputStream r3) throws IOException {
            return (DeveloperConsentOption) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static DeveloperConsentOption parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (DeveloperConsentOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<DeveloperConsentOption> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setCustomType(String r3) {
            r3.getClass();
            this.bitField0_ |= 1;
            this.customType_ = r3;
        }

        private void setCustomTypeBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.customType_ = r3.toStringUtf8();
            this.bitField0_ |= 1;
        }

        private void setType(DeveloperConsentType r3) {
            this.type_ = r3.getNumber();
        }

        private void setTypeValue(int r3) {
            this.type_ = r3;
        }

        private void setValue(DeveloperConsentChoice r3) {
            this.value_ = r3.getNumber();
        }

        private void setValueValue(int r3) {
            this.value_ = r3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            AnonymousClass1 r6 = null;
            switch(AnonymousClass1.f81837a[r3.ordinal()]) {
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
            Parser<DeveloperConsentOption> r7 = PARSER;
            if (r7 == null) goto L12;
            return r7;
        L12:
            monitor-enter(DeveloperConsentOption.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L16
            if (r8 != null) goto L18;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r8;     // Catch: Throwable -> L16
        L18:
            monitor-exit(DeveloperConsentOption.class);     // Catch: Throwable -> L16
            return r8;
        L16:
            th = move-exception;
            throw th;
        L25:
            DeveloperConsentOption r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002ለ\u0000\u0003\f", new Object[]{"bitField0_", "type_", "customType_", "value_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r6);
        L30:
            return new DeveloperConsentOption();
        }

        @Override // gatewayprotocol.v1.DeveloperConsentOuterClass.DeveloperConsentOptionOrBuilder
        public String getCustomType() {
            return this.customType_;
        }

        @Override // gatewayprotocol.v1.DeveloperConsentOuterClass.DeveloperConsentOptionOrBuilder
        public ByteString getCustomTypeBytes() {
            return ByteString.copyFromUtf8(this.customType_);
        }

        @Override // gatewayprotocol.v1.DeveloperConsentOuterClass.DeveloperConsentOptionOrBuilder
        public DeveloperConsentType getType() {
            DeveloperConsentType r3 = DeveloperConsentType.forNumber(this.type_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return DeveloperConsentType.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.DeveloperConsentOuterClass.DeveloperConsentOptionOrBuilder
        public int getTypeValue() {
            return this.type_;
        }

        @Override // gatewayprotocol.v1.DeveloperConsentOuterClass.DeveloperConsentOptionOrBuilder
        public DeveloperConsentChoice getValue() {
            DeveloperConsentChoice r3 = DeveloperConsentChoice.forNumber(this.value_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return DeveloperConsentChoice.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.DeveloperConsentOuterClass.DeveloperConsentOptionOrBuilder
        public int getValueValue() {
            return this.value_;
        }

        @Override // gatewayprotocol.v1.DeveloperConsentOuterClass.DeveloperConsentOptionOrBuilder
        public boolean hasCustomType() {
            if ((this.bitField0_ & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        public static Builder newBuilder(DeveloperConsentOption r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static DeveloperConsentOption parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (DeveloperConsentOption) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DeveloperConsentOption parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (DeveloperConsentOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DeveloperConsentOption parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (DeveloperConsentOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static DeveloperConsentOption parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (DeveloperConsentOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DeveloperConsentOption parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (DeveloperConsentOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static DeveloperConsentOption parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (DeveloperConsentOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DeveloperConsentOption parseFrom(InputStream r3) throws IOException {
            return (DeveloperConsentOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static DeveloperConsentOption parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (DeveloperConsentOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DeveloperConsentOption parseFrom(CodedInputStream r3) throws IOException {
            return (DeveloperConsentOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static DeveloperConsentOption parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (DeveloperConsentOption) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface DeveloperConsentOptionOrBuilder extends MessageLiteOrBuilder {
        String getCustomType();

        ByteString getCustomTypeBytes();

        DeveloperConsentType getType();

        int getTypeValue();

        DeveloperConsentChoice getValue();

        int getValueValue();

        boolean hasCustomType();
    }

    public interface DeveloperConsentOrBuilder extends MessageLiteOrBuilder {
        DeveloperConsentOption getOptions(int r3);

        int getOptionsCount();

        List<DeveloperConsentOption> getOptionsList();
    }

    public static final enum DeveloperConsentType extends Enum<DeveloperConsentType> implements Internal.EnumLite {
        private static final /* synthetic */ DeveloperConsentType[] $VALUES = null;
        public static final DeveloperConsentType DEVELOPER_CONSENT_TYPE_CUSTOM = null;
        public static final int DEVELOPER_CONSENT_TYPE_CUSTOM_VALUE = 1;
        public static final DeveloperConsentType DEVELOPER_CONSENT_TYPE_GDPR_CONSENT = null;
        public static final int DEVELOPER_CONSENT_TYPE_GDPR_CONSENT_VALUE = 5;
        public static final DeveloperConsentType DEVELOPER_CONSENT_TYPE_NON_BEHAVIORAL = null;
        public static final int DEVELOPER_CONSENT_TYPE_NON_BEHAVIORAL_VALUE = 2;
        public static final DeveloperConsentType DEVELOPER_CONSENT_TYPE_PIPL_CONSENT = null;
        public static final int DEVELOPER_CONSENT_TYPE_PIPL_CONSENT_VALUE = 3;
        public static final DeveloperConsentType DEVELOPER_CONSENT_TYPE_PRIVACY_CONSENT = null;
        public static final int DEVELOPER_CONSENT_TYPE_PRIVACY_CONSENT_VALUE = 4;
        public static final DeveloperConsentType DEVELOPER_CONSENT_TYPE_SET_NON_BEHAVIORAL = null;
        public static final int DEVELOPER_CONSENT_TYPE_SET_NON_BEHAVIORAL_VALUE = 9;
        public static final DeveloperConsentType DEVELOPER_CONSENT_TYPE_SET_USER_CONSENT = null;
        public static final int DEVELOPER_CONSENT_TYPE_SET_USER_CONSENT_VALUE = 7;
        public static final DeveloperConsentType DEVELOPER_CONSENT_TYPE_SET_USER_OPT_OUT = null;
        public static final int DEVELOPER_CONSENT_TYPE_SET_USER_OPT_OUT_VALUE = 8;
        public static final DeveloperConsentType DEVELOPER_CONSENT_TYPE_UNSPECIFIED = null;
        public static final int DEVELOPER_CONSENT_TYPE_UNSPECIFIED_VALUE = 0;
        public static final DeveloperConsentType DEVELOPER_CONSENT_TYPE_USER_OVER_AGE_LIMIT = null;
        public static final int DEVELOPER_CONSENT_TYPE_USER_OVER_AGE_LIMIT_VALUE = 6;
        public static final DeveloperConsentType UNRECOGNIZED = null;
        private static final Internal.EnumLiteMap<DeveloperConsentType> internalValueMap = null;
        private final int value;

        private static final class DeveloperConsentTypeVerifier implements Internal.EnumVerifier {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final Internal.EnumVerifier f81839a = null;

            static {
                f81839a = new DeveloperConsentTypeVerifier();
            }

            private DeveloperConsentTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int r3) {
                if (DeveloperConsentType.forNumber(r3) == null) goto L6;
                return true;
            L6:
                return false;
            }
        }

        private static /* synthetic */ DeveloperConsentType[] $values() {
            return new DeveloperConsentType[]{DEVELOPER_CONSENT_TYPE_UNSPECIFIED, DEVELOPER_CONSENT_TYPE_CUSTOM, DEVELOPER_CONSENT_TYPE_NON_BEHAVIORAL, DEVELOPER_CONSENT_TYPE_PIPL_CONSENT, DEVELOPER_CONSENT_TYPE_PRIVACY_CONSENT, DEVELOPER_CONSENT_TYPE_GDPR_CONSENT, DEVELOPER_CONSENT_TYPE_USER_OVER_AGE_LIMIT, DEVELOPER_CONSENT_TYPE_SET_USER_CONSENT, DEVELOPER_CONSENT_TYPE_SET_USER_OPT_OUT, DEVELOPER_CONSENT_TYPE_SET_NON_BEHAVIORAL, UNRECOGNIZED};
        }

        static {
            DEVELOPER_CONSENT_TYPE_UNSPECIFIED = new DeveloperConsentType("DEVELOPER_CONSENT_TYPE_UNSPECIFIED", 0, 0);
            DEVELOPER_CONSENT_TYPE_CUSTOM = new DeveloperConsentType("DEVELOPER_CONSENT_TYPE_CUSTOM", 1, 1);
            DEVELOPER_CONSENT_TYPE_NON_BEHAVIORAL = new DeveloperConsentType("DEVELOPER_CONSENT_TYPE_NON_BEHAVIORAL", 2, 2);
            DEVELOPER_CONSENT_TYPE_PIPL_CONSENT = new DeveloperConsentType("DEVELOPER_CONSENT_TYPE_PIPL_CONSENT", 3, 3);
            DEVELOPER_CONSENT_TYPE_PRIVACY_CONSENT = new DeveloperConsentType("DEVELOPER_CONSENT_TYPE_PRIVACY_CONSENT", 4, 4);
            DEVELOPER_CONSENT_TYPE_GDPR_CONSENT = new DeveloperConsentType("DEVELOPER_CONSENT_TYPE_GDPR_CONSENT", 5, 5);
            DEVELOPER_CONSENT_TYPE_USER_OVER_AGE_LIMIT = new DeveloperConsentType("DEVELOPER_CONSENT_TYPE_USER_OVER_AGE_LIMIT", 6, 6);
            DEVELOPER_CONSENT_TYPE_SET_USER_CONSENT = new DeveloperConsentType("DEVELOPER_CONSENT_TYPE_SET_USER_CONSENT", 7, 7);
            DEVELOPER_CONSENT_TYPE_SET_USER_OPT_OUT = new DeveloperConsentType("DEVELOPER_CONSENT_TYPE_SET_USER_OPT_OUT", 8, 8);
            DEVELOPER_CONSENT_TYPE_SET_NON_BEHAVIORAL = new DeveloperConsentType("DEVELOPER_CONSENT_TYPE_SET_NON_BEHAVIORAL", 9, 9);
            UNRECOGNIZED = new DeveloperConsentType("UNRECOGNIZED", 10, -1);
            $VALUES = $values();
            internalValueMap = new AnonymousClass1();
        }

        private DeveloperConsentType(String r3, int r4, int r5) {
            super(r3, r4);
            this.value = r5;
        }

        public static DeveloperConsentType forNumber(int r3) {
            switch(r3) {
                case 0: goto L24;
                case 1: goto L22;
                case 2: goto L20;
                case 3: goto L18;
                case 4: goto L16;
                case 5: goto L14;
                case 6: goto L12;
                case 7: goto L10;
                case 8: goto L8;
                case 9: goto L6;
                default: goto L3;
            };
        L3:
            return null;
        L6:
            return DEVELOPER_CONSENT_TYPE_SET_NON_BEHAVIORAL;
        L8:
            return DEVELOPER_CONSENT_TYPE_SET_USER_OPT_OUT;
        L10:
            return DEVELOPER_CONSENT_TYPE_SET_USER_CONSENT;
        L12:
            return DEVELOPER_CONSENT_TYPE_USER_OVER_AGE_LIMIT;
        L14:
            return DEVELOPER_CONSENT_TYPE_GDPR_CONSENT;
        L16:
            return DEVELOPER_CONSENT_TYPE_PRIVACY_CONSENT;
        L18:
            return DEVELOPER_CONSENT_TYPE_PIPL_CONSENT;
        L20:
            return DEVELOPER_CONSENT_TYPE_NON_BEHAVIORAL;
        L22:
            return DEVELOPER_CONSENT_TYPE_CUSTOM;
        L24:
            return DEVELOPER_CONSENT_TYPE_UNSPECIFIED;
        }

        public static Internal.EnumLiteMap<DeveloperConsentType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return DeveloperConsentTypeVerifier.f81839a;
        }

        public static DeveloperConsentType valueOf(String r3) {
            return (DeveloperConsentType) Enum.valueOf(DeveloperConsentType.class, r3);
        }

        public static DeveloperConsentType[] values() {
            return (DeveloperConsentType[]) $VALUES.clone();
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) goto L7;
            return this.value;
        L7:
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static DeveloperConsentType valueOf(int r3) {
            return forNumber(r3);
        }
    }

    static {
    }

    private DeveloperConsentOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite r3) {
    }
}
