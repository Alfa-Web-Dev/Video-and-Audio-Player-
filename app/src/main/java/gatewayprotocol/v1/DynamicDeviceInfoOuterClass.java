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
public final class DynamicDeviceInfoOuterClass {

    /* JADX INFO: renamed from: gatewayprotocol.v1.DynamicDeviceInfoOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81847a = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f81847a = r3;
            r3[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f81847a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f81847a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f81847a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f81847a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f81847a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f81847a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class AccelerometerSample extends GeneratedMessageLite<AccelerometerSample, Builder> implements AccelerometerSampleOrBuilder {
        public static final int CLIENT_TIMESTAMP_FIELD_NUMBER = 1;
        private static final AccelerometerSample DEFAULT_INSTANCE = null;
        private static volatile Parser<AccelerometerSample> PARSER = null;
        public static final int X_FIELD_NUMBER = 2;
        public static final int Y_FIELD_NUMBER = 3;
        public static final int Z_FIELD_NUMBER = 4;
        private int bitField0_;
        private Timestamp clientTimestamp_;
        private float x_;
        private float y_;
        private float z_;

        public static final class Builder extends GeneratedMessageLite.Builder<AccelerometerSample, Builder> implements AccelerometerSampleOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearClientTimestamp() {
                copyOnWrite();
                AccelerometerSample.access$300((AccelerometerSample) this.instance);
                return this;
            }

            public Builder clearX() {
                copyOnWrite();
                AccelerometerSample.access$500((AccelerometerSample) this.instance);
                return this;
            }

            public Builder clearY() {
                copyOnWrite();
                AccelerometerSample.access$700((AccelerometerSample) this.instance);
                return this;
            }

            public Builder clearZ() {
                copyOnWrite();
                AccelerometerSample.access$900((AccelerometerSample) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.AccelerometerSampleOrBuilder
            public Timestamp getClientTimestamp() {
                return ((AccelerometerSample) this.instance).getClientTimestamp();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.AccelerometerSampleOrBuilder
            public float getX() {
                return ((AccelerometerSample) this.instance).getX();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.AccelerometerSampleOrBuilder
            public float getY() {
                return ((AccelerometerSample) this.instance).getY();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.AccelerometerSampleOrBuilder
            public float getZ() {
                return ((AccelerometerSample) this.instance).getZ();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.AccelerometerSampleOrBuilder
            public boolean hasClientTimestamp() {
                return ((AccelerometerSample) this.instance).hasClientTimestamp();
            }

            public Builder mergeClientTimestamp(Timestamp r3) {
                copyOnWrite();
                AccelerometerSample.access$200((AccelerometerSample) this.instance, r3);
                return this;
            }

            public Builder setClientTimestamp(Timestamp r3) {
                copyOnWrite();
                AccelerometerSample.access$100((AccelerometerSample) this.instance, r3);
                return this;
            }

            public Builder setX(float r3) {
                copyOnWrite();
                AccelerometerSample.access$400((AccelerometerSample) this.instance, r3);
                return this;
            }

            public Builder setY(float r3) {
                copyOnWrite();
                AccelerometerSample.access$600((AccelerometerSample) this.instance, r3);
                return this;
            }

            public Builder setZ(float r3) {
                copyOnWrite();
                AccelerometerSample.access$800((AccelerometerSample) this.instance, r3);
                return this;
            }

            private Builder() {
                super(AccelerometerSample.access$000());
            }

            public Builder setClientTimestamp(Timestamp.Builder r3) {
                copyOnWrite();
                AccelerometerSample.access$100((AccelerometerSample) this.instance, r3.build());
                return this;
            }
        }

        static {
            AccelerometerSample r3 = new AccelerometerSample();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(AccelerometerSample.class, r3);
        }

        private AccelerometerSample() {
        }

        static /* synthetic */ AccelerometerSample access$000() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$100(AccelerometerSample r3, Timestamp r4) {
            r3.setClientTimestamp(r4);
        }

        static /* synthetic */ void access$200(AccelerometerSample r3, Timestamp r4) {
            r3.mergeClientTimestamp(r4);
        }

        static /* synthetic */ void access$300(AccelerometerSample r3) {
            r3.clearClientTimestamp();
        }

        static /* synthetic */ void access$400(AccelerometerSample r3, float r4) {
            r3.setX(r4);
        }

        static /* synthetic */ void access$500(AccelerometerSample r3) {
            r3.clearX();
        }

        static /* synthetic */ void access$600(AccelerometerSample r3, float r4) {
            r3.setY(r4);
        }

        static /* synthetic */ void access$700(AccelerometerSample r3) {
            r3.clearY();
        }

        static /* synthetic */ void access$800(AccelerometerSample r3, float r4) {
            r3.setZ(r4);
        }

        static /* synthetic */ void access$900(AccelerometerSample r3) {
            r3.clearZ();
        }

        private void clearClientTimestamp() {
            this.clientTimestamp_ = null;
            this.bitField0_ &= -2;
        }

        private void clearX() {
            this.x_ = 0.0f;
        }

        private void clearY() {
            this.y_ = 0.0f;
        }

        private void clearZ() {
            this.z_ = 0.0f;
        }

