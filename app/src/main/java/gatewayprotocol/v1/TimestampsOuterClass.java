package gatewayprotocol.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.Timestamp;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public final class TimestampsOuterClass {

    /* JADX INFO: renamed from: gatewayprotocol.v1.TimestampsOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81889a = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f81889a = r3;
            r3[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f81889a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f81889a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f81889a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f81889a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f81889a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f81889a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class Timestamps extends GeneratedMessageLite<Timestamps, Builder> implements TimestampsOrBuilder {
        private static final Timestamps DEFAULT_INSTANCE = null;
        private static volatile Parser<Timestamps> PARSER = null;
        public static final int SESSION_DURATION_IN_FOREGROUND_FIELD_NUMBER = 3;
        public static final int SESSION_TIMESTAMP_FIELD_NUMBER = 2;
        public static final int TIMESTAMP_FIELD_NUMBER = 1;
        private int bitField0_;
        private long sessionDurationInForeground_;
        private long sessionTimestamp_;
        private Timestamp timestamp_;

        public static final class Builder extends GeneratedMessageLite.Builder<Timestamps, Builder> implements TimestampsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearSessionDurationInForeground() {
                copyOnWrite();
                Timestamps.access$700((Timestamps) this.instance);
                return this;
            }

            public Builder clearSessionTimestamp() {
                copyOnWrite();
                Timestamps.access$500((Timestamps) this.instance);
                return this;
            }

            public Builder clearTimestamp() {
                copyOnWrite();
                Timestamps.access$300((Timestamps) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.TimestampsOuterClass.TimestampsOrBuilder
            public long getSessionDurationInForeground() {
                return ((Timestamps) this.instance).getSessionDurationInForeground();
            }

            @Override // gatewayprotocol.v1.TimestampsOuterClass.TimestampsOrBuilder
            public long getSessionTimestamp() {
                return ((Timestamps) this.instance).getSessionTimestamp();
            }

            @Override // gatewayprotocol.v1.TimestampsOuterClass.TimestampsOrBuilder
            public Timestamp getTimestamp() {
                return ((Timestamps) this.instance).getTimestamp();
            }

            @Override // gatewayprotocol.v1.TimestampsOuterClass.TimestampsOrBuilder
            public boolean hasTimestamp() {
                return ((Timestamps) this.instance).hasTimestamp();
            }

            public Builder mergeTimestamp(Timestamp r3) {
                copyOnWrite();
                Timestamps.access$200((Timestamps) this.instance, r3);
                return this;
            }

            public Builder setSessionDurationInForeground(long r3) {
                copyOnWrite();
                Timestamps.access$600((Timestamps) this.instance, r3);
                return this;
            }

            public Builder setSessionTimestamp(long r3) {
                copyOnWrite();
                Timestamps.access$400((Timestamps) this.instance, r3);
                return this;
            }

            public Builder setTimestamp(Timestamp r3) {
                copyOnWrite();
                Timestamps.access$100((Timestamps) this.instance, r3);
                return this;
            }

            private Builder() {
                super(Timestamps.access$000());
            }

            public Builder setTimestamp(Timestamp.Builder r3) {
                copyOnWrite();
                Timestamps.access$100((Timestamps) this.instance, r3.build());
                return this;
            }
        }

        static {
            Timestamps r3 = new Timestamps();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(Timestamps.class, r3);
        }

        private Timestamps() {
        }

        static /* synthetic */ Timestamps access$000() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$100(Timestamps r3, Timestamp r4) {
            r3.setTimestamp(r4);
        }

        static /* synthetic */ void access$200(Timestamps r3, Timestamp r4) {
            r3.mergeTimestamp(r4);
        }

        static /* synthetic */ void access$300(Timestamps r3) {
            r3.clearTimestamp();
        }

        static /* synthetic */ void access$400(Timestamps r3, long r4) {
            r3.setSessionTimestamp(r4);
        }

        static /* synthetic */ void access$500(Timestamps r3) {
            r3.clearSessionTimestamp();
        }

        static /* synthetic */ void access$600(Timestamps r3, long r4) {
            r3.setSessionDurationInForeground(r4);
        }

        static /* synthetic */ void access$700(Timestamps r3) {
            r3.clearSessionDurationInForeground();
        }

        private void clearSessionDurationInForeground() {
            this.sessionDurationInForeground_ = 0;
        }

        private void clearSessionTimestamp() {
            this.sessionTimestamp_ = 0;
        }

        private void clearTimestamp() {
            this.timestamp_ = null;
            this.bitField0_ &= -2;
        }

        public static Timestamps getDefaultInstance() {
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

        public static Timestamps parseDelimitedFrom(InputStream r3) throws IOException {
            return (Timestamps) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static Timestamps parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (Timestamps) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<Timestamps> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setSessionDurationInForeground(long r3) {
            this.sessionDurationInForeground_ = r3;
        }

        private void setSessionTimestamp(long r3) {
            this.sessionTimestamp_ = r3;
        }

        private void setTimestamp(Timestamp r3) {
            r3.getClass();
            this.timestamp_ = r3;
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            AnonymousClass1 r6 = null;
            switch(AnonymousClass1.f81889a[r3.ordinal()]) {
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
            Parser<Timestamps> r7 = PARSER;
            if (r7 == null) goto L12;
            return r7;
        L12:
            monitor-enter(Timestamps.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L16
            if (r8 != null) goto L18;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r8;     // Catch: Throwable -> L16
        L18:
            monitor-exit(Timestamps.class);     // Catch: Throwable -> L16
            return r8;
        L16:
            th = move-exception;
            throw th;
        L25:
            Timestamps r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0002\u0003\u0002", new Object[]{"bitField0_", "timestamp_", "sessionTimestamp_", "sessionDurationInForeground_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r6);
        L30:
            return new Timestamps();
        }

        @Override // gatewayprotocol.v1.TimestampsOuterClass.TimestampsOrBuilder
        public long getSessionDurationInForeground() {
            return this.sessionDurationInForeground_;
        }

        @Override // gatewayprotocol.v1.TimestampsOuterClass.TimestampsOrBuilder
        public long getSessionTimestamp() {
            return this.sessionTimestamp_;
        }

        @Override // gatewayprotocol.v1.TimestampsOuterClass.TimestampsOrBuilder
        public Timestamp getTimestamp() {
            Timestamp r3 = this.timestamp_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return Timestamp.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.TimestampsOuterClass.TimestampsOrBuilder
        public boolean hasTimestamp() {
            if ((this.bitField0_ & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        public static Builder newBuilder(Timestamps r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static Timestamps parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (Timestamps) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Timestamps parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (Timestamps) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Timestamps parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (Timestamps) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Timestamps parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (Timestamps) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Timestamps parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (Timestamps) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Timestamps parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (Timestamps) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Timestamps parseFrom(InputStream r3) throws IOException {
            return (Timestamps) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Timestamps parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (Timestamps) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static Timestamps parseFrom(CodedInputStream r3) throws IOException {
            return (Timestamps) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Timestamps parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (Timestamps) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface TimestampsOrBuilder extends MessageLiteOrBuilder {
        long getSessionDurationInForeground();

        long getSessionTimestamp();

        Timestamp getTimestamp();

        boolean hasTimestamp();
    }

    static {
    }

    private TimestampsOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite r3) {
    }
}
