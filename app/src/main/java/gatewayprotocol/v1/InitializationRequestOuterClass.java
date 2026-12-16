package gatewayprotocol.v1;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class InitializationRequestOuterClass {

    /* JADX INFO: renamed from: gatewayprotocol.v1.InitializationRequestOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81857a = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f81857a = r3;
            r3[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f81857a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f81857a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f81857a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f81857a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f81857a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f81857a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class InitializationDeviceInfo extends GeneratedMessageLite<InitializationDeviceInfo, Builder> implements InitializationDeviceInfoOrBuilder {
        public static final int BATTERY_LEVEL_FIELD_NUMBER = 11;
        public static final int BATTERY_STATUS_FIELD_NUMBER = 12;
        public static final int BUNDLE_ID_FIELD_NUMBER = 1;
        public static final int BUNDLE_VERSION_FIELD_NUMBER = 18;
        public static final int CONNECTION_TYPE_FIELD_NUMBER = 16;
        public static final int CURRENT_UI_THEME_FIELD_NUMBER = 9;
        private static final InitializationDeviceInfo DEFAULT_INSTANCE = null;
        public static final int DEVICE_MAKE_FIELD_NUMBER = 2;
        public static final int DEVICE_MODEL_FIELD_NUMBER = 3;
        public static final int GRID_TOKEN_FIELD_NUMBER = 17;
        public static final int HASHED_DEVICE_NAME_FIELD_NUMBER = 8;
        public static final int LANGUAGE_FIELD_NUMBER = 14;
        public static final int LOCAL_LIST_FIELD_NUMBER = 15;
        public static final int NETWORK_OPERATOR_FIELD_NUMBER = 10;
        public static final int OS_VERSION_FIELD_NUMBER = 4;
        private static volatile Parser<InitializationDeviceInfo> PARSER = null;
        public static final int SYSTEM_BOOT_TIME_FIELD_NUMBER = 13;
        public static final int TOTAL_DISK_SPACE_FIELD_NUMBER = 6;
        public static final int TOTAL_RAM_MEMORY_FIELD_NUMBER = 7;
        public static final int TRACKING_AUTH_STATUS_FIELD_NUMBER = 5;
        private double batteryLevel_;
        private int batteryStatus_;
        private int bitField0_;
        private String bundleId_;
        private String bundleVersion_;
        private String connectionType_;
        private long currentUiTheme_;
        private String deviceMake_;
        private String deviceModel_;
        private long gridToken_;
        private String hashedDeviceName_;
        private String language_;
        private String localList_;
        private String networkOperator_;
        private String osVersion_;
        private long systemBootTime_;
        private long totalDiskSpace_;
        private long totalRamMemory_;
        private int trackingAuthStatus_;

        public static final class Builder extends GeneratedMessageLite.Builder<InitializationDeviceInfo, Builder> implements InitializationDeviceInfoOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearBatteryLevel() {
                copyOnWrite();
                InitializationDeviceInfo.access$2800((InitializationDeviceInfo) this.instance);
                return this;
            }

            public Builder clearBatteryStatus() {
                copyOnWrite();
                InitializationDeviceInfo.access$3000((InitializationDeviceInfo) this.instance);
                return this;
            }

            public Builder clearBundleId() {
                copyOnWrite();
                InitializationDeviceInfo.access$200((InitializationDeviceInfo) this.instance);
                return this;
            }

            public Builder clearBundleVersion() {
                copyOnWrite();
                InitializationDeviceInfo.access$4500((InitializationDeviceInfo) this.instance);
                return this;
            }

            public Builder clearConnectionType() {
                copyOnWrite();
                InitializationDeviceInfo.access$4000((InitializationDeviceInfo) this.instance);
                return this;
            }

            public Builder clearCurrentUiTheme() {
                copyOnWrite();
                InitializationDeviceInfo.access$2300((InitializationDeviceInfo) this.instance);
                return this;
            }

            public Builder clearDeviceMake() {
                copyOnWrite();
                InitializationDeviceInfo.access$500((InitializationDeviceInfo) this.instance);
                return this;
            }

            public Builder clearDeviceModel() {
                copyOnWrite();
                InitializationDeviceInfo.access$800((InitializationDeviceInfo) this.instance);
                return this;
            }

            public Builder clearGridToken() {
                copyOnWrite();
                InitializationDeviceInfo.access$4300((InitializationDeviceInfo) this.instance);
                return this;
            }

            public Builder clearHashedDeviceName() {
                copyOnWrite();
                InitializationDeviceInfo.access$2000((InitializationDeviceInfo) this.instance);
                return this;
            }

            public Builder clearLanguage() {
                copyOnWrite();
                InitializationDeviceInfo.access$3400((InitializationDeviceInfo) this.instance);
                return this;
            }

            public Builder clearLocalList() {
                copyOnWrite();
                InitializationDeviceInfo.access$3700((InitializationDeviceInfo) this.instance);
                return this;
            }

            public Builder clearNetworkOperator() {
                copyOnWrite();
                InitializationDeviceInfo.access$2500((InitializationDeviceInfo) this.instance);
                return this;
            }

            public Builder clearOsVersion() {
                copyOnWrite();
                InitializationDeviceInfo.access$1100((InitializationDeviceInfo) this.instance);
                return this;
            }

            public Builder clearSystemBootTime() {
                copyOnWrite();
                InitializationDeviceInfo.access$3200((InitializationDeviceInfo) this.instance);
                return this;
            }

            public Builder clearTotalDiskSpace() {
                copyOnWrite();
                InitializationDeviceInfo.access$1600((InitializationDeviceInfo) this.instance);
                return this;
            }

            public Builder clearTotalRamMemory() {
                copyOnWrite();
                InitializationDeviceInfo.access$1800((InitializationDeviceInfo) this.instance);
                return this;
            }

            public Builder clearTrackingAuthStatus() {
                copyOnWrite();
                InitializationDeviceInfo.access$1400((InitializationDeviceInfo) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public double getBatteryLevel() {
                return ((InitializationDeviceInfo) this.instance).getBatteryLevel();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public int getBatteryStatus() {
                return ((InitializationDeviceInfo) this.instance).getBatteryStatus();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public String getBundleId() {
                return ((InitializationDeviceInfo) this.instance).getBundleId();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public ByteString getBundleIdBytes() {
                return ((InitializationDeviceInfo) this.instance).getBundleIdBytes();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public String getBundleVersion() {
                return ((InitializationDeviceInfo) this.instance).getBundleVersion();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public ByteString getBundleVersionBytes() {
                return ((InitializationDeviceInfo) this.instance).getBundleVersionBytes();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public String getConnectionType() {
                return ((InitializationDeviceInfo) this.instance).getConnectionType();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public ByteString getConnectionTypeBytes() {
                return ((InitializationDeviceInfo) this.instance).getConnectionTypeBytes();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public long getCurrentUiTheme() {
                return ((InitializationDeviceInfo) this.instance).getCurrentUiTheme();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public String getDeviceMake() {
                return ((InitializationDeviceInfo) this.instance).getDeviceMake();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public ByteString getDeviceMakeBytes() {
                return ((InitializationDeviceInfo) this.instance).getDeviceMakeBytes();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public String getDeviceModel() {
                return ((InitializationDeviceInfo) this.instance).getDeviceModel();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public ByteString getDeviceModelBytes() {
                return ((InitializationDeviceInfo) this.instance).getDeviceModelBytes();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public long getGridToken() {
                return ((InitializationDeviceInfo) this.instance).getGridToken();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public String getHashedDeviceName() {
                return ((InitializationDeviceInfo) this.instance).getHashedDeviceName();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public ByteString getHashedDeviceNameBytes() {
                return ((InitializationDeviceInfo) this.instance).getHashedDeviceNameBytes();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public String getLanguage() {
                return ((InitializationDeviceInfo) this.instance).getLanguage();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public ByteString getLanguageBytes() {
                return ((InitializationDeviceInfo) this.instance).getLanguageBytes();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public String getLocalList() {
                return ((InitializationDeviceInfo) this.instance).getLocalList();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public ByteString getLocalListBytes() {
                return ((InitializationDeviceInfo) this.instance).getLocalListBytes();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public String getNetworkOperator() {
                return ((InitializationDeviceInfo) this.instance).getNetworkOperator();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public ByteString getNetworkOperatorBytes() {
                return ((InitializationDeviceInfo) this.instance).getNetworkOperatorBytes();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public String getOsVersion() {
                return ((InitializationDeviceInfo) this.instance).getOsVersion();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public ByteString getOsVersionBytes() {
                return ((InitializationDeviceInfo) this.instance).getOsVersionBytes();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public long getSystemBootTime() {
                return ((InitializationDeviceInfo) this.instance).getSystemBootTime();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public long getTotalDiskSpace() {
                return ((InitializationDeviceInfo) this.instance).getTotalDiskSpace();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public long getTotalRamMemory() {
                return ((InitializationDeviceInfo) this.instance).getTotalRamMemory();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public int getTrackingAuthStatus() {
                return ((InitializationDeviceInfo) this.instance).getTrackingAuthStatus();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public boolean hasBundleVersion() {
                return ((InitializationDeviceInfo) this.instance).hasBundleVersion();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public boolean hasGridToken() {
                return ((InitializationDeviceInfo) this.instance).hasGridToken();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
            public boolean hasTrackingAuthStatus() {
                return ((InitializationDeviceInfo) this.instance).hasTrackingAuthStatus();
            }

            public Builder setBatteryLevel(double r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$2700((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setBatteryStatus(int r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$2900((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setBundleId(String r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$100((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setBundleIdBytes(ByteString r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$300((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setBundleVersion(String r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$4400((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setBundleVersionBytes(ByteString r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$4600((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setConnectionType(String r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$3900((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setConnectionTypeBytes(ByteString r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$4100((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setCurrentUiTheme(long r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$2200((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setDeviceMake(String r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$400((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setDeviceMakeBytes(ByteString r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$600((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setDeviceModel(String r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$700((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setDeviceModelBytes(ByteString r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$900((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setGridToken(long r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$4200((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setHashedDeviceName(String r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$1900((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setHashedDeviceNameBytes(ByteString r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$2100((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setLanguage(String r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$3300((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setLanguageBytes(ByteString r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$3500((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setLocalList(String r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$3600((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setLocalListBytes(ByteString r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$3800((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setNetworkOperator(String r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$2400((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setNetworkOperatorBytes(ByteString r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$2600((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setOsVersion(String r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$1000((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setOsVersionBytes(ByteString r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$1200((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setSystemBootTime(long r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$3100((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setTotalDiskSpace(long r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$1500((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setTotalRamMemory(long r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$1700((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setTrackingAuthStatus(int r3) {
                copyOnWrite();
                InitializationDeviceInfo.access$1300((InitializationDeviceInfo) this.instance, r3);
                return this;
            }

            private Builder() {
                super(InitializationDeviceInfo.access$000());
            }
        }

        static {
            InitializationDeviceInfo r3 = new InitializationDeviceInfo();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(InitializationDeviceInfo.class, r3);
        }

        private InitializationDeviceInfo() {
            this.bundleId_ = "";
            this.deviceMake_ = "";
            this.deviceModel_ = "";
            this.osVersion_ = "";
            this.hashedDeviceName_ = "";
            this.networkOperator_ = "";
            this.language_ = "";
            this.localList_ = "";
            this.connectionType_ = "";
            this.bundleVersion_ = "";
        }

        static /* synthetic */ InitializationDeviceInfo access$000() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$100(InitializationDeviceInfo r3, String r4) {
            r3.setBundleId(r4);
        }

        static /* synthetic */ void access$1000(InitializationDeviceInfo r3, String r4) {
            r3.setOsVersion(r4);
        }

        static /* synthetic */ void access$1100(InitializationDeviceInfo r3) {
            r3.clearOsVersion();
        }

        static /* synthetic */ void access$1200(InitializationDeviceInfo r3, ByteString r4) {
            r3.setOsVersionBytes(r4);
        }

        static /* synthetic */ void access$1300(InitializationDeviceInfo r3, int r4) {
            r3.setTrackingAuthStatus(r4);
        }

        static /* synthetic */ void access$1400(InitializationDeviceInfo r3) {
            r3.clearTrackingAuthStatus();
        }

        static /* synthetic */ void access$1500(InitializationDeviceInfo r3, long r4) {
            r3.setTotalDiskSpace(r4);
        }

        static /* synthetic */ void access$1600(InitializationDeviceInfo r3) {
            r3.clearTotalDiskSpace();
        }

        static /* synthetic */ void access$1700(InitializationDeviceInfo r3, long r4) {
            r3.setTotalRamMemory(r4);
        }

        static /* synthetic */ void access$1800(InitializationDeviceInfo r3) {
            r3.clearTotalRamMemory();
        }

        static /* synthetic */ void access$1900(InitializationDeviceInfo r3, String r4) {
            r3.setHashedDeviceName(r4);
        }

        static /* synthetic */ void access$200(InitializationDeviceInfo r3) {
            r3.clearBundleId();
        }

        static /* synthetic */ void access$2000(InitializationDeviceInfo r3) {
            r3.clearHashedDeviceName();
        }

        static /* synthetic */ void access$2100(InitializationDeviceInfo r3, ByteString r4) {
            r3.setHashedDeviceNameBytes(r4);
        }

        static /* synthetic */ void access$2200(InitializationDeviceInfo r3, long r4) {
            r3.setCurrentUiTheme(r4);
        }

        static /* synthetic */ void access$2300(InitializationDeviceInfo r3) {
            r3.clearCurrentUiTheme();
        }

        static /* synthetic */ void access$2400(InitializationDeviceInfo r3, String r4) {
            r3.setNetworkOperator(r4);
        }

        static /* synthetic */ void access$2500(InitializationDeviceInfo r3) {
            r3.clearNetworkOperator();
        }

        static /* synthetic */ void access$2600(InitializationDeviceInfo r3, ByteString r4) {
            r3.setNetworkOperatorBytes(r4);
        }

        static /* synthetic */ void access$2700(InitializationDeviceInfo r3, double r4) {
            r3.setBatteryLevel(r4);
        }

        static /* synthetic */ void access$2800(InitializationDeviceInfo r3) {
            r3.clearBatteryLevel();
        }

        static /* synthetic */ void access$2900(InitializationDeviceInfo r3, int r4) {
            r3.setBatteryStatus(r4);
        }

        static /* synthetic */ void access$300(InitializationDeviceInfo r3, ByteString r4) {
            r3.setBundleIdBytes(r4);
        }

        static /* synthetic */ void access$3000(InitializationDeviceInfo r3) {
            r3.clearBatteryStatus();
        }

        static /* synthetic */ void access$3100(InitializationDeviceInfo r3, long r4) {
            r3.setSystemBootTime(r4);
        }

        static /* synthetic */ void access$3200(InitializationDeviceInfo r3) {
            r3.clearSystemBootTime();
        }

        static /* synthetic */ void access$3300(InitializationDeviceInfo r3, String r4) {
            r3.setLanguage(r4);
        }

        static /* synthetic */ void access$3400(InitializationDeviceInfo r3) {
            r3.clearLanguage();
        }

        static /* synthetic */ void access$3500(InitializationDeviceInfo r3, ByteString r4) {
            r3.setLanguageBytes(r4);
        }

        static /* synthetic */ void access$3600(InitializationDeviceInfo r3, String r4) {
            r3.setLocalList(r4);
        }

        static /* synthetic */ void access$3700(InitializationDeviceInfo r3) {
            r3.clearLocalList();
        }

        static /* synthetic */ void access$3800(InitializationDeviceInfo r3, ByteString r4) {
            r3.setLocalListBytes(r4);
        }

        static /* synthetic */ void access$3900(InitializationDeviceInfo r3, String r4) {
            r3.setConnectionType(r4);
        }

        static /* synthetic */ void access$400(InitializationDeviceInfo r3, String r4) {
            r3.setDeviceMake(r4);
        }

        static /* synthetic */ void access$4000(InitializationDeviceInfo r3) {
            r3.clearConnectionType();
        }

        static /* synthetic */ void access$4100(InitializationDeviceInfo r3, ByteString r4) {
            r3.setConnectionTypeBytes(r4);
        }

        static /* synthetic */ void access$4200(InitializationDeviceInfo r3, long r4) {
            r3.setGridToken(r4);
        }

        static /* synthetic */ void access$4300(InitializationDeviceInfo r3) {
            r3.clearGridToken();
        }

        static /* synthetic */ void access$4400(InitializationDeviceInfo r3, String r4) {
            r3.setBundleVersion(r4);
        }

        static /* synthetic */ void access$4500(InitializationDeviceInfo r3) {
            r3.clearBundleVersion();
        }

        static /* synthetic */ void access$4600(InitializationDeviceInfo r3, ByteString r4) {
            r3.setBundleVersionBytes(r4);
        }

        static /* synthetic */ void access$500(InitializationDeviceInfo r3) {
            r3.clearDeviceMake();
        }

        static /* synthetic */ void access$600(InitializationDeviceInfo r3, ByteString r4) {
            r3.setDeviceMakeBytes(r4);
        }

        static /* synthetic */ void access$700(InitializationDeviceInfo r3, String r4) {
            r3.setDeviceModel(r4);
        }

        static /* synthetic */ void access$800(InitializationDeviceInfo r3) {
            r3.clearDeviceModel();
        }

        static /* synthetic */ void access$900(InitializationDeviceInfo r3, ByteString r4) {
            r3.setDeviceModelBytes(r4);
        }

        private void clearBatteryLevel() {
            this.batteryLevel_ = 0.0d;
        }

        private void clearBatteryStatus() {
            this.batteryStatus_ = 0;
        }

        private void clearBundleId() {
            this.bundleId_ = getDefaultInstance().getBundleId();
        }

        private void clearBundleVersion() {
            this.bitField0_ &= -5;
            this.bundleVersion_ = getDefaultInstance().getBundleVersion();
        }

        private void clearConnectionType() {
            this.connectionType_ = getDefaultInstance().getConnectionType();
        }

        private void clearCurrentUiTheme() {
            this.currentUiTheme_ = 0;
        }

        private void clearDeviceMake() {
            this.deviceMake_ = getDefaultInstance().getDeviceMake();
        }

        private void clearDeviceModel() {
            this.deviceModel_ = getDefaultInstance().getDeviceModel();
        }

        private void clearGridToken() {
            this.bitField0_ &= -3;
            this.gridToken_ = 0;
        }

        private void clearHashedDeviceName() {
            this.hashedDeviceName_ = getDefaultInstance().getHashedDeviceName();
        }

        private void clearLanguage() {
            this.language_ = getDefaultInstance().getLanguage();
        }

        private void clearLocalList() {
            this.localList_ = getDefaultInstance().getLocalList();
        }

        private void clearNetworkOperator() {
            this.networkOperator_ = getDefaultInstance().getNetworkOperator();
        }

        private void clearOsVersion() {
            this.osVersion_ = getDefaultInstance().getOsVersion();
        }

        private void clearSystemBootTime() {
            this.systemBootTime_ = 0;
        }

        private void clearTotalDiskSpace() {
            this.totalDiskSpace_ = 0;
        }

        private void clearTotalRamMemory() {
            this.totalRamMemory_ = 0;
        }

        private void clearTrackingAuthStatus() {
            this.bitField0_ &= -2;
            this.trackingAuthStatus_ = 0;
        }

        public static InitializationDeviceInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static InitializationDeviceInfo parseDelimitedFrom(InputStream r3) throws IOException {
            return (InitializationDeviceInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static InitializationDeviceInfo parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (InitializationDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<InitializationDeviceInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setBatteryLevel(double r3) {
            this.batteryLevel_ = r3;
        }

        private void setBatteryStatus(int r3) {
            this.batteryStatus_ = r3;
        }

        private void setBundleId(String r3) {
            r3.getClass();
            this.bundleId_ = r3;
        }

        private void setBundleIdBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.bundleId_ = r3.toStringUtf8();
        }

        private void setBundleVersion(String r3) {
            r3.getClass();
            this.bitField0_ |= 4;
            this.bundleVersion_ = r3;
        }

        private void setBundleVersionBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.bundleVersion_ = r3.toStringUtf8();
            this.bitField0_ |= 4;
        }

        private void setConnectionType(String r3) {
            r3.getClass();
            this.connectionType_ = r3;
        }

        private void setConnectionTypeBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.connectionType_ = r3.toStringUtf8();
        }

        private void setCurrentUiTheme(long r3) {
            this.currentUiTheme_ = r3;
        }

        private void setDeviceMake(String r3) {
            r3.getClass();
            this.deviceMake_ = r3;
        }

        private void setDeviceMakeBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.deviceMake_ = r3.toStringUtf8();
        }

        private void setDeviceModel(String r3) {
            r3.getClass();
            this.deviceModel_ = r3;
        }

        private void setDeviceModelBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.deviceModel_ = r3.toStringUtf8();
        }

        private void setGridToken(long r3) {
            this.bitField0_ |= 2;
            this.gridToken_ = r3;
        }

        private void setHashedDeviceName(String r3) {
            r3.getClass();
            this.hashedDeviceName_ = r3;
        }

        private void setHashedDeviceNameBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.hashedDeviceName_ = r3.toStringUtf8();
        }

        private void setLanguage(String r3) {
            r3.getClass();
            this.language_ = r3;
        }

        private void setLanguageBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.language_ = r3.toStringUtf8();
        }

        private void setLocalList(String r3) {
            r3.getClass();
            this.localList_ = r3;
        }

        private void setLocalListBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.localList_ = r3.toStringUtf8();
        }

        private void setNetworkOperator(String r3) {
            r3.getClass();
            this.networkOperator_ = r3;
        }

        private void setNetworkOperatorBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.networkOperator_ = r3.toStringUtf8();
        }

        private void setOsVersion(String r3) {
            r3.getClass();
            this.osVersion_ = r3;
        }

        private void setOsVersionBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.osVersion_ = r3.toStringUtf8();
        }

        private void setSystemBootTime(long r3) {
            this.systemBootTime_ = r3;
        }

        private void setTotalDiskSpace(long r3) {
            this.totalDiskSpace_ = r3;
        }

        private void setTotalRamMemory(long r3) {
            this.totalRamMemory_ = r3;
        }

        private void setTrackingAuthStatus(int r3) {
            this.bitField0_ |= 1;
            this.trackingAuthStatus_ = r3;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r22, Object r23, Object r24) {
            AnonymousClass1 r3 = null;
            switch(AnonymousClass1.f81857a[r22.ordinal()]) {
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
            Parser<InitializationDeviceInfo> r4 = PARSER;
            if (r4 == null) goto L12;
            return r4;
        L12:
            monitor-enter(InitializationDeviceInfo.class);
            Parser r5 = PARSER;     // Catch: Throwable -> L16
            if (r5 != null) goto L18;
            r5 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r5;     // Catch: Throwable -> L16
        L18:
            monitor-exit(InitializationDeviceInfo.class);     // Catch: Throwable -> L16
            return r5;
        L16:
            th = move-exception;
            throw th;
        L25:
            InitializationDeviceInfo r6 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r6, "\u0000\u0012\u0000\u0001\u0001\u0012\u0012\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005င\u0000\u0006\u0002\u0007\u0002\bȈ\t\u0002\nȈ\u000b\u0000\f\u0004\r\u0002\u000eȈ\u000fȈ\u0010Ȉ\u0011ဃ\u0001\u0012ለ\u0002", new Object[]{"bitField0_", "bundleId_", "deviceMake_", "deviceModel_", "osVersion_", "trackingAuthStatus_", "totalDiskSpace_", "totalRamMemory_", "hashedDeviceName_", "currentUiTheme_", "networkOperator_", "batteryLevel_", "batteryStatus_", "systemBootTime_", "language_", "localList_", "connectionType_", "gridToken_", "bundleVersion_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r3);
        L30:
            return new InitializationDeviceInfo();
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public double getBatteryLevel() {
            return this.batteryLevel_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public int getBatteryStatus() {
            return this.batteryStatus_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public String getBundleId() {
            return this.bundleId_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public ByteString getBundleIdBytes() {
            return ByteString.copyFromUtf8(this.bundleId_);
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public String getBundleVersion() {
            return this.bundleVersion_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public ByteString getBundleVersionBytes() {
            return ByteString.copyFromUtf8(this.bundleVersion_);
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public String getConnectionType() {
            return this.connectionType_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public ByteString getConnectionTypeBytes() {
            return ByteString.copyFromUtf8(this.connectionType_);
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public long getCurrentUiTheme() {
            return this.currentUiTheme_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public String getDeviceMake() {
            return this.deviceMake_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public ByteString getDeviceMakeBytes() {
            return ByteString.copyFromUtf8(this.deviceMake_);
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public String getDeviceModel() {
            return this.deviceModel_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public ByteString getDeviceModelBytes() {
            return ByteString.copyFromUtf8(this.deviceModel_);
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public long getGridToken() {
            return this.gridToken_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public String getHashedDeviceName() {
            return this.hashedDeviceName_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public ByteString getHashedDeviceNameBytes() {
            return ByteString.copyFromUtf8(this.hashedDeviceName_);
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public String getLanguage() {
            return this.language_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public ByteString getLanguageBytes() {
            return ByteString.copyFromUtf8(this.language_);
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public String getLocalList() {
            return this.localList_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public ByteString getLocalListBytes() {
            return ByteString.copyFromUtf8(this.localList_);
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public String getNetworkOperator() {
            return this.networkOperator_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public ByteString getNetworkOperatorBytes() {
            return ByteString.copyFromUtf8(this.networkOperator_);
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public String getOsVersion() {
            return this.osVersion_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public ByteString getOsVersionBytes() {
            return ByteString.copyFromUtf8(this.osVersion_);
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public long getSystemBootTime() {
            return this.systemBootTime_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public long getTotalDiskSpace() {
            return this.totalDiskSpace_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public long getTotalRamMemory() {
            return this.totalRamMemory_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public int getTrackingAuthStatus() {
            return this.trackingAuthStatus_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public boolean hasBundleVersion() {
            if ((this.bitField0_ & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public boolean hasGridToken() {
            if ((this.bitField0_ & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationDeviceInfoOrBuilder
        public boolean hasTrackingAuthStatus() {
            if ((this.bitField0_ & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        public static Builder newBuilder(InitializationDeviceInfo r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static InitializationDeviceInfo parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (InitializationDeviceInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InitializationDeviceInfo parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (InitializationDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InitializationDeviceInfo parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (InitializationDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static InitializationDeviceInfo parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (InitializationDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InitializationDeviceInfo parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (InitializationDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static InitializationDeviceInfo parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (InitializationDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InitializationDeviceInfo parseFrom(InputStream r3) throws IOException {
            return (InitializationDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static InitializationDeviceInfo parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (InitializationDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InitializationDeviceInfo parseFrom(CodedInputStream r3) throws IOException {
            return (InitializationDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static InitializationDeviceInfo parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (InitializationDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface InitializationDeviceInfoOrBuilder extends MessageLiteOrBuilder {
        double getBatteryLevel();

        int getBatteryStatus();

        String getBundleId();

        ByteString getBundleIdBytes();

        String getBundleVersion();

        ByteString getBundleVersionBytes();

        String getConnectionType();

        ByteString getConnectionTypeBytes();

        long getCurrentUiTheme();

        String getDeviceMake();

        ByteString getDeviceMakeBytes();

        String getDeviceModel();

        ByteString getDeviceModelBytes();

        long getGridToken();

        String getHashedDeviceName();

        ByteString getHashedDeviceNameBytes();

        String getLanguage();

        ByteString getLanguageBytes();

        String getLocalList();

        ByteString getLocalListBytes();

        String getNetworkOperator();

        ByteString getNetworkOperatorBytes();

        String getOsVersion();

        ByteString getOsVersionBytes();

        long getSystemBootTime();

        long getTotalDiskSpace();

        long getTotalRamMemory();

        int getTrackingAuthStatus();

        boolean hasBundleVersion();

        boolean hasGridToken();

        boolean hasTrackingAuthStatus();
    }

    public static final class InitializationRequest extends GeneratedMessageLite<InitializationRequest, Builder> implements InitializationRequestOrBuilder {
        public static final int ANALYTICS_USER_ID_FIELD_NUMBER = 8;
        public static final int AUID_FIELD_NUMBER = 7;
        public static final int AUID_STRING_FIELD_NUMBER = 11;
        public static final int CACHE_FIELD_NUMBER = 5;
        public static final int CLIENT_INFO_FIELD_NUMBER = 1;
        private static final InitializationRequest DEFAULT_INSTANCE = null;
        public static final int DEVICE_INFO_FIELD_NUMBER = 9;
        public static final int EXTERNAL_USER_IDENTIFIER_FIELD_NUMBER = 15;
        public static final int EXTRAS_FIELD_NUMBER = 16;
        public static final int GOOGLE_APP_ID_FIELD_NUMBER = 19;
        public static final int IDFI_FIELD_NUMBER = 3;
        public static final int INSTALL_REFERRER_FIELD_NUMBER = 18;
        public static final int INSTALL_SOURCE_FIELD_NUMBER = 21;
        public static final int IS_FIRST_INIT_FIELD_NUMBER = 10;
        public static final int LEGACY_FLOW_USER_CONSENT_FIELD_NUMBER = 6;
        public static final int MODULE_INIT_PARAMS_FIELD_NUMBER = 20;
        private static volatile Parser<InitializationRequest> PARSER = null;
        public static final int PRIVACY_FIELD_NUMBER = 2;
        public static final int SESSION_ID_FIELD_NUMBER = 4;
        public static final int UADS_INIT_BLOB_FIELD_NUMBER = 12;
        public static final int UNITY_BUILD_GUID_FIELD_NUMBER = 17;
        public static final int UNITY_INSTALLATION_ID_FIELD_NUMBER = 13;
        public static final int UNITY_MEGA_SESSION_ID_FIELD_NUMBER = 14;
        private String analyticsUserId_;
        private String auidString_;
        private ByteString auid_;
        private int bitField0_;
        private ByteString cache_;
        private ClientInfoOuterClass.ClientInfo clientInfo_;
        private InitializationDeviceInfo deviceInfo_;
        private String externalUserIdentifier_;
        private MapFieldLite<String, String> extras_;
        private String googleAppId_;
        private String idfi_;
        private InstallReferrer installReferrer_;
        private String installSource_;
        private boolean isFirstInit_;
        private String legacyFlowUserConsent_;
        private Internal.ProtobufList<ModuleInitParamsOuterClass.ModuleInitParams> moduleInitParams_;
        private ByteString privacy_;
        private ByteString sessionId_;
        private ByteString uadsInitBlob_;
        private String unityBuildGuid_;
        private ByteString unityInstallationId_;
        private ByteString unityMegaSessionId_;

        public static final class Builder extends GeneratedMessageLite.Builder<InitializationRequest, Builder> implements InitializationRequestOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder addAllModuleInitParams(Iterable<? extends ModuleInitParamsOuterClass.ModuleInitParams> r3) {
                copyOnWrite();
                InitializationRequest.access$11000((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder addModuleInitParams(ModuleInitParamsOuterClass.ModuleInitParams r3) {
                copyOnWrite();
                InitializationRequest.access$10800((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder clearAnalyticsUserId() {
                copyOnWrite();
                InitializationRequest.access$7800((InitializationRequest) this.instance);
                return this;
            }

            public Builder clearAuid() {
                copyOnWrite();
                InitializationRequest.access$7600((InitializationRequest) this.instance);
                return this;
            }

            public Builder clearAuidString() {
                copyOnWrite();
                InitializationRequest.access$8600((InitializationRequest) this.instance);
                return this;
            }

            public Builder clearCache() {
                copyOnWrite();
                InitializationRequest.access$7100((InitializationRequest) this.instance);
                return this;
            }

            public Builder clearClientInfo() {
                copyOnWrite();
                InitializationRequest.access$6200((InitializationRequest) this.instance);
                return this;
            }

            public Builder clearDeviceInfo() {
                copyOnWrite();
                InitializationRequest.access$8200((InitializationRequest) this.instance);
                return this;
            }

            public Builder clearExternalUserIdentifier() {
                copyOnWrite();
                InitializationRequest.access$9500((InitializationRequest) this.instance);
                return this;
            }

            public Builder clearExtras() {
                copyOnWrite();
                InitializationRequest.access$9700((InitializationRequest) this.instance).clear();
                return this;
            }

            public Builder clearGoogleAppId() {
                copyOnWrite();
                InitializationRequest.access$10500((InitializationRequest) this.instance);
                return this;
            }

            public Builder clearIdfi() {
                copyOnWrite();
                InitializationRequest.access$6600((InitializationRequest) this.instance);
                return this;
            }

            public Builder clearInstallReferrer() {
                copyOnWrite();
                InitializationRequest.access$10300((InitializationRequest) this.instance);
                return this;
            }

            public Builder clearInstallSource() {
                copyOnWrite();
                InitializationRequest.access$11400((InitializationRequest) this.instance);
                return this;
            }

            public Builder clearIsFirstInit() {
                copyOnWrite();
                InitializationRequest.access$8400((InitializationRequest) this.instance);
                return this;
            }

            public Builder clearLegacyFlowUserConsent() {
                copyOnWrite();
                InitializationRequest.access$7300((InitializationRequest) this.instance);
                return this;
            }

            public Builder clearModuleInitParams() {
                copyOnWrite();
                InitializationRequest.access$11100((InitializationRequest) this.instance);
                return this;
            }

            public Builder clearPrivacy() {
                copyOnWrite();
                InitializationRequest.access$6400((InitializationRequest) this.instance);
                return this;
            }

            public Builder clearSessionId() {
                copyOnWrite();
                InitializationRequest.access$6900((InitializationRequest) this.instance);
                return this;
            }

            public Builder clearUadsInitBlob() {
                copyOnWrite();
                InitializationRequest.access$8900((InitializationRequest) this.instance);
                return this;
            }

            public Builder clearUnityBuildGuid() {
                copyOnWrite();
                InitializationRequest.access$9900((InitializationRequest) this.instance);
                return this;
            }

            public Builder clearUnityInstallationId() {
                copyOnWrite();
                InitializationRequest.access$9100((InitializationRequest) this.instance);
                return this;
            }

            public Builder clearUnityMegaSessionId() {
                copyOnWrite();
                InitializationRequest.access$9300((InitializationRequest) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public boolean containsExtras(String r3) {
                r3.getClass();
                return ((InitializationRequest) this.instance).getExtrasMap().containsKey(r3);
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public String getAnalyticsUserId() {
                return ((InitializationRequest) this.instance).getAnalyticsUserId();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public ByteString getAnalyticsUserIdBytes() {
                return ((InitializationRequest) this.instance).getAnalyticsUserIdBytes();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public ByteString getAuid() {
                return ((InitializationRequest) this.instance).getAuid();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public String getAuidString() {
                return ((InitializationRequest) this.instance).getAuidString();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public ByteString getAuidStringBytes() {
                return ((InitializationRequest) this.instance).getAuidStringBytes();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public ByteString getCache() {
                return ((InitializationRequest) this.instance).getCache();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public ClientInfoOuterClass.ClientInfo getClientInfo() {
                return ((InitializationRequest) this.instance).getClientInfo();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public InitializationDeviceInfo getDeviceInfo() {
                return ((InitializationRequest) this.instance).getDeviceInfo();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public String getExternalUserIdentifier() {
                return ((InitializationRequest) this.instance).getExternalUserIdentifier();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public ByteString getExternalUserIdentifierBytes() {
                return ((InitializationRequest) this.instance).getExternalUserIdentifierBytes();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            @Deprecated
            public Map<String, String> getExtras() {
                return getExtrasMap();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public int getExtrasCount() {
                return ((InitializationRequest) this.instance).getExtrasMap().size();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public Map<String, String> getExtrasMap() {
                return Collections.unmodifiableMap(((InitializationRequest) this.instance).getExtrasMap());
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public String getExtrasOrDefault(String r3, String r4) {
                r3.getClass();
                Map<String, String> r5 = ((InitializationRequest) this.instance).getExtrasMap();
                if (r5.containsKey(r3) == true) goto L5;
                return r4;
            L5:
                return r5.get(r3);
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public String getExtrasOrThrow(String r3) {
                r3.getClass();
                Map<String, String> r4 = ((InitializationRequest) this.instance).getExtrasMap();
                if (r4.containsKey(r3) == false) goto L7;
                return r4.get(r3);
            L7:
                throw new IllegalArgumentException();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public String getGoogleAppId() {
                return ((InitializationRequest) this.instance).getGoogleAppId();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public ByteString getGoogleAppIdBytes() {
                return ((InitializationRequest) this.instance).getGoogleAppIdBytes();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public String getIdfi() {
                return ((InitializationRequest) this.instance).getIdfi();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public ByteString getIdfiBytes() {
                return ((InitializationRequest) this.instance).getIdfiBytes();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public InstallReferrer getInstallReferrer() {
                return ((InitializationRequest) this.instance).getInstallReferrer();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public String getInstallSource() {
                return ((InitializationRequest) this.instance).getInstallSource();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public ByteString getInstallSourceBytes() {
                return ((InitializationRequest) this.instance).getInstallSourceBytes();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public boolean getIsFirstInit() {
                return ((InitializationRequest) this.instance).getIsFirstInit();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public String getLegacyFlowUserConsent() {
                return ((InitializationRequest) this.instance).getLegacyFlowUserConsent();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public ByteString getLegacyFlowUserConsentBytes() {
                return ((InitializationRequest) this.instance).getLegacyFlowUserConsentBytes();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public ModuleInitParamsOuterClass.ModuleInitParams getModuleInitParams(int r3) {
                return ((InitializationRequest) this.instance).getModuleInitParams(r3);
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public int getModuleInitParamsCount() {
                return ((InitializationRequest) this.instance).getModuleInitParamsCount();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public List<ModuleInitParamsOuterClass.ModuleInitParams> getModuleInitParamsList() {
                return Collections.unmodifiableList(((InitializationRequest) this.instance).getModuleInitParamsList());
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public ByteString getPrivacy() {
                return ((InitializationRequest) this.instance).getPrivacy();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public ByteString getSessionId() {
                return ((InitializationRequest) this.instance).getSessionId();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public ByteString getUadsInitBlob() {
                return ((InitializationRequest) this.instance).getUadsInitBlob();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public String getUnityBuildGuid() {
                return ((InitializationRequest) this.instance).getUnityBuildGuid();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public ByteString getUnityBuildGuidBytes() {
                return ((InitializationRequest) this.instance).getUnityBuildGuidBytes();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public ByteString getUnityInstallationId() {
                return ((InitializationRequest) this.instance).getUnityInstallationId();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public ByteString getUnityMegaSessionId() {
                return ((InitializationRequest) this.instance).getUnityMegaSessionId();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public boolean hasAnalyticsUserId() {
                return ((InitializationRequest) this.instance).hasAnalyticsUserId();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public boolean hasAuid() {
                return ((InitializationRequest) this.instance).hasAuid();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public boolean hasAuidString() {
                return ((InitializationRequest) this.instance).hasAuidString();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public boolean hasCache() {
                return ((InitializationRequest) this.instance).hasCache();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public boolean hasClientInfo() {
                return ((InitializationRequest) this.instance).hasClientInfo();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public boolean hasDeviceInfo() {
                return ((InitializationRequest) this.instance).hasDeviceInfo();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public boolean hasExternalUserIdentifier() {
                return ((InitializationRequest) this.instance).hasExternalUserIdentifier();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public boolean hasGoogleAppId() {
                return ((InitializationRequest) this.instance).hasGoogleAppId();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public boolean hasInstallReferrer() {
                return ((InitializationRequest) this.instance).hasInstallReferrer();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public boolean hasInstallSource() {
                return ((InitializationRequest) this.instance).hasInstallSource();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public boolean hasLegacyFlowUserConsent() {
                return ((InitializationRequest) this.instance).hasLegacyFlowUserConsent();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public boolean hasPrivacy() {
                return ((InitializationRequest) this.instance).hasPrivacy();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public boolean hasUadsInitBlob() {
                return ((InitializationRequest) this.instance).hasUadsInitBlob();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public boolean hasUnityBuildGuid() {
                return ((InitializationRequest) this.instance).hasUnityBuildGuid();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public boolean hasUnityInstallationId() {
                return ((InitializationRequest) this.instance).hasUnityInstallationId();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
            public boolean hasUnityMegaSessionId() {
                return ((InitializationRequest) this.instance).hasUnityMegaSessionId();
            }

            public Builder mergeClientInfo(ClientInfoOuterClass.ClientInfo r3) {
                copyOnWrite();
                InitializationRequest.access$6100((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder mergeDeviceInfo(InitializationDeviceInfo r3) {
                copyOnWrite();
                InitializationRequest.access$8100((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder mergeInstallReferrer(InstallReferrer r3) {
                copyOnWrite();
                InitializationRequest.access$10200((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder putAllExtras(Map<String, String> r3) {
                copyOnWrite();
                InitializationRequest.access$9700((InitializationRequest) this.instance).putAll(r3);
                return this;
            }

            public Builder putExtras(String r3, String r4) {
                r3.getClass();
                r4.getClass();
                copyOnWrite();
                InitializationRequest.access$9700((InitializationRequest) this.instance).put(r3, r4);
                return this;
            }

            public Builder removeExtras(String r3) {
                r3.getClass();
                copyOnWrite();
                InitializationRequest.access$9700((InitializationRequest) this.instance).remove(r3);
                return this;
            }

            public Builder removeModuleInitParams(int r3) {
                copyOnWrite();
                InitializationRequest.access$11200((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setAnalyticsUserId(String r3) {
                copyOnWrite();
                InitializationRequest.access$7700((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setAnalyticsUserIdBytes(ByteString r3) {
                copyOnWrite();
                InitializationRequest.access$7900((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setAuid(ByteString r3) {
                copyOnWrite();
                InitializationRequest.access$7500((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setAuidString(String r3) {
                copyOnWrite();
                InitializationRequest.access$8500((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setAuidStringBytes(ByteString r3) {
                copyOnWrite();
                InitializationRequest.access$8700((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setCache(ByteString r3) {
                copyOnWrite();
                InitializationRequest.access$7000((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setClientInfo(ClientInfoOuterClass.ClientInfo r3) {
                copyOnWrite();
                InitializationRequest.access$6000((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setDeviceInfo(InitializationDeviceInfo r3) {
                copyOnWrite();
                InitializationRequest.access$8000((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setExternalUserIdentifier(String r3) {
                copyOnWrite();
                InitializationRequest.access$9400((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setExternalUserIdentifierBytes(ByteString r3) {
                copyOnWrite();
                InitializationRequest.access$9600((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setGoogleAppId(String r3) {
                copyOnWrite();
                InitializationRequest.access$10400((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setGoogleAppIdBytes(ByteString r3) {
                copyOnWrite();
                InitializationRequest.access$10600((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setIdfi(String r3) {
                copyOnWrite();
                InitializationRequest.access$6500((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setIdfiBytes(ByteString r3) {
                copyOnWrite();
                InitializationRequest.access$6700((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setInstallReferrer(InstallReferrer r3) {
                copyOnWrite();
                InitializationRequest.access$10100((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setInstallSource(String r3) {
                copyOnWrite();
                InitializationRequest.access$11300((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setInstallSourceBytes(ByteString r3) {
                copyOnWrite();
                InitializationRequest.access$11500((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setIsFirstInit(boolean r3) {
                copyOnWrite();
                InitializationRequest.access$8300((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setLegacyFlowUserConsent(String r3) {
                copyOnWrite();
                InitializationRequest.access$7200((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setLegacyFlowUserConsentBytes(ByteString r3) {
                copyOnWrite();
                InitializationRequest.access$7400((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setModuleInitParams(int r3, ModuleInitParamsOuterClass.ModuleInitParams r4) {
                copyOnWrite();
                InitializationRequest.access$10700((InitializationRequest) this.instance, r3, r4);
                return this;
            }

            public Builder setPrivacy(ByteString r3) {
                copyOnWrite();
                InitializationRequest.access$6300((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setSessionId(ByteString r3) {
                copyOnWrite();
                InitializationRequest.access$6800((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setUadsInitBlob(ByteString r3) {
                copyOnWrite();
                InitializationRequest.access$8800((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setUnityBuildGuid(String r3) {
                copyOnWrite();
                InitializationRequest.access$9800((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setUnityBuildGuidBytes(ByteString r3) {
                copyOnWrite();
                InitializationRequest.access$10000((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setUnityInstallationId(ByteString r3) {
                copyOnWrite();
                InitializationRequest.access$9000((InitializationRequest) this.instance, r3);
                return this;
            }

            public Builder setUnityMegaSessionId(ByteString r3) {
                copyOnWrite();
                InitializationRequest.access$9200((InitializationRequest) this.instance, r3);
                return this;
            }

            private Builder() {
                super(InitializationRequest.access$5900());
            }

            public Builder addModuleInitParams(int r3, ModuleInitParamsOuterClass.ModuleInitParams r4) {
                copyOnWrite();
                InitializationRequest.access$10900((InitializationRequest) this.instance, r3, r4);
                return this;
            }

            public Builder setClientInfo(ClientInfoOuterClass.ClientInfo.Builder r3) {
                copyOnWrite();
                InitializationRequest.access$6000((InitializationRequest) this.instance, r3.build());
                return this;
            }

            public Builder setDeviceInfo(InitializationDeviceInfo.Builder r3) {
                copyOnWrite();
                InitializationRequest.access$8000((InitializationRequest) this.instance, r3.build());
                return this;
            }

            public Builder setInstallReferrer(InstallReferrer.Builder r3) {
                copyOnWrite();
                InitializationRequest.access$10100((InitializationRequest) this.instance, r3.build());
                return this;
            }

            public Builder setModuleInitParams(int r3, ModuleInitParamsOuterClass.ModuleInitParams.Builder r4) {
                copyOnWrite();
                InitializationRequest.access$10700((InitializationRequest) this.instance, r3, r4.build());
                return this;
            }

            public Builder addModuleInitParams(ModuleInitParamsOuterClass.ModuleInitParams.Builder r3) {
                copyOnWrite();
                InitializationRequest.access$10800((InitializationRequest) this.instance, r3.build());
                return this;
            }

            public Builder addModuleInitParams(int r3, ModuleInitParamsOuterClass.ModuleInitParams.Builder r4) {
                copyOnWrite();
                InitializationRequest.access$10900((InitializationRequest) this.instance, r3, r4.build());
                return this;
            }
        }

        private static final class ExtrasDefaultEntryHolder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final MapEntryLite f81858a = null;

            static {
                WireFormat.FieldType r3 = WireFormat.FieldType.STRING;
                f81858a = MapEntryLite.newDefaultInstance(r3, "", r3, "");
            }
        }

        static {
            InitializationRequest r3 = new InitializationRequest();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(InitializationRequest.class, r3);
        }

        private InitializationRequest() {
            this.extras_ = MapFieldLite.emptyMapField();
            ByteString r3 = ByteString.EMPTY;
            this.privacy_ = r3;
            this.idfi_ = "";
            this.sessionId_ = r3;
            this.cache_ = r3;
            this.legacyFlowUserConsent_ = "";
            this.auid_ = r3;
            this.analyticsUserId_ = "";
            this.auidString_ = "";
            this.uadsInitBlob_ = r3;
            this.unityInstallationId_ = r3;
            this.unityMegaSessionId_ = r3;
            this.externalUserIdentifier_ = "";
            this.unityBuildGuid_ = "";
            this.googleAppId_ = "";
            this.moduleInitParams_ = GeneratedMessageLite.emptyProtobufList();
            this.installSource_ = "";
        }

        static /* synthetic */ void access$10000(InitializationRequest r3, ByteString r4) {
            r3.setUnityBuildGuidBytes(r4);
        }

        static /* synthetic */ void access$10100(InitializationRequest r3, InstallReferrer r4) {
            r3.setInstallReferrer(r4);
        }

        static /* synthetic */ void access$10200(InitializationRequest r3, InstallReferrer r4) {
            r3.mergeInstallReferrer(r4);
        }

        static /* synthetic */ void access$10300(InitializationRequest r3) {
            r3.clearInstallReferrer();
        }

        static /* synthetic */ void access$10400(InitializationRequest r3, String r4) {
            r3.setGoogleAppId(r4);
        }

        static /* synthetic */ void access$10500(InitializationRequest r3) {
            r3.clearGoogleAppId();
        }

        static /* synthetic */ void access$10600(InitializationRequest r3, ByteString r4) {
            r3.setGoogleAppIdBytes(r4);
        }

        static /* synthetic */ void access$10700(InitializationRequest r3, int r4, ModuleInitParamsOuterClass.ModuleInitParams r5) {
            r3.setModuleInitParams(r4, r5);
        }

        static /* synthetic */ void access$10800(InitializationRequest r3, ModuleInitParamsOuterClass.ModuleInitParams r4) {
            r3.addModuleInitParams(r4);
        }

        static /* synthetic */ void access$10900(InitializationRequest r3, int r4, ModuleInitParamsOuterClass.ModuleInitParams r5) {
            r3.addModuleInitParams(r4, r5);
        }

        static /* synthetic */ void access$11000(InitializationRequest r3, Iterable r4) {
            r3.addAllModuleInitParams(r4);
        }

        static /* synthetic */ void access$11100(InitializationRequest r3) {
            r3.clearModuleInitParams();
        }

        static /* synthetic */ void access$11200(InitializationRequest r3, int r4) {
            r3.removeModuleInitParams(r4);
        }

        static /* synthetic */ void access$11300(InitializationRequest r3, String r4) {
            r3.setInstallSource(r4);
        }

        static /* synthetic */ void access$11400(InitializationRequest r3) {
            r3.clearInstallSource();
        }

        static /* synthetic */ void access$11500(InitializationRequest r3, ByteString r4) {
            r3.setInstallSourceBytes(r4);
        }

        static /* synthetic */ InitializationRequest access$5900() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$6000(InitializationRequest r3, ClientInfoOuterClass.ClientInfo r4) {
            r3.setClientInfo(r4);
        }

        static /* synthetic */ void access$6100(InitializationRequest r3, ClientInfoOuterClass.ClientInfo r4) {
            r3.mergeClientInfo(r4);
        }

        static /* synthetic */ void access$6200(InitializationRequest r3) {
            r3.clearClientInfo();
        }

        static /* synthetic */ void access$6300(InitializationRequest r3, ByteString r4) {
            r3.setPrivacy(r4);
        }

        static /* synthetic */ void access$6400(InitializationRequest r3) {
            r3.clearPrivacy();
        }

        static /* synthetic */ void access$6500(InitializationRequest r3, String r4) {
            r3.setIdfi(r4);
        }

        static /* synthetic */ void access$6600(InitializationRequest r3) {
            r3.clearIdfi();
        }

        static /* synthetic */ void access$6700(InitializationRequest r3, ByteString r4) {
            r3.setIdfiBytes(r4);
        }

        static /* synthetic */ void access$6800(InitializationRequest r3, ByteString r4) {
            r3.setSessionId(r4);
        }

        static /* synthetic */ void access$6900(InitializationRequest r3) {
            r3.clearSessionId();
        }

        static /* synthetic */ void access$7000(InitializationRequest r3, ByteString r4) {
            r3.setCache(r4);
        }

        static /* synthetic */ void access$7100(InitializationRequest r3) {
            r3.clearCache();
        }

        static /* synthetic */ void access$7200(InitializationRequest r3, String r4) {
            r3.setLegacyFlowUserConsent(r4);
        }

        static /* synthetic */ void access$7300(InitializationRequest r3) {
            r3.clearLegacyFlowUserConsent();
        }

        static /* synthetic */ void access$7400(InitializationRequest r3, ByteString r4) {
            r3.setLegacyFlowUserConsentBytes(r4);
        }

        static /* synthetic */ void access$7500(InitializationRequest r3, ByteString r4) {
            r3.setAuid(r4);
        }

        static /* synthetic */ void access$7600(InitializationRequest r3) {
            r3.clearAuid();
        }

        static /* synthetic */ void access$7700(InitializationRequest r3, String r4) {
            r3.setAnalyticsUserId(r4);
        }

        static /* synthetic */ void access$7800(InitializationRequest r3) {
            r3.clearAnalyticsUserId();
        }

        static /* synthetic */ void access$7900(InitializationRequest r3, ByteString r4) {
            r3.setAnalyticsUserIdBytes(r4);
        }

        static /* synthetic */ void access$8000(InitializationRequest r3, InitializationDeviceInfo r4) {
            r3.setDeviceInfo(r4);
        }

        static /* synthetic */ void access$8100(InitializationRequest r3, InitializationDeviceInfo r4) {
            r3.mergeDeviceInfo(r4);
        }

        static /* synthetic */ void access$8200(InitializationRequest r3) {
            r3.clearDeviceInfo();
        }

        static /* synthetic */ void access$8300(InitializationRequest r3, boolean r4) {
            r3.setIsFirstInit(r4);
        }

        static /* synthetic */ void access$8400(InitializationRequest r3) {
            r3.clearIsFirstInit();
        }

        static /* synthetic */ void access$8500(InitializationRequest r3, String r4) {
            r3.setAuidString(r4);
        }

        static /* synthetic */ void access$8600(InitializationRequest r3) {
            r3.clearAuidString();
        }

        static /* synthetic */ void access$8700(InitializationRequest r3, ByteString r4) {
            r3.setAuidStringBytes(r4);
        }

        static /* synthetic */ void access$8800(InitializationRequest r3, ByteString r4) {
            r3.setUadsInitBlob(r4);
        }

        static /* synthetic */ void access$8900(InitializationRequest r3) {
            r3.clearUadsInitBlob();
        }

        static /* synthetic */ void access$9000(InitializationRequest r3, ByteString r4) {
            r3.setUnityInstallationId(r4);
        }

        static /* synthetic */ void access$9100(InitializationRequest r3) {
            r3.clearUnityInstallationId();
        }

        static /* synthetic */ void access$9200(InitializationRequest r3, ByteString r4) {
            r3.setUnityMegaSessionId(r4);
        }

        static /* synthetic */ void access$9300(InitializationRequest r3) {
            r3.clearUnityMegaSessionId();
        }

        static /* synthetic */ void access$9400(InitializationRequest r3, String r4) {
            r3.setExternalUserIdentifier(r4);
        }

        static /* synthetic */ void access$9500(InitializationRequest r3) {
            r3.clearExternalUserIdentifier();
        }

        static /* synthetic */ void access$9600(InitializationRequest r3, ByteString r4) {
            r3.setExternalUserIdentifierBytes(r4);
        }

        static /* synthetic */ Map access$9700(InitializationRequest r3) {
            return r3.getMutableExtrasMap();
        }

        static /* synthetic */ void access$9800(InitializationRequest r3, String r4) {
            r3.setUnityBuildGuid(r4);
        }

        static /* synthetic */ void access$9900(InitializationRequest r3) {
            r3.clearUnityBuildGuid();
        }

        private void addAllModuleInitParams(Iterable<? extends ModuleInitParamsOuterClass.ModuleInitParams> r3) {
            ensureModuleInitParamsIsMutable();
            AbstractMessageLite.addAll(r3, this.moduleInitParams_);
        }

        private void addModuleInitParams(ModuleInitParamsOuterClass.ModuleInitParams r3) {
            r3.getClass();
            ensureModuleInitParamsIsMutable();
            this.moduleInitParams_.add(r3);
        }

        private void clearAnalyticsUserId() {
            this.bitField0_ &= -33;
            this.analyticsUserId_ = getDefaultInstance().getAnalyticsUserId();
        }

        private void clearAuid() {
            this.bitField0_ &= -17;
            this.auid_ = getDefaultInstance().getAuid();
        }

        private void clearAuidString() {
            this.bitField0_ &= -129;
            this.auidString_ = getDefaultInstance().getAuidString();
        }

        private void clearCache() {
            this.bitField0_ &= -5;
            this.cache_ = getDefaultInstance().getCache();
        }

        private void clearClientInfo() {
            this.clientInfo_ = null;
            this.bitField0_ &= -2;
        }

        private void clearDeviceInfo() {
            this.deviceInfo_ = null;
            this.bitField0_ &= -65;
        }

        private void clearExternalUserIdentifier() {
            this.bitField0_ &= -2049;
            this.externalUserIdentifier_ = getDefaultInstance().getExternalUserIdentifier();
        }

        private void clearGoogleAppId() {
            this.bitField0_ &= -16385;
            this.googleAppId_ = getDefaultInstance().getGoogleAppId();
        }

        private void clearIdfi() {
            this.idfi_ = getDefaultInstance().getIdfi();
        }

        private void clearInstallReferrer() {
            this.installReferrer_ = null;
            this.bitField0_ &= -8193;
        }

        private void clearInstallSource() {
            this.bitField0_ &= -32769;
            this.installSource_ = getDefaultInstance().getInstallSource();
        }

        private void clearIsFirstInit() {
            this.isFirstInit_ = false;
        }

        private void clearLegacyFlowUserConsent() {
            this.bitField0_ &= -9;
            this.legacyFlowUserConsent_ = getDefaultInstance().getLegacyFlowUserConsent();
        }

        private void clearModuleInitParams() {
            this.moduleInitParams_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void clearPrivacy() {
            this.bitField0_ &= -3;
            this.privacy_ = getDefaultInstance().getPrivacy();
        }

        private void clearSessionId() {
            this.sessionId_ = getDefaultInstance().getSessionId();
        }

        private void clearUadsInitBlob() {
            this.bitField0_ &= -257;
            this.uadsInitBlob_ = getDefaultInstance().getUadsInitBlob();
        }

        private void clearUnityBuildGuid() {
            this.bitField0_ &= -4097;
            this.unityBuildGuid_ = getDefaultInstance().getUnityBuildGuid();
        }

        private void clearUnityInstallationId() {
            this.bitField0_ &= -513;
            this.unityInstallationId_ = getDefaultInstance().getUnityInstallationId();
        }

        private void clearUnityMegaSessionId() {
            this.bitField0_ &= -1025;
            this.unityMegaSessionId_ = getDefaultInstance().getUnityMegaSessionId();
        }

        private void ensureModuleInitParamsIsMutable() {
            Internal.ProtobufList<ModuleInitParamsOuterClass.ModuleInitParams> r3 = this.moduleInitParams_;
            if (r3.isModifiable() == true) goto L6;
            this.moduleInitParams_ = GeneratedMessageLite.mutableCopy(r3);
            return;
        }

        public static InitializationRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private Map<String, String> getMutableExtrasMap() {
            return internalGetMutableExtras();
        }

        private MapFieldLite<String, String> internalGetExtras() {
            return this.extras_;
        }

        private MapFieldLite<String, String> internalGetMutableExtras() {
            if (this.extras_.isMutable() == true) goto L6;
            this.extras_ = this.extras_.mutableCopy();
        L6:
            return this.extras_;
        }

        private void mergeClientInfo(ClientInfoOuterClass.ClientInfo r3) {
            r3.getClass();
            ClientInfoOuterClass.ClientInfo r4 = this.clientInfo_;
            if (r4 != null) goto L5;
        L7:
            this.clientInfo_ = r3;
        L8:
            this.bitField0_ |= 1;
            return;
        L5:
            if (r4 == ClientInfoOuterClass.ClientInfo.getDefaultInstance()) goto L7;
            this.clientInfo_ = ClientInfoOuterClass.ClientInfo.newBuilder(this.clientInfo_).mergeFrom(r3).buildPartial();
            goto L8
        }

        private void mergeDeviceInfo(InitializationDeviceInfo r3) {
            r3.getClass();
            InitializationDeviceInfo r4 = this.deviceInfo_;
            if (r4 != null) goto L5;
        L7:
            this.deviceInfo_ = r3;
        L8:
            this.bitField0_ |= 64;
            return;
        L5:
            if (r4 == InitializationDeviceInfo.getDefaultInstance()) goto L7;
            this.deviceInfo_ = InitializationDeviceInfo.newBuilder(this.deviceInfo_).mergeFrom(r3).buildPartial();
            goto L8
        }

        private void mergeInstallReferrer(InstallReferrer r3) {
            r3.getClass();
            InstallReferrer r4 = this.installReferrer_;
            if (r4 != null) goto L5;
        L7:
            this.installReferrer_ = r3;
        L8:
            this.bitField0_ |= 8192;
            return;
        L5:
            if (r4 == InstallReferrer.getDefaultInstance()) goto L7;
            this.installReferrer_ = InstallReferrer.newBuilder(this.installReferrer_).mergeFrom(r3).buildPartial();
            goto L8
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static InitializationRequest parseDelimitedFrom(InputStream r3) throws IOException {
            return (InitializationRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static InitializationRequest parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (InitializationRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<InitializationRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void removeModuleInitParams(int r3) {
            ensureModuleInitParamsIsMutable();
            this.moduleInitParams_.remove(r3);
        }

        private void setAnalyticsUserId(String r3) {
            r3.getClass();
            this.bitField0_ |= 32;
            this.analyticsUserId_ = r3;
        }

        private void setAnalyticsUserIdBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.analyticsUserId_ = r3.toStringUtf8();
            this.bitField0_ |= 32;
        }

        private void setAuid(ByteString r3) {
            r3.getClass();
            this.bitField0_ |= 16;
            this.auid_ = r3;
        }

        private void setAuidString(String r3) {
            r3.getClass();
            this.bitField0_ |= 128;
            this.auidString_ = r3;
        }

        private void setAuidStringBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.auidString_ = r3.toStringUtf8();
            this.bitField0_ |= 128;
        }

        private void setCache(ByteString r3) {
            r3.getClass();
            this.bitField0_ |= 4;
            this.cache_ = r3;
        }

        private void setClientInfo(ClientInfoOuterClass.ClientInfo r3) {
            r3.getClass();
            this.clientInfo_ = r3;
            this.bitField0_ |= 1;
        }

        private void setDeviceInfo(InitializationDeviceInfo r3) {
            r3.getClass();
            this.deviceInfo_ = r3;
            this.bitField0_ |= 64;
        }

        private void setExternalUserIdentifier(String r3) {
            r3.getClass();
            this.bitField0_ |= 2048;
            this.externalUserIdentifier_ = r3;
        }

        private void setExternalUserIdentifierBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.externalUserIdentifier_ = r3.toStringUtf8();
            this.bitField0_ |= 2048;
        }

        private void setGoogleAppId(String r3) {
            r3.getClass();
            this.bitField0_ |= 16384;
            this.googleAppId_ = r3;
        }

        private void setGoogleAppIdBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.googleAppId_ = r3.toStringUtf8();
            this.bitField0_ |= 16384;
        }

        private void setIdfi(String r3) {
            r3.getClass();
            this.idfi_ = r3;
        }

        private void setIdfiBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.idfi_ = r3.toStringUtf8();
        }

        private void setInstallReferrer(InstallReferrer r3) {
            r3.getClass();
            this.installReferrer_ = r3;
            this.bitField0_ |= 8192;
        }

        private void setInstallSource(String r3) {
            r3.getClass();
            this.bitField0_ |= 32768;
            this.installSource_ = r3;
        }

        private void setInstallSourceBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.installSource_ = r3.toStringUtf8();
            this.bitField0_ |= 32768;
        }

        private void setIsFirstInit(boolean r3) {
            this.isFirstInit_ = r3;
        }

        private void setLegacyFlowUserConsent(String r3) {
            r3.getClass();
            this.bitField0_ |= 8;
            this.legacyFlowUserConsent_ = r3;
        }

        private void setLegacyFlowUserConsentBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.legacyFlowUserConsent_ = r3.toStringUtf8();
            this.bitField0_ |= 8;
        }

        private void setModuleInitParams(int r3, ModuleInitParamsOuterClass.ModuleInitParams r4) {
            r4.getClass();
            ensureModuleInitParamsIsMutable();
            this.moduleInitParams_.set(r3, r4);
        }

        private void setPrivacy(ByteString r3) {
            r3.getClass();
            this.bitField0_ |= 2;
            this.privacy_ = r3;
        }

        private void setSessionId(ByteString r3) {
            r3.getClass();
            this.sessionId_ = r3;
        }

        private void setUadsInitBlob(ByteString r3) {
            r3.getClass();
            this.bitField0_ |= 256;
            this.uadsInitBlob_ = r3;
        }

        private void setUnityBuildGuid(String r3) {
            r3.getClass();
            this.bitField0_ |= 4096;
            this.unityBuildGuid_ = r3;
        }

        private void setUnityBuildGuidBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.unityBuildGuid_ = r3.toStringUtf8();
            this.bitField0_ |= 4096;
        }

        private void setUnityInstallationId(ByteString r3) {
            r3.getClass();
            this.bitField0_ |= 512;
            this.unityInstallationId_ = r3;
        }

        private void setUnityMegaSessionId(ByteString r3) {
            r3.getClass();
            this.bitField0_ |= 1024;
            this.unityMegaSessionId_ = r3;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public boolean containsExtras(String r3) {
            r3.getClass();
            return internalGetExtras().containsKey(r3);
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r27, Object r28, Object r29) {
            AnonymousClass1 r3 = null;
            switch(AnonymousClass1.f81857a[r27.ordinal()]) {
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
            Parser<InitializationRequest> r4 = PARSER;
            if (r4 == null) goto L12;
            return r4;
        L12:
            monitor-enter(InitializationRequest.class);
            Parser r5 = PARSER;     // Catch: Throwable -> L16
            if (r5 != null) goto L18;
            r5 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r5;     // Catch: Throwable -> L16
        L18:
            monitor-exit(InitializationRequest.class);     // Catch: Throwable -> L16
            return r5;
        L16:
            th = move-exception;
            throw th;
        L25:
            Object[] r6 = {"bitField0_", "clientInfo_", "privacy_", "idfi_", "sessionId_", "cache_", "legacyFlowUserConsent_", "auid_", "analyticsUserId_", "deviceInfo_", "isFirstInit_", "auidString_", "uadsInitBlob_", "unityInstallationId_", "unityMegaSessionId_", "externalUserIdentifier_", "extras_", ExtrasDefaultEntryHolder.f81858a, "unityBuildGuid_", "installReferrer_", "googleAppId_", "moduleInitParams_", ModuleInitParamsOuterClass.ModuleInitParams.class, "installSource_"};
            return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0015\u0000\u0001\u0001\u0015\u0015\u0001\u0001\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003Ȉ\u0004\n\u0005ည\u0002\u0006ለ\u0003\u0007ည\u0004\bለ\u0005\tဉ\u0006\n\u0007\u000bለ\u0007\fည\b\rည\t\u000eည\n\u000fለ\u000b\u00102\u0011ለ\f\u0012ဉ\r\u0013ለ\u000e\u0014\u001b\u0015ለ\u000f", r6);
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r3);
        L30:
            return new InitializationRequest();
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public String getAnalyticsUserId() {
            return this.analyticsUserId_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public ByteString getAnalyticsUserIdBytes() {
            return ByteString.copyFromUtf8(this.analyticsUserId_);
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public ByteString getAuid() {
            return this.auid_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public String getAuidString() {
            return this.auidString_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public ByteString getAuidStringBytes() {
            return ByteString.copyFromUtf8(this.auidString_);
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public ByteString getCache() {
            return this.cache_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public ClientInfoOuterClass.ClientInfo getClientInfo() {
            ClientInfoOuterClass.ClientInfo r3 = this.clientInfo_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return ClientInfoOuterClass.ClientInfo.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public InitializationDeviceInfo getDeviceInfo() {
            InitializationDeviceInfo r3 = this.deviceInfo_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return InitializationDeviceInfo.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public String getExternalUserIdentifier() {
            return this.externalUserIdentifier_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public ByteString getExternalUserIdentifierBytes() {
            return ByteString.copyFromUtf8(this.externalUserIdentifier_);
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        @Deprecated
        public Map<String, String> getExtras() {
            return getExtrasMap();
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public int getExtrasCount() {
            return internalGetExtras().size();
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public Map<String, String> getExtrasMap() {
            return Collections.unmodifiableMap(internalGetExtras());
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public String getExtrasOrDefault(String r3, String r4) {
            r3.getClass();
            MapFieldLite<String, String> r5 = internalGetExtras();
            if (r5.containsKey(r3) == true) goto L5;
            return r4;
        L5:
            return r5.get(r3);
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public String getExtrasOrThrow(String r3) {
            r3.getClass();
            MapFieldLite<String, String> r4 = internalGetExtras();
            if (r4.containsKey(r3) == false) goto L7;
            return r4.get(r3);
        L7:
            throw new IllegalArgumentException();
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public String getGoogleAppId() {
            return this.googleAppId_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public ByteString getGoogleAppIdBytes() {
            return ByteString.copyFromUtf8(this.googleAppId_);
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public String getIdfi() {
            return this.idfi_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public ByteString getIdfiBytes() {
            return ByteString.copyFromUtf8(this.idfi_);
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public InstallReferrer getInstallReferrer() {
            InstallReferrer r3 = this.installReferrer_;
            if (r3 == null) goto L5;
            return r3;
        L5:
            return InstallReferrer.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public String getInstallSource() {
            return this.installSource_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public ByteString getInstallSourceBytes() {
            return ByteString.copyFromUtf8(this.installSource_);
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public boolean getIsFirstInit() {
            return this.isFirstInit_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public String getLegacyFlowUserConsent() {
            return this.legacyFlowUserConsent_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public ByteString getLegacyFlowUserConsentBytes() {
            return ByteString.copyFromUtf8(this.legacyFlowUserConsent_);
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public ModuleInitParamsOuterClass.ModuleInitParams getModuleInitParams(int r3) {
            return this.moduleInitParams_.get(r3);
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public int getModuleInitParamsCount() {
            return this.moduleInitParams_.size();
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public List<ModuleInitParamsOuterClass.ModuleInitParams> getModuleInitParamsList() {
            return this.moduleInitParams_;
        }

        public ModuleInitParamsOuterClass.ModuleInitParamsOrBuilder getModuleInitParamsOrBuilder(int r3) {
            return this.moduleInitParams_.get(r3);
        }

        public List<? extends ModuleInitParamsOuterClass.ModuleInitParamsOrBuilder> getModuleInitParamsOrBuilderList() {
            return this.moduleInitParams_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public ByteString getPrivacy() {
            return this.privacy_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public ByteString getSessionId() {
            return this.sessionId_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public ByteString getUadsInitBlob() {
            return this.uadsInitBlob_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public String getUnityBuildGuid() {
            return this.unityBuildGuid_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public ByteString getUnityBuildGuidBytes() {
            return ByteString.copyFromUtf8(this.unityBuildGuid_);
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public ByteString getUnityInstallationId() {
            return this.unityInstallationId_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public ByteString getUnityMegaSessionId() {
            return this.unityMegaSessionId_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public boolean hasAnalyticsUserId() {
            if ((this.bitField0_ & 32) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public boolean hasAuid() {
            if ((this.bitField0_ & 16) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public boolean hasAuidString() {
            if ((this.bitField0_ & 128) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public boolean hasCache() {
            if ((this.bitField0_ & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public boolean hasClientInfo() {
            if ((this.bitField0_ & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public boolean hasDeviceInfo() {
            if ((this.bitField0_ & 64) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public boolean hasExternalUserIdentifier() {
            if ((this.bitField0_ & 2048) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public boolean hasGoogleAppId() {
            if ((this.bitField0_ & 16384) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public boolean hasInstallReferrer() {
            if ((this.bitField0_ & 8192) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public boolean hasInstallSource() {
            if ((this.bitField0_ & 32768) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public boolean hasLegacyFlowUserConsent() {
            if ((this.bitField0_ & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public boolean hasPrivacy() {
            if ((this.bitField0_ & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public boolean hasUadsInitBlob() {
            if ((this.bitField0_ & 256) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public boolean hasUnityBuildGuid() {
            if ((this.bitField0_ & 4096) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public boolean hasUnityInstallationId() {
            if ((this.bitField0_ & 512) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InitializationRequestOrBuilder
        public boolean hasUnityMegaSessionId() {
            if ((this.bitField0_ & 1024) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        public static Builder newBuilder(InitializationRequest r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static InitializationRequest parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (InitializationRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InitializationRequest parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (InitializationRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InitializationRequest parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (InitializationRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        private void addModuleInitParams(int r3, ModuleInitParamsOuterClass.ModuleInitParams r4) {
            r4.getClass();
            ensureModuleInitParamsIsMutable();
            this.moduleInitParams_.add(r3, r4);
        }

        public static InitializationRequest parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (InitializationRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InitializationRequest parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (InitializationRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static InitializationRequest parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (InitializationRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InitializationRequest parseFrom(InputStream r3) throws IOException {
            return (InitializationRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static InitializationRequest parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (InitializationRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InitializationRequest parseFrom(CodedInputStream r3) throws IOException {
            return (InitializationRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static InitializationRequest parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (InitializationRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface InitializationRequestOrBuilder extends MessageLiteOrBuilder {
        boolean containsExtras(String r3);

        String getAnalyticsUserId();

        ByteString getAnalyticsUserIdBytes();

        ByteString getAuid();

        String getAuidString();

        ByteString getAuidStringBytes();

        ByteString getCache();

        ClientInfoOuterClass.ClientInfo getClientInfo();

        InitializationDeviceInfo getDeviceInfo();

        String getExternalUserIdentifier();

        ByteString getExternalUserIdentifierBytes();

        @Deprecated
        Map<String, String> getExtras();

        int getExtrasCount();

        Map<String, String> getExtrasMap();

        String getExtrasOrDefault(String r3, String r4);

        String getExtrasOrThrow(String r3);

        String getGoogleAppId();

        ByteString getGoogleAppIdBytes();

        String getIdfi();

        ByteString getIdfiBytes();

        InstallReferrer getInstallReferrer();

        String getInstallSource();

        ByteString getInstallSourceBytes();

        boolean getIsFirstInit();

        String getLegacyFlowUserConsent();

        ByteString getLegacyFlowUserConsentBytes();

        ModuleInitParamsOuterClass.ModuleInitParams getModuleInitParams(int r3);

        int getModuleInitParamsCount();

        List<ModuleInitParamsOuterClass.ModuleInitParams> getModuleInitParamsList();

        ByteString getPrivacy();

        ByteString getSessionId();

        ByteString getUadsInitBlob();

        String getUnityBuildGuid();

        ByteString getUnityBuildGuidBytes();

        ByteString getUnityInstallationId();

        ByteString getUnityMegaSessionId();

        boolean hasAnalyticsUserId();

        boolean hasAuid();

        boolean hasAuidString();

        boolean hasCache();

        boolean hasClientInfo();

        boolean hasDeviceInfo();

        boolean hasExternalUserIdentifier();

        boolean hasGoogleAppId();

        boolean hasInstallReferrer();

        boolean hasInstallSource();

        boolean hasLegacyFlowUserConsent();

        boolean hasPrivacy();

        boolean hasUadsInitBlob();

        boolean hasUnityBuildGuid();

        boolean hasUnityInstallationId();

        boolean hasUnityMegaSessionId();
    }

    public static final class InstallReferrer extends GeneratedMessageLite<InstallReferrer, Builder> implements InstallReferrerOrBuilder {
        public static final int CLICK_TIME_FIELD_NUMBER = 2;
        private static final InstallReferrer DEFAULT_INSTANCE = null;
        public static final int INSTALL_TIME_FIELD_NUMBER = 3;
        public static final int INSTANT_EXPERIENCE_LUNCH_FIELD_NUMBER = 4;
        private static volatile Parser<InstallReferrer> PARSER = null;
        public static final int URL_FIELD_NUMBER = 1;
        private long clickTime_;
        private long installTime_;
        private boolean instantExperienceLunch_;
        private String url_;

        public static final class Builder extends GeneratedMessageLite.Builder<InstallReferrer, Builder> implements InstallReferrerOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder clearClickTime() {
                copyOnWrite();
                InstallReferrer.access$5300((InstallReferrer) this.instance);
                return this;
            }

            public Builder clearInstallTime() {
                copyOnWrite();
                InstallReferrer.access$5500((InstallReferrer) this.instance);
                return this;
            }

            public Builder clearInstantExperienceLunch() {
                copyOnWrite();
                InstallReferrer.access$5700((InstallReferrer) this.instance);
                return this;
            }

            public Builder clearUrl() {
                copyOnWrite();
                InstallReferrer.access$5000((InstallReferrer) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InstallReferrerOrBuilder
            public long getClickTime() {
                return ((InstallReferrer) this.instance).getClickTime();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InstallReferrerOrBuilder
            public long getInstallTime() {
                return ((InstallReferrer) this.instance).getInstallTime();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InstallReferrerOrBuilder
            public boolean getInstantExperienceLunch() {
                return ((InstallReferrer) this.instance).getInstantExperienceLunch();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InstallReferrerOrBuilder
            public String getUrl() {
                return ((InstallReferrer) this.instance).getUrl();
            }

            @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InstallReferrerOrBuilder
            public ByteString getUrlBytes() {
                return ((InstallReferrer) this.instance).getUrlBytes();
            }

            public Builder setClickTime(long r3) {
                copyOnWrite();
                InstallReferrer.access$5200((InstallReferrer) this.instance, r3);
                return this;
            }

            public Builder setInstallTime(long r3) {
                copyOnWrite();
                InstallReferrer.access$5400((InstallReferrer) this.instance, r3);
                return this;
            }

            public Builder setInstantExperienceLunch(boolean r3) {
                copyOnWrite();
                InstallReferrer.access$5600((InstallReferrer) this.instance, r3);
                return this;
            }

            public Builder setUrl(String r3) {
                copyOnWrite();
                InstallReferrer.access$4900((InstallReferrer) this.instance, r3);
                return this;
            }

            public Builder setUrlBytes(ByteString r3) {
                copyOnWrite();
                InstallReferrer.access$5100((InstallReferrer) this.instance, r3);
                return this;
            }

            private Builder() {
                super(InstallReferrer.access$4800());
            }
        }

        static {
            InstallReferrer r3 = new InstallReferrer();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(InstallReferrer.class, r3);
        }

        private InstallReferrer() {
            this.url_ = "";
        }

        static /* synthetic */ InstallReferrer access$4800() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$4900(InstallReferrer r3, String r4) {
            r3.setUrl(r4);
        }

        static /* synthetic */ void access$5000(InstallReferrer r3) {
            r3.clearUrl();
        }

        static /* synthetic */ void access$5100(InstallReferrer r3, ByteString r4) {
            r3.setUrlBytes(r4);
        }

        static /* synthetic */ void access$5200(InstallReferrer r3, long r4) {
            r3.setClickTime(r4);
        }

        static /* synthetic */ void access$5300(InstallReferrer r3) {
            r3.clearClickTime();
        }

        static /* synthetic */ void access$5400(InstallReferrer r3, long r4) {
            r3.setInstallTime(r4);
        }

        static /* synthetic */ void access$5500(InstallReferrer r3) {
            r3.clearInstallTime();
        }

        static /* synthetic */ void access$5600(InstallReferrer r3, boolean r4) {
            r3.setInstantExperienceLunch(r4);
        }

        static /* synthetic */ void access$5700(InstallReferrer r3) {
            r3.clearInstantExperienceLunch();
        }

        private void clearClickTime() {
            this.clickTime_ = 0;
        }

        private void clearInstallTime() {
            this.installTime_ = 0;
        }

        private void clearInstantExperienceLunch() {
            this.instantExperienceLunch_ = false;
        }

        private void clearUrl() {
            this.url_ = getDefaultInstance().getUrl();
        }

        public static InstallReferrer getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static InstallReferrer parseDelimitedFrom(InputStream r3) throws IOException {
            return (InstallReferrer) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static InstallReferrer parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (InstallReferrer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<InstallReferrer> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setClickTime(long r3) {
            this.clickTime_ = r3;
        }

        private void setInstallTime(long r3) {
            this.installTime_ = r3;
        }

        private void setInstantExperienceLunch(boolean r3) {
            this.instantExperienceLunch_ = r3;
        }

        private void setUrl(String r3) {
            r3.getClass();
            this.url_ = r3;
        }

        private void setUrlBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.url_ = r3.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r3, Object r4, Object r5) {
            AnonymousClass1 r6 = null;
            switch(AnonymousClass1.f81857a[r3.ordinal()]) {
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
            Parser<InstallReferrer> r7 = PARSER;
            if (r7 == null) goto L12;
            return r7;
        L12:
            monitor-enter(InstallReferrer.class);
            Parser r8 = PARSER;     // Catch: Throwable -> L16
            if (r8 != null) goto L18;
            r8 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r8;     // Catch: Throwable -> L16
        L18:
            monitor-exit(InstallReferrer.class);     // Catch: Throwable -> L16
            return r8;
        L16:
            th = move-exception;
            throw th;
        L25:
            InstallReferrer r9 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r9, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\u0002\u0003\u0002\u0004\u0007", new Object[]{"url_", "clickTime_", "installTime_", "instantExperienceLunch_"});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r6);
        L30:
            return new InstallReferrer();
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InstallReferrerOrBuilder
        public long getClickTime() {
            return this.clickTime_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InstallReferrerOrBuilder
        public long getInstallTime() {
            return this.installTime_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InstallReferrerOrBuilder
        public boolean getInstantExperienceLunch() {
            return this.instantExperienceLunch_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InstallReferrerOrBuilder
        public String getUrl() {
            return this.url_;
        }

        @Override // gatewayprotocol.v1.InitializationRequestOuterClass.InstallReferrerOrBuilder
        public ByteString getUrlBytes() {
            return ByteString.copyFromUtf8(this.url_);
        }

        public static Builder newBuilder(InstallReferrer r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static InstallReferrer parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (InstallReferrer) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InstallReferrer parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (InstallReferrer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InstallReferrer parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (InstallReferrer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static InstallReferrer parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (InstallReferrer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InstallReferrer parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (InstallReferrer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static InstallReferrer parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (InstallReferrer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InstallReferrer parseFrom(InputStream r3) throws IOException {
            return (InstallReferrer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static InstallReferrer parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (InstallReferrer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static InstallReferrer parseFrom(CodedInputStream r3) throws IOException {
            return (InstallReferrer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static InstallReferrer parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (InstallReferrer) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface InstallReferrerOrBuilder extends MessageLiteOrBuilder {
        long getClickTime();

        long getInstallTime();

        boolean getInstantExperienceLunch();

        String getUrl();

        ByteString getUrlBytes();
    }

    static {
    }

    private InitializationRequestOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite r3) {
    }
}