        public static AccelerometerSample getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private void mergeClientTimestamp(Timestamp r3) {
            r3.getClass();
            Timestamp r4 = this.clientTimestamp_;
            if (r4 != null) goto L5;
        L7:
            this.clientTimestamp_ = r3;
        L8:
            this.bitField0_ |= 1;
            return;
        L5:
            if (r4 == Timestamp.getDefaultInstance()) goto L7;
            this.clientTimestamp_ = Timestamp.newBuilder(this.clientTimestamp_).mergeFrom(r3).buildPartial();
            goto L8
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static AccelerometerSample parseDelimitedFrom(InputStream r3) throws IOException {
            return (AccelerometerSample) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static AccelerometerSample parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (AccelerometerSample) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<AccelerometerSample> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setClientTimestamp(Timestamp r3) {
            r3.getClass();
            this.clientTimestamp_ = r3;
            this.bitField0_ |= 1;
        }

        private void setX(float r3) {
            this.x_ = r3;
        }

        private void setY(float r3) {
            this.y_ = r3;
        }

        private void setZ(float r3) {
            this.z_ = r3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            AnonymousClass1 r6 = null;
            switch(AnonymousClass1.f81847a[r3.ordinal()]) {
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
            Parser<AccelerometerSample> r7 = PARSER;
            if (r7 == null) goto L12;
            return r7;
        L12:
            monitor-enter(AccelerometerSample.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L16
            if (r8 != null) goto L18;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r8;     // Catch: Throwable -> L16
        L18:
            monitor-exit(AccelerometerSample.class);     // Catch: Throwable -> L16
            return r8;
        L16:
            th = move-exception;
            throw th;
        L25:
            AccelerometerSample r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0001\u0003\u0001\u0004\u0001", new Object[]{"bitField0_", "clientTimestamp_", "x_", "y_", "z_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r6);
        L30:
            return new AccelerometerSample();
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.AccelerometerSampleOrBuilder
        public Timestamp getClientTimestamp() {
            Timestamp r3 = this.clientTimestamp_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return Timestamp.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.AccelerometerSampleOrBuilder
        public float getX() {
            return this.x_;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.AccelerometerSampleOrBuilder
        public float getY() {
            return this.y_;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.AccelerometerSampleOrBuilder
        public float getZ() {
            return this.z_;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.AccelerometerSampleOrBuilder
        public boolean hasClientTimestamp() {
            if ((this.bitField0_ & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        public static Builder newBuilder(AccelerometerSample r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static AccelerometerSample parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AccelerometerSample) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AccelerometerSample parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AccelerometerSample) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AccelerometerSample parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (AccelerometerSample) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AccelerometerSample parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AccelerometerSample) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AccelerometerSample parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (AccelerometerSample) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AccelerometerSample parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (AccelerometerSample) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AccelerometerSample parseFrom(InputStream r3) throws IOException {
            return (AccelerometerSample) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AccelerometerSample parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AccelerometerSample) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static AccelerometerSample parseFrom(CodedInputStream r3) throws IOException {
            return (AccelerometerSample) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static AccelerometerSample parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (AccelerometerSample) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface AccelerometerSampleOrBuilder extends MessageLiteOrBuilder {
        Timestamp getClientTimestamp();

        float getX();

        float getY();

        float getZ();

        boolean hasClientTimestamp();
    }

    public static final enum ConnectionType extends Enum<ConnectionType> implements Internal.EnumLite {
        private static final /* synthetic */ ConnectionType[] $VALUES = null;
        public static final ConnectionType CONNECTION_TYPE_CELLULAR = null;
        public static final int CONNECTION_TYPE_CELLULAR_VALUE = 2;
        public static final ConnectionType CONNECTION_TYPE_UNSPECIFIED = null;
        public static final int CONNECTION_TYPE_UNSPECIFIED_VALUE = 0;
        public static final ConnectionType CONNECTION_TYPE_WIFI = null;
        public static final int CONNECTION_TYPE_WIFI_VALUE = 1;
        public static final ConnectionType UNRECOGNIZED = null;
        private static final Internal.EnumLiteMap<ConnectionType> internalValueMap = null;
        private final int value;

        private static final class ConnectionTypeVerifier implements Internal.EnumVerifier {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final Internal.EnumVerifier f81848a = null;

            static {
                f81848a = new ConnectionTypeVerifier();
            }

            private ConnectionTypeVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int r3) {
                if (ConnectionType.forNumber(r3) == null) goto L6;
                return true;
            L6:
                return false;
            }
        }

        private static /* synthetic */ ConnectionType[] $values() {
            return new ConnectionType[]{CONNECTION_TYPE_UNSPECIFIED, CONNECTION_TYPE_WIFI, CONNECTION_TYPE_CELLULAR, UNRECOGNIZED};
        }

        static {
            CONNECTION_TYPE_UNSPECIFIED = new ConnectionType("CONNECTION_TYPE_UNSPECIFIED", 0, 0);
            CONNECTION_TYPE_WIFI = new ConnectionType("CONNECTION_TYPE_WIFI", 1, 1);
            CONNECTION_TYPE_CELLULAR = new ConnectionType("CONNECTION_TYPE_CELLULAR", 2, 2);
            UNRECOGNIZED = new ConnectionType("UNRECOGNIZED", 3, -1);
            $VALUES = $values();
            internalValueMap = new AnonymousClass1();
        }

        private ConnectionType(String r3, int r4, int r5) {
            super(r3, r4);
            this.value = r5;
        }

        public static ConnectionType forNumber(int r3) {
            if (r3 == 0) goto L14;
            if (r3 == 1) goto L12;
            if (r3 == 2) goto L10;
            return null;
        L10:
            return CONNECTION_TYPE_CELLULAR;
        L12:
            return CONNECTION_TYPE_WIFI;
        L14:
            return CONNECTION_TYPE_UNSPECIFIED;
        }

        public static Internal.EnumLiteMap<ConnectionType> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return ConnectionTypeVerifier.f81848a;
        }

        public static ConnectionType valueOf(String r3) {
            return (ConnectionType) Enum.valueOf(ConnectionType.class, r3);
        }

        public static ConnectionType[] values() {
            return (ConnectionType[]) $VALUES.clone();
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) goto L7;
            return this.value;
        L7:
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static ConnectionType valueOf(int r3) {
            return forNumber(r3);
        }
    }

    public static final class DynamicDeviceInfo extends GeneratedMessageLite<DynamicDeviceInfo, Builder> implements DynamicDeviceInfoOrBuilder {
        public static final int ACCELEROMETER_SAMPLES_FIELD_NUMBER = 22;
        public static final int ANDROID_FIELD_NUMBER = 12;
        public static final int APP_ACTIVE_FIELD_NUMBER = 17;
        public static final int BATTERY_LEVEL_FIELD_NUMBER = 14;
        public static final int BATTERY_STATUS_FIELD_NUMBER = 15;
        public static final int CONNECTION_TYPE_FIELD_NUMBER = 16;
        private static final DynamicDeviceInfo DEFAULT_INSTANCE = null;
        public static final int FREE_DISK_SPACE_FIELD_NUMBER = 5;
        public static final int FREE_RAM_MEMORY_FIELD_NUMBER = 6;
        public static final int IOS_FIELD_NUMBER = 13;
        public static final int LANGUAGE_FIELD_NUMBER = 1;
        public static final int LIMITED_OPEN_AD_TRACKING_FIELD_NUMBER = 11;
        public static final int LIMITED_TRACKING_FIELD_NUMBER = 10;
        public static final int LOW_POWER_MODE_FIELD_NUMBER = 18;
        public static final int NETWORK_OPERATOR_FIELD_NUMBER = 2;
        public static final int NETWORK_OPERATOR_NAME_FIELD_NUMBER = 3;
        private static volatile Parser<DynamicDeviceInfo> PARSER = null;
        public static final int SCREEN_HEIGHT_FIELD_NUMBER = 21;
        public static final int SCREEN_WIDTH_FIELD_NUMBER = 20;
        public static final int TIME_ZONE_FIELD_NUMBER = 8;
        public static final int TIME_ZONE_OFFSET_FIELD_NUMBER = 9;
        public static final int USER_ID_FIELD_NUMBER = 19;
        public static final int WEB_FIELD_NUMBER = 23;
        public static final int WIRED_HEADSET_FIELD_NUMBER = 7;
        private Internal.ProtobufList<AccelerometerSample> accelerometerSamples_;
        private boolean appActive_;
        private double batteryLevel_;
        private int batteryStatus_;
        private int bitField0_;
        private int connectionType_;
        private long freeDiskSpace_;
        private long freeRamMemory_;
        private String language_;
        private boolean limitedOpenAdTracking_;
        private boolean limitedTracking_;
        private boolean lowPowerMode_;
        private String networkOperatorName_;
        private String networkOperator_;
        private int platformSpecificCase_;
        private Object platformSpecific_;
        private int screenHeight_;
        private int screenWidth_;
        private long timeZoneOffset_;
        private String timeZone_;
        private String userId_;
        private boolean wiredHeadset_;

        public static final class Android extends GeneratedMessageLite<Android, Builder> implements AndroidOrBuilder {
            public static final int ACCESSIBILITY_DISPLAY_DALTONIZER_FIELD_NUMBER = 22;
            public static final int ADB_ENABLED_FIELD_NUMBER = 5;
            public static final int AIRPLANE_MODE_FIELD_NUMBER = 11;
            public static final int ANIMATOR_SCALE_FIELD_NUMBER = 21;
            public static final int CHARGING_TYPE_FIELD_NUMBER = 15;
            private static final Android DEFAULT_INSTANCE = null;
            public static final int DEVICE_ELAPSED_REALTIME_FIELD_NUMBER = 10;
            public static final int DEVICE_UP_TIME_FIELD_NUMBER = 9;
            public static final int DISPLAY_INVERSION_ENABLED_FIELD_NUMBER = 23;
            public static final int FONT_SCALE_FIELD_NUMBER = 20;
            public static final int FREE_DISK_SPACE_INTERNAL_FIELD_NUMBER = 16;
            public static final int JVM_FREE_MEMORY_FIELD_NUMBER = 18;
            public static final int JVM_TOTAL_MEMORY_FIELD_NUMBER = 19;
            public static final int MAX_VOLUME_FIELD_NUMBER = 8;
            public static final int NETWORK_CAPABILITY_TRANSPORTS_FIELD_NUMBER = 14;
            public static final int NETWORK_CONNECTED_FIELD_NUMBER = 1;
            public static final int NETWORK_METERED_FIELD_NUMBER = 3;
            public static final int NETWORK_TYPE_FIELD_NUMBER = 2;
            private static volatile Parser<Android> PARSER = null;
            public static final int SCREEN_BRIGHTNESS_FIELD_NUMBER = 17;
            public static final int SD_CARD_PRESENT_FIELD_NUMBER = 13;
            public static final int STAY_ON_WHILE_PLUGGED_IN_FIELD_NUMBER = 12;
            public static final int TELEPHONY_MANAGER_NETWORK_TYPE_FIELD_NUMBER = 4;
            public static final int USB_CONNECTED_FIELD_NUMBER = 6;
            public static final int VOLUME_FIELD_NUMBER = 7;
            private int accessibilityDisplayDaltonizer_;
            private boolean adbEnabled_;
            private boolean airplaneMode_;
            private float animatorScale_;
            private int bitField0_;
            private int chargingType_;
            private long deviceElapsedRealtime_;
            private long deviceUpTime_;
            private boolean displayInversionEnabled_;
            private float fontScale_;
            private long freeDiskSpaceInternal_;
            private long jvmFreeMemory_;
            private long jvmTotalMemory_;
            private double maxVolume_;
            private NetworkCapabilityTransportsOuterClass.NetworkCapabilityTransports networkCapabilityTransports_;
            private boolean networkConnected_;
            private boolean networkMetered_;
            private int networkType_;
            private double screenBrightness_;
            private boolean sdCardPresent_;
            private boolean stayOnWhilePluggedIn_;
            private int telephonyManagerNetworkType_;
            private boolean usbConnected_;
            private double volume_;

            public static final class Builder extends GeneratedMessageLite.Builder<Android, Builder> implements AndroidOrBuilder {
                /* synthetic */ Builder(AnonymousClass1 r3) {
                    this();
                }

                public Builder clearAccessibilityDisplayDaltonizer() {
                    copyOnWrite();
                    Android.access$5600((Android) this.instance);
                    return this;
                }

                public Builder clearAdbEnabled() {
                    copyOnWrite();
                    Android.access$2100((Android) this.instance);
                    return this;
                }

                public Builder clearAirplaneMode() {
                    copyOnWrite();
                    Android.access$3300((Android) this.instance);
                    return this;
                }

                public Builder clearAnimatorScale() {
                    copyOnWrite();
                    Android.access$5400((Android) this.instance);
                    return this;
                }

                public Builder clearChargingType() {
                    copyOnWrite();
                    Android.access$4200((Android) this.instance);
                    return this;
                }

                public Builder clearDeviceElapsedRealtime() {
                    copyOnWrite();
                    Android.access$3100((Android) this.instance);
                    return this;
                }

                public Builder clearDeviceUpTime() {
                    copyOnWrite();
                    Android.access$2900((Android) this.instance);
                    return this;
                }

                public Builder clearDisplayInversionEnabled() {
                    copyOnWrite();
                    Android.access$5800((Android) this.instance);
                    return this;
                }

                public Builder clearFontScale() {
                    copyOnWrite();
                    Android.access$5200((Android) this.instance);
                    return this;
                }

                public Builder clearFreeDiskSpaceInternal() {
                    copyOnWrite();
                    Android.access$4400((Android) this.instance);
                    return this;
                }

                public Builder clearJvmFreeMemory() {
                    copyOnWrite();
                    Android.access$4800((Android) this.instance);
                    return this;
                }

                public Builder clearJvmTotalMemory() {
                    copyOnWrite();
                    Android.access$5000((Android) this.instance);
                    return this;
                }

                public Builder clearMaxVolume() {
                    copyOnWrite();
                    Android.access$2700((Android) this.instance);
                    return this;
                }

                public Builder clearNetworkCapabilityTransports() {
                    copyOnWrite();
                    Android.access$4000((Android) this.instance);
                    return this;
                }

                public Builder clearNetworkConnected() {
                    copyOnWrite();
                    Android.access$1300((Android) this.instance);
                    return this;
                }

                public Builder clearNetworkMetered() {
                    copyOnWrite();
                    Android.access$1700((Android) this.instance);
                    return this;
                }

                public Builder clearNetworkType() {
                    copyOnWrite();
                    Android.access$1500((Android) this.instance);
                    return this;
                }

                public Builder clearScreenBrightness() {
                    copyOnWrite();
                    Android.access$4600((Android) this.instance);
                    return this;
                }

                public Builder clearSdCardPresent() {
                    copyOnWrite();
                    Android.access$3700((Android) this.instance);
                    return this;
                }

                public Builder clearStayOnWhilePluggedIn() {
                    copyOnWrite();
                    Android.access$3500((Android) this.instance);
                    return this;
                }

                public Builder clearTelephonyManagerNetworkType() {
                    copyOnWrite();
                    Android.access$1900((Android) this.instance);
                    return this;
                }

                public Builder clearUsbConnected() {
                    copyOnWrite();
                    Android.access$2300((Android) this.instance);
                    return this;
                }

                public Builder clearVolume() {
                    copyOnWrite();
                    Android.access$2500((Android) this.instance);
                    return this;
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public int getAccessibilityDisplayDaltonizer() {
                    return ((Android) this.instance).getAccessibilityDisplayDaltonizer();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean getAdbEnabled() {
                    return ((Android) this.instance).getAdbEnabled();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean getAirplaneMode() {
                    return ((Android) this.instance).getAirplaneMode();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public float getAnimatorScale() {
                    return ((Android) this.instance).getAnimatorScale();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public int getChargingType() {
                    return ((Android) this.instance).getChargingType();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public long getDeviceElapsedRealtime() {
                    return ((Android) this.instance).getDeviceElapsedRealtime();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public long getDeviceUpTime() {
                    return ((Android) this.instance).getDeviceUpTime();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean getDisplayInversionEnabled() {
                    return ((Android) this.instance).getDisplayInversionEnabled();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public float getFontScale() {
                    return ((Android) this.instance).getFontScale();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public long getFreeDiskSpaceInternal() {
                    return ((Android) this.instance).getFreeDiskSpaceInternal();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public long getJvmFreeMemory() {
                    return ((Android) this.instance).getJvmFreeMemory();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public long getJvmTotalMemory() {
                    return ((Android) this.instance).getJvmTotalMemory();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public double getMaxVolume() {
                    return ((Android) this.instance).getMaxVolume();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public NetworkCapabilityTransportsOuterClass.NetworkCapabilityTransports getNetworkCapabilityTransports() {
                    return ((Android) this.instance).getNetworkCapabilityTransports();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean getNetworkConnected() {
                    return ((Android) this.instance).getNetworkConnected();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean getNetworkMetered() {
                    return ((Android) this.instance).getNetworkMetered();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public int getNetworkType() {
                    return ((Android) this.instance).getNetworkType();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public double getScreenBrightness() {
                    return ((Android) this.instance).getScreenBrightness();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean getSdCardPresent() {
                    return ((Android) this.instance).getSdCardPresent();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean getStayOnWhilePluggedIn() {
                    return ((Android) this.instance).getStayOnWhilePluggedIn();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public int getTelephonyManagerNetworkType() {
                    return ((Android) this.instance).getTelephonyManagerNetworkType();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean getUsbConnected() {
                    return ((Android) this.instance).getUsbConnected();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public double getVolume() {
                    return ((Android) this.instance).getVolume();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean hasAccessibilityDisplayDaltonizer() {
                    return ((Android) this.instance).hasAccessibilityDisplayDaltonizer();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean hasAdbEnabled() {
                    return ((Android) this.instance).hasAdbEnabled();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean hasAirplaneMode() {
                    return ((Android) this.instance).hasAirplaneMode();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean hasAnimatorScale() {
                    return ((Android) this.instance).hasAnimatorScale();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean hasChargingType() {
                    return ((Android) this.instance).hasChargingType();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean hasDeviceElapsedRealtime() {
                    return ((Android) this.instance).hasDeviceElapsedRealtime();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean hasDeviceUpTime() {
                    return ((Android) this.instance).hasDeviceUpTime();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean hasDisplayInversionEnabled() {
                    return ((Android) this.instance).hasDisplayInversionEnabled();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean hasFontScale() {
                    return ((Android) this.instance).hasFontScale();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean hasFreeDiskSpaceInternal() {
                    return ((Android) this.instance).hasFreeDiskSpaceInternal();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean hasJvmFreeMemory() {
                    return ((Android) this.instance).hasJvmFreeMemory();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean hasJvmTotalMemory() {
                    return ((Android) this.instance).hasJvmTotalMemory();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean hasMaxVolume() {
                    return ((Android) this.instance).hasMaxVolume();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean hasNetworkCapabilityTransports() {
                    return ((Android) this.instance).hasNetworkCapabilityTransports();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean hasNetworkConnected() {
                    return ((Android) this.instance).hasNetworkConnected();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean hasNetworkMetered() {
                    return ((Android) this.instance).hasNetworkMetered();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean hasNetworkType() {
                    return ((Android) this.instance).hasNetworkType();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean hasScreenBrightness() {
                    return ((Android) this.instance).hasScreenBrightness();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean hasSdCardPresent() {
                    return ((Android) this.instance).hasSdCardPresent();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean hasStayOnWhilePluggedIn() {
                    return ((Android) this.instance).hasStayOnWhilePluggedIn();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean hasTelephonyManagerNetworkType() {
                    return ((Android) this.instance).hasTelephonyManagerNetworkType();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean hasUsbConnected() {
                    return ((Android) this.instance).hasUsbConnected();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
                public boolean hasVolume() {
                    return ((Android) this.instance).hasVolume();
                }

                public Builder mergeNetworkCapabilityTransports(NetworkCapabilityTransportsOuterClass.NetworkCapabilityTransports r3) {
                    copyOnWrite();
                    Android.access$3900((Android) this.instance, r3);
                    return this;
                }

                public Builder setAccessibilityDisplayDaltonizer(int r3) {
                    copyOnWrite();
                    Android.access$5500((Android) this.instance, r3);
                    return this;
                }

                public Builder setAdbEnabled(boolean r3) {
                    copyOnWrite();
                    Android.access$2000((Android) this.instance, r3);
                    return this;
                }

                public Builder setAirplaneMode(boolean r3) {
                    copyOnWrite();
                    Android.access$3200((Android) this.instance, r3);
                    return this;
                }

                public Builder setAnimatorScale(float r3) {
                    copyOnWrite();
                    Android.access$5300((Android) this.instance, r3);
                    return this;
                }

                public Builder setChargingType(int r3) {
                    copyOnWrite();
                    Android.access$4100((Android) this.instance, r3);
                    return this;
                }

                public Builder setDeviceElapsedRealtime(long r3) {
                    copyOnWrite();
                    Android.access$3000((Android) this.instance, r3);
                    return this;
                }

                public Builder setDeviceUpTime(long r3) {
                    copyOnWrite();
                    Android.access$2800((Android) this.instance, r3);
                    return this;
                }

                public Builder setDisplayInversionEnabled(boolean r3) {
                    copyOnWrite();
                    Android.access$5700((Android) this.instance, r3);
                    return this;
                }

                public Builder setFontScale(float r3) {
                    copyOnWrite();
                    Android.access$5100((Android) this.instance, r3);
                    return this;
                }

                public Builder setFreeDiskSpaceInternal(long r3) {
                    copyOnWrite();
                    Android.access$4300((Android) this.instance, r3);
                    return this;
                }

                public Builder setJvmFreeMemory(long r3) {
                    copyOnWrite();
                    Android.access$4700((Android) this.instance, r3);
                    return this;
                }

                public Builder setJvmTotalMemory(long r3) {
                    copyOnWrite();
                    Android.access$4900((Android) this.instance, r3);
                    return this;
                }

                public Builder setMaxVolume(double r3) {
                    copyOnWrite();
                    Android.access$2600((Android) this.instance, r3);
                    return this;
                }

                public Builder setNetworkCapabilityTransports(NetworkCapabilityTransportsOuterClass.NetworkCapabilityTransports r3) {
                    copyOnWrite();
                    Android.access$3800((Android) this.instance, r3);
                    return this;
                }

                public Builder setNetworkConnected(boolean r3) {
                    copyOnWrite();
                    Android.access$1200((Android) this.instance, r3);
                    return this;
                }

                public Builder setNetworkMetered(boolean r3) {
                    copyOnWrite();
                    Android.access$1600((Android) this.instance, r3);
                    return this;
                }

                public Builder setNetworkType(int r3) {
                    copyOnWrite();
                    Android.access$1400((Android) this.instance, r3);
                    return this;
                }

                public Builder setScreenBrightness(double r3) {
                    copyOnWrite();
                    Android.access$4500((Android) this.instance, r3);
                    return this;
                }

                public Builder setSdCardPresent(boolean r3) {
                    copyOnWrite();
                    Android.access$3600((Android) this.instance, r3);
                    return this;
                }

                public Builder setStayOnWhilePluggedIn(boolean r3) {
                    copyOnWrite();
                    Android.access$3400((Android) this.instance, r3);
                    return this;
                }

                public Builder setTelephonyManagerNetworkType(int r3) {
                    copyOnWrite();
                    Android.access$1800((Android) this.instance, r3);
                    return this;
                }

                public Builder setUsbConnected(boolean r3) {
                    copyOnWrite();
                    Android.access$2200((Android) this.instance, r3);
                    return this;
                }

                public Builder setVolume(double r3) {
                    copyOnWrite();
                    Android.access$2400((Android) this.instance, r3);
                    return this;
                }

                private Builder() {
                    super(Android.access$1100());
                }

                public Builder setNetworkCapabilityTransports(NetworkCapabilityTransportsOuterClass.NetworkCapabilityTransports.Builder r3) {
                    copyOnWrite();
                    Android.access$3800((Android) this.instance, r3.build());
                    return this;
                }
            }

            static {
                Android r3 = new Android();
                DEFAULT_INSTANCE = r3;
                GeneratedMessageLite.registerDefaultInstance(Android.class, r3);
            }

            private Android() {
            }

            static /* synthetic */ Android access$1100() {
                return DEFAULT_INSTANCE;
            }

            static /* synthetic */ void access$1200(Android r3, boolean r4) {
                r3.setNetworkConnected(r4);
            }

            static /* synthetic */ void access$1300(Android r3) {
                r3.clearNetworkConnected();
            }

            static /* synthetic */ void access$1400(Android r3, int r4) {
                r3.setNetworkType(r4);
            }

            static /* synthetic */ void access$1500(Android r3) {
                r3.clearNetworkType();
            }

            static /* synthetic */ void access$1600(Android r3, boolean r4) {
                r3.setNetworkMetered(r4);
            }

            static /* synthetic */ void access$1700(Android r3) {
                r3.clearNetworkMetered();
            }

            static /* synthetic */ void access$1800(Android r3, int r4) {
                r3.setTelephonyManagerNetworkType(r4);
            }

            static /* synthetic */ void access$1900(Android r3) {
                r3.clearTelephonyManagerNetworkType();
            }

            static /* synthetic */ void access$2000(Android r3, boolean r4) {
                r3.setAdbEnabled(r4);
            }

            static /* synthetic */ void access$2100(Android r3) {
                r3.clearAdbEnabled();
            }

            static /* synthetic */ void access$2200(Android r3, boolean r4) {
                r3.setUsbConnected(r4);
            }

            static /* synthetic */ void access$2300(Android r3) {
                r3.clearUsbConnected();
            }

            static /* synthetic */ void access$2400(Android r3, double r4) {
                r3.setVolume(r4);
            }

            static /* synthetic */ void access$2500(Android r3) {
                r3.clearVolume();
            }

            static /* synthetic */ void access$2600(Android r3, double r4) {
                r3.setMaxVolume(r4);
            }

            static /* synthetic */ void access$2700(Android r3) {
                r3.clearMaxVolume();
            }

            static /* synthetic */ void access$2800(Android r3, long r4) {
                r3.setDeviceUpTime(r4);
            }

            static /* synthetic */ void access$2900(Android r3) {
                r3.clearDeviceUpTime();
            }

            static /* synthetic */ void access$3000(Android r3, long r4) {
                r3.setDeviceElapsedRealtime(r4);
            }

            static /* synthetic */ void access$3100(Android r3) {
                r3.clearDeviceElapsedRealtime();
            }

            static /* synthetic */ void access$3200(Android r3, boolean r4) {
                r3.setAirplaneMode(r4);
            }

            static /* synthetic */ void access$3300(Android r3) {
                r3.clearAirplaneMode();
            }

            static /* synthetic */ void access$3400(Android r3, boolean r4) {
                r3.setStayOnWhilePluggedIn(r4);
            }

            static /* synthetic */ void access$3500(Android r3) {
                r3.clearStayOnWhilePluggedIn();
            }

            static /* synthetic */ void access$3600(Android r3, boolean r4) {
                r3.setSdCardPresent(r4);
            }

            static /* synthetic */ void access$3700(Android r3) {
                r3.clearSdCardPresent();
            }

            static /* synthetic */ void access$3800(Android r3, NetworkCapabilityTransportsOuterClass.NetworkCapabilityTransports r4) {
                r3.setNetworkCapabilityTransports(r4);
            }

            static /* synthetic */ void access$3900(Android r3, NetworkCapabilityTransportsOuterClass.NetworkCapabilityTransports r4) {
                r3.mergeNetworkCapabilityTransports(r4);
            }

            static /* synthetic */ void access$4000(Android r3) {
                r3.clearNetworkCapabilityTransports();
            }

            static /* synthetic */ void access$4100(Android r3, int r4) {
                r3.setChargingType(r4);
            }

            static /* synthetic */ void access$4200(Android r3) {
                r3.clearChargingType();
            }

            static /* synthetic */ void access$4300(Android r3, long r4) {
                r3.setFreeDiskSpaceInternal(r4);
            }

            static /* synthetic */ void access$4400(Android r3) {
                r3.clearFreeDiskSpaceInternal();
            }

            static /* synthetic */ void access$4500(Android r3, double r4) {
                r3.setScreenBrightness(r4);
            }

            static /* synthetic */ void access$4600(Android r3) {
                r3.clearScreenBrightness();
            }

            static /* synthetic */ void access$4700(Android r3, long r4) {
                r3.setJvmFreeMemory(r4);
            }

            static /* synthetic */ void access$4800(Android r3) {
                r3.clearJvmFreeMemory();
            }

            static /* synthetic */ void access$4900(Android r3, long r4) {
                r3.setJvmTotalMemory(r4);
            }

            static /* synthetic */ void access$5000(Android r3) {
                r3.clearJvmTotalMemory();
            }

            static /* synthetic */ void access$5100(Android r3, float r4) {
                r3.setFontScale(r4);
            }

            static /* synthetic */ void access$5200(Android r3) {
                r3.clearFontScale();
            }

            static /* synthetic */ void access$5300(Android r3, float r4) {
                r3.setAnimatorScale(r4);
            }

            static /* synthetic */ void access$5400(Android r3) {
                r3.clearAnimatorScale();
            }

            static /* synthetic */ void access$5500(Android r3, int r4) {
                r3.setAccessibilityDisplayDaltonizer(r4);
            }

            static /* synthetic */ void access$5600(Android r3) {
                r3.clearAccessibilityDisplayDaltonizer();
            }

            static /* synthetic */ void access$5700(Android r3, boolean r4) {
                r3.setDisplayInversionEnabled(r4);
            }

            static /* synthetic */ void access$5800(Android r3) {
                r3.clearDisplayInversionEnabled();
            }

            private void clearAccessibilityDisplayDaltonizer() {
                this.bitField0_ &= -2097153;
                this.accessibilityDisplayDaltonizer_ = 0;
            }

            private void clearAdbEnabled() {
                this.bitField0_ &= -17;
                this.adbEnabled_ = false;
            }

            private void clearAirplaneMode() {
                this.bitField0_ &= -1025;
                this.airplaneMode_ = false;
            }

            private void clearAnimatorScale() {
                this.bitField0_ &= -1048577;
                this.animatorScale_ = 0.0f;
            }

            private void clearChargingType() {
                this.bitField0_ &= -16385;
                this.chargingType_ = 0;
            }

            private void clearDeviceElapsedRealtime() {
                this.bitField0_ &= -513;
                this.deviceElapsedRealtime_ = 0;
            }

            private void clearDeviceUpTime() {
                this.bitField0_ &= -257;
                this.deviceUpTime_ = 0;
            }

            private void clearDisplayInversionEnabled() {
                this.bitField0_ &= -4194305;
                this.displayInversionEnabled_ = false;
            }

            private void clearFontScale() {
                this.bitField0_ &= -524289;
                this.fontScale_ = 0.0f;
            }

            private void clearFreeDiskSpaceInternal() {
                this.bitField0_ &= -32769;
                this.freeDiskSpaceInternal_ = 0;
            }

            private void clearJvmFreeMemory() {
                this.bitField0_ &= -131073;
                this.jvmFreeMemory_ = 0;
            }

            private void clearJvmTotalMemory() {
                this.bitField0_ &= -262145;
                this.jvmTotalMemory_ = 0;
            }

            private void clearMaxVolume() {
                this.bitField0_ &= -129;
                this.maxVolume_ = 0.0d;
            }

            private void clearNetworkCapabilityTransports() {
                this.networkCapabilityTransports_ = null;
                this.bitField0_ &= -8193;
            }

            private void clearNetworkConnected() {
                this.bitField0_ &= -2;
                this.networkConnected_ = false;
            }

            private void clearNetworkMetered() {
                this.bitField0_ &= -5;
                this.networkMetered_ = false;
            }

            private void clearNetworkType() {
                this.bitField0_ &= -3;
                this.networkType_ = 0;
            }

            private void clearScreenBrightness() {
                this.bitField0_ &= -65537;
                this.screenBrightness_ = 0.0d;
            }

            private void clearSdCardPresent() {
                this.bitField0_ &= -4097;
                this.sdCardPresent_ = false;
            }

            private void clearStayOnWhilePluggedIn() {
                this.bitField0_ &= -2049;
                this.stayOnWhilePluggedIn_ = false;
            }

            private void clearTelephonyManagerNetworkType() {
                this.bitField0_ &= -9;
                this.telephonyManagerNetworkType_ = 0;
            }

            private void clearUsbConnected() {
                this.bitField0_ &= -33;
                this.usbConnected_ = false;
            }

            private void clearVolume() {
                this.bitField0_ &= -65;
                this.volume_ = 0.0d;
            }

            public static Android getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            private void mergeNetworkCapabilityTransports(NetworkCapabilityTransportsOuterClass.NetworkCapabilityTransports r3) {
                r3.getClass();
                NetworkCapabilityTransportsOuterClass.NetworkCapabilityTransports r4 = this.networkCapabilityTransports_;
                if (r4 != null) goto L5;
            L7:
                this.networkCapabilityTransports_ = r3;
            L8:
                this.bitField0_ |= 8192;
                return;
            L5:
                if (r4 == NetworkCapabilityTransportsOuterClass.NetworkCapabilityTransports.getDefaultInstance()) goto L7;
                this.networkCapabilityTransports_ = NetworkCapabilityTransportsOuterClass.NetworkCapabilityTransports.newBuilder(this.networkCapabilityTransports_).mergeFrom(r3).buildPartial();
                goto L8
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static Android parseDelimitedFrom(InputStream r3) throws IOException {
                return (Android) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
            }

            public static Android parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
                return (Android) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
            }

            public static Parser<Android> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            private void setAccessibilityDisplayDaltonizer(int r3) {
                this.bitField0_ |= 2097152;
                this.accessibilityDisplayDaltonizer_ = r3;
            }

            private void setAdbEnabled(boolean r3) {
                this.bitField0_ |= 16;
                this.adbEnabled_ = r3;
            }

            private void setAirplaneMode(boolean r3) {
                this.bitField0_ |= 1024;
                this.airplaneMode_ = r3;
            }

            private void setAnimatorScale(float r3) {
                this.bitField0_ |= 1048576;
                this.animatorScale_ = r3;
            }

            private void setChargingType(int r3) {
                this.bitField0_ |= 16384;
                this.chargingType_ = r3;
            }

            private void setDeviceElapsedRealtime(long r3) {
                this.bitField0_ |= 512;
                this.deviceElapsedRealtime_ = r3;
            }

            private void setDeviceUpTime(long r3) {
                this.bitField0_ |= 256;
                this.deviceUpTime_ = r3;
            }

            private void setDisplayInversionEnabled(boolean r3) {
                this.bitField0_ |= 4194304;
                this.displayInversionEnabled_ = r3;
            }

            private void setFontScale(float r3) {
                this.bitField0_ |= 524288;
                this.fontScale_ = r3;
            }

            private void setFreeDiskSpaceInternal(long r3) {
                this.bitField0_ |= 32768;
                this.freeDiskSpaceInternal_ = r3;
            }

            private void setJvmFreeMemory(long r3) {
                this.bitField0_ |= 131072;
                this.jvmFreeMemory_ = r3;
            }

            private void setJvmTotalMemory(long r3) {
                this.bitField0_ |= 262144;
                this.jvmTotalMemory_ = r3;
            }

            private void setMaxVolume(double r3) {
                this.bitField0_ |= 128;
                this.maxVolume_ = r3;
            }

            private void setNetworkCapabilityTransports(NetworkCapabilityTransportsOuterClass.NetworkCapabilityTransports r3) {
                r3.getClass();
                this.networkCapabilityTransports_ = r3;
                this.bitField0_ |= 8192;
            }

            private void setNetworkConnected(boolean r3) {
                this.bitField0_ |= 1;
                this.networkConnected_ = r3;
            }

            private void setNetworkMetered(boolean r3) {
                this.bitField0_ |= 4;
                this.networkMetered_ = r3;
            }

            private void setNetworkType(int r3) {
                this.bitField0_ |= 2;
                this.networkType_ = r3;
            }

            private void setScreenBrightness(double r3) {
                this.bitField0_ |= 65536;
                this.screenBrightness_ = r3;
            }

            private void setSdCardPresent(boolean r3) {
                this.bitField0_ |= 4096;
                this.sdCardPresent_ = r3;
            }

            private void setStayOnWhilePluggedIn(boolean r3) {
                this.bitField0_ |= 2048;
                this.stayOnWhilePluggedIn_ = r3;
            }

            private void setTelephonyManagerNetworkType(int r3) {
                this.bitField0_ |= 8;
                this.telephonyManagerNetworkType_ = r3;
            }

            private void setUsbConnected(boolean r3) {
                this.bitField0_ |= 32;
                this.usbConnected_ = r3;
            }

            private void setVolume(double r3) {
                this.bitField0_ |= 64;
                this.volume_ = r3;
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r27, Object r28, Object r29) {
                AnonymousClass1 r3 = null;
                switch(AnonymousClass1.f81847a[r27.ordinal()]) {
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
                Parser<Android> r4 = PARSER;
                if (r4 == null) goto L12;
                return r4;
            L12:
                monitor-enter(Android.class);
                Parser r5 = PARSER;     // Catch: Throwable -> L16
                if (r5 != null) goto L18;
                r5 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
                PARSER = r5;     // Catch: Throwable -> L16
            L18:
                monitor-exit(Android.class);     // Catch: Throwable -> L16
                return r5;
            L16:
                th = move-exception;
                throw th;
            L25:
                Android r6 = DEFAULT_INSTANCE;
                return GeneratedMessageLite.newMessageInfo(r6, "\u0000\u0017\u0000\u0001\u0001\u0017\u0017\u0000\u0000\u0000\u0001ဇ\u0000\u0002င\u0001\u0003ဇ\u0002\u0004င\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007က\u0006\bက\u0007\tဂ\b\nဂ\t\u000bဇ\n\fဇ\u000b\rဇ\f\u000eဉ\r\u000fင\u000e\u0010ဂ\u000f\u0011က\u0010\u0012ဂ\u0011\u0013ဂ\u0012\u0014ခ\u0013\u0015ခ\u0014\u0016င\u0015\u0017ဇ\u0016", new Object[]{"bitField0_", "networkConnected_", "networkType_", "networkMetered_", "telephonyManagerNetworkType_", "adbEnabled_", "usbConnected_", "volume_", "maxVolume_", "deviceUpTime_", "deviceElapsedRealtime_", "airplaneMode_", "stayOnWhilePluggedIn_", "sdCardPresent_", "networkCapabilityTransports_", "chargingType_", "freeDiskSpaceInternal_", "screenBrightness_", "jvmFreeMemory_", "jvmTotalMemory_", "fontScale_", "animatorScale_", "accessibilityDisplayDaltonizer_", "displayInversionEnabled_"});
            L5:
                throw new UnsupportedOperationException();
            L8:
                return (byte) 1;
            L24:
                return DEFAULT_INSTANCE;
            L28:
                return new Builder(r3);
            L30:
                return new Android();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public int getAccessibilityDisplayDaltonizer() {
                return this.accessibilityDisplayDaltonizer_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean getAdbEnabled() {
                return this.adbEnabled_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean getAirplaneMode() {
                return this.airplaneMode_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public float getAnimatorScale() {
                return this.animatorScale_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public int getChargingType() {
                return this.chargingType_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public long getDeviceElapsedRealtime() {
                return this.deviceElapsedRealtime_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public long getDeviceUpTime() {
                return this.deviceUpTime_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean getDisplayInversionEnabled() {
                return this.displayInversionEnabled_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public float getFontScale() {
                return this.fontScale_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public long getFreeDiskSpaceInternal() {
                return this.freeDiskSpaceInternal_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public long getJvmFreeMemory() {
                return this.jvmFreeMemory_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public long getJvmTotalMemory() {
                return this.jvmTotalMemory_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public double getMaxVolume() {
                return this.maxVolume_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public NetworkCapabilityTransportsOuterClass.NetworkCapabilityTransports getNetworkCapabilityTransports() {
                NetworkCapabilityTransportsOuterClass.NetworkCapabilityTransports r3 = this.networkCapabilityTransports_;
                if (r3 == null) goto L5;
                return r3;
            L5:
                return NetworkCapabilityTransportsOuterClass.NetworkCapabilityTransports.getDefaultInstance();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean getNetworkConnected() {
                return this.networkConnected_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean getNetworkMetered() {
                return this.networkMetered_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public int getNetworkType() {
                return this.networkType_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public double getScreenBrightness() {
                return this.screenBrightness_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean getSdCardPresent() {
                return this.sdCardPresent_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean getStayOnWhilePluggedIn() {
                return this.stayOnWhilePluggedIn_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public int getTelephonyManagerNetworkType() {
                return this.telephonyManagerNetworkType_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean getUsbConnected() {
                return this.usbConnected_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public double getVolume() {
                return this.volume_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean hasAccessibilityDisplayDaltonizer() {
                if ((this.bitField0_ & 2097152) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean hasAdbEnabled() {
                if ((this.bitField0_ & 16) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean hasAirplaneMode() {
                if ((this.bitField0_ & 1024) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean hasAnimatorScale() {
                if ((this.bitField0_ & 1048576) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean hasChargingType() {
                if ((this.bitField0_ & 16384) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean hasDeviceElapsedRealtime() {
                if ((this.bitField0_ & 512) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean hasDeviceUpTime() {
                if ((this.bitField0_ & 256) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean hasDisplayInversionEnabled() {
                if ((this.bitField0_ & 4194304) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean hasFontScale() {
                if ((this.bitField0_ & 524288) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean hasFreeDiskSpaceInternal() {
                if ((this.bitField0_ & 32768) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean hasJvmFreeMemory() {
                if ((this.bitField0_ & 131072) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean hasJvmTotalMemory() {
                if ((this.bitField0_ & 262144) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean hasMaxVolume() {
                if ((this.bitField0_ & 128) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean hasNetworkCapabilityTransports() {
                if ((this.bitField0_ & 8192) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean hasNetworkConnected() {
                if ((this.bitField0_ & 1) == 0) goto L5;
                return true;
            L5:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean hasNetworkMetered() {
                if ((this.bitField0_ & 4) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean hasNetworkType() {
                if ((this.bitField0_ & 2) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean hasScreenBrightness() {
                if ((this.bitField0_ & 65536) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean hasSdCardPresent() {
                if ((this.bitField0_ & 4096) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean hasStayOnWhilePluggedIn() {
                if ((this.bitField0_ & 2048) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean hasTelephonyManagerNetworkType() {
                if ((this.bitField0_ & 8) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean hasUsbConnected() {
                if ((this.bitField0_ & 32) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.AndroidOrBuilder
            public boolean hasVolume() {
                if ((this.bitField0_ & 64) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            public static Builder newBuilder(Android r3) {
                return DEFAULT_INSTANCE.createBuilder(r3);
            }

            public static Android parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
                return (Android) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
            }

            public static Android parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
                return (Android) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
            }

            public static Android parseFrom(ByteString r3) throws InvalidProtocolBufferException {
                return (Android) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
            }

            public static Android parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
                return (Android) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
            }

            public static Android parseFrom(byte[] r3) throws InvalidProtocolBufferException {
                return (Android) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
            }

            public static Android parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
                return (Android) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
            }

            public static Android parseFrom(InputStream r3) throws IOException {
                return (Android) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
            }

            public static Android parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
                return (Android) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
            }

            public static Android parseFrom(CodedInputStream r3) throws IOException {
                return (Android) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
            }

            public static Android parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
                return (Android) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
            }
        }

        public interface AndroidOrBuilder extends MessageLiteOrBuilder {
            int getAccessibilityDisplayDaltonizer();

            boolean getAdbEnabled();

            boolean getAirplaneMode();

            float getAnimatorScale();

            int getChargingType();

            long getDeviceElapsedRealtime();

            long getDeviceUpTime();

            boolean getDisplayInversionEnabled();

            float getFontScale();

            long getFreeDiskSpaceInternal();

            long getJvmFreeMemory();

            long getJvmTotalMemory();

            double getMaxVolume();

            NetworkCapabilityTransportsOuterClass.NetworkCapabilityTransports getNetworkCapabilityTransports();

            boolean getNetworkConnected();

            boolean getNetworkMetered();

            int getNetworkType();

            double getScreenBrightness();

            boolean getSdCardPresent();

            boolean getStayOnWhilePluggedIn();

            int getTelephonyManagerNetworkType();

            boolean getUsbConnected();

            double getVolume();

            boolean hasAccessibilityDisplayDaltonizer();

            boolean hasAdbEnabled();

            boolean hasAirplaneMode();

            boolean hasAnimatorScale();

            boolean hasChargingType();

            boolean hasDeviceElapsedRealtime();

            boolean hasDeviceUpTime();

            boolean hasDisplayInversionEnabled();

            boolean hasFontScale();

            boolean hasFreeDiskSpaceInternal();

            boolean hasJvmFreeMemory();

            boolean hasJvmTotalMemory();

            boolean hasMaxVolume();

            boolean hasNetworkCapabilityTransports();

            boolean hasNetworkConnected();

            boolean hasNetworkMetered();

            boolean hasNetworkType();

            boolean hasScreenBrightness();

            boolean hasSdCardPresent();

            boolean hasStayOnWhilePluggedIn();

            boolean hasTelephonyManagerNetworkType();

            boolean hasUsbConnected();

            boolean hasVolume();
        }

        public static final class Builder extends GeneratedMessageLite.Builder<DynamicDeviceInfo, Builder> implements DynamicDeviceInfoOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder addAccelerometerSamples(AccelerometerSample r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$16200((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder addAllAccelerometerSamples(Iterable<? extends AccelerometerSample> r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$16400((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder clearAccelerometerSamples() {
                copyOnWrite();
                DynamicDeviceInfo.access$16500((DynamicDeviceInfo) this.instance);
                return this;
            }

            public Builder clearAndroid() {
                copyOnWrite();
                DynamicDeviceInfo.access$16900((DynamicDeviceInfo) this.instance);
                return this;
            }

            public Builder clearAppActive() {
                copyOnWrite();
                DynamicDeviceInfo.access$15100((DynamicDeviceInfo) this.instance);
                return this;
            }

            public Builder clearBatteryLevel() {
                copyOnWrite();
                DynamicDeviceInfo.access$14400((DynamicDeviceInfo) this.instance);
                return this;
            }

            public Builder clearBatteryStatus() {
                copyOnWrite();
                DynamicDeviceInfo.access$14600((DynamicDeviceInfo) this.instance);
                return this;
            }

            public Builder clearConnectionType() {
                copyOnWrite();
                DynamicDeviceInfo.access$14900((DynamicDeviceInfo) this.instance);
                return this;
            }

            public Builder clearFreeDiskSpace() {
                copyOnWrite();
                DynamicDeviceInfo.access$12900((DynamicDeviceInfo) this.instance);
                return this;
            }

            public Builder clearFreeRamMemory() {
                copyOnWrite();
                DynamicDeviceInfo.access$13100((DynamicDeviceInfo) this.instance);
                return this;
            }

            public Builder clearIos() {
                copyOnWrite();
                DynamicDeviceInfo.access$17200((DynamicDeviceInfo) this.instance);
                return this;
            }

            public Builder clearLanguage() {
                copyOnWrite();
                DynamicDeviceInfo.access$12000((DynamicDeviceInfo) this.instance);
                return this;
            }

            public Builder clearLimitedOpenAdTracking() {
                copyOnWrite();
                DynamicDeviceInfo.access$14200((DynamicDeviceInfo) this.instance);
                return this;
            }

            public Builder clearLimitedTracking() {
                copyOnWrite();
                DynamicDeviceInfo.access$14000((DynamicDeviceInfo) this.instance);
                return this;
            }

            public Builder clearLowPowerMode() {
                copyOnWrite();
                DynamicDeviceInfo.access$15300((DynamicDeviceInfo) this.instance);
                return this;
            }

            public Builder clearNetworkOperator() {
                copyOnWrite();
                DynamicDeviceInfo.access$12300((DynamicDeviceInfo) this.instance);
                return this;
            }

            public Builder clearNetworkOperatorName() {
                copyOnWrite();
                DynamicDeviceInfo.access$12600((DynamicDeviceInfo) this.instance);
                return this;
            }

            public Builder clearPlatformSpecific() {
                copyOnWrite();
                DynamicDeviceInfo.access$11800((DynamicDeviceInfo) this.instance);
                return this;
            }

            public Builder clearScreenHeight() {
                copyOnWrite();
                DynamicDeviceInfo.access$16000((DynamicDeviceInfo) this.instance);
                return this;
            }

            public Builder clearScreenWidth() {
                copyOnWrite();
                DynamicDeviceInfo.access$15800((DynamicDeviceInfo) this.instance);
                return this;
            }

            public Builder clearTimeZone() {
                copyOnWrite();
                DynamicDeviceInfo.access$13500((DynamicDeviceInfo) this.instance);
                return this;
            }

            public Builder clearTimeZoneOffset() {
                copyOnWrite();
                DynamicDeviceInfo.access$13800((DynamicDeviceInfo) this.instance);
                return this;
            }

            public Builder clearUserId() {
                copyOnWrite();
                DynamicDeviceInfo.access$15500((DynamicDeviceInfo) this.instance);
                return this;
            }

            public Builder clearWeb() {
                copyOnWrite();
                DynamicDeviceInfo.access$17500((DynamicDeviceInfo) this.instance);
                return this;
            }

            public Builder clearWiredHeadset() {
                copyOnWrite();
                DynamicDeviceInfo.access$13300((DynamicDeviceInfo) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public AccelerometerSample getAccelerometerSamples(int r3) {
                return ((DynamicDeviceInfo) this.instance).getAccelerometerSamples(r3);
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public int getAccelerometerSamplesCount() {
                return ((DynamicDeviceInfo) this.instance).getAccelerometerSamplesCount();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public List<AccelerometerSample> getAccelerometerSamplesList() {
                return Collections.unmodifiableList(((DynamicDeviceInfo) this.instance).getAccelerometerSamplesList());
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public Android getAndroid() {
                return ((DynamicDeviceInfo) this.instance).getAndroid();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean getAppActive() {
                return ((DynamicDeviceInfo) this.instance).getAppActive();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public double getBatteryLevel() {
                return ((DynamicDeviceInfo) this.instance).getBatteryLevel();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public int getBatteryStatus() {
                return ((DynamicDeviceInfo) this.instance).getBatteryStatus();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public ConnectionType getConnectionType() {
                return ((DynamicDeviceInfo) this.instance).getConnectionType();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public int getConnectionTypeValue() {
                return ((DynamicDeviceInfo) this.instance).getConnectionTypeValue();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public long getFreeDiskSpace() {
                return ((DynamicDeviceInfo) this.instance).getFreeDiskSpace();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public long getFreeRamMemory() {
                return ((DynamicDeviceInfo) this.instance).getFreeRamMemory();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public Ios getIos() {
                return ((DynamicDeviceInfo) this.instance).getIos();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public String getLanguage() {
                return ((DynamicDeviceInfo) this.instance).getLanguage();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public ByteString getLanguageBytes() {
                return ((DynamicDeviceInfo) this.instance).getLanguageBytes();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean getLimitedOpenAdTracking() {
                return ((DynamicDeviceInfo) this.instance).getLimitedOpenAdTracking();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean getLimitedTracking() {
                return ((DynamicDeviceInfo) this.instance).getLimitedTracking();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean getLowPowerMode() {
                return ((DynamicDeviceInfo) this.instance).getLowPowerMode();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public String getNetworkOperator() {
                return ((DynamicDeviceInfo) this.instance).getNetworkOperator();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public ByteString getNetworkOperatorBytes() {
                return ((DynamicDeviceInfo) this.instance).getNetworkOperatorBytes();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public String getNetworkOperatorName() {
                return ((DynamicDeviceInfo) this.instance).getNetworkOperatorName();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public ByteString getNetworkOperatorNameBytes() {
                return ((DynamicDeviceInfo) this.instance).getNetworkOperatorNameBytes();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public PlatformSpecificCase getPlatformSpecificCase() {
                return ((DynamicDeviceInfo) this.instance).getPlatformSpecificCase();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public int getScreenHeight() {
                return ((DynamicDeviceInfo) this.instance).getScreenHeight();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public int getScreenWidth() {
                return ((DynamicDeviceInfo) this.instance).getScreenWidth();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public String getTimeZone() {
                return ((DynamicDeviceInfo) this.instance).getTimeZone();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public ByteString getTimeZoneBytes() {
                return ((DynamicDeviceInfo) this.instance).getTimeZoneBytes();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public long getTimeZoneOffset() {
                return ((DynamicDeviceInfo) this.instance).getTimeZoneOffset();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public String getUserId() {
                return ((DynamicDeviceInfo) this.instance).getUserId();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public ByteString getUserIdBytes() {
                return ((DynamicDeviceInfo) this.instance).getUserIdBytes();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public Web getWeb() {
                return ((DynamicDeviceInfo) this.instance).getWeb();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean getWiredHeadset() {
                return ((DynamicDeviceInfo) this.instance).getWiredHeadset();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean hasAndroid() {
                return ((DynamicDeviceInfo) this.instance).hasAndroid();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean hasAppActive() {
                return ((DynamicDeviceInfo) this.instance).hasAppActive();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean hasBatteryLevel() {
                return ((DynamicDeviceInfo) this.instance).hasBatteryLevel();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean hasBatteryStatus() {
                return ((DynamicDeviceInfo) this.instance).hasBatteryStatus();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean hasConnectionType() {
                return ((DynamicDeviceInfo) this.instance).hasConnectionType();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean hasFreeDiskSpace() {
                return ((DynamicDeviceInfo) this.instance).hasFreeDiskSpace();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean hasFreeRamMemory() {
                return ((DynamicDeviceInfo) this.instance).hasFreeRamMemory();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean hasIos() {
                return ((DynamicDeviceInfo) this.instance).hasIos();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean hasLanguage() {
                return ((DynamicDeviceInfo) this.instance).hasLanguage();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean hasLimitedOpenAdTracking() {
                return ((DynamicDeviceInfo) this.instance).hasLimitedOpenAdTracking();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean hasLimitedTracking() {
                return ((DynamicDeviceInfo) this.instance).hasLimitedTracking();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean hasLowPowerMode() {
                return ((DynamicDeviceInfo) this.instance).hasLowPowerMode();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean hasNetworkOperator() {
                return ((DynamicDeviceInfo) this.instance).hasNetworkOperator();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean hasNetworkOperatorName() {
                return ((DynamicDeviceInfo) this.instance).hasNetworkOperatorName();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean hasScreenHeight() {
                return ((DynamicDeviceInfo) this.instance).hasScreenHeight();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean hasScreenWidth() {
                return ((DynamicDeviceInfo) this.instance).hasScreenWidth();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean hasTimeZone() {
                return ((DynamicDeviceInfo) this.instance).hasTimeZone();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean hasTimeZoneOffset() {
                return ((DynamicDeviceInfo) this.instance).hasTimeZoneOffset();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean hasUserId() {
                return ((DynamicDeviceInfo) this.instance).hasUserId();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean hasWeb() {
                return ((DynamicDeviceInfo) this.instance).hasWeb();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
            public boolean hasWiredHeadset() {
                return ((DynamicDeviceInfo) this.instance).hasWiredHeadset();
            }

            public Builder mergeAndroid(Android r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$16800((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder mergeIos(Ios r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$17100((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder mergeWeb(Web r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$17400((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder removeAccelerometerSamples(int r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$16600((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setAccelerometerSamples(int r3, AccelerometerSample r4) {
                copyOnWrite();
                DynamicDeviceInfo.access$16100((DynamicDeviceInfo) this.instance, r3, r4);
                return this;
            }

            public Builder setAndroid(Android r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$16700((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setAppActive(boolean r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$15000((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setBatteryLevel(double r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$14300((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setBatteryStatus(int r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$14500((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setConnectionType(ConnectionType r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$14800((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setConnectionTypeValue(int r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$14700((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setFreeDiskSpace(long r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$12800((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setFreeRamMemory(long r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$13000((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setIos(Ios r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$17000((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setLanguage(String r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$11900((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setLanguageBytes(ByteString r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$12100((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setLimitedOpenAdTracking(boolean r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$14100((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setLimitedTracking(boolean r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$13900((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setLowPowerMode(boolean r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$15200((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setNetworkOperator(String r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$12200((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setNetworkOperatorBytes(ByteString r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$12400((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setNetworkOperatorName(String r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$12500((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setNetworkOperatorNameBytes(ByteString r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$12700((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setScreenHeight(int r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$15900((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setScreenWidth(int r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$15700((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setTimeZone(String r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$13400((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setTimeZoneBytes(ByteString r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$13600((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setTimeZoneOffset(long r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$13700((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setUserId(String r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$15400((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setUserIdBytes(ByteString r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$15600((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setWeb(Web r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$17300((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setWiredHeadset(boolean r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$13200((DynamicDeviceInfo) this.instance, r3);
                return this;
            }

            private Builder() {
                super(DynamicDeviceInfo.access$11700());
            }

            public Builder addAccelerometerSamples(int r3, AccelerometerSample r4) {
                copyOnWrite();
                DynamicDeviceInfo.access$16300((DynamicDeviceInfo) this.instance, r3, r4);
                return this;
            }

            public Builder setAccelerometerSamples(int r3, AccelerometerSample.Builder r4) {
                copyOnWrite();
                DynamicDeviceInfo.access$16100((DynamicDeviceInfo) this.instance, r3, r4.build());
                return this;
            }

            public Builder setAndroid(Android.Builder r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$16700((DynamicDeviceInfo) this.instance, r3.build());
                return this;
            }

            public Builder setIos(Ios.Builder r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$17000((DynamicDeviceInfo) this.instance, r3.build());
                return this;
            }

            public Builder setWeb(Web.Builder r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$17300((DynamicDeviceInfo) this.instance, r3.build());
                return this;
            }

            public Builder addAccelerometerSamples(AccelerometerSample.Builder r3) {
                copyOnWrite();
                DynamicDeviceInfo.access$16200((DynamicDeviceInfo) this.instance, r3.build());
                return this;
            }

            public Builder addAccelerometerSamples(int r3, AccelerometerSample.Builder r4) {
                copyOnWrite();
                DynamicDeviceInfo.access$16300((DynamicDeviceInfo) this.instance, r3, r4.build());
                return this;
            }
        }

        public static final class Ios extends GeneratedMessageLite<Ios, Builder> implements IosOrBuilder {
            public static final int CURRENT_RADIO_ACCESS_TECHNOLOGY_FIELD_NUMBER = 1;
            public static final int CURRENT_UI_THEME_FIELD_NUMBER = 5;
            private static final Ios DEFAULT_INSTANCE = null;
            public static final int DEVICE_NAME_FIELD_NUMBER = 6;
            public static final int DEVICE_UP_TIME_WITHOUT_SLEEP_FIELD_NUMBER = 10;
            public static final int DEVICE_UP_TIME_WITH_SLEEP_FIELD_NUMBER = 9;
            public static final int GRAYSCALE_ENABLED_FIELD_NUMBER = 13;
            public static final int INVERT_COLORS_ENABLED_FIELD_NUMBER = 14;
            public static final int LOCALE_LIST_FIELD_NUMBER = 4;
            public static final int NETWORK_REACHABILITY_FLAGS_FIELD_NUMBER = 2;
            public static final int NW_PATH_INTERFACES_FIELD_NUMBER = 3;
            private static volatile Parser<Ios> PARSER = null;
            public static final int PREFERRED_CONTENT_SIZE_CATEGORY_FIELD_NUMBER = 15;
            public static final int REDUCE_MOTION_ENABLED_FIELD_NUMBER = 12;
            public static final int SCREEN_BRIGHTNESS_FIELD_NUMBER = 11;
            public static final int TRACKING_AUTH_STATUS_FIELD_NUMBER = 8;
            public static final int VOLUME_FIELD_NUMBER = 7;
            private int bitField0_;
            private String currentRadioAccessTechnology_;
            private int currentUiTheme_;
            private String deviceName_;
            private long deviceUpTimeWithSleep_;
            private long deviceUpTimeWithoutSleep_;
            private boolean grayscaleEnabled_;
            private boolean invertColorsEnabled_;
            private Internal.ProtobufList<String> localeList_;
            private int networkReachabilityFlags_;
            private Internal.ProtobufList<String> nwPathInterfaces_;
            private String preferredContentSizeCategory_;
            private boolean reduceMotionEnabled_;
            private double screenBrightness_;
            private int trackingAuthStatus_;
            private double volume_;

            public static final class Builder extends GeneratedMessageLite.Builder<Ios, Builder> implements IosOrBuilder {
                /* synthetic */ Builder(AnonymousClass1 r3) {
                    this();
                }

                public Builder addAllLocaleList(Iterable<String> r3) {
                    copyOnWrite();
                    Ios.access$7300((Ios) this.instance, r3);
                    return this;
                }

                public Builder addAllNwPathInterfaces(Iterable<String> r3) {
                    copyOnWrite();
                    Ios.access$6800((Ios) this.instance, r3);
                    return this;
                }

                public Builder addLocaleList(String r3) {
                    copyOnWrite();
                    Ios.access$7200((Ios) this.instance, r3);
                    return this;
                }

                public Builder addLocaleListBytes(ByteString r3) {
                    copyOnWrite();
                    Ios.access$7500((Ios) this.instance, r3);
                    return this;
                }

                public Builder addNwPathInterfaces(String r3) {
                    copyOnWrite();
                    Ios.access$6700((Ios) this.instance, r3);
                    return this;
                }

                public Builder addNwPathInterfacesBytes(ByteString r3) {
                    copyOnWrite();
                    Ios.access$7000((Ios) this.instance, r3);
                    return this;
                }

                public Builder clearCurrentRadioAccessTechnology() {
                    copyOnWrite();
                    Ios.access$6200((Ios) this.instance);
                    return this;
                }

                public Builder clearCurrentUiTheme() {
                    copyOnWrite();
                    Ios.access$7700((Ios) this.instance);
                    return this;
                }

                public Builder clearDeviceName() {
                    copyOnWrite();
                    Ios.access$7900((Ios) this.instance);
                    return this;
                }

                public Builder clearDeviceUpTimeWithSleep() {
                    copyOnWrite();
                    Ios.access$8600((Ios) this.instance);
                    return this;
                }

                public Builder clearDeviceUpTimeWithoutSleep() {
                    copyOnWrite();
                    Ios.access$8800((Ios) this.instance);
                    return this;
                }

                public Builder clearGrayscaleEnabled() {
                    copyOnWrite();
                    Ios.access$9400((Ios) this.instance);
                    return this;
                }

                public Builder clearInvertColorsEnabled() {
                    copyOnWrite();
                    Ios.access$9600((Ios) this.instance);
                    return this;
                }

                public Builder clearLocaleList() {
                    copyOnWrite();
                    Ios.access$7400((Ios) this.instance);
                    return this;
                }

                public Builder clearNetworkReachabilityFlags() {
                    copyOnWrite();
                    Ios.access$6500((Ios) this.instance);
                    return this;
                }

                public Builder clearNwPathInterfaces() {
                    copyOnWrite();
                    Ios.access$6900((Ios) this.instance);
                    return this;
                }

                public Builder clearPreferredContentSizeCategory() {
                    copyOnWrite();
                    Ios.access$9800((Ios) this.instance);
                    return this;
                }

                public Builder clearReduceMotionEnabled() {
                    copyOnWrite();
                    Ios.access$9200((Ios) this.instance);
                    return this;
                }

                public Builder clearScreenBrightness() {
                    copyOnWrite();
                    Ios.access$9000((Ios) this.instance);
                    return this;
                }

                public Builder clearTrackingAuthStatus() {
                    copyOnWrite();
                    Ios.access$8400((Ios) this.instance);
                    return this;
                }

                public Builder clearVolume() {
                    copyOnWrite();
                    Ios.access$8200((Ios) this.instance);
                    return this;
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public String getCurrentRadioAccessTechnology() {
                    return ((Ios) this.instance).getCurrentRadioAccessTechnology();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public ByteString getCurrentRadioAccessTechnologyBytes() {
                    return ((Ios) this.instance).getCurrentRadioAccessTechnologyBytes();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public int getCurrentUiTheme() {
                    return ((Ios) this.instance).getCurrentUiTheme();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public String getDeviceName() {
                    return ((Ios) this.instance).getDeviceName();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public ByteString getDeviceNameBytes() {
                    return ((Ios) this.instance).getDeviceNameBytes();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public long getDeviceUpTimeWithSleep() {
                    return ((Ios) this.instance).getDeviceUpTimeWithSleep();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public long getDeviceUpTimeWithoutSleep() {
                    return ((Ios) this.instance).getDeviceUpTimeWithoutSleep();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public boolean getGrayscaleEnabled() {
                    return ((Ios) this.instance).getGrayscaleEnabled();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public boolean getInvertColorsEnabled() {
                    return ((Ios) this.instance).getInvertColorsEnabled();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public String getLocaleList(int r3) {
                    return ((Ios) this.instance).getLocaleList(r3);
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public ByteString getLocaleListBytes(int r3) {
                    return ((Ios) this.instance).getLocaleListBytes(r3);
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public int getLocaleListCount() {
                    return ((Ios) this.instance).getLocaleListCount();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public List<String> getLocaleListList() {
                    return Collections.unmodifiableList(((Ios) this.instance).getLocaleListList());
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public int getNetworkReachabilityFlags() {
                    return ((Ios) this.instance).getNetworkReachabilityFlags();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public String getNwPathInterfaces(int r3) {
                    return ((Ios) this.instance).getNwPathInterfaces(r3);
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public ByteString getNwPathInterfacesBytes(int r3) {
                    return ((Ios) this.instance).getNwPathInterfacesBytes(r3);
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public int getNwPathInterfacesCount() {
                    return ((Ios) this.instance).getNwPathInterfacesCount();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public List<String> getNwPathInterfacesList() {
                    return Collections.unmodifiableList(((Ios) this.instance).getNwPathInterfacesList());
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public String getPreferredContentSizeCategory() {
                    return ((Ios) this.instance).getPreferredContentSizeCategory();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public ByteString getPreferredContentSizeCategoryBytes() {
                    return ((Ios) this.instance).getPreferredContentSizeCategoryBytes();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public boolean getReduceMotionEnabled() {
                    return ((Ios) this.instance).getReduceMotionEnabled();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public double getScreenBrightness() {
                    return ((Ios) this.instance).getScreenBrightness();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public int getTrackingAuthStatus() {
                    return ((Ios) this.instance).getTrackingAuthStatus();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public double getVolume() {
                    return ((Ios) this.instance).getVolume();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public boolean hasCurrentRadioAccessTechnology() {
                    return ((Ios) this.instance).hasCurrentRadioAccessTechnology();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public boolean hasCurrentUiTheme() {
                    return ((Ios) this.instance).hasCurrentUiTheme();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public boolean hasDeviceName() {
                    return ((Ios) this.instance).hasDeviceName();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public boolean hasDeviceUpTimeWithSleep() {
                    return ((Ios) this.instance).hasDeviceUpTimeWithSleep();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public boolean hasDeviceUpTimeWithoutSleep() {
                    return ((Ios) this.instance).hasDeviceUpTimeWithoutSleep();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public boolean hasGrayscaleEnabled() {
                    return ((Ios) this.instance).hasGrayscaleEnabled();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public boolean hasInvertColorsEnabled() {
                    return ((Ios) this.instance).hasInvertColorsEnabled();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public boolean hasNetworkReachabilityFlags() {
                    return ((Ios) this.instance).hasNetworkReachabilityFlags();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public boolean hasPreferredContentSizeCategory() {
                    return ((Ios) this.instance).hasPreferredContentSizeCategory();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public boolean hasReduceMotionEnabled() {
                    return ((Ios) this.instance).hasReduceMotionEnabled();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public boolean hasScreenBrightness() {
                    return ((Ios) this.instance).hasScreenBrightness();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public boolean hasTrackingAuthStatus() {
                    return ((Ios) this.instance).hasTrackingAuthStatus();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
                public boolean hasVolume() {
                    return ((Ios) this.instance).hasVolume();
                }

                public Builder setCurrentRadioAccessTechnology(String r3) {
                    copyOnWrite();
                    Ios.access$6100((Ios) this.instance, r3);
                    return this;
                }

                public Builder setCurrentRadioAccessTechnologyBytes(ByteString r3) {
                    copyOnWrite();
                    Ios.access$6300((Ios) this.instance, r3);
                    return this;
                }

                public Builder setCurrentUiTheme(int r3) {
                    copyOnWrite();
                    Ios.access$7600((Ios) this.instance, r3);
                    return this;
                }

                public Builder setDeviceName(String r3) {
                    copyOnWrite();
                    Ios.access$7800((Ios) this.instance, r3);
                    return this;
                }

                public Builder setDeviceNameBytes(ByteString r3) {
                    copyOnWrite();
                    Ios.access$8000((Ios) this.instance, r3);
                    return this;
                }

                public Builder setDeviceUpTimeWithSleep(long r3) {
                    copyOnWrite();
                    Ios.access$8500((Ios) this.instance, r3);
                    return this;
                }

                public Builder setDeviceUpTimeWithoutSleep(long r3) {
                    copyOnWrite();
                    Ios.access$8700((Ios) this.instance, r3);
                    return this;
                }

                public Builder setGrayscaleEnabled(boolean r3) {
                    copyOnWrite();
                    Ios.access$9300((Ios) this.instance, r3);
                    return this;
                }

                public Builder setInvertColorsEnabled(boolean r3) {
                    copyOnWrite();
                    Ios.access$9500((Ios) this.instance, r3);
                    return this;
                }

                public Builder setLocaleList(int r3, String r4) {
                    copyOnWrite();
                    Ios.access$7100((Ios) this.instance, r3, r4);
                    return this;
                }

                public Builder setNetworkReachabilityFlags(int r3) {
                    copyOnWrite();
                    Ios.access$6400((Ios) this.instance, r3);
                    return this;
                }

                public Builder setNwPathInterfaces(int r3, String r4) {
                    copyOnWrite();
                    Ios.access$6600((Ios) this.instance, r3, r4);
                    return this;
                }

                public Builder setPreferredContentSizeCategory(String r3) {
                    copyOnWrite();
                    Ios.access$9700((Ios) this.instance, r3);
                    return this;
                }

                public Builder setPreferredContentSizeCategoryBytes(ByteString r3) {
                    copyOnWrite();
                    Ios.access$9900((Ios) this.instance, r3);
                    return this;
                }

                public Builder setReduceMotionEnabled(boolean r3) {
                    copyOnWrite();
                    Ios.access$9100((Ios) this.instance, r3);
                    return this;
                }

                public Builder setScreenBrightness(double r3) {
                    copyOnWrite();
                    Ios.access$8900((Ios) this.instance, r3);
                    return this;
                }

                public Builder setTrackingAuthStatus(int r3) {
                    copyOnWrite();
                    Ios.access$8300((Ios) this.instance, r3);
                    return this;
                }

                public Builder setVolume(double r3) {
                    copyOnWrite();
                    Ios.access$8100((Ios) this.instance, r3);
                    return this;
                }

                private Builder() {
                    super(Ios.access$6000());
                }
            }

            static {
                Ios r3 = new Ios();
                DEFAULT_INSTANCE = r3;
                GeneratedMessageLite.registerDefaultInstance(Ios.class, r3);
            }

            private Ios() {
                this.currentRadioAccessTechnology_ = "";
                this.nwPathInterfaces_ = GeneratedMessageLite.emptyProtobufList();
                this.localeList_ = GeneratedMessageLite.emptyProtobufList();
                this.deviceName_ = "";
                this.preferredContentSizeCategory_ = "";
            }

            static /* synthetic */ Ios access$6000() {
                return DEFAULT_INSTANCE;
            }

            static /* synthetic */ void access$6100(Ios r3, String r4) {
                r3.setCurrentRadioAccessTechnology(r4);
            }

            static /* synthetic */ void access$6200(Ios r3) {
                r3.clearCurrentRadioAccessTechnology();
            }

            static /* synthetic */ void access$6300(Ios r3, ByteString r4) {
                r3.setCurrentRadioAccessTechnologyBytes(r4);
            }

            static /* synthetic */ void access$6400(Ios r3, int r4) {
                r3.setNetworkReachabilityFlags(r4);
            }

            static /* synthetic */ void access$6500(Ios r3) {
                r3.clearNetworkReachabilityFlags();
            }

            static /* synthetic */ void access$6600(Ios r3, int r4, String r5) {
                r3.setNwPathInterfaces(r4, r5);
            }

            static /* synthetic */ void access$6700(Ios r3, String r4) {
                r3.addNwPathInterfaces(r4);
            }

            static /* synthetic */ void access$6800(Ios r3, Iterable r4) {
                r3.addAllNwPathInterfaces(r4);
            }

            static /* synthetic */ void access$6900(Ios r3) {
                r3.clearNwPathInterfaces();
            }

            static /* synthetic */ void access$7000(Ios r3, ByteString r4) {
                r3.addNwPathInterfacesBytes(r4);
            }

            static /* synthetic */ void access$7100(Ios r3, int r4, String r5) {
                r3.setLocaleList(r4, r5);
            }

            static /* synthetic */ void access$7200(Ios r3, String r4) {
                r3.addLocaleList(r4);
            }

            static /* synthetic */ void access$7300(Ios r3, Iterable r4) {
                r3.addAllLocaleList(r4);
            }

            static /* synthetic */ void access$7400(Ios r3) {
                r3.clearLocaleList();
            }

            static /* synthetic */ void access$7500(Ios r3, ByteString r4) {
                r3.addLocaleListBytes(r4);
            }

            static /* synthetic */ void access$7600(Ios r3, int r4) {
                r3.setCurrentUiTheme(r4);
            }

            static /* synthetic */ void access$7700(Ios r3) {
                r3.clearCurrentUiTheme();
            }

            static /* synthetic */ void access$7800(Ios r3, String r4) {
                r3.setDeviceName(r4);
            }

            static /* synthetic */ void access$7900(Ios r3) {
                r3.clearDeviceName();
            }

            static /* synthetic */ void access$8000(Ios r3, ByteString r4) {
                r3.setDeviceNameBytes(r4);
            }

            static /* synthetic */ void access$8100(Ios r3, double r4) {
                r3.setVolume(r4);
            }

            static /* synthetic */ void access$8200(Ios r3) {
                r3.clearVolume();
            }

            static /* synthetic */ void access$8300(Ios r3, int r4) {
                r3.setTrackingAuthStatus(r4);
            }

            static /* synthetic */ void access$8400(Ios r3) {
                r3.clearTrackingAuthStatus();
            }

            static /* synthetic */ void access$8500(Ios r3, long r4) {
                r3.setDeviceUpTimeWithSleep(r4);
            }

            static /* synthetic */ void access$8600(Ios r3) {
                r3.clearDeviceUpTimeWithSleep();
            }

            static /* synthetic */ void access$8700(Ios r3, long r4) {
                r3.setDeviceUpTimeWithoutSleep(r4);
            }

            static /* synthetic */ void access$8800(Ios r3) {
                r3.clearDeviceUpTimeWithoutSleep();
            }

            static /* synthetic */ void access$8900(Ios r3, double r4) {
                r3.setScreenBrightness(r4);
            }

            static /* synthetic */ void access$9000(Ios r3) {
                r3.clearScreenBrightness();
            }

            static /* synthetic */ void access$9100(Ios r3, boolean r4) {
                r3.setReduceMotionEnabled(r4);
            }

            static /* synthetic */ void access$9200(Ios r3) {
                r3.clearReduceMotionEnabled();
            }

            static /* synthetic */ void access$9300(Ios r3, boolean r4) {
                r3.setGrayscaleEnabled(r4);
            }

            static /* synthetic */ void access$9400(Ios r3) {
                r3.clearGrayscaleEnabled();
            }

            static /* synthetic */ void access$9500(Ios r3, boolean r4) {
                r3.setInvertColorsEnabled(r4);
            }

            static /* synthetic */ void access$9600(Ios r3) {
                r3.clearInvertColorsEnabled();
            }

            static /* synthetic */ void access$9700(Ios r3, String r4) {
                r3.setPreferredContentSizeCategory(r4);
            }

            static /* synthetic */ void access$9800(Ios r3) {
                r3.clearPreferredContentSizeCategory();
            }

            static /* synthetic */ void access$9900(Ios r3, ByteString r4) {
                r3.setPreferredContentSizeCategoryBytes(r4);
            }

            private void addAllLocaleList(Iterable<String> r3) {
                ensureLocaleListIsMutable();
                AbstractMessageLite.addAll(r3, this.localeList_);
            }

            private void addAllNwPathInterfaces(Iterable<String> r3) {
                ensureNwPathInterfacesIsMutable();
                AbstractMessageLite.addAll(r3, this.nwPathInterfaces_);
            }

            private void addLocaleList(String r3) {
                r3.getClass();
                ensureLocaleListIsMutable();
                this.localeList_.add(r3);
            }

            private void addLocaleListBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                ensureLocaleListIsMutable();
                this.localeList_.add(r3.toStringUtf8());
            }

            private void addNwPathInterfaces(String r3) {
                r3.getClass();
                ensureNwPathInterfacesIsMutable();
                this.nwPathInterfaces_.add(r3);
            }

            private void addNwPathInterfacesBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                ensureNwPathInterfacesIsMutable();
                this.nwPathInterfaces_.add(r3.toStringUtf8());
            }

            private void clearCurrentRadioAccessTechnology() {
                this.bitField0_ &= -2;
                this.currentRadioAccessTechnology_ = getDefaultInstance().getCurrentRadioAccessTechnology();
            }

            private void clearCurrentUiTheme() {
                this.bitField0_ &= -5;
                this.currentUiTheme_ = 0;
            }

            private void clearDeviceName() {
                this.bitField0_ &= -9;
                this.deviceName_ = getDefaultInstance().getDeviceName();
            }

            private void clearDeviceUpTimeWithSleep() {
                this.bitField0_ &= -65;
                this.deviceUpTimeWithSleep_ = 0;
            }

            private void clearDeviceUpTimeWithoutSleep() {
                this.bitField0_ &= -129;
                this.deviceUpTimeWithoutSleep_ = 0;
            }

            private void clearGrayscaleEnabled() {
                this.bitField0_ &= -1025;
                this.grayscaleEnabled_ = false;
            }

            private void clearInvertColorsEnabled() {
                this.bitField0_ &= -2049;
                this.invertColorsEnabled_ = false;
            }

            private void clearLocaleList() {
                this.localeList_ = GeneratedMessageLite.emptyProtobufList();
            }

            private void clearNetworkReachabilityFlags() {
                this.bitField0_ &= -3;
                this.networkReachabilityFlags_ = 0;
            }

            private void clearNwPathInterfaces() {
                this.nwPathInterfaces_ = GeneratedMessageLite.emptyProtobufList();
            }

            private void clearPreferredContentSizeCategory() {
                this.bitField0_ &= -4097;
                this.preferredContentSizeCategory_ = getDefaultInstance().getPreferredContentSizeCategory();
            }

            private void clearReduceMotionEnabled() {
                this.bitField0_ &= -513;
                this.reduceMotionEnabled_ = false;
            }

            private void clearScreenBrightness() {
                this.bitField0_ &= -257;
                this.screenBrightness_ = 0.0d;
            }

            private void clearTrackingAuthStatus() {
                this.bitField0_ &= -33;
                this.trackingAuthStatus_ = 0;
            }

            private void clearVolume() {
                this.bitField0_ &= -17;
                this.volume_ = 0.0d;
            }

            private void ensureLocaleListIsMutable() {
                Internal.ProtobufList<String> r3 = this.localeList_;
                if (r3.isModifiable() == true) goto L6;
                this.localeList_ = GeneratedMessageLite.mutableCopy(r3);
                return;
            }

            private void ensureNwPathInterfacesIsMutable() {
                Internal.ProtobufList<String> r3 = this.nwPathInterfaces_;
                if (r3.isModifiable() == true) goto L6;
                this.nwPathInterfaces_ = GeneratedMessageLite.mutableCopy(r3);
                return;
            }

            public static Ios getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static Ios parseDelimitedFrom(InputStream r3) throws IOException {
                return (Ios) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
            }

            public static Ios parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
                return (Ios) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
            }

            public static Parser<Ios> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            private void setCurrentRadioAccessTechnology(String r3) {
                r3.getClass();
                this.bitField0_ |= 1;
                this.currentRadioAccessTechnology_ = r3;
            }

            private void setCurrentRadioAccessTechnologyBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.currentRadioAccessTechnology_ = r3.toStringUtf8();
                this.bitField0_ |= 1;
            }

            private void setCurrentUiTheme(int r3) {
                this.bitField0_ |= 4;
                this.currentUiTheme_ = r3;
            }

            private void setDeviceName(String r3) {
                r3.getClass();
                this.bitField0_ |= 8;
                this.deviceName_ = r3;
            }

            private void setDeviceNameBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.deviceName_ = r3.toStringUtf8();
                this.bitField0_ |= 8;
            }

            private void setDeviceUpTimeWithSleep(long r3) {
                this.bitField0_ |= 64;
                this.deviceUpTimeWithSleep_ = r3;
            }

            private void setDeviceUpTimeWithoutSleep(long r3) {
                this.bitField0_ |= 128;
                this.deviceUpTimeWithoutSleep_ = r3;
            }

            private void setGrayscaleEnabled(boolean r3) {
                this.bitField0_ |= 1024;
                this.grayscaleEnabled_ = r3;
            }

            private void setInvertColorsEnabled(boolean r3) {
                this.bitField0_ |= 2048;
                this.invertColorsEnabled_ = r3;
            }

            private void setLocaleList(int r3, String r4) {
                r4.getClass();
                ensureLocaleListIsMutable();
                this.localeList_.set(r3, r4);
            }

            private void setNetworkReachabilityFlags(int r3) {
                this.bitField0_ |= 2;
                this.networkReachabilityFlags_ = r3;
            }

            private void setNwPathInterfaces(int r3, String r4) {
                r4.getClass();
                ensureNwPathInterfacesIsMutable();
                this.nwPathInterfaces_.set(r3, r4);
            }

            private void setPreferredContentSizeCategory(String r3) {
                r3.getClass();
                this.bitField0_ |= 4096;
                this.preferredContentSizeCategory_ = r3;
            }

            private void setPreferredContentSizeCategoryBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.preferredContentSizeCategory_ = r3.toStringUtf8();
                this.bitField0_ |= 4096;
            }

            private void setReduceMotionEnabled(boolean r3) {
                this.bitField0_ |= 512;
                this.reduceMotionEnabled_ = r3;
            }

            private void setScreenBrightness(double r3) {
                this.bitField0_ |= 256;
                this.screenBrightness_ = r3;
            }

            private void setTrackingAuthStatus(int r3) {
                this.bitField0_ |= 32;
                this.trackingAuthStatus_ = r3;
            }

            private void setVolume(double r3) {
                this.bitField0_ |= 16;
                this.volume_ = r3;
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r19, Object r20, Object r21) {
                AnonymousClass1 r3 = null;
                switch(AnonymousClass1.f81847a[r19.ordinal()]) {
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
                Parser<Ios> r4 = PARSER;
                if (r4 == null) goto L12;
                return r4;
            L12:
                monitor-enter(Ios.class);
                Parser r5 = PARSER;     // Catch: Throwable -> L16
                if (r5 != null) goto L18;
                r5 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
                PARSER = r5;     // Catch: Throwable -> L16
            L18:
                monitor-exit(Ios.class);     // Catch: Throwable -> L16
                return r5;
            L16:
                th = move-exception;
                throw th;
            L25:
                Ios r6 = DEFAULT_INSTANCE;
                return GeneratedMessageLite.newMessageInfo(r6, "\u0000\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0002\u0000\u0001ለ\u0000\u0002ဋ\u0001\u0003Ț\u0004Ț\u0005င\u0002\u0006ለ\u0003\u0007က\u0004\bင\u0005\tဂ\u0006\nဂ\u0007\u000bက\b\fဇ\t\rဇ\n\u000eဇ\u000b\u000fለ\f", new Object[]{"bitField0_", "currentRadioAccessTechnology_", "networkReachabilityFlags_", "nwPathInterfaces_", "localeList_", "currentUiTheme_", "deviceName_", "volume_", "trackingAuthStatus_", "deviceUpTimeWithSleep_", "deviceUpTimeWithoutSleep_", "screenBrightness_", "reduceMotionEnabled_", "grayscaleEnabled_", "invertColorsEnabled_", "preferredContentSizeCategory_"});
            L5:
                throw new UnsupportedOperationException();
            L8:
                return (byte) 1;
            L24:
                return DEFAULT_INSTANCE;
            L28:
                return new Builder(r3);
            L30:
                return new Ios();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public String getCurrentRadioAccessTechnology() {
                return this.currentRadioAccessTechnology_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public ByteString getCurrentRadioAccessTechnologyBytes() {
                return ByteString.copyFromUtf8(this.currentRadioAccessTechnology_);
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public int getCurrentUiTheme() {
                return this.currentUiTheme_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public String getDeviceName() {
                return this.deviceName_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public ByteString getDeviceNameBytes() {
                return ByteString.copyFromUtf8(this.deviceName_);
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public long getDeviceUpTimeWithSleep() {
                return this.deviceUpTimeWithSleep_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public long getDeviceUpTimeWithoutSleep() {
                return this.deviceUpTimeWithoutSleep_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public boolean getGrayscaleEnabled() {
                return this.grayscaleEnabled_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public boolean getInvertColorsEnabled() {
                return this.invertColorsEnabled_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public String getLocaleList(int r3) {
                return this.localeList_.get(r3);
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public ByteString getLocaleListBytes(int r3) {
                return ByteString.copyFromUtf8(this.localeList_.get(r3));
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public int getLocaleListCount() {
                return this.localeList_.size();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public List<String> getLocaleListList() {
                return this.localeList_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public int getNetworkReachabilityFlags() {
                return this.networkReachabilityFlags_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public String getNwPathInterfaces(int r3) {
                return this.nwPathInterfaces_.get(r3);
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public ByteString getNwPathInterfacesBytes(int r3) {
                return ByteString.copyFromUtf8(this.nwPathInterfaces_.get(r3));
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public int getNwPathInterfacesCount() {
                return this.nwPathInterfaces_.size();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public List<String> getNwPathInterfacesList() {
                return this.nwPathInterfaces_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public String getPreferredContentSizeCategory() {
                return this.preferredContentSizeCategory_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public ByteString getPreferredContentSizeCategoryBytes() {
                return ByteString.copyFromUtf8(this.preferredContentSizeCategory_);
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public boolean getReduceMotionEnabled() {
                return this.reduceMotionEnabled_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public double getScreenBrightness() {
                return this.screenBrightness_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public int getTrackingAuthStatus() {
                return this.trackingAuthStatus_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public double getVolume() {
                return this.volume_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public boolean hasCurrentRadioAccessTechnology() {
                if ((this.bitField0_ & 1) == 0) goto L5;
                return true;
            L5:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public boolean hasCurrentUiTheme() {
                if ((this.bitField0_ & 4) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public boolean hasDeviceName() {
                if ((this.bitField0_ & 8) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public boolean hasDeviceUpTimeWithSleep() {
                if ((this.bitField0_ & 64) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public boolean hasDeviceUpTimeWithoutSleep() {
                if ((this.bitField0_ & 128) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public boolean hasGrayscaleEnabled() {
                if ((this.bitField0_ & 1024) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public boolean hasInvertColorsEnabled() {
                if ((this.bitField0_ & 2048) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public boolean hasNetworkReachabilityFlags() {
                if ((this.bitField0_ & 2) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public boolean hasPreferredContentSizeCategory() {
                if ((this.bitField0_ & 4096) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public boolean hasReduceMotionEnabled() {
                if ((this.bitField0_ & 512) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public boolean hasScreenBrightness() {
                if ((this.bitField0_ & 256) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public boolean hasTrackingAuthStatus() {
                if ((this.bitField0_ & 32) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.IosOrBuilder
            public boolean hasVolume() {
                if ((this.bitField0_ & 16) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            public static Builder newBuilder(Ios r3) {
                return DEFAULT_INSTANCE.createBuilder(r3);
            }

            public static Ios parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
                return (Ios) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
            }

            public static Ios parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
                return (Ios) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
            }

            public static Ios parseFrom(ByteString r3) throws InvalidProtocolBufferException {
                return (Ios) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
            }

            public static Ios parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
                return (Ios) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
            }

            public static Ios parseFrom(byte[] r3) throws InvalidProtocolBufferException {
                return (Ios) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
            }

            public static Ios parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
                return (Ios) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
            }

            public static Ios parseFrom(InputStream r3) throws IOException {
                return (Ios) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
            }

            public static Ios parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
                return (Ios) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
            }

            public static Ios parseFrom(CodedInputStream r3) throws IOException {
                return (Ios) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
            }

            public static Ios parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
                return (Ios) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
            }
        }

        public interface IosOrBuilder extends MessageLiteOrBuilder {
            String getCurrentRadioAccessTechnology();

            ByteString getCurrentRadioAccessTechnologyBytes();

            int getCurrentUiTheme();

            String getDeviceName();

            ByteString getDeviceNameBytes();

            long getDeviceUpTimeWithSleep();

            long getDeviceUpTimeWithoutSleep();

            boolean getGrayscaleEnabled();

            boolean getInvertColorsEnabled();

            String getLocaleList(int r3);

            ByteString getLocaleListBytes(int r3);

            int getLocaleListCount();

            List<String> getLocaleListList();

            int getNetworkReachabilityFlags();

            String getNwPathInterfaces(int r3);

            ByteString getNwPathInterfacesBytes(int r3);

            int getNwPathInterfacesCount();

            List<String> getNwPathInterfacesList();

            String getPreferredContentSizeCategory();

            ByteString getPreferredContentSizeCategoryBytes();

            boolean getReduceMotionEnabled();

            double getScreenBrightness();

            int getTrackingAuthStatus();

            double getVolume();

            boolean hasCurrentRadioAccessTechnology();

            boolean hasCurrentUiTheme();

            boolean hasDeviceName();

            boolean hasDeviceUpTimeWithSleep();

            boolean hasDeviceUpTimeWithoutSleep();

            boolean hasGrayscaleEnabled();

            boolean hasInvertColorsEnabled();

            boolean hasNetworkReachabilityFlags();

            boolean hasPreferredContentSizeCategory();

            boolean hasReduceMotionEnabled();

            boolean hasScreenBrightness();

            boolean hasTrackingAuthStatus();

            boolean hasVolume();
        }

        public static final enum PlatformSpecificCase extends Enum<PlatformSpecificCase> {
            private static final /* synthetic */ PlatformSpecificCase[] $VALUES = null;
            public static final PlatformSpecificCase ANDROID = null;
            public static final PlatformSpecificCase IOS = null;
            public static final PlatformSpecificCase PLATFORMSPECIFIC_NOT_SET = null;
            public static final PlatformSpecificCase WEB = null;
            private final int value;

            private static /* synthetic */ PlatformSpecificCase[] $values() {
                return new PlatformSpecificCase[]{ANDROID, IOS, WEB, PLATFORMSPECIFIC_NOT_SET};
            }

            static {
                ANDROID = new PlatformSpecificCase("ANDROID", 0, 12);
                IOS = new PlatformSpecificCase("IOS", 1, 13);
                WEB = new PlatformSpecificCase("WEB", 2, 23);
                PLATFORMSPECIFIC_NOT_SET = new PlatformSpecificCase("PLATFORMSPECIFIC_NOT_SET", 3, 0);
                $VALUES = $values();
            }

            private PlatformSpecificCase(String r3, int r4, int r5) {
                super(r3, r4);
                this.value = r5;
            }

            public static PlatformSpecificCase forNumber(int r3) {
                if (r3 == 0) goto L18;
                if (r3 == 23) goto L16;
                if (r3 == 12) goto L14;
                if (r3 == 13) goto L12;
                return null;
            L12:
                return IOS;
            L14:
                return ANDROID;
            L16:
                return WEB;
            L18:
                return PLATFORMSPECIFIC_NOT_SET;
            }

            public static PlatformSpecificCase valueOf(String r3) {
                return (PlatformSpecificCase) Enum.valueOf(PlatformSpecificCase.class, r3);
            }

            public static PlatformSpecificCase[] values() {
                return (PlatformSpecificCase[]) $VALUES.clone();
            }

            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static PlatformSpecificCase valueOf(int r3) {
                return forNumber(r3);
            }
        }

        public static final class Web extends GeneratedMessageLite<Web, Builder> implements WebOrBuilder {
            private static final Web DEFAULT_INSTANCE = null;
            public static final int NETWORK_DOWNLINK_FIELD_NUMBER = 1;
            public static final int NETWORK_EFFECTIVE_TYPE_FIELD_NUMBER = 2;
            public static final int NETWORK_RTT_FIELD_NUMBER = 3;
            public static final int NETWORK_SAVE_DATA_FIELD_NUMBER = 4;
            private static volatile Parser<Web> PARSER = null;
            public static final int PREFERS_COLOR_SCHEME_FIELD_NUMBER = 5;
            public static final int PREFERS_REDUCED_MOTION_FIELD_NUMBER = 6;
            private int bitField0_;
            private double networkDownlink_;
            private String networkEffectiveType_;
            private int networkRtt_;
            private boolean networkSaveData_;
            private String prefersColorScheme_;
            private boolean prefersReducedMotion_;

            public static final class Builder extends GeneratedMessageLite.Builder<Web, Builder> implements WebOrBuilder {
                /* synthetic */ Builder(AnonymousClass1 r3) {
                    this();
                }

                public Builder clearNetworkDownlink() {
                    copyOnWrite();
                    Web.access$10300((Web) this.instance);
                    return this;
                }

                public Builder clearNetworkEffectiveType() {
                    copyOnWrite();
                    Web.access$10500((Web) this.instance);
                    return this;
                }

                public Builder clearNetworkRtt() {
                    copyOnWrite();
                    Web.access$10800((Web) this.instance);
                    return this;
                }

                public Builder clearNetworkSaveData() {
                    copyOnWrite();
                    Web.access$11000((Web) this.instance);
                    return this;
                }

                public Builder clearPrefersColorScheme() {
                    copyOnWrite();
                    Web.access$11200((Web) this.instance);
                    return this;
                }

                public Builder clearPrefersReducedMotion() {
                    copyOnWrite();
                    Web.access$11500((Web) this.instance);
                    return this;
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
                public double getNetworkDownlink() {
                    return ((Web) this.instance).getNetworkDownlink();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
                public String getNetworkEffectiveType() {
                    return ((Web) this.instance).getNetworkEffectiveType();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
                public ByteString getNetworkEffectiveTypeBytes() {
                    return ((Web) this.instance).getNetworkEffectiveTypeBytes();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
                public int getNetworkRtt() {
                    return ((Web) this.instance).getNetworkRtt();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
                public boolean getNetworkSaveData() {
                    return ((Web) this.instance).getNetworkSaveData();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
                public String getPrefersColorScheme() {
                    return ((Web) this.instance).getPrefersColorScheme();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
                public ByteString getPrefersColorSchemeBytes() {
                    return ((Web) this.instance).getPrefersColorSchemeBytes();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
                public boolean getPrefersReducedMotion() {
                    return ((Web) this.instance).getPrefersReducedMotion();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
                public boolean hasNetworkDownlink() {
                    return ((Web) this.instance).hasNetworkDownlink();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
                public boolean hasNetworkEffectiveType() {
                    return ((Web) this.instance).hasNetworkEffectiveType();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
                public boolean hasNetworkRtt() {
                    return ((Web) this.instance).hasNetworkRtt();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
                public boolean hasNetworkSaveData() {
                    return ((Web) this.instance).hasNetworkSaveData();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
                public boolean hasPrefersColorScheme() {
                    return ((Web) this.instance).hasPrefersColorScheme();
                }

                @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
                public boolean hasPrefersReducedMotion() {
                    return ((Web) this.instance).hasPrefersReducedMotion();
                }

                public Builder setNetworkDownlink(double r3) {
                    copyOnWrite();
                    Web.access$10200((Web) this.instance, r3);
                    return this;
                }

                public Builder setNetworkEffectiveType(String r3) {
                    copyOnWrite();
                    Web.access$10400((Web) this.instance, r3);
                    return this;
                }

                public Builder setNetworkEffectiveTypeBytes(ByteString r3) {
                    copyOnWrite();
                    Web.access$10600((Web) this.instance, r3);
                    return this;
                }

                public Builder setNetworkRtt(int r3) {
                    copyOnWrite();
                    Web.access$10700((Web) this.instance, r3);
                    return this;
                }

                public Builder setNetworkSaveData(boolean r3) {
                    copyOnWrite();
                    Web.access$10900((Web) this.instance, r3);
                    return this;
                }

                public Builder setPrefersColorScheme(String r3) {
                    copyOnWrite();
                    Web.access$11100((Web) this.instance, r3);
                    return this;
                }

                public Builder setPrefersColorSchemeBytes(ByteString r3) {
                    copyOnWrite();
                    Web.access$11300((Web) this.instance, r3);
                    return this;
                }

                public Builder setPrefersReducedMotion(boolean r3) {
                    copyOnWrite();
                    Web.access$11400((Web) this.instance, r3);
                    return this;
                }

                private Builder() {
                    super(Web.access$10100());
                }
            }

            static {
                Web r3 = new Web();
                DEFAULT_INSTANCE = r3;
                GeneratedMessageLite.registerDefaultInstance(Web.class, r3);
            }

            private Web() {
                this.networkEffectiveType_ = "";
                this.prefersColorScheme_ = "";
            }

            static /* synthetic */ Web access$10100() {
                return DEFAULT_INSTANCE;
            }

            static /* synthetic */ void access$10200(Web r3, double r4) {
                r3.setNetworkDownlink(r4);
            }

            static /* synthetic */ void access$10300(Web r3) {
                r3.clearNetworkDownlink();
            }

            static /* synthetic */ void access$10400(Web r3, String r4) {
                r3.setNetworkEffectiveType(r4);
            }

            static /* synthetic */ void access$10500(Web r3) {
                r3.clearNetworkEffectiveType();
            }

            static /* synthetic */ void access$10600(Web r3, ByteString r4) {
                r3.setNetworkEffectiveTypeBytes(r4);
            }

            static /* synthetic */ void access$10700(Web r3, int r4) {
                r3.setNetworkRtt(r4);
            }

            static /* synthetic */ void access$10800(Web r3) {
                r3.clearNetworkRtt();
            }

            static /* synthetic */ void access$10900(Web r3, boolean r4) {
                r3.setNetworkSaveData(r4);
            }

            static /* synthetic */ void access$11000(Web r3) {
                r3.clearNetworkSaveData();
            }

            static /* synthetic */ void access$11100(Web r3, String r4) {
                r3.setPrefersColorScheme(r4);
            }

            static /* synthetic */ void access$11200(Web r3) {
                r3.clearPrefersColorScheme();
            }

            static /* synthetic */ void access$11300(Web r3, ByteString r4) {
                r3.setPrefersColorSchemeBytes(r4);
            }

            static /* synthetic */ void access$11400(Web r3, boolean r4) {
                r3.setPrefersReducedMotion(r4);
            }

            static /* synthetic */ void access$11500(Web r3) {
                r3.clearPrefersReducedMotion();
            }

            private void clearNetworkDownlink() {
                this.bitField0_ &= -2;
                this.networkDownlink_ = 0.0d;
            }

            private void clearNetworkEffectiveType() {
                this.bitField0_ &= -3;
                this.networkEffectiveType_ = getDefaultInstance().getNetworkEffectiveType();
            }

            private void clearNetworkRtt() {
                this.bitField0_ &= -5;
                this.networkRtt_ = 0;
            }

            private void clearNetworkSaveData() {
                this.bitField0_ &= -9;
                this.networkSaveData_ = false;
            }

            private void clearPrefersColorScheme() {
                this.bitField0_ &= -17;
                this.prefersColorScheme_ = getDefaultInstance().getPrefersColorScheme();
            }

            private void clearPrefersReducedMotion() {
                this.bitField0_ &= -33;
                this.prefersReducedMotion_ = false;
            }

            public static Web getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.createBuilder();
            }

            public static Web parseDelimitedFrom(InputStream r3) throws IOException {
                return (Web) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
            }

            public static Web parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
                return (Web) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
            }

            public static Parser<Web> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            private void setNetworkDownlink(double r3) {
                this.bitField0_ |= 1;
                this.networkDownlink_ = r3;
            }

            private void setNetworkEffectiveType(String r3) {
                r3.getClass();
                this.bitField0_ |= 2;
                this.networkEffectiveType_ = r3;
            }

            private void setNetworkEffectiveTypeBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.networkEffectiveType_ = r3.toStringUtf8();
                this.bitField0_ |= 2;
            }

            private void setNetworkRtt(int r3) {
                this.bitField0_ |= 4;
                this.networkRtt_ = r3;
            }

            private void setNetworkSaveData(boolean r3) {
                this.bitField0_ |= 8;
                this.networkSaveData_ = r3;
            }

            private void setPrefersColorScheme(String r3) {
                r3.getClass();
                this.bitField0_ |= 16;
                this.prefersColorScheme_ = r3;
            }

            private void setPrefersColorSchemeBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.prefersColorScheme_ = r3.toStringUtf8();
                this.bitField0_ |= 16;
            }

            private void setPrefersReducedMotion(boolean r3) {
                this.bitField0_ |= 32;
                this.prefersReducedMotion_ = r3;
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r8, Object r9, Object r10) {
                AnonymousClass1 r11 = null;
                switch(AnonymousClass1.f81847a[r8.ordinal()]) {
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
                Parser<Web> r12 = PARSER;
                if (r12 == null) goto L12;
                return r12;
            L12:
                monitor-enter(Web.class);
                Parser r13 = PARSER;     // Catch: Throwable -> L16
                if (r13 != null) goto L18;
                r13 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
                PARSER = r13;     // Catch: Throwable -> L16
            L18:
                monitor-exit(Web.class);     // Catch: Throwable -> L16
                return r13;
            L16:
                th = move-exception;
                throw th;
            L25:
                Web r14 = DEFAULT_INSTANCE;
                return GeneratedMessageLite.newMessageInfo(r14, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001က\u0000\u0002ለ\u0001\u0003ဋ\u0002\u0004ဇ\u0003\u0005ለ\u0004\u0006ဇ\u0005", new Object[]{"bitField0_", "networkDownlink_", "networkEffectiveType_", "networkRtt_", "networkSaveData_", "prefersColorScheme_", "prefersReducedMotion_"});
            L5:
                throw new UnsupportedOperationException();
            L8:
                return (byte) 1;
            L24:
                return DEFAULT_INSTANCE;
            L28:
                return new Builder(r11);
            L30:
                return new Web();
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
            public double getNetworkDownlink() {
                return this.networkDownlink_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
            public String getNetworkEffectiveType() {
                return this.networkEffectiveType_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
            public ByteString getNetworkEffectiveTypeBytes() {
                return ByteString.copyFromUtf8(this.networkEffectiveType_);
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
            public int getNetworkRtt() {
                return this.networkRtt_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
            public boolean getNetworkSaveData() {
                return this.networkSaveData_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
            public String getPrefersColorScheme() {
                return this.prefersColorScheme_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
            public ByteString getPrefersColorSchemeBytes() {
                return ByteString.copyFromUtf8(this.prefersColorScheme_);
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
            public boolean getPrefersReducedMotion() {
                return this.prefersReducedMotion_;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
            public boolean hasNetworkDownlink() {
                if ((this.bitField0_ & 1) == 0) goto L5;
                return true;
            L5:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
            public boolean hasNetworkEffectiveType() {
                if ((this.bitField0_ & 2) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
            public boolean hasNetworkRtt() {
                if ((this.bitField0_ & 4) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
            public boolean hasNetworkSaveData() {
                if ((this.bitField0_ & 8) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
            public boolean hasPrefersColorScheme() {
                if ((this.bitField0_ & 16) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfo.WebOrBuilder
            public boolean hasPrefersReducedMotion() {
                if ((this.bitField0_ & 32) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            public static Builder newBuilder(Web r3) {
                return DEFAULT_INSTANCE.createBuilder(r3);
            }

            public static Web parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
                return (Web) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
            }

            public static Web parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
                return (Web) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
            }

            public static Web parseFrom(ByteString r3) throws InvalidProtocolBufferException {
                return (Web) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
            }

            public static Web parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
                return (Web) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
            }

            public static Web parseFrom(byte[] r3) throws InvalidProtocolBufferException {
                return (Web) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
            }

            public static Web parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
                return (Web) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
            }

            public static Web parseFrom(InputStream r3) throws IOException {
                return (Web) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
            }

            public static Web parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
                return (Web) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
            }

            public static Web parseFrom(CodedInputStream r3) throws IOException {
                return (Web) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
            }

            public static Web parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
                return (Web) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
            }
        }

        public interface WebOrBuilder extends MessageLiteOrBuilder {
            double getNetworkDownlink();

            String getNetworkEffectiveType();

            ByteString getNetworkEffectiveTypeBytes();

            int getNetworkRtt();

            boolean getNetworkSaveData();

            String getPrefersColorScheme();

            ByteString getPrefersColorSchemeBytes();

            boolean getPrefersReducedMotion();

            boolean hasNetworkDownlink();

            boolean hasNetworkEffectiveType();

            boolean hasNetworkRtt();

            boolean hasNetworkSaveData();

            boolean hasPrefersColorScheme();

            boolean hasPrefersReducedMotion();
        }

        static {
            DynamicDeviceInfo r3 = new DynamicDeviceInfo();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(DynamicDeviceInfo.class, r3);
        }

        private DynamicDeviceInfo() {
            this.platformSpecificCase_ = 0;
            this.language_ = "";
            this.networkOperator_ = "";
            this.networkOperatorName_ = "";
            this.timeZone_ = "";
            this.userId_ = "";
            this.accelerometerSamples_ = GeneratedMessageLite.emptyProtobufList();
        }

        static /* synthetic */ DynamicDeviceInfo access$11700() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$11800(DynamicDeviceInfo r3) {
            r3.clearPlatformSpecific();
        }

        static /* synthetic */ void access$11900(DynamicDeviceInfo r3, String r4) {
            r3.setLanguage(r4);
        }

        static /* synthetic */ void access$12000(DynamicDeviceInfo r3) {
            r3.clearLanguage();
        }

        static /* synthetic */ void access$12100(DynamicDeviceInfo r3, ByteString r4) {
            r3.setLanguageBytes(r4);
        }

        static /* synthetic */ void access$12200(DynamicDeviceInfo r3, String r4) {
            r3.setNetworkOperator(r4);
        }

        static /* synthetic */ void access$12300(DynamicDeviceInfo r3) {
            r3.clearNetworkOperator();
        }

        static /* synthetic */ void access$12400(DynamicDeviceInfo r3, ByteString r4) {
            r3.setNetworkOperatorBytes(r4);
        }

        static /* synthetic */ void access$12500(DynamicDeviceInfo r3, String r4) {
            r3.setNetworkOperatorName(r4);
        }

        static /* synthetic */ void access$12600(DynamicDeviceInfo r3) {
            r3.clearNetworkOperatorName();
        }

        static /* synthetic */ void access$12700(DynamicDeviceInfo r3, ByteString r4) {
            r3.setNetworkOperatorNameBytes(r4);
        }

        static /* synthetic */ void access$12800(DynamicDeviceInfo r3, long r4) {
            r3.setFreeDiskSpace(r4);
        }

        static /* synthetic */ void access$12900(DynamicDeviceInfo r3) {
            r3.clearFreeDiskSpace();
        }

        static /* synthetic */ void access$13000(DynamicDeviceInfo r3, long r4) {
            r3.setFreeRamMemory(r4);
        }

        static /* synthetic */ void access$13100(DynamicDeviceInfo r3) {
            r3.clearFreeRamMemory();
        }

        static /* synthetic */ void access$13200(DynamicDeviceInfo r3, boolean r4) {
            r3.setWiredHeadset(r4);
        }

        static /* synthetic */ void access$13300(DynamicDeviceInfo r3) {
            r3.clearWiredHeadset();
        }

        static /* synthetic */ void access$13400(DynamicDeviceInfo r3, String r4) {
            r3.setTimeZone(r4);
        }

        static /* synthetic */ void access$13500(DynamicDeviceInfo r3) {
            r3.clearTimeZone();
        }

        static /* synthetic */ void access$13600(DynamicDeviceInfo r3, ByteString r4) {
            r3.setTimeZoneBytes(r4);
        }

        static /* synthetic */ void access$13700(DynamicDeviceInfo r3, long r4) {
            r3.setTimeZoneOffset(r4);
        }

        static /* synthetic */ void access$13800(DynamicDeviceInfo r3) {
            r3.clearTimeZoneOffset();
        }

        static /* synthetic */ void access$13900(DynamicDeviceInfo r3, boolean r4) {
            r3.setLimitedTracking(r4);
        }

        static /* synthetic */ void access$14000(DynamicDeviceInfo r3) {
            r3.clearLimitedTracking();
        }

        static /* synthetic */ void access$14100(DynamicDeviceInfo r3, boolean r4) {
            r3.setLimitedOpenAdTracking(r4);
        }

        static /* synthetic */ void access$14200(DynamicDeviceInfo r3) {
            r3.clearLimitedOpenAdTracking();
        }

        static /* synthetic */ void access$14300(DynamicDeviceInfo r3, double r4) {
            r3.setBatteryLevel(r4);
        }

        static /* synthetic */ void access$14400(DynamicDeviceInfo r3) {
            r3.clearBatteryLevel();
        }

        static /* synthetic */ void access$14500(DynamicDeviceInfo r3, int r4) {
            r3.setBatteryStatus(r4);
        }

        static /* synthetic */ void access$14600(DynamicDeviceInfo r3) {
            r3.clearBatteryStatus();
        }

        static /* synthetic */ void access$14700(DynamicDeviceInfo r3, int r4) {
            r3.setConnectionTypeValue(r4);
        }

        static /* synthetic */ void access$14800(DynamicDeviceInfo r3, ConnectionType r4) {
            r3.setConnectionType(r4);
        }

        static /* synthetic */ void access$14900(DynamicDeviceInfo r3) {
            r3.clearConnectionType();
        }

        static /* synthetic */ void access$15000(DynamicDeviceInfo r3, boolean r4) {
            r3.setAppActive(r4);
        }

        static /* synthetic */ void access$15100(DynamicDeviceInfo r3) {
            r3.clearAppActive();
        }

        static /* synthetic */ void access$15200(DynamicDeviceInfo r3, boolean r4) {
            r3.setLowPowerMode(r4);
        }

        static /* synthetic */ void access$15300(DynamicDeviceInfo r3) {
            r3.clearLowPowerMode();
        }

        static /* synthetic */ void access$15400(DynamicDeviceInfo r3, String r4) {
            r3.setUserId(r4);
        }

        static /* synthetic */ void access$15500(DynamicDeviceInfo r3) {
            r3.clearUserId();
        }

        static /* synthetic */ void access$15600(DynamicDeviceInfo r3, ByteString r4) {
            r3.setUserIdBytes(r4);
        }

        static /* synthetic */ void access$15700(DynamicDeviceInfo r3, int r4) {
            r3.setScreenWidth(r4);
        }

        static /* synthetic */ void access$15800(DynamicDeviceInfo r3) {
            r3.clearScreenWidth();
        }

        static /* synthetic */ void access$15900(DynamicDeviceInfo r3, int r4) {
            r3.setScreenHeight(r4);
        }

        static /* synthetic */ void access$16000(DynamicDeviceInfo r3) {
            r3.clearScreenHeight();
        }

        static /* synthetic */ void access$16100(DynamicDeviceInfo r3, int r4, AccelerometerSample r5) {
            r3.setAccelerometerSamples(r4, r5);
        }

        static /* synthetic */ void access$16200(DynamicDeviceInfo r3, AccelerometerSample r4) {
            r3.addAccelerometerSamples(r4);
        }

        static /* synthetic */ void access$16300(DynamicDeviceInfo r3, int r4, AccelerometerSample r5) {
            r3.addAccelerometerSamples(r4, r5);
        }

        static /* synthetic */ void access$16400(DynamicDeviceInfo r3, Iterable r4) {
            r3.addAllAccelerometerSamples(r4);
        }

        static /* synthetic */ void access$16500(DynamicDeviceInfo r3) {
            r3.clearAccelerometerSamples();
        }

        static /* synthetic */ void access$16600(DynamicDeviceInfo r3, int r4) {
            r3.removeAccelerometerSamples(r4);
        }

        static /* synthetic */ void access$16700(DynamicDeviceInfo r3, Android r4) {
            r3.setAndroid(r4);
        }

        static /* synthetic */ void access$16800(DynamicDeviceInfo r3, Android r4) {
            r3.mergeAndroid(r4);
        }

        static /* synthetic */ void access$16900(DynamicDeviceInfo r3) {
            r3.clearAndroid();
        }

        static /* synthetic */ void access$17000(DynamicDeviceInfo r3, Ios r4) {
            r3.setIos(r4);
        }

        static /* synthetic */ void access$17100(DynamicDeviceInfo r3, Ios r4) {
            r3.mergeIos(r4);
        }

        static /* synthetic */ void access$17200(DynamicDeviceInfo r3) {
            r3.clearIos();
        }

        static /* synthetic */ void access$17300(DynamicDeviceInfo r3, Web r4) {
            r3.setWeb(r4);
        }

        static /* synthetic */ void access$17400(DynamicDeviceInfo r3, Web r4) {
            r3.mergeWeb(r4);
        }

        static /* synthetic */ void access$17500(DynamicDeviceInfo r3) {
            r3.clearWeb();
        }

        private void addAccelerometerSamples(AccelerometerSample r3) {
            r3.getClass();
            ensureAccelerometerSamplesIsMutable();
            this.accelerometerSamples_.add(r3);
        }

        private void addAllAccelerometerSamples(Iterable<? extends AccelerometerSample> r3) {
            ensureAccelerometerSamplesIsMutable();
            AbstractMessageLite.addAll(r3, this.accelerometerSamples_);
        }

        private void clearAccelerometerSamples() {
            this.accelerometerSamples_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void clearAndroid() {
            if (this.platformSpecificCase_ != 12) goto L6;
            this.platformSpecificCase_ = 0;
            this.platformSpecific_ = null;
            return;
        }

        private void clearAppActive() {
            this.bitField0_ &= -8193;
            this.appActive_ = false;
        }

        private void clearBatteryLevel() {
            this.bitField0_ &= -1025;
            this.batteryLevel_ = 0.0d;
        }

        private void clearBatteryStatus() {
            this.bitField0_ &= -2049;
            this.batteryStatus_ = 0;
        }

        private void clearConnectionType() {
            this.bitField0_ &= -4097;
            this.connectionType_ = 0;
        }

        private void clearFreeDiskSpace() {
            this.bitField0_ &= -9;
            this.freeDiskSpace_ = 0;
        }

        private void clearFreeRamMemory() {
            this.bitField0_ &= -17;
            this.freeRamMemory_ = 0;
        }

        private void clearIos() {
            if (this.platformSpecificCase_ != 13) goto L6;
            this.platformSpecificCase_ = 0;
            this.platformSpecific_ = null;
            return;
        }

        private void clearLanguage() {
            this.bitField0_ &= -2;
            this.language_ = getDefaultInstance().getLanguage();
        }

        private void clearLimitedOpenAdTracking() {
            this.bitField0_ &= -513;
            this.limitedOpenAdTracking_ = false;
        }

        private void clearLimitedTracking() {
            this.bitField0_ &= -257;
            this.limitedTracking_ = false;
        }

        private void clearLowPowerMode() {
            this.bitField0_ &= -16385;
            this.lowPowerMode_ = false;
        }

        private void clearNetworkOperator() {
            this.bitField0_ &= -3;
            this.networkOperator_ = getDefaultInstance().getNetworkOperator();
        }

        private void clearNetworkOperatorName() {
            this.bitField0_ &= -5;
            this.networkOperatorName_ = getDefaultInstance().getNetworkOperatorName();
        }

        private void clearPlatformSpecific() {
            this.platformSpecificCase_ = 0;
            this.platformSpecific_ = null;
        }

        private void clearScreenHeight() {
            this.bitField0_ &= -131073;
            this.screenHeight_ = 0;
        }

        private void clearScreenWidth() {
            this.bitField0_ &= -65537;
            this.screenWidth_ = 0;
        }

        private void clearTimeZone() {
            this.bitField0_ &= -65;
            this.timeZone_ = getDefaultInstance().getTimeZone();
        }

        private void clearTimeZoneOffset() {
            this.bitField0_ &= -129;
            this.timeZoneOffset_ = 0;
        }

        private void clearUserId() {
            this.bitField0_ &= -32769;
            this.userId_ = getDefaultInstance().getUserId();
        }

        private void clearWeb() {
            if (this.platformSpecificCase_ != 23) goto L6;
            this.platformSpecificCase_ = 0;
            this.platformSpecific_ = null;
            return;
        }

        private void clearWiredHeadset() {
            this.bitField0_ &= -33;
            this.wiredHeadset_ = false;
        }

        private void ensureAccelerometerSamplesIsMutable() {
            Internal.ProtobufList<AccelerometerSample> r3 = this.accelerometerSamples_;
            if (r3.isModifiable() == true) goto L6;
            this.accelerometerSamples_ = GeneratedMessageLite.mutableCopy(r3);
            return;
        }

        public static DynamicDeviceInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private void mergeAndroid(Android r4) {
            r4.getClass();
            if (this.platformSpecificCase_ == 12) goto L5;
        L7:
            this.platformSpecific_ = r4;
        L8:
            this.platformSpecificCase_ = 12;
            return;
        L5:
            if (this.platformSpecific_ == Android.getDefaultInstance()) goto L7;
            this.platformSpecific_ = Android.newBuilder((Android) this.platformSpecific_).mergeFrom(r4).buildPartial();
            goto L8
        }

        private void mergeIos(Ios r4) {
            r4.getClass();
            if (this.platformSpecificCase_ == 13) goto L5;
        L7:
            this.platformSpecific_ = r4;
        L8:
            this.platformSpecificCase_ = 13;
            return;
        L5:
            if (this.platformSpecific_ == Ios.getDefaultInstance()) goto L7;
            this.platformSpecific_ = Ios.newBuilder((Ios) this.platformSpecific_).mergeFrom(r4).buildPartial();
            goto L8
        }

        private void mergeWeb(Web r4) {
            r4.getClass();
            if (this.platformSpecificCase_ == 23) goto L5;
        L7:
            this.platformSpecific_ = r4;
        L8:
            this.platformSpecificCase_ = 23;
            return;
        L5:
            if (this.platformSpecific_ == Web.getDefaultInstance()) goto L7;
            this.platformSpecific_ = Web.newBuilder((Web) this.platformSpecific_).mergeFrom(r4).buildPartial();
            goto L8
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static DynamicDeviceInfo parseDelimitedFrom(InputStream r3) throws IOException {
            return (DynamicDeviceInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static DynamicDeviceInfo parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (DynamicDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<DynamicDeviceInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void removeAccelerometerSamples(int r3) {
            ensureAccelerometerSamplesIsMutable();
            this.accelerometerSamples_.remove(r3);
        }

        private void setAccelerometerSamples(int r3, AccelerometerSample r4) {
            r4.getClass();
            ensureAccelerometerSamplesIsMutable();
            this.accelerometerSamples_.set(r3, r4);
        }

        private void setAndroid(Android r3) {
            r3.getClass();
            this.platformSpecific_ = r3;
            this.platformSpecificCase_ = 12;
        }

        private void setAppActive(boolean r3) {
            this.bitField0_ |= 8192;
            this.appActive_ = r3;
        }

        private void setBatteryLevel(double r3) {
            this.bitField0_ |= 1024;
            this.batteryLevel_ = r3;
        }

        private void setBatteryStatus(int r3) {
            this.bitField0_ |= 2048;
            this.batteryStatus_ = r3;
        }

        private void setConnectionType(ConnectionType r3) {
            this.connectionType_ = r3.getNumber();
            this.bitField0_ |= 4096;
        }

        private void setConnectionTypeValue(int r3) {
            this.bitField0_ |= 4096;
            this.connectionType_ = r3;
        }

        private void setFreeDiskSpace(long r3) {
            this.bitField0_ |= 8;
            this.freeDiskSpace_ = r3;
        }

        private void setFreeRamMemory(long r3) {
            this.bitField0_ |= 16;
            this.freeRamMemory_ = r3;
        }

        private void setIos(Ios r3) {
            r3.getClass();
            this.platformSpecific_ = r3;
            this.platformSpecificCase_ = 13;
        }

        private void setLanguage(String r3) {
            r3.getClass();
            this.bitField0_ |= 1;
            this.language_ = r3;
        }

        private void setLanguageBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.language_ = r3.toStringUtf8();
            this.bitField0_ |= 1;
        }

        private void setLimitedOpenAdTracking(boolean r3) {
            this.bitField0_ |= 512;
            this.limitedOpenAdTracking_ = r3;
        }

        private void setLimitedTracking(boolean r3) {
            this.bitField0_ |= 256;
            this.limitedTracking_ = r3;
        }

        private void setLowPowerMode(boolean r3) {
            this.bitField0_ |= 16384;
            this.lowPowerMode_ = r3;
        }

        private void setNetworkOperator(String r3) {
            r3.getClass();
            this.bitField0_ |= 2;
            this.networkOperator_ = r3;
        }

        private void setNetworkOperatorBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.networkOperator_ = r3.toStringUtf8();
            this.bitField0_ |= 2;
        }

        private void setNetworkOperatorName(String r3) {
            r3.getClass();
            this.bitField0_ |= 4;
            this.networkOperatorName_ = r3;
        }

        private void setNetworkOperatorNameBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.networkOperatorName_ = r3.toStringUtf8();
            this.bitField0_ |= 4;
        }

        private void setScreenHeight(int r3) {
            this.bitField0_ |= 131072;
            this.screenHeight_ = r3;
        }

        private void setScreenWidth(int r3) {
            this.bitField0_ |= 65536;
            this.screenWidth_ = r3;
        }

        private void setTimeZone(String r3) {
            r3.getClass();
            this.bitField0_ |= 64;
            this.timeZone_ = r3;
        }

        private void setTimeZoneBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.timeZone_ = r3.toStringUtf8();
            this.bitField0_ |= 64;
        }

        private void setTimeZoneOffset(long r3) {
            this.bitField0_ |= 128;
            this.timeZoneOffset_ = r3;
        }

        private void setUserId(String r3) {
            r3.getClass();
            this.bitField0_ |= 32768;
            this.userId_ = r3;
        }

        private void setUserIdBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.userId_ = r3.toStringUtf8();
            this.bitField0_ |= 32768;
        }

        private void setWeb(Web r3) {
            r3.getClass();
            this.platformSpecific_ = r3;
            this.platformSpecificCase_ = 23;
        }

        private void setWiredHeadset(boolean r3) {
            this.bitField0_ |= 32;
            this.wiredHeadset_ = r3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r29, Object r30, Object r31) {
            AnonymousClass1 r3 = null;
            switch(AnonymousClass1.f81847a[r29.ordinal()]) {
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
            Parser<DynamicDeviceInfo> r4 = PARSER;
            if (r4 == null) goto L12;
            return r4;
        L12:
            monitor-enter(DynamicDeviceInfo.class);
            Parser r5 = PARSER;     // Catch: Throwable -> L16
            if (r5 != null) goto L18;
            r5 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r5;     // Catch: Throwable -> L16
        L18:
            monitor-exit(DynamicDeviceInfo.class);     // Catch: Throwable -> L16
            return r5;
        L16:
            th = move-exception;
            throw th;
        L25:
            DynamicDeviceInfo r6 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r6, "\u0000\u0016\u0001\u0001\u0001\u0017\u0016\u0000\u0001\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0005ဂ\u0003\u0006ဂ\u0004\u0007ဇ\u0005\bለ\u0006\tဂ\u0007\nဇ\b\u000bဇ\t\f<\u0000\r<\u0000\u000eက\n\u000fင\u000b\u0010ဌ\f\u0011ဇ\r\u0012ဇ\u000e\u0013ለ\u000f\u0014ဋ\u0010\u0015ဋ\u0011\u0016\u001b\u0017<\u0000", new Object[]{"platformSpecific_", "platformSpecificCase_", "bitField0_", "language_", "networkOperator_", "networkOperatorName_", "freeDiskSpace_", "freeRamMemory_", "wiredHeadset_", "timeZone_", "timeZoneOffset_", "limitedTracking_", "limitedOpenAdTracking_", Android.class, Ios.class, "batteryLevel_", "batteryStatus_", "connectionType_", "appActive_", "lowPowerMode_", "userId_", "screenWidth_", "screenHeight_", "accelerometerSamples_", AccelerometerSample.class, Web.class});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r3);
        L30:
            return new DynamicDeviceInfo();
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public AccelerometerSample getAccelerometerSamples(int r3) {
            return this.accelerometerSamples_.get(r3);
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public int getAccelerometerSamplesCount() {
            return this.accelerometerSamples_.size();
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public List<AccelerometerSample> getAccelerometerSamplesList() {
            return this.accelerometerSamples_;
        }

        public AccelerometerSampleOrBuilder getAccelerometerSamplesOrBuilder(int r3) {
            return this.accelerometerSamples_.get(r3);
        }

        public List<? extends AccelerometerSampleOrBuilder> getAccelerometerSamplesOrBuilderList() {
            return this.accelerometerSamples_;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public Android getAndroid() {
            if (this.platformSpecificCase_ != 12) goto L7;
            return (Android) this.platformSpecific_;
        L7:
            return Android.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean getAppActive() {
            return this.appActive_;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public double getBatteryLevel() {
            return this.batteryLevel_;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public int getBatteryStatus() {
            return this.batteryStatus_;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public ConnectionType getConnectionType() {
            ConnectionType r3 = ConnectionType.forNumber(this.connectionType_);
            if (r3 == null) goto L5;
            return r3;
        L5:
            return ConnectionType.UNRECOGNIZED;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public int getConnectionTypeValue() {
            return this.connectionType_;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public long getFreeDiskSpace() {
            return this.freeDiskSpace_;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public long getFreeRamMemory() {
            return this.freeRamMemory_;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public Ios getIos() {
            if (this.platformSpecificCase_ != 13) goto L7;
            return (Ios) this.platformSpecific_;
        L7:
            return Ios.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public String getLanguage() {
            return this.language_;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public ByteString getLanguageBytes() {
            return ByteString.copyFromUtf8(this.language_);
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean getLimitedOpenAdTracking() {
            return this.limitedOpenAdTracking_;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean getLimitedTracking() {
            return this.limitedTracking_;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean getLowPowerMode() {
            return this.lowPowerMode_;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public String getNetworkOperator() {
            return this.networkOperator_;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public ByteString getNetworkOperatorBytes() {
            return ByteString.copyFromUtf8(this.networkOperator_);
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public String getNetworkOperatorName() {
            return this.networkOperatorName_;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public ByteString getNetworkOperatorNameBytes() {
            return ByteString.copyFromUtf8(this.networkOperatorName_);
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public PlatformSpecificCase getPlatformSpecificCase() {
            return PlatformSpecificCase.forNumber(this.platformSpecificCase_);
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public int getScreenHeight() {
            return this.screenHeight_;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public int getScreenWidth() {
            return this.screenWidth_;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public String getTimeZone() {
            return this.timeZone_;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public ByteString getTimeZoneBytes() {
            return ByteString.copyFromUtf8(this.timeZone_);
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public long getTimeZoneOffset() {
            return this.timeZoneOffset_;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public String getUserId() {
            return this.userId_;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public ByteString getUserIdBytes() {
            return ByteString.copyFromUtf8(this.userId_);
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public Web getWeb() {
            if (this.platformSpecificCase_ != 23) goto L7;
            return (Web) this.platformSpecific_;
        L7:
            return Web.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean getWiredHeadset() {
            return this.wiredHeadset_;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean hasAndroid() {
            if (this.platformSpecificCase_ != 12) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean hasAppActive() {
            if ((this.bitField0_ & 8192) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean hasBatteryLevel() {
            if ((this.bitField0_ & 1024) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean hasBatteryStatus() {
            if ((this.bitField0_ & 2048) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean hasConnectionType() {
            if ((this.bitField0_ & 4096) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean hasFreeDiskSpace() {
            if ((this.bitField0_ & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean hasFreeRamMemory() {
            if ((this.bitField0_ & 16) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean hasIos() {
            if (this.platformSpecificCase_ != 13) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean hasLanguage() {
            if ((this.bitField0_ & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean hasLimitedOpenAdTracking() {
            if ((this.bitField0_ & 512) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean hasLimitedTracking() {
            if ((this.bitField0_ & 256) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean hasLowPowerMode() {
            if ((this.bitField0_ & 16384) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean hasNetworkOperator() {
            if ((this.bitField0_ & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean hasNetworkOperatorName() {
            if ((this.bitField0_ & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean hasScreenHeight() {
            if ((this.bitField0_ & 131072) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean hasScreenWidth() {
            if ((this.bitField0_ & 65536) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean hasTimeZone() {
            if ((this.bitField0_ & 64) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean hasTimeZoneOffset() {
            if ((this.bitField0_ & 128) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean hasUserId() {
            if ((this.bitField0_ & 32768) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean hasWeb() {
            if (this.platformSpecificCase_ != 23) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.DynamicDeviceInfoOuterClass.DynamicDeviceInfoOrBuilder
        public boolean hasWiredHeadset() {
            if ((this.bitField0_ & 32) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        public static Builder newBuilder(DynamicDeviceInfo r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static DynamicDeviceInfo parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (DynamicDeviceInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DynamicDeviceInfo parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (DynamicDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DynamicDeviceInfo parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (DynamicDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        private void addAccelerometerSamples(int r3, AccelerometerSample r4) {
            r4.getClass();
            ensureAccelerometerSamplesIsMutable();
            this.accelerometerSamples_.add(r3, r4);
        }

        public static DynamicDeviceInfo parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (DynamicDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DynamicDeviceInfo parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (DynamicDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static DynamicDeviceInfo parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (DynamicDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DynamicDeviceInfo parseFrom(InputStream r3) throws IOException {
            return (DynamicDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static DynamicDeviceInfo parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (DynamicDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static DynamicDeviceInfo parseFrom(CodedInputStream r3) throws IOException {
            return (DynamicDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static DynamicDeviceInfo parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (DynamicDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface DynamicDeviceInfoOrBuilder extends MessageLiteOrBuilder {
        AccelerometerSample getAccelerometerSamples(int r3);

        int getAccelerometerSamplesCount();

        List<AccelerometerSample> getAccelerometerSamplesList();

        DynamicDeviceInfo.Android getAndroid();

        boolean getAppActive();

        double getBatteryLevel();

        int getBatteryStatus();

        ConnectionType getConnectionType();

        int getConnectionTypeValue();

        long getFreeDiskSpace();

        long getFreeRamMemory();

        DynamicDeviceInfo.Ios getIos();

        String getLanguage();

        ByteString getLanguageBytes();

        boolean getLimitedOpenAdTracking();

        boolean getLimitedTracking();

        boolean getLowPowerMode();

        String getNetworkOperator();

        ByteString getNetworkOperatorBytes();

        String getNetworkOperatorName();

        ByteString getNetworkOperatorNameBytes();

        DynamicDeviceInfo.PlatformSpecificCase getPlatformSpecificCase();

        int getScreenHeight();

        int getScreenWidth();

        String getTimeZone();

        ByteString getTimeZoneBytes();

        long getTimeZoneOffset();

        String getUserId();

        ByteString getUserIdBytes();

        DynamicDeviceInfo.Web getWeb();

        boolean getWiredHeadset();

        boolean hasAndroid();

        boolean hasAppActive();

        boolean hasBatteryLevel();

        boolean hasBatteryStatus();

        boolean hasConnectionType();

        boolean hasFreeDiskSpace();

        boolean hasFreeRamMemory();

        boolean hasIos();

        boolean hasLanguage();

        boolean hasLimitedOpenAdTracking();

        boolean hasLimitedTracking();

        boolean hasLowPowerMode();

        boolean hasNetworkOperator();

        boolean hasNetworkOperatorName();

        boolean hasScreenHeight();

        boolean hasScreenWidth();

        boolean hasTimeZone();

        boolean hasTimeZoneOffset();

        boolean hasUserId();

        boolean hasWeb();

        boolean hasWiredHeadset();
    }

    static {
    }

    private DynamicDeviceInfoOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite r3) {
    }
}
