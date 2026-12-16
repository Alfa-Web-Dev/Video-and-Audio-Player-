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
public final class StaticDeviceInfoOuterClass {

    /* JADX INFO: renamed from: gatewayprotocol.v1.StaticDeviceInfoOuterClass$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f81886a = null;

        static {
            int[] r3 = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f81886a = r3;
            r3[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            f81886a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            f81886a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            f81886a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            f81886a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            f81886a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            f81886a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public static final class StaticDeviceInfo extends GeneratedMessageLite<StaticDeviceInfo, Builder> implements StaticDeviceInfoOrBuilder {
        public static final int ANDROID_FIELD_NUMBER = 19;
        public static final int APP_DEBUGGABLE_FIELD_NUMBER = 3;
        public static final int BUNDLE_ID_FIELD_NUMBER = 1;
        public static final int BUNDLE_VERSION_FIELD_NUMBER = 2;
        public static final int CPU_COUNT_FIELD_NUMBER = 17;
        public static final int CPU_MODEL_FIELD_NUMBER = 16;
        private static final StaticDeviceInfo DEFAULT_INSTANCE = null;
        public static final int DEVICE_MAKE_FIELD_NUMBER = 6;
        public static final int DEVICE_MODEL_FIELD_NUMBER = 7;
        public static final int GPU_MODEL_FIELD_NUMBER = 18;
        public static final int IOS_FIELD_NUMBER = 20;
        public static final int KEYBOARD_LANGUAGES_FIELD_NUMBER = 22;
        public static final int MADE_WITH_UNITY_FIELD_NUMBER = 21;
        public static final int OS_VERSION_FIELD_NUMBER = 5;
        private static volatile Parser<StaticDeviceInfo> PARSER = null;
        public static final int ROOTED_FIELD_NUMBER = 4;
        public static final int SCREEN_DENSITY_FIELD_NUMBER = 9;
        public static final int SCREEN_HEIGHT_FIELD_NUMBER = 11;
        public static final int SCREEN_SIZE_FIELD_NUMBER = 12;
        public static final int SCREEN_WIDTH_FIELD_NUMBER = 10;
        public static final int STORES_FIELD_NUMBER = 13;
        public static final int TOTAL_DISK_SPACE_BYTES_FIELD_NUMBER = 23;
        public static final int TOTAL_DISK_SPACE_FIELD_NUMBER = 14;
        public static final int TOTAL_RAM_MEMORY_FIELD_NUMBER = 15;
        public static final int WEBVIEW_UA_FIELD_NUMBER = 8;
        public static final int WEB_FIELD_NUMBER = 24;
        private boolean appDebuggable_;
        private int bitField0_;
        private String bundleId_;
        private String bundleVersion_;
        private long cpuCount_;
        private String cpuModel_;
        private String deviceMake_;
        private String deviceModel_;
        private String gpuModel_;
        private Internal.ProtobufList<String> keyboardLanguages_;
        private boolean madeWithUnity_;
        private String osVersion_;
        private int platformSpecificCase_;
        private Object platformSpecific_;
        private boolean rooted_;
        private int screenDensity_;
        private int screenHeight_;
        private int screenSize_;
        private int screenWidth_;
        private Internal.ProtobufList<String> stores_;
        private long totalDiskSpaceBytes_;
        private long totalDiskSpace_;
        private long totalRamMemory_;
        private String webviewUa_;

        public static final class Android extends GeneratedMessageLite<Android, Builder> implements AndroidOrBuilder {
            public static final int ANDROID_FINGERPRINT_FIELD_NUMBER = 3;
            public static final int API_LEVEL_FIELD_NUMBER = 1;
            public static final int APK_DEVELOPER_SIGNING_CERTIFICATE_HASH_FIELD_NUMBER = 5;
            public static final int APP_INSTALLER_FIELD_NUMBER = 4;
            public static final int BUILD_BOARD_FIELD_NUMBER = 6;
            public static final int BUILD_BOOTLOADER_FIELD_NUMBER = 13;
            public static final int BUILD_BRAND_FIELD_NUMBER = 7;
            public static final int BUILD_DEVICE_FIELD_NUMBER = 8;
            public static final int BUILD_DISPLAY_FIELD_NUMBER = 9;
            public static final int BUILD_FINGERPRINT_FIELD_NUMBER = 10;
            public static final int BUILD_HARDWARE_FIELD_NUMBER = 11;
            public static final int BUILD_HOST_FIELD_NUMBER = 12;
            public static final int BUILD_ID_FIELD_NUMBER = 15;
            public static final int BUILD_PRODUCT_FIELD_NUMBER = 14;
            private static final Android DEFAULT_INSTANCE = null;
            public static final int DISPLAY_SCREEN_DENSITY_FIELD_NUMBER = 20;
            public static final int EXTENSION_VERSION_FIELD_NUMBER = 16;
            public static final int JVM_MAX_MEMORY_FIELD_NUMBER = 21;
            private static volatile Parser<Android> PARSER = null;
            public static final int PHONE_TYPE_FIELD_NUMBER = 17;
            public static final int SIM_OPERATOR_FIELD_NUMBER = 18;
            public static final int TOTAL_DISK_SPACE_INTERNAL_FIELD_NUMBER = 19;
            public static final int VERSION_CODE_FIELD_NUMBER = 2;
            private String androidFingerprint_;
            private int apiLevel_;
            private String apkDeveloperSigningCertificateHash_;
            private String appInstaller_;
            private int bitField0_;
            private String buildBoard_;
            private String buildBootloader_;
            private String buildBrand_;
            private String buildDevice_;
            private String buildDisplay_;
            private String buildFingerprint_;
            private String buildHardware_;
            private String buildHost_;
            private String buildId_;
            private String buildProduct_;
            private int displayScreenDensity_;
            private int extensionVersion_;
            private long jvmMaxMemory_;
            private int phoneType_;
            private String simOperator_;
            private long totalDiskSpaceInternal_;
            private int versionCode_;

            public static final class Builder extends GeneratedMessageLite.Builder<Android, Builder> implements AndroidOrBuilder {
                /* synthetic */ Builder(AnonymousClass1 r3) {
                    this();
                }

                public Builder clearAndroidFingerprint() {
                    copyOnWrite();
                    Android.access$600((Android) this.instance);
                    return this;
                }

                public Builder clearApiLevel() {
                    copyOnWrite();
                    Android.access$200((Android) this.instance);
                    return this;
                }

                public Builder clearApkDeveloperSigningCertificateHash() {
                    copyOnWrite();
                    Android.access$1200((Android) this.instance);
                    return this;
                }

                public Builder clearAppInstaller() {
                    copyOnWrite();
                    Android.access$900((Android) this.instance);
                    return this;
                }

                public Builder clearBuildBoard() {
                    copyOnWrite();
                    Android.access$1500((Android) this.instance);
                    return this;
                }

                public Builder clearBuildBootloader() {
                    copyOnWrite();
                    Android.access$3600((Android) this.instance);
                    return this;
                }

                public Builder clearBuildBrand() {
                    copyOnWrite();
                    Android.access$1800((Android) this.instance);
                    return this;
                }

                public Builder clearBuildDevice() {
                    copyOnWrite();
                    Android.access$2100((Android) this.instance);
                    return this;
                }

                public Builder clearBuildDisplay() {
                    copyOnWrite();
                    Android.access$2400((Android) this.instance);
                    return this;
                }

                public Builder clearBuildFingerprint() {
                    copyOnWrite();
                    Android.access$2700((Android) this.instance);
                    return this;
                }

                public Builder clearBuildHardware() {
                    copyOnWrite();
                    Android.access$3000((Android) this.instance);
                    return this;
                }

                public Builder clearBuildHost() {
                    copyOnWrite();
                    Android.access$3300((Android) this.instance);
                    return this;
                }

                public Builder clearBuildId() {
                    copyOnWrite();
                    Android.access$4200((Android) this.instance);
                    return this;
                }

                public Builder clearBuildProduct() {
                    copyOnWrite();
                    Android.access$3900((Android) this.instance);
                    return this;
                }

                public Builder clearDisplayScreenDensity() {
                    copyOnWrite();
                    Android.access$5400((Android) this.instance);
                    return this;
                }

                public Builder clearExtensionVersion() {
                    copyOnWrite();
                    Android.access$4500((Android) this.instance);
                    return this;
                }

                public Builder clearJvmMaxMemory() {
                    copyOnWrite();
                    Android.access$5600((Android) this.instance);
                    return this;
                }

                public Builder clearPhoneType() {
                    copyOnWrite();
                    Android.access$4700((Android) this.instance);
                    return this;
                }

                public Builder clearSimOperator() {
                    copyOnWrite();
                    Android.access$4900((Android) this.instance);
                    return this;
                }

                public Builder clearTotalDiskSpaceInternal() {
                    copyOnWrite();
                    Android.access$5200((Android) this.instance);
                    return this;
                }

                public Builder clearVersionCode() {
                    copyOnWrite();
                    Android.access$400((Android) this.instance);
                    return this;
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public String getAndroidFingerprint() {
                    return ((Android) this.instance).getAndroidFingerprint();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public ByteString getAndroidFingerprintBytes() {
                    return ((Android) this.instance).getAndroidFingerprintBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public int getApiLevel() {
                    return ((Android) this.instance).getApiLevel();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public String getApkDeveloperSigningCertificateHash() {
                    return ((Android) this.instance).getApkDeveloperSigningCertificateHash();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public ByteString getApkDeveloperSigningCertificateHashBytes() {
                    return ((Android) this.instance).getApkDeveloperSigningCertificateHashBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public String getAppInstaller() {
                    return ((Android) this.instance).getAppInstaller();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public ByteString getAppInstallerBytes() {
                    return ((Android) this.instance).getAppInstallerBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public String getBuildBoard() {
                    return ((Android) this.instance).getBuildBoard();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public ByteString getBuildBoardBytes() {
                    return ((Android) this.instance).getBuildBoardBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public String getBuildBootloader() {
                    return ((Android) this.instance).getBuildBootloader();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public ByteString getBuildBootloaderBytes() {
                    return ((Android) this.instance).getBuildBootloaderBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public String getBuildBrand() {
                    return ((Android) this.instance).getBuildBrand();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public ByteString getBuildBrandBytes() {
                    return ((Android) this.instance).getBuildBrandBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public String getBuildDevice() {
                    return ((Android) this.instance).getBuildDevice();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public ByteString getBuildDeviceBytes() {
                    return ((Android) this.instance).getBuildDeviceBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public String getBuildDisplay() {
                    return ((Android) this.instance).getBuildDisplay();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public ByteString getBuildDisplayBytes() {
                    return ((Android) this.instance).getBuildDisplayBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public String getBuildFingerprint() {
                    return ((Android) this.instance).getBuildFingerprint();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public ByteString getBuildFingerprintBytes() {
                    return ((Android) this.instance).getBuildFingerprintBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public String getBuildHardware() {
                    return ((Android) this.instance).getBuildHardware();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public ByteString getBuildHardwareBytes() {
                    return ((Android) this.instance).getBuildHardwareBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public String getBuildHost() {
                    return ((Android) this.instance).getBuildHost();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public ByteString getBuildHostBytes() {
                    return ((Android) this.instance).getBuildHostBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public String getBuildId() {
                    return ((Android) this.instance).getBuildId();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public ByteString getBuildIdBytes() {
                    return ((Android) this.instance).getBuildIdBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public String getBuildProduct() {
                    return ((Android) this.instance).getBuildProduct();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public ByteString getBuildProductBytes() {
                    return ((Android) this.instance).getBuildProductBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public int getDisplayScreenDensity() {
                    return ((Android) this.instance).getDisplayScreenDensity();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public int getExtensionVersion() {
                    return ((Android) this.instance).getExtensionVersion();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public long getJvmMaxMemory() {
                    return ((Android) this.instance).getJvmMaxMemory();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public int getPhoneType() {
                    return ((Android) this.instance).getPhoneType();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public String getSimOperator() {
                    return ((Android) this.instance).getSimOperator();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public ByteString getSimOperatorBytes() {
                    return ((Android) this.instance).getSimOperatorBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public long getTotalDiskSpaceInternal() {
                    return ((Android) this.instance).getTotalDiskSpaceInternal();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public int getVersionCode() {
                    return ((Android) this.instance).getVersionCode();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public boolean hasAndroidFingerprint() {
                    return ((Android) this.instance).hasAndroidFingerprint();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public boolean hasApiLevel() {
                    return ((Android) this.instance).hasApiLevel();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public boolean hasApkDeveloperSigningCertificateHash() {
                    return ((Android) this.instance).hasApkDeveloperSigningCertificateHash();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public boolean hasAppInstaller() {
                    return ((Android) this.instance).hasAppInstaller();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public boolean hasBuildBoard() {
                    return ((Android) this.instance).hasBuildBoard();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public boolean hasBuildBootloader() {
                    return ((Android) this.instance).hasBuildBootloader();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public boolean hasBuildBrand() {
                    return ((Android) this.instance).hasBuildBrand();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public boolean hasBuildDevice() {
                    return ((Android) this.instance).hasBuildDevice();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public boolean hasBuildDisplay() {
                    return ((Android) this.instance).hasBuildDisplay();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public boolean hasBuildFingerprint() {
                    return ((Android) this.instance).hasBuildFingerprint();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public boolean hasBuildHardware() {
                    return ((Android) this.instance).hasBuildHardware();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public boolean hasBuildHost() {
                    return ((Android) this.instance).hasBuildHost();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public boolean hasBuildId() {
                    return ((Android) this.instance).hasBuildId();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public boolean hasBuildProduct() {
                    return ((Android) this.instance).hasBuildProduct();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public boolean hasDisplayScreenDensity() {
                    return ((Android) this.instance).hasDisplayScreenDensity();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public boolean hasExtensionVersion() {
                    return ((Android) this.instance).hasExtensionVersion();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public boolean hasJvmMaxMemory() {
                    return ((Android) this.instance).hasJvmMaxMemory();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public boolean hasPhoneType() {
                    return ((Android) this.instance).hasPhoneType();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public boolean hasSimOperator() {
                    return ((Android) this.instance).hasSimOperator();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public boolean hasTotalDiskSpaceInternal() {
                    return ((Android) this.instance).hasTotalDiskSpaceInternal();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
                public boolean hasVersionCode() {
                    return ((Android) this.instance).hasVersionCode();
                }

                public Builder setAndroidFingerprint(String r3) {
                    copyOnWrite();
                    Android.access$500((Android) this.instance, r3);
                    return this;
                }

                public Builder setAndroidFingerprintBytes(ByteString r3) {
                    copyOnWrite();
                    Android.access$700((Android) this.instance, r3);
                    return this;
                }

                public Builder setApiLevel(int r3) {
                    copyOnWrite();
                    Android.access$100((Android) this.instance, r3);
                    return this;
                }

                public Builder setApkDeveloperSigningCertificateHash(String r3) {
                    copyOnWrite();
                    Android.access$1100((Android) this.instance, r3);
                    return this;
                }

                public Builder setApkDeveloperSigningCertificateHashBytes(ByteString r3) {
                    copyOnWrite();
                    Android.access$1300((Android) this.instance, r3);
                    return this;
                }

                public Builder setAppInstaller(String r3) {
                    copyOnWrite();
                    Android.access$800((Android) this.instance, r3);
                    return this;
                }

                public Builder setAppInstallerBytes(ByteString r3) {
                    copyOnWrite();
                    Android.access$1000((Android) this.instance, r3);
                    return this;
                }

                public Builder setBuildBoard(String r3) {
                    copyOnWrite();
                    Android.access$1400((Android) this.instance, r3);
                    return this;
                }

                public Builder setBuildBoardBytes(ByteString r3) {
                    copyOnWrite();
                    Android.access$1600((Android) this.instance, r3);
                    return this;
                }

                public Builder setBuildBootloader(String r3) {
                    copyOnWrite();
                    Android.access$3500((Android) this.instance, r3);
                    return this;
                }

                public Builder setBuildBootloaderBytes(ByteString r3) {
                    copyOnWrite();
                    Android.access$3700((Android) this.instance, r3);
                    return this;
                }

                public Builder setBuildBrand(String r3) {
                    copyOnWrite();
                    Android.access$1700((Android) this.instance, r3);
                    return this;
                }

                public Builder setBuildBrandBytes(ByteString r3) {
                    copyOnWrite();
                    Android.access$1900((Android) this.instance, r3);
                    return this;
                }

                public Builder setBuildDevice(String r3) {
                    copyOnWrite();
                    Android.access$2000((Android) this.instance, r3);
                    return this;
                }

                public Builder setBuildDeviceBytes(ByteString r3) {
                    copyOnWrite();
                    Android.access$2200((Android) this.instance, r3);
                    return this;
                }

                public Builder setBuildDisplay(String r3) {
                    copyOnWrite();
                    Android.access$2300((Android) this.instance, r3);
                    return this;
                }

                public Builder setBuildDisplayBytes(ByteString r3) {
                    copyOnWrite();
                    Android.access$2500((Android) this.instance, r3);
                    return this;
                }

                public Builder setBuildFingerprint(String r3) {
                    copyOnWrite();
                    Android.access$2600((Android) this.instance, r3);
                    return this;
                }

                public Builder setBuildFingerprintBytes(ByteString r3) {
                    copyOnWrite();
                    Android.access$2800((Android) this.instance, r3);
                    return this;
                }

                public Builder setBuildHardware(String r3) {
                    copyOnWrite();
                    Android.access$2900((Android) this.instance, r3);
                    return this;
                }

                public Builder setBuildHardwareBytes(ByteString r3) {
                    copyOnWrite();
                    Android.access$3100((Android) this.instance, r3);
                    return this;
                }

                public Builder setBuildHost(String r3) {
                    copyOnWrite();
                    Android.access$3200((Android) this.instance, r3);
                    return this;
                }

                public Builder setBuildHostBytes(ByteString r3) {
                    copyOnWrite();
                    Android.access$3400((Android) this.instance, r3);
                    return this;
                }

                public Builder setBuildId(String r3) {
                    copyOnWrite();
                    Android.access$4100((Android) this.instance, r3);
                    return this;
                }

                public Builder setBuildIdBytes(ByteString r3) {
                    copyOnWrite();
                    Android.access$4300((Android) this.instance, r3);
                    return this;
                }

                public Builder setBuildProduct(String r3) {
                    copyOnWrite();
                    Android.access$3800((Android) this.instance, r3);
                    return this;
                }

                public Builder setBuildProductBytes(ByteString r3) {
                    copyOnWrite();
                    Android.access$4000((Android) this.instance, r3);
                    return this;
                }

                public Builder setDisplayScreenDensity(int r3) {
                    copyOnWrite();
                    Android.access$5300((Android) this.instance, r3);
                    return this;
                }

                public Builder setExtensionVersion(int r3) {
                    copyOnWrite();
                    Android.access$4400((Android) this.instance, r3);
                    return this;
                }

                public Builder setJvmMaxMemory(long r3) {
                    copyOnWrite();
                    Android.access$5500((Android) this.instance, r3);
                    return this;
                }

                public Builder setPhoneType(int r3) {
                    copyOnWrite();
                    Android.access$4600((Android) this.instance, r3);
                    return this;
                }

                public Builder setSimOperator(String r3) {
                    copyOnWrite();
                    Android.access$4800((Android) this.instance, r3);
                    return this;
                }

                public Builder setSimOperatorBytes(ByteString r3) {
                    copyOnWrite();
                    Android.access$5000((Android) this.instance, r3);
                    return this;
                }

                public Builder setTotalDiskSpaceInternal(long r3) {
                    copyOnWrite();
                    Android.access$5100((Android) this.instance, r3);
                    return this;
                }

                public Builder setVersionCode(int r3) {
                    copyOnWrite();
                    Android.access$300((Android) this.instance, r3);
                    return this;
                }

                private Builder() {
                    super(Android.access$000());
                }
            }

            static {
                Android r3 = new Android();
                DEFAULT_INSTANCE = r3;
                GeneratedMessageLite.registerDefaultInstance(Android.class, r3);
            }

            private Android() {
                this.androidFingerprint_ = "";
                this.appInstaller_ = "";
                this.apkDeveloperSigningCertificateHash_ = "";
                this.buildBoard_ = "";
                this.buildBrand_ = "";
                this.buildDevice_ = "";
                this.buildDisplay_ = "";
                this.buildFingerprint_ = "";
                this.buildHardware_ = "";
                this.buildHost_ = "";
                this.buildBootloader_ = "";
                this.buildProduct_ = "";
                this.buildId_ = "";
                this.simOperator_ = "";
            }

            static /* synthetic */ Android access$000() {
                return DEFAULT_INSTANCE;
            }

            static /* synthetic */ void access$100(Android r3, int r4) {
                r3.setApiLevel(r4);
            }

            static /* synthetic */ void access$1000(Android r3, ByteString r4) {
                r3.setAppInstallerBytes(r4);
            }

            static /* synthetic */ void access$1100(Android r3, String r4) {
                r3.setApkDeveloperSigningCertificateHash(r4);
            }

            static /* synthetic */ void access$1200(Android r3) {
                r3.clearApkDeveloperSigningCertificateHash();
            }

            static /* synthetic */ void access$1300(Android r3, ByteString r4) {
                r3.setApkDeveloperSigningCertificateHashBytes(r4);
            }

            static /* synthetic */ void access$1400(Android r3, String r4) {
                r3.setBuildBoard(r4);
            }

            static /* synthetic */ void access$1500(Android r3) {
                r3.clearBuildBoard();
            }

            static /* synthetic */ void access$1600(Android r3, ByteString r4) {
                r3.setBuildBoardBytes(r4);
            }

            static /* synthetic */ void access$1700(Android r3, String r4) {
                r3.setBuildBrand(r4);
            }

            static /* synthetic */ void access$1800(Android r3) {
                r3.clearBuildBrand();
            }

            static /* synthetic */ void access$1900(Android r3, ByteString r4) {
                r3.setBuildBrandBytes(r4);
            }

            static /* synthetic */ void access$200(Android r3) {
                r3.clearApiLevel();
            }

            static /* synthetic */ void access$2000(Android r3, String r4) {
                r3.setBuildDevice(r4);
            }

            static /* synthetic */ void access$2100(Android r3) {
                r3.clearBuildDevice();
            }

            static /* synthetic */ void access$2200(Android r3, ByteString r4) {
                r3.setBuildDeviceBytes(r4);
            }

            static /* synthetic */ void access$2300(Android r3, String r4) {
                r3.setBuildDisplay(r4);
            }

            static /* synthetic */ void access$2400(Android r3) {
                r3.clearBuildDisplay();
            }

            static /* synthetic */ void access$2500(Android r3, ByteString r4) {
                r3.setBuildDisplayBytes(r4);
            }

            static /* synthetic */ void access$2600(Android r3, String r4) {
                r3.setBuildFingerprint(r4);
            }

            static /* synthetic */ void access$2700(Android r3) {
                r3.clearBuildFingerprint();
            }

            static /* synthetic */ void access$2800(Android r3, ByteString r4) {
                r3.setBuildFingerprintBytes(r4);
            }

            static /* synthetic */ void access$2900(Android r3, String r4) {
                r3.setBuildHardware(r4);
            }

            static /* synthetic */ void access$300(Android r3, int r4) {
                r3.setVersionCode(r4);
            }

            static /* synthetic */ void access$3000(Android r3) {
                r3.clearBuildHardware();
            }

            static /* synthetic */ void access$3100(Android r3, ByteString r4) {
                r3.setBuildHardwareBytes(r4);
            }

            static /* synthetic */ void access$3200(Android r3, String r4) {
                r3.setBuildHost(r4);
            }

            static /* synthetic */ void access$3300(Android r3) {
                r3.clearBuildHost();
            }

            static /* synthetic */ void access$3400(Android r3, ByteString r4) {
                r3.setBuildHostBytes(r4);
            }

            static /* synthetic */ void access$3500(Android r3, String r4) {
                r3.setBuildBootloader(r4);
            }

            static /* synthetic */ void access$3600(Android r3) {
                r3.clearBuildBootloader();
            }

            static /* synthetic */ void access$3700(Android r3, ByteString r4) {
                r3.setBuildBootloaderBytes(r4);
            }

            static /* synthetic */ void access$3800(Android r3, String r4) {
                r3.setBuildProduct(r4);
            }

            static /* synthetic */ void access$3900(Android r3) {
                r3.clearBuildProduct();
            }

            static /* synthetic */ void access$400(Android r3) {
                r3.clearVersionCode();
            }

            static /* synthetic */ void access$4000(Android r3, ByteString r4) {
                r3.setBuildProductBytes(r4);
            }

            static /* synthetic */ void access$4100(Android r3, String r4) {
                r3.setBuildId(r4);
            }

            static /* synthetic */ void access$4200(Android r3) {
                r3.clearBuildId();
            }

            static /* synthetic */ void access$4300(Android r3, ByteString r4) {
                r3.setBuildIdBytes(r4);
            }

            static /* synthetic */ void access$4400(Android r3, int r4) {
                r3.setExtensionVersion(r4);
            }

            static /* synthetic */ void access$4500(Android r3) {
                r3.clearExtensionVersion();
            }

            static /* synthetic */ void access$4600(Android r3, int r4) {
                r3.setPhoneType(r4);
            }

            static /* synthetic */ void access$4700(Android r3) {
                r3.clearPhoneType();
            }

            static /* synthetic */ void access$4800(Android r3, String r4) {
                r3.setSimOperator(r4);
            }

            static /* synthetic */ void access$4900(Android r3) {
                r3.clearSimOperator();
            }

            static /* synthetic */ void access$500(Android r3, String r4) {
                r3.setAndroidFingerprint(r4);
            }

            static /* synthetic */ void access$5000(Android r3, ByteString r4) {
                r3.setSimOperatorBytes(r4);
            }

            static /* synthetic */ void access$5100(Android r3, long r4) {
                r3.setTotalDiskSpaceInternal(r4);
            }

            static /* synthetic */ void access$5200(Android r3) {
                r3.clearTotalDiskSpaceInternal();
            }

            static /* synthetic */ void access$5300(Android r3, int r4) {
                r3.setDisplayScreenDensity(r4);
            }

            static /* synthetic */ void access$5400(Android r3) {
                r3.clearDisplayScreenDensity();
            }

            static /* synthetic */ void access$5500(Android r3, long r4) {
                r3.setJvmMaxMemory(r4);
            }

            static /* synthetic */ void access$5600(Android r3) {
                r3.clearJvmMaxMemory();
            }

            static /* synthetic */ void access$600(Android r3) {
                r3.clearAndroidFingerprint();
            }

            static /* synthetic */ void access$700(Android r3, ByteString r4) {
                r3.setAndroidFingerprintBytes(r4);
            }

            static /* synthetic */ void access$800(Android r3, String r4) {
                r3.setAppInstaller(r4);
            }

            static /* synthetic */ void access$900(Android r3) {
                r3.clearAppInstaller();
            }

            private void clearAndroidFingerprint() {
                this.bitField0_ &= -5;
                this.androidFingerprint_ = getDefaultInstance().getAndroidFingerprint();
            }

            private void clearApiLevel() {
                this.bitField0_ &= -2;
                this.apiLevel_ = 0;
            }

            private void clearApkDeveloperSigningCertificateHash() {
                this.bitField0_ &= -17;
                this.apkDeveloperSigningCertificateHash_ = getDefaultInstance().getApkDeveloperSigningCertificateHash();
            }

            private void clearAppInstaller() {
                this.bitField0_ &= -9;
                this.appInstaller_ = getDefaultInstance().getAppInstaller();
            }

            private void clearBuildBoard() {
                this.bitField0_ &= -33;
                this.buildBoard_ = getDefaultInstance().getBuildBoard();
            }

            private void clearBuildBootloader() {
                this.bitField0_ &= -4097;
                this.buildBootloader_ = getDefaultInstance().getBuildBootloader();
            }

            private void clearBuildBrand() {
                this.bitField0_ &= -65;
                this.buildBrand_ = getDefaultInstance().getBuildBrand();
            }

            private void clearBuildDevice() {
                this.bitField0_ &= -129;
                this.buildDevice_ = getDefaultInstance().getBuildDevice();
            }

            private void clearBuildDisplay() {
                this.bitField0_ &= -257;
                this.buildDisplay_ = getDefaultInstance().getBuildDisplay();
            }

            private void clearBuildFingerprint() {
                this.bitField0_ &= -513;
                this.buildFingerprint_ = getDefaultInstance().getBuildFingerprint();
            }

            private void clearBuildHardware() {
                this.bitField0_ &= -1025;
                this.buildHardware_ = getDefaultInstance().getBuildHardware();
            }

            private void clearBuildHost() {
                this.bitField0_ &= -2049;
                this.buildHost_ = getDefaultInstance().getBuildHost();
            }

            private void clearBuildId() {
                this.bitField0_ &= -16385;
                this.buildId_ = getDefaultInstance().getBuildId();
            }

            private void clearBuildProduct() {
                this.bitField0_ &= -8193;
                this.buildProduct_ = getDefaultInstance().getBuildProduct();
            }

            private void clearDisplayScreenDensity() {
                this.bitField0_ &= -524289;
                this.displayScreenDensity_ = 0;
            }

            private void clearExtensionVersion() {
                this.bitField0_ &= -32769;
                this.extensionVersion_ = 0;
            }

            private void clearJvmMaxMemory() {
                this.bitField0_ &= -1048577;
                this.jvmMaxMemory_ = 0;
            }

            private void clearPhoneType() {
                this.bitField0_ &= -65537;
                this.phoneType_ = 0;
            }

            private void clearSimOperator() {
                this.bitField0_ &= -131073;
                this.simOperator_ = getDefaultInstance().getSimOperator();
            }

            private void clearTotalDiskSpaceInternal() {
                this.bitField0_ &= -262145;
                this.totalDiskSpaceInternal_ = 0;
            }

            private void clearVersionCode() {
                this.bitField0_ &= -3;
                this.versionCode_ = 0;
            }

            public static Android getDefaultInstance() {
                return DEFAULT_INSTANCE;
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

            private void setAndroidFingerprint(String r3) {
                r3.getClass();
                this.bitField0_ |= 4;
                this.androidFingerprint_ = r3;
            }

            private void setAndroidFingerprintBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.androidFingerprint_ = r3.toStringUtf8();
                this.bitField0_ |= 4;
            }

            private void setApiLevel(int r3) {
                this.bitField0_ |= 1;
                this.apiLevel_ = r3;
            }

            private void setApkDeveloperSigningCertificateHash(String r3) {
                r3.getClass();
                this.bitField0_ |= 16;
                this.apkDeveloperSigningCertificateHash_ = r3;
            }

            private void setApkDeveloperSigningCertificateHashBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.apkDeveloperSigningCertificateHash_ = r3.toStringUtf8();
                this.bitField0_ |= 16;
            }

            private void setAppInstaller(String r3) {
                r3.getClass();
                this.bitField0_ |= 8;
                this.appInstaller_ = r3;
            }

            private void setAppInstallerBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.appInstaller_ = r3.toStringUtf8();
                this.bitField0_ |= 8;
            }

            private void setBuildBoard(String r3) {
                r3.getClass();
                this.bitField0_ |= 32;
                this.buildBoard_ = r3;
            }

            private void setBuildBoardBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.buildBoard_ = r3.toStringUtf8();
                this.bitField0_ |= 32;
            }

            private void setBuildBootloader(String r3) {
                r3.getClass();
                this.bitField0_ |= 4096;
                this.buildBootloader_ = r3;
            }

            private void setBuildBootloaderBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.buildBootloader_ = r3.toStringUtf8();
                this.bitField0_ |= 4096;
            }

            private void setBuildBrand(String r3) {
                r3.getClass();
                this.bitField0_ |= 64;
                this.buildBrand_ = r3;
            }

            private void setBuildBrandBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.buildBrand_ = r3.toStringUtf8();
                this.bitField0_ |= 64;
            }

            private void setBuildDevice(String r3) {
                r3.getClass();
                this.bitField0_ |= 128;
                this.buildDevice_ = r3;
            }

            private void setBuildDeviceBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.buildDevice_ = r3.toStringUtf8();
                this.bitField0_ |= 128;
            }

            private void setBuildDisplay(String r3) {
                r3.getClass();
                this.bitField0_ |= 256;
                this.buildDisplay_ = r3;
            }

            private void setBuildDisplayBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.buildDisplay_ = r3.toStringUtf8();
                this.bitField0_ |= 256;
            }

            private void setBuildFingerprint(String r3) {
                r3.getClass();
                this.bitField0_ |= 512;
                this.buildFingerprint_ = r3;
            }

            private void setBuildFingerprintBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.buildFingerprint_ = r3.toStringUtf8();
                this.bitField0_ |= 512;
            }

            private void setBuildHardware(String r3) {
                r3.getClass();
                this.bitField0_ |= 1024;
                this.buildHardware_ = r3;
            }

            private void setBuildHardwareBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.buildHardware_ = r3.toStringUtf8();
                this.bitField0_ |= 1024;
            }

            private void setBuildHost(String r3) {
                r3.getClass();
                this.bitField0_ |= 2048;
                this.buildHost_ = r3;
            }

            private void setBuildHostBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.buildHost_ = r3.toStringUtf8();
                this.bitField0_ |= 2048;
            }

            private void setBuildId(String r3) {
                r3.getClass();
                this.bitField0_ |= 16384;
                this.buildId_ = r3;
            }

            private void setBuildIdBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.buildId_ = r3.toStringUtf8();
                this.bitField0_ |= 16384;
            }

            private void setBuildProduct(String r3) {
                r3.getClass();
                this.bitField0_ |= 8192;
                this.buildProduct_ = r3;
            }

            private void setBuildProductBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.buildProduct_ = r3.toStringUtf8();
                this.bitField0_ |= 8192;
            }

            private void setDisplayScreenDensity(int r3) {
                this.bitField0_ |= 524288;
                this.displayScreenDensity_ = r3;
            }

            private void setExtensionVersion(int r3) {
                this.bitField0_ |= 32768;
                this.extensionVersion_ = r3;
            }

            private void setJvmMaxMemory(long r3) {
                this.bitField0_ |= 1048576;
                this.jvmMaxMemory_ = r3;
            }

            private void setPhoneType(int r3) {
                this.bitField0_ |= 65536;
                this.phoneType_ = r3;
            }

            private void setSimOperator(String r3) {
                r3.getClass();
                this.bitField0_ |= 131072;
                this.simOperator_ = r3;
            }

            private void setSimOperatorBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.simOperator_ = r3.toStringUtf8();
                this.bitField0_ |= 131072;
            }

            private void setTotalDiskSpaceInternal(long r3) {
                this.bitField0_ |= 262144;
                this.totalDiskSpaceInternal_ = r3;
            }

            private void setVersionCode(int r3) {
                this.bitField0_ |= 2;
                this.versionCode_ = r3;
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r25, Object r26, Object r27) {
                AnonymousClass1 r3 = null;
                switch(AnonymousClass1.f81886a[r25.ordinal()]) {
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
                return GeneratedMessageLite.newMessageInfo(r6, "\u0000\u0015\u0000\u0001\u0001\u0015\u0015\u0000\u0000\u0000\u0001ဋ\u0000\u0002ဋ\u0001\u0003ለ\u0002\u0004ለ\u0003\u0005ለ\u0004\u0006ለ\u0005\u0007ለ\u0006\bለ\u0007\tለ\b\nለ\t\u000bለ\n\fለ\u000b\rለ\f\u000eለ\r\u000fለ\u000e\u0010ဋ\u000f\u0011င\u0010\u0012ለ\u0011\u0013ဂ\u0012\u0014ဋ\u0013\u0015ဂ\u0014", new Object[]{"bitField0_", "apiLevel_", "versionCode_", "androidFingerprint_", "appInstaller_", "apkDeveloperSigningCertificateHash_", "buildBoard_", "buildBrand_", "buildDevice_", "buildDisplay_", "buildFingerprint_", "buildHardware_", "buildHost_", "buildBootloader_", "buildProduct_", "buildId_", "extensionVersion_", "phoneType_", "simOperator_", "totalDiskSpaceInternal_", "displayScreenDensity_", "jvmMaxMemory_"});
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

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public String getAndroidFingerprint() {
                return this.androidFingerprint_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public ByteString getAndroidFingerprintBytes() {
                return ByteString.copyFromUtf8(this.androidFingerprint_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public int getApiLevel() {
                return this.apiLevel_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public String getApkDeveloperSigningCertificateHash() {
                return this.apkDeveloperSigningCertificateHash_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public ByteString getApkDeveloperSigningCertificateHashBytes() {
                return ByteString.copyFromUtf8(this.apkDeveloperSigningCertificateHash_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public String getAppInstaller() {
                return this.appInstaller_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public ByteString getAppInstallerBytes() {
                return ByteString.copyFromUtf8(this.appInstaller_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public String getBuildBoard() {
                return this.buildBoard_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public ByteString getBuildBoardBytes() {
                return ByteString.copyFromUtf8(this.buildBoard_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public String getBuildBootloader() {
                return this.buildBootloader_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public ByteString getBuildBootloaderBytes() {
                return ByteString.copyFromUtf8(this.buildBootloader_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public String getBuildBrand() {
                return this.buildBrand_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public ByteString getBuildBrandBytes() {
                return ByteString.copyFromUtf8(this.buildBrand_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public String getBuildDevice() {
                return this.buildDevice_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public ByteString getBuildDeviceBytes() {
                return ByteString.copyFromUtf8(this.buildDevice_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public String getBuildDisplay() {
                return this.buildDisplay_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public ByteString getBuildDisplayBytes() {
                return ByteString.copyFromUtf8(this.buildDisplay_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public String getBuildFingerprint() {
                return this.buildFingerprint_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public ByteString getBuildFingerprintBytes() {
                return ByteString.copyFromUtf8(this.buildFingerprint_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public String getBuildHardware() {
                return this.buildHardware_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public ByteString getBuildHardwareBytes() {
                return ByteString.copyFromUtf8(this.buildHardware_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public String getBuildHost() {
                return this.buildHost_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public ByteString getBuildHostBytes() {
                return ByteString.copyFromUtf8(this.buildHost_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public String getBuildId() {
                return this.buildId_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public ByteString getBuildIdBytes() {
                return ByteString.copyFromUtf8(this.buildId_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public String getBuildProduct() {
                return this.buildProduct_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public ByteString getBuildProductBytes() {
                return ByteString.copyFromUtf8(this.buildProduct_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public int getDisplayScreenDensity() {
                return this.displayScreenDensity_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public int getExtensionVersion() {
                return this.extensionVersion_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public long getJvmMaxMemory() {
                return this.jvmMaxMemory_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public int getPhoneType() {
                return this.phoneType_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public String getSimOperator() {
                return this.simOperator_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public ByteString getSimOperatorBytes() {
                return ByteString.copyFromUtf8(this.simOperator_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public long getTotalDiskSpaceInternal() {
                return this.totalDiskSpaceInternal_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public int getVersionCode() {
                return this.versionCode_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public boolean hasAndroidFingerprint() {
                if ((this.bitField0_ & 4) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public boolean hasApiLevel() {
                if ((this.bitField0_ & 1) == 0) goto L5;
                return true;
            L5:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public boolean hasApkDeveloperSigningCertificateHash() {
                if ((this.bitField0_ & 16) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public boolean hasAppInstaller() {
                if ((this.bitField0_ & 8) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public boolean hasBuildBoard() {
                if ((this.bitField0_ & 32) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public boolean hasBuildBootloader() {
                if ((this.bitField0_ & 4096) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public boolean hasBuildBrand() {
                if ((this.bitField0_ & 64) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public boolean hasBuildDevice() {
                if ((this.bitField0_ & 128) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public boolean hasBuildDisplay() {
                if ((this.bitField0_ & 256) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public boolean hasBuildFingerprint() {
                if ((this.bitField0_ & 512) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public boolean hasBuildHardware() {
                if ((this.bitField0_ & 1024) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public boolean hasBuildHost() {
                if ((this.bitField0_ & 2048) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public boolean hasBuildId() {
                if ((this.bitField0_ & 16384) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public boolean hasBuildProduct() {
                if ((this.bitField0_ & 8192) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public boolean hasDisplayScreenDensity() {
                if ((this.bitField0_ & 524288) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public boolean hasExtensionVersion() {
                if ((this.bitField0_ & 32768) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public boolean hasJvmMaxMemory() {
                if ((this.bitField0_ & 1048576) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public boolean hasPhoneType() {
                if ((this.bitField0_ & 65536) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public boolean hasSimOperator() {
                if ((this.bitField0_ & 131072) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public boolean hasTotalDiskSpaceInternal() {
                if ((this.bitField0_ & 262144) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.AndroidOrBuilder
            public boolean hasVersionCode() {
                if ((this.bitField0_ & 2) == 0) goto L6;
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
            String getAndroidFingerprint();

            ByteString getAndroidFingerprintBytes();

            int getApiLevel();

            String getApkDeveloperSigningCertificateHash();

            ByteString getApkDeveloperSigningCertificateHashBytes();

            String getAppInstaller();

            ByteString getAppInstallerBytes();

            String getBuildBoard();

            ByteString getBuildBoardBytes();

            String getBuildBootloader();

            ByteString getBuildBootloaderBytes();

            String getBuildBrand();

            ByteString getBuildBrandBytes();

            String getBuildDevice();

            ByteString getBuildDeviceBytes();

            String getBuildDisplay();

            ByteString getBuildDisplayBytes();

            String getBuildFingerprint();

            ByteString getBuildFingerprintBytes();

            String getBuildHardware();

            ByteString getBuildHardwareBytes();

            String getBuildHost();

            ByteString getBuildHostBytes();

            String getBuildId();

            ByteString getBuildIdBytes();

            String getBuildProduct();

            ByteString getBuildProductBytes();

            int getDisplayScreenDensity();

            int getExtensionVersion();

            long getJvmMaxMemory();

            int getPhoneType();

            String getSimOperator();

            ByteString getSimOperatorBytes();

            long getTotalDiskSpaceInternal();

            int getVersionCode();

            boolean hasAndroidFingerprint();

            boolean hasApiLevel();

            boolean hasApkDeveloperSigningCertificateHash();

            boolean hasAppInstaller();

            boolean hasBuildBoard();

            boolean hasBuildBootloader();

            boolean hasBuildBrand();

            boolean hasBuildDevice();

            boolean hasBuildDisplay();

            boolean hasBuildFingerprint();

            boolean hasBuildHardware();

            boolean hasBuildHost();

            boolean hasBuildId();

            boolean hasBuildProduct();

            boolean hasDisplayScreenDensity();

            boolean hasExtensionVersion();

            boolean hasJvmMaxMemory();

            boolean hasPhoneType();

            boolean hasSimOperator();

            boolean hasTotalDiskSpaceInternal();

            boolean hasVersionCode();
        }

        public static final class Builder extends GeneratedMessageLite.Builder<StaticDeviceInfo, Builder> implements StaticDeviceInfoOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 r3) {
                this();
            }

            public Builder addAllKeyboardLanguages(Iterable<String> r3) {
                copyOnWrite();
                StaticDeviceInfo.access$16500((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder addAllStores(Iterable<String> r3) {
                copyOnWrite();
                StaticDeviceInfo.access$14600((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder addKeyboardLanguages(String r3) {
                copyOnWrite();
                StaticDeviceInfo.access$16400((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder addKeyboardLanguagesBytes(ByteString r3) {
                copyOnWrite();
                StaticDeviceInfo.access$16700((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder addStores(String r3) {
                copyOnWrite();
                StaticDeviceInfo.access$14500((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder addStoresBytes(ByteString r3) {
                copyOnWrite();
                StaticDeviceInfo.access$14800((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder clearAndroid() {
                copyOnWrite();
                StaticDeviceInfo.access$17200((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearAppDebuggable() {
                copyOnWrite();
                StaticDeviceInfo.access$12100((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearBundleId() {
                copyOnWrite();
                StaticDeviceInfo.access$11500((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearBundleVersion() {
                copyOnWrite();
                StaticDeviceInfo.access$11800((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearCpuCount() {
                copyOnWrite();
                StaticDeviceInfo.access$15700((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearCpuModel() {
                copyOnWrite();
                StaticDeviceInfo.access$15400((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearDeviceMake() {
                copyOnWrite();
                StaticDeviceInfo.access$12800((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearDeviceModel() {
                copyOnWrite();
                StaticDeviceInfo.access$13100((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearGpuModel() {
                copyOnWrite();
                StaticDeviceInfo.access$15900((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearIos() {
                copyOnWrite();
                StaticDeviceInfo.access$17500((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearKeyboardLanguages() {
                copyOnWrite();
                StaticDeviceInfo.access$16600((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearMadeWithUnity() {
                copyOnWrite();
                StaticDeviceInfo.access$16200((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearOsVersion() {
                copyOnWrite();
                StaticDeviceInfo.access$12500((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearPlatformSpecific() {
                copyOnWrite();
                StaticDeviceInfo.access$11300((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearRooted() {
                copyOnWrite();
                StaticDeviceInfo.access$12300((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearScreenDensity() {
                copyOnWrite();
                StaticDeviceInfo.access$13700((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearScreenHeight() {
                copyOnWrite();
                StaticDeviceInfo.access$14100((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearScreenSize() {
                copyOnWrite();
                StaticDeviceInfo.access$14300((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearScreenWidth() {
                copyOnWrite();
                StaticDeviceInfo.access$13900((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearStores() {
                copyOnWrite();
                StaticDeviceInfo.access$14700((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearTotalDiskSpace() {
                copyOnWrite();
                StaticDeviceInfo.access$15000((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearTotalDiskSpaceBytes() {
                copyOnWrite();
                StaticDeviceInfo.access$16900((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearTotalRamMemory() {
                copyOnWrite();
                StaticDeviceInfo.access$15200((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearWeb() {
                copyOnWrite();
                StaticDeviceInfo.access$17800((StaticDeviceInfo) this.instance);
                return this;
            }

            public Builder clearWebviewUa() {
                copyOnWrite();
                StaticDeviceInfo.access$13400((StaticDeviceInfo) this.instance);
                return this;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public Android getAndroid() {
                return ((StaticDeviceInfo) this.instance).getAndroid();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean getAppDebuggable() {
                return ((StaticDeviceInfo) this.instance).getAppDebuggable();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public String getBundleId() {
                return ((StaticDeviceInfo) this.instance).getBundleId();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public ByteString getBundleIdBytes() {
                return ((StaticDeviceInfo) this.instance).getBundleIdBytes();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public String getBundleVersion() {
                return ((StaticDeviceInfo) this.instance).getBundleVersion();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public ByteString getBundleVersionBytes() {
                return ((StaticDeviceInfo) this.instance).getBundleVersionBytes();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public long getCpuCount() {
                return ((StaticDeviceInfo) this.instance).getCpuCount();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public String getCpuModel() {
                return ((StaticDeviceInfo) this.instance).getCpuModel();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public ByteString getCpuModelBytes() {
                return ((StaticDeviceInfo) this.instance).getCpuModelBytes();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public String getDeviceMake() {
                return ((StaticDeviceInfo) this.instance).getDeviceMake();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public ByteString getDeviceMakeBytes() {
                return ((StaticDeviceInfo) this.instance).getDeviceMakeBytes();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public String getDeviceModel() {
                return ((StaticDeviceInfo) this.instance).getDeviceModel();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public ByteString getDeviceModelBytes() {
                return ((StaticDeviceInfo) this.instance).getDeviceModelBytes();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public String getGpuModel() {
                return ((StaticDeviceInfo) this.instance).getGpuModel();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public ByteString getGpuModelBytes() {
                return ((StaticDeviceInfo) this.instance).getGpuModelBytes();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public Ios getIos() {
                return ((StaticDeviceInfo) this.instance).getIos();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public String getKeyboardLanguages(int r3) {
                return ((StaticDeviceInfo) this.instance).getKeyboardLanguages(r3);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public ByteString getKeyboardLanguagesBytes(int r3) {
                return ((StaticDeviceInfo) this.instance).getKeyboardLanguagesBytes(r3);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public int getKeyboardLanguagesCount() {
                return ((StaticDeviceInfo) this.instance).getKeyboardLanguagesCount();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public List<String> getKeyboardLanguagesList() {
                return Collections.unmodifiableList(((StaticDeviceInfo) this.instance).getKeyboardLanguagesList());
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean getMadeWithUnity() {
                return ((StaticDeviceInfo) this.instance).getMadeWithUnity();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public String getOsVersion() {
                return ((StaticDeviceInfo) this.instance).getOsVersion();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public ByteString getOsVersionBytes() {
                return ((StaticDeviceInfo) this.instance).getOsVersionBytes();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public PlatformSpecificCase getPlatformSpecificCase() {
                return ((StaticDeviceInfo) this.instance).getPlatformSpecificCase();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean getRooted() {
                return ((StaticDeviceInfo) this.instance).getRooted();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public int getScreenDensity() {
                return ((StaticDeviceInfo) this.instance).getScreenDensity();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public int getScreenHeight() {
                return ((StaticDeviceInfo) this.instance).getScreenHeight();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public int getScreenSize() {
                return ((StaticDeviceInfo) this.instance).getScreenSize();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public int getScreenWidth() {
                return ((StaticDeviceInfo) this.instance).getScreenWidth();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public String getStores(int r3) {
                return ((StaticDeviceInfo) this.instance).getStores(r3);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public ByteString getStoresBytes(int r3) {
                return ((StaticDeviceInfo) this.instance).getStoresBytes(r3);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public int getStoresCount() {
                return ((StaticDeviceInfo) this.instance).getStoresCount();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public List<String> getStoresList() {
                return Collections.unmodifiableList(((StaticDeviceInfo) this.instance).getStoresList());
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public long getTotalDiskSpace() {
                return ((StaticDeviceInfo) this.instance).getTotalDiskSpace();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public long getTotalDiskSpaceBytes() {
                return ((StaticDeviceInfo) this.instance).getTotalDiskSpaceBytes();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public long getTotalRamMemory() {
                return ((StaticDeviceInfo) this.instance).getTotalRamMemory();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public Web getWeb() {
                return ((StaticDeviceInfo) this.instance).getWeb();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public String getWebviewUa() {
                return ((StaticDeviceInfo) this.instance).getWebviewUa();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public ByteString getWebviewUaBytes() {
                return ((StaticDeviceInfo) this.instance).getWebviewUaBytes();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean hasAndroid() {
                return ((StaticDeviceInfo) this.instance).hasAndroid();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean hasAppDebuggable() {
                return ((StaticDeviceInfo) this.instance).hasAppDebuggable();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean hasBundleId() {
                return ((StaticDeviceInfo) this.instance).hasBundleId();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean hasBundleVersion() {
                return ((StaticDeviceInfo) this.instance).hasBundleVersion();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean hasCpuCount() {
                return ((StaticDeviceInfo) this.instance).hasCpuCount();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean hasCpuModel() {
                return ((StaticDeviceInfo) this.instance).hasCpuModel();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean hasDeviceMake() {
                return ((StaticDeviceInfo) this.instance).hasDeviceMake();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean hasDeviceModel() {
                return ((StaticDeviceInfo) this.instance).hasDeviceModel();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean hasGpuModel() {
                return ((StaticDeviceInfo) this.instance).hasGpuModel();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean hasIos() {
                return ((StaticDeviceInfo) this.instance).hasIos();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean hasMadeWithUnity() {
                return ((StaticDeviceInfo) this.instance).hasMadeWithUnity();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean hasOsVersion() {
                return ((StaticDeviceInfo) this.instance).hasOsVersion();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean hasRooted() {
                return ((StaticDeviceInfo) this.instance).hasRooted();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean hasScreenDensity() {
                return ((StaticDeviceInfo) this.instance).hasScreenDensity();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean hasScreenHeight() {
                return ((StaticDeviceInfo) this.instance).hasScreenHeight();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean hasScreenSize() {
                return ((StaticDeviceInfo) this.instance).hasScreenSize();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean hasScreenWidth() {
                return ((StaticDeviceInfo) this.instance).hasScreenWidth();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean hasTotalDiskSpace() {
                return ((StaticDeviceInfo) this.instance).hasTotalDiskSpace();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean hasTotalDiskSpaceBytes() {
                return ((StaticDeviceInfo) this.instance).hasTotalDiskSpaceBytes();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean hasTotalRamMemory() {
                return ((StaticDeviceInfo) this.instance).hasTotalRamMemory();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean hasWeb() {
                return ((StaticDeviceInfo) this.instance).hasWeb();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
            public boolean hasWebviewUa() {
                return ((StaticDeviceInfo) this.instance).hasWebviewUa();
            }

            public Builder mergeAndroid(Android r3) {
                copyOnWrite();
                StaticDeviceInfo.access$17100((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder mergeIos(Ios r3) {
                copyOnWrite();
                StaticDeviceInfo.access$17400((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder mergeWeb(Web r3) {
                copyOnWrite();
                StaticDeviceInfo.access$17700((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setAndroid(Android r3) {
                copyOnWrite();
                StaticDeviceInfo.access$17000((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setAppDebuggable(boolean r3) {
                copyOnWrite();
                StaticDeviceInfo.access$12000((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setBundleId(String r3) {
                copyOnWrite();
                StaticDeviceInfo.access$11400((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setBundleIdBytes(ByteString r3) {
                copyOnWrite();
                StaticDeviceInfo.access$11600((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setBundleVersion(String r3) {
                copyOnWrite();
                StaticDeviceInfo.access$11700((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setBundleVersionBytes(ByteString r3) {
                copyOnWrite();
                StaticDeviceInfo.access$11900((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setCpuCount(long r3) {
                copyOnWrite();
                StaticDeviceInfo.access$15600((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setCpuModel(String r3) {
                copyOnWrite();
                StaticDeviceInfo.access$15300((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setCpuModelBytes(ByteString r3) {
                copyOnWrite();
                StaticDeviceInfo.access$15500((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setDeviceMake(String r3) {
                copyOnWrite();
                StaticDeviceInfo.access$12700((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setDeviceMakeBytes(ByteString r3) {
                copyOnWrite();
                StaticDeviceInfo.access$12900((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setDeviceModel(String r3) {
                copyOnWrite();
                StaticDeviceInfo.access$13000((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setDeviceModelBytes(ByteString r3) {
                copyOnWrite();
                StaticDeviceInfo.access$13200((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setGpuModel(String r3) {
                copyOnWrite();
                StaticDeviceInfo.access$15800((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setGpuModelBytes(ByteString r3) {
                copyOnWrite();
                StaticDeviceInfo.access$16000((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setIos(Ios r3) {
                copyOnWrite();
                StaticDeviceInfo.access$17300((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setKeyboardLanguages(int r3, String r4) {
                copyOnWrite();
                StaticDeviceInfo.access$16300((StaticDeviceInfo) this.instance, r3, r4);
                return this;
            }

            public Builder setMadeWithUnity(boolean r3) {
                copyOnWrite();
                StaticDeviceInfo.access$16100((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setOsVersion(String r3) {
                copyOnWrite();
                StaticDeviceInfo.access$12400((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setOsVersionBytes(ByteString r3) {
                copyOnWrite();
                StaticDeviceInfo.access$12600((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setRooted(boolean r3) {
                copyOnWrite();
                StaticDeviceInfo.access$12200((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setScreenDensity(int r3) {
                copyOnWrite();
                StaticDeviceInfo.access$13600((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setScreenHeight(int r3) {
                copyOnWrite();
                StaticDeviceInfo.access$14000((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setScreenSize(int r3) {
                copyOnWrite();
                StaticDeviceInfo.access$14200((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setScreenWidth(int r3) {
                copyOnWrite();
                StaticDeviceInfo.access$13800((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setStores(int r3, String r4) {
                copyOnWrite();
                StaticDeviceInfo.access$14400((StaticDeviceInfo) this.instance, r3, r4);
                return this;
            }

            public Builder setTotalDiskSpace(long r3) {
                copyOnWrite();
                StaticDeviceInfo.access$14900((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setTotalDiskSpaceBytes(long r3) {
                copyOnWrite();
                StaticDeviceInfo.access$16800((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setTotalRamMemory(long r3) {
                copyOnWrite();
                StaticDeviceInfo.access$15100((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setWeb(Web r3) {
                copyOnWrite();
                StaticDeviceInfo.access$17600((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setWebviewUa(String r3) {
                copyOnWrite();
                StaticDeviceInfo.access$13300((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            public Builder setWebviewUaBytes(ByteString r3) {
                copyOnWrite();
                StaticDeviceInfo.access$13500((StaticDeviceInfo) this.instance, r3);
                return this;
            }

            private Builder() {
                super(StaticDeviceInfo.access$11200());
            }

            public Builder setAndroid(Android.Builder r3) {
                copyOnWrite();
                StaticDeviceInfo.access$17000((StaticDeviceInfo) this.instance, r3.build());
                return this;
            }

            public Builder setIos(Ios.Builder r3) {
                copyOnWrite();
                StaticDeviceInfo.access$17300((StaticDeviceInfo) this.instance, r3.build());
                return this;
            }

            public Builder setWeb(Web.Builder r3) {
                copyOnWrite();
                StaticDeviceInfo.access$17600((StaticDeviceInfo) this.instance, r3.build());
                return this;
            }
        }

        public static final class Ios extends GeneratedMessageLite<Ios, Builder> implements IosOrBuilder {
            public static final int AD_ATTRIBUTION_KIT_SUPPORTED_FIELD_NUMBER = 12;
            public static final int BUILT_SDK_VERSION_FIELD_NUMBER = 3;
            public static final int BUNDLE_VERSION_FULL_FIELD_NUMBER = 10;
            public static final int CAN_MAKE_PAYMENTS_FIELD_NUMBER = 6;
            private static final Ios DEFAULT_INSTANCE = null;
            private static volatile Parser<Ios> PARSER = null;
            public static final int SCREEN_SCALE_FIELD_NUMBER = 5;
            public static final int SIMULATOR_FIELD_NUMBER = 2;
            public static final int SKADNETWORK_ID_FIELD_NUMBER = 4;
            public static final int SYSTEM_BOOT_TIME_FIELD_NUMBER = 1;
            public static final int USER_INTERFACE_IDIOM_FIELD_NUMBER = 11;
            public static final int XCODE_BUILD_VERSION_FIELD_NUMBER = 8;
            public static final int XCODE_SDK_BUILD_VERSION_FIELD_NUMBER = 9;
            public static final int XCODE_VERSION_FIELD_NUMBER = 7;
            private boolean adAttributionKitSupported_;
            private int bitField0_;
            private String builtSdkVersion_;
            private String bundleVersionFull_;
            private boolean canMakePayments_;
            private int screenScale_;
            private boolean simulator_;
            private Internal.ProtobufList<String> skadnetworkId_;
            private long systemBootTime_;
            private int userInterfaceIdiom_;
            private String xcodeBuildVersion_;
            private String xcodeSdkBuildVersion_;
            private String xcodeVersion_;

            public static final class Builder extends GeneratedMessageLite.Builder<Ios, Builder> implements IosOrBuilder {
                /* synthetic */ Builder(AnonymousClass1 r3) {
                    this();
                }

                public Builder addAllSkadnetworkId(Iterable<String> r3) {
                    copyOnWrite();
                    Ios.access$6800((Ios) this.instance, r3);
                    return this;
                }

                public Builder addSkadnetworkId(String r3) {
                    copyOnWrite();
                    Ios.access$6700((Ios) this.instance, r3);
                    return this;
                }

                public Builder addSkadnetworkIdBytes(ByteString r3) {
                    copyOnWrite();
                    Ios.access$7000((Ios) this.instance, r3);
                    return this;
                }

                public Builder clearAdAttributionKitSupported() {
                    copyOnWrite();
                    Ios.access$9100((Ios) this.instance);
                    return this;
                }

                public Builder clearBuiltSdkVersion() {
                    copyOnWrite();
                    Ios.access$6400((Ios) this.instance);
                    return this;
                }

                public Builder clearBundleVersionFull() {
                    copyOnWrite();
                    Ios.access$8500((Ios) this.instance);
                    return this;
                }

                public Builder clearCanMakePayments() {
                    copyOnWrite();
                    Ios.access$7400((Ios) this.instance);
                    return this;
                }

                public Builder clearScreenScale() {
                    copyOnWrite();
                    Ios.access$7200((Ios) this.instance);
                    return this;
                }

                public Builder clearSimulator() {
                    copyOnWrite();
                    Ios.access$6200((Ios) this.instance);
                    return this;
                }

                public Builder clearSkadnetworkId() {
                    copyOnWrite();
                    Ios.access$6900((Ios) this.instance);
                    return this;
                }

                public Builder clearSystemBootTime() {
                    copyOnWrite();
                    Ios.access$6000((Ios) this.instance);
                    return this;
                }

                public Builder clearUserInterfaceIdiom() {
                    copyOnWrite();
                    Ios.access$8900((Ios) this.instance);
                    return this;
                }

                public Builder clearXcodeBuildVersion() {
                    copyOnWrite();
                    Ios.access$7900((Ios) this.instance);
                    return this;
                }

                public Builder clearXcodeSdkBuildVersion() {
                    copyOnWrite();
                    Ios.access$8200((Ios) this.instance);
                    return this;
                }

                public Builder clearXcodeVersion() {
                    copyOnWrite();
                    Ios.access$7600((Ios) this.instance);
                    return this;
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public boolean getAdAttributionKitSupported() {
                    return ((Ios) this.instance).getAdAttributionKitSupported();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public String getBuiltSdkVersion() {
                    return ((Ios) this.instance).getBuiltSdkVersion();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public ByteString getBuiltSdkVersionBytes() {
                    return ((Ios) this.instance).getBuiltSdkVersionBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public String getBundleVersionFull() {
                    return ((Ios) this.instance).getBundleVersionFull();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public ByteString getBundleVersionFullBytes() {
                    return ((Ios) this.instance).getBundleVersionFullBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public boolean getCanMakePayments() {
                    return ((Ios) this.instance).getCanMakePayments();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public int getScreenScale() {
                    return ((Ios) this.instance).getScreenScale();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public boolean getSimulator() {
                    return ((Ios) this.instance).getSimulator();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public String getSkadnetworkId(int r3) {
                    return ((Ios) this.instance).getSkadnetworkId(r3);
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public ByteString getSkadnetworkIdBytes(int r3) {
                    return ((Ios) this.instance).getSkadnetworkIdBytes(r3);
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public int getSkadnetworkIdCount() {
                    return ((Ios) this.instance).getSkadnetworkIdCount();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public List<String> getSkadnetworkIdList() {
                    return Collections.unmodifiableList(((Ios) this.instance).getSkadnetworkIdList());
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public long getSystemBootTime() {
                    return ((Ios) this.instance).getSystemBootTime();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public UserInterfaceIdiom getUserInterfaceIdiom() {
                    return ((Ios) this.instance).getUserInterfaceIdiom();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public int getUserInterfaceIdiomValue() {
                    return ((Ios) this.instance).getUserInterfaceIdiomValue();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public String getXcodeBuildVersion() {
                    return ((Ios) this.instance).getXcodeBuildVersion();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public ByteString getXcodeBuildVersionBytes() {
                    return ((Ios) this.instance).getXcodeBuildVersionBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public String getXcodeSdkBuildVersion() {
                    return ((Ios) this.instance).getXcodeSdkBuildVersion();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public ByteString getXcodeSdkBuildVersionBytes() {
                    return ((Ios) this.instance).getXcodeSdkBuildVersionBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public String getXcodeVersion() {
                    return ((Ios) this.instance).getXcodeVersion();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public ByteString getXcodeVersionBytes() {
                    return ((Ios) this.instance).getXcodeVersionBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public boolean hasAdAttributionKitSupported() {
                    return ((Ios) this.instance).hasAdAttributionKitSupported();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public boolean hasBuiltSdkVersion() {
                    return ((Ios) this.instance).hasBuiltSdkVersion();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public boolean hasBundleVersionFull() {
                    return ((Ios) this.instance).hasBundleVersionFull();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public boolean hasCanMakePayments() {
                    return ((Ios) this.instance).hasCanMakePayments();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public boolean hasScreenScale() {
                    return ((Ios) this.instance).hasScreenScale();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public boolean hasSimulator() {
                    return ((Ios) this.instance).hasSimulator();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public boolean hasSystemBootTime() {
                    return ((Ios) this.instance).hasSystemBootTime();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public boolean hasUserInterfaceIdiom() {
                    return ((Ios) this.instance).hasUserInterfaceIdiom();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public boolean hasXcodeBuildVersion() {
                    return ((Ios) this.instance).hasXcodeBuildVersion();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public boolean hasXcodeSdkBuildVersion() {
                    return ((Ios) this.instance).hasXcodeSdkBuildVersion();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
                public boolean hasXcodeVersion() {
                    return ((Ios) this.instance).hasXcodeVersion();
                }

                public Builder setAdAttributionKitSupported(boolean r3) {
                    copyOnWrite();
                    Ios.access$9000((Ios) this.instance, r3);
                    return this;
                }

                public Builder setBuiltSdkVersion(String r3) {
                    copyOnWrite();
                    Ios.access$6300((Ios) this.instance, r3);
                    return this;
                }

                public Builder setBuiltSdkVersionBytes(ByteString r3) {
                    copyOnWrite();
                    Ios.access$6500((Ios) this.instance, r3);
                    return this;
                }

                public Builder setBundleVersionFull(String r3) {
                    copyOnWrite();
                    Ios.access$8400((Ios) this.instance, r3);
                    return this;
                }

                public Builder setBundleVersionFullBytes(ByteString r3) {
                    copyOnWrite();
                    Ios.access$8600((Ios) this.instance, r3);
                    return this;
                }

                public Builder setCanMakePayments(boolean r3) {
                    copyOnWrite();
                    Ios.access$7300((Ios) this.instance, r3);
                    return this;
                }

                public Builder setScreenScale(int r3) {
                    copyOnWrite();
                    Ios.access$7100((Ios) this.instance, r3);
                    return this;
                }

                public Builder setSimulator(boolean r3) {
                    copyOnWrite();
                    Ios.access$6100((Ios) this.instance, r3);
                    return this;
                }

                public Builder setSkadnetworkId(int r3, String r4) {
                    copyOnWrite();
                    Ios.access$6600((Ios) this.instance, r3, r4);
                    return this;
                }

                public Builder setSystemBootTime(long r3) {
                    copyOnWrite();
                    Ios.access$5900((Ios) this.instance, r3);
                    return this;
                }

                public Builder setUserInterfaceIdiom(UserInterfaceIdiom r3) {
                    copyOnWrite();
                    Ios.access$8800((Ios) this.instance, r3);
                    return this;
                }

                public Builder setUserInterfaceIdiomValue(int r3) {
                    copyOnWrite();
                    Ios.access$8700((Ios) this.instance, r3);
                    return this;
                }

                public Builder setXcodeBuildVersion(String r3) {
                    copyOnWrite();
                    Ios.access$7800((Ios) this.instance, r3);
                    return this;
                }

                public Builder setXcodeBuildVersionBytes(ByteString r3) {
                    copyOnWrite();
                    Ios.access$8000((Ios) this.instance, r3);
                    return this;
                }

                public Builder setXcodeSdkBuildVersion(String r3) {
                    copyOnWrite();
                    Ios.access$8100((Ios) this.instance, r3);
                    return this;
                }

                public Builder setXcodeSdkBuildVersionBytes(ByteString r3) {
                    copyOnWrite();
                    Ios.access$8300((Ios) this.instance, r3);
                    return this;
                }

                public Builder setXcodeVersion(String r3) {
                    copyOnWrite();
                    Ios.access$7500((Ios) this.instance, r3);
                    return this;
                }

                public Builder setXcodeVersionBytes(ByteString r3) {
                    copyOnWrite();
                    Ios.access$7700((Ios) this.instance, r3);
                    return this;
                }

                private Builder() {
                    super(Ios.access$5800());
                }
            }

            static {
                Ios r3 = new Ios();
                DEFAULT_INSTANCE = r3;
                GeneratedMessageLite.registerDefaultInstance(Ios.class, r3);
            }

            private Ios() {
                this.builtSdkVersion_ = "";
                this.skadnetworkId_ = GeneratedMessageLite.emptyProtobufList();
                this.xcodeVersion_ = "";
                this.xcodeBuildVersion_ = "";
                this.xcodeSdkBuildVersion_ = "";
                this.bundleVersionFull_ = "";
            }

            static /* synthetic */ Ios access$5800() {
                return DEFAULT_INSTANCE;
            }

            static /* synthetic */ void access$5900(Ios r3, long r4) {
                r3.setSystemBootTime(r4);
            }

            static /* synthetic */ void access$6000(Ios r3) {
                r3.clearSystemBootTime();
            }

            static /* synthetic */ void access$6100(Ios r3, boolean r4) {
                r3.setSimulator(r4);
            }

            static /* synthetic */ void access$6200(Ios r3) {
                r3.clearSimulator();
            }

            static /* synthetic */ void access$6300(Ios r3, String r4) {
                r3.setBuiltSdkVersion(r4);
            }

            static /* synthetic */ void access$6400(Ios r3) {
                r3.clearBuiltSdkVersion();
            }

            static /* synthetic */ void access$6500(Ios r3, ByteString r4) {
                r3.setBuiltSdkVersionBytes(r4);
            }

            static /* synthetic */ void access$6600(Ios r3, int r4, String r5) {
                r3.setSkadnetworkId(r4, r5);
            }

            static /* synthetic */ void access$6700(Ios r3, String r4) {
                r3.addSkadnetworkId(r4);
            }

            static /* synthetic */ void access$6800(Ios r3, Iterable r4) {
                r3.addAllSkadnetworkId(r4);
            }

            static /* synthetic */ void access$6900(Ios r3) {
                r3.clearSkadnetworkId();
            }

            static /* synthetic */ void access$7000(Ios r3, ByteString r4) {
                r3.addSkadnetworkIdBytes(r4);
            }

            static /* synthetic */ void access$7100(Ios r3, int r4) {
                r3.setScreenScale(r4);
            }

            static /* synthetic */ void access$7200(Ios r3) {
                r3.clearScreenScale();
            }

            static /* synthetic */ void access$7300(Ios r3, boolean r4) {
                r3.setCanMakePayments(r4);
            }

            static /* synthetic */ void access$7400(Ios r3) {
                r3.clearCanMakePayments();
            }

            static /* synthetic */ void access$7500(Ios r3, String r4) {
                r3.setXcodeVersion(r4);
            }

            static /* synthetic */ void access$7600(Ios r3) {
                r3.clearXcodeVersion();
            }

            static /* synthetic */ void access$7700(Ios r3, ByteString r4) {
                r3.setXcodeVersionBytes(r4);
            }

            static /* synthetic */ void access$7800(Ios r3, String r4) {
                r3.setXcodeBuildVersion(r4);
            }

            static /* synthetic */ void access$7900(Ios r3) {
                r3.clearXcodeBuildVersion();
            }

            static /* synthetic */ void access$8000(Ios r3, ByteString r4) {
                r3.setXcodeBuildVersionBytes(r4);
            }

            static /* synthetic */ void access$8100(Ios r3, String r4) {
                r3.setXcodeSdkBuildVersion(r4);
            }

            static /* synthetic */ void access$8200(Ios r3) {
                r3.clearXcodeSdkBuildVersion();
            }

            static /* synthetic */ void access$8300(Ios r3, ByteString r4) {
                r3.setXcodeSdkBuildVersionBytes(r4);
            }

            static /* synthetic */ void access$8400(Ios r3, String r4) {
                r3.setBundleVersionFull(r4);
            }

            static /* synthetic */ void access$8500(Ios r3) {
                r3.clearBundleVersionFull();
            }

            static /* synthetic */ void access$8600(Ios r3, ByteString r4) {
                r3.setBundleVersionFullBytes(r4);
            }

            static /* synthetic */ void access$8700(Ios r3, int r4) {
                r3.setUserInterfaceIdiomValue(r4);
            }

            static /* synthetic */ void access$8800(Ios r3, UserInterfaceIdiom r4) {
                r3.setUserInterfaceIdiom(r4);
            }

            static /* synthetic */ void access$8900(Ios r3) {
                r3.clearUserInterfaceIdiom();
            }

            static /* synthetic */ void access$9000(Ios r3, boolean r4) {
                r3.setAdAttributionKitSupported(r4);
            }

            static /* synthetic */ void access$9100(Ios r3) {
                r3.clearAdAttributionKitSupported();
            }

            private void addAllSkadnetworkId(Iterable<String> r3) {
                ensureSkadnetworkIdIsMutable();
                AbstractMessageLite.addAll(r3, this.skadnetworkId_);
            }

            private void addSkadnetworkId(String r3) {
                r3.getClass();
                ensureSkadnetworkIdIsMutable();
                this.skadnetworkId_.add(r3);
            }

            private void addSkadnetworkIdBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                ensureSkadnetworkIdIsMutable();
                this.skadnetworkId_.add(r3.toStringUtf8());
            }

            private void clearAdAttributionKitSupported() {
                this.bitField0_ &= -1025;
                this.adAttributionKitSupported_ = false;
            }

            private void clearBuiltSdkVersion() {
                this.bitField0_ &= -5;
                this.builtSdkVersion_ = getDefaultInstance().getBuiltSdkVersion();
            }

            private void clearBundleVersionFull() {
                this.bitField0_ &= -257;
                this.bundleVersionFull_ = getDefaultInstance().getBundleVersionFull();
            }

            private void clearCanMakePayments() {
                this.bitField0_ &= -17;
                this.canMakePayments_ = false;
            }

            private void clearScreenScale() {
                this.bitField0_ &= -9;
                this.screenScale_ = 0;
            }

            private void clearSimulator() {
                this.bitField0_ &= -3;
                this.simulator_ = false;
            }

            private void clearSkadnetworkId() {
                this.skadnetworkId_ = GeneratedMessageLite.emptyProtobufList();
            }

            private void clearSystemBootTime() {
                this.bitField0_ &= -2;
                this.systemBootTime_ = 0;
            }

            private void clearUserInterfaceIdiom() {
                this.bitField0_ &= -513;
                this.userInterfaceIdiom_ = 0;
            }

            private void clearXcodeBuildVersion() {
                this.bitField0_ &= -65;
                this.xcodeBuildVersion_ = getDefaultInstance().getXcodeBuildVersion();
            }

            private void clearXcodeSdkBuildVersion() {
                this.bitField0_ &= -129;
                this.xcodeSdkBuildVersion_ = getDefaultInstance().getXcodeSdkBuildVersion();
            }

            private void clearXcodeVersion() {
                this.bitField0_ &= -33;
                this.xcodeVersion_ = getDefaultInstance().getXcodeVersion();
            }

            private void ensureSkadnetworkIdIsMutable() {
                Internal.ProtobufList<String> r3 = this.skadnetworkId_;
                if (r3.isModifiable() == true) goto L6;
                this.skadnetworkId_ = GeneratedMessageLite.mutableCopy(r3);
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

            private void setAdAttributionKitSupported(boolean r3) {
                this.bitField0_ |= 1024;
                this.adAttributionKitSupported_ = r3;
            }

            private void setBuiltSdkVersion(String r3) {
                r3.getClass();
                this.bitField0_ |= 4;
                this.builtSdkVersion_ = r3;
            }

            private void setBuiltSdkVersionBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.builtSdkVersion_ = r3.toStringUtf8();
                this.bitField0_ |= 4;
            }

            private void setBundleVersionFull(String r3) {
                r3.getClass();
                this.bitField0_ |= 256;
                this.bundleVersionFull_ = r3;
            }

            private void setBundleVersionFullBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.bundleVersionFull_ = r3.toStringUtf8();
                this.bitField0_ |= 256;
            }

            private void setCanMakePayments(boolean r3) {
                this.bitField0_ |= 16;
                this.canMakePayments_ = r3;
            }

            private void setScreenScale(int r3) {
                this.bitField0_ |= 8;
                this.screenScale_ = r3;
            }

            private void setSimulator(boolean r3) {
                this.bitField0_ |= 2;
                this.simulator_ = r3;
            }

            private void setSkadnetworkId(int r3, String r4) {
                r4.getClass();
                ensureSkadnetworkIdIsMutable();
                this.skadnetworkId_.set(r3, r4);
            }

            private void setSystemBootTime(long r3) {
                this.bitField0_ |= 1;
                this.systemBootTime_ = r3;
            }

            private void setUserInterfaceIdiom(UserInterfaceIdiom r3) {
                this.userInterfaceIdiom_ = r3.getNumber();
                this.bitField0_ |= 512;
            }

            private void setUserInterfaceIdiomValue(int r3) {
                this.bitField0_ |= 512;
                this.userInterfaceIdiom_ = r3;
            }

            private void setXcodeBuildVersion(String r3) {
                r3.getClass();
                this.bitField0_ |= 64;
                this.xcodeBuildVersion_ = r3;
            }

            private void setXcodeBuildVersionBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.xcodeBuildVersion_ = r3.toStringUtf8();
                this.bitField0_ |= 64;
            }

            private void setXcodeSdkBuildVersion(String r3) {
                r3.getClass();
                this.bitField0_ |= 128;
                this.xcodeSdkBuildVersion_ = r3;
            }

            private void setXcodeSdkBuildVersionBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.xcodeSdkBuildVersion_ = r3.toStringUtf8();
                this.bitField0_ |= 128;
            }

            private void setXcodeVersion(String r3) {
                r3.getClass();
                this.bitField0_ |= 32;
                this.xcodeVersion_ = r3;
            }

            private void setXcodeVersionBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.xcodeVersion_ = r3.toStringUtf8();
                this.bitField0_ |= 32;
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r14, Object r15, Object r16) {
                AnonymousClass1 r3 = null;
                switch(AnonymousClass1.f81886a[r14.ordinal()]) {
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
                Parser<Ios> r17 = PARSER;
                if (r17 == null) goto L12;
                return r17;
            L12:
                monitor-enter(Ios.class);
                Parser r18 = PARSER;     // Catch: Throwable -> L16
                if (r18 != null) goto L18;
                r18 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
                PARSER = r18;     // Catch: Throwable -> L16
            L18:
                monitor-exit(Ios.class);     // Catch: Throwable -> L16
                return r18;
            L16:
                th = move-exception;
                throw th;
            L25:
                Ios r4 = DEFAULT_INSTANCE;
                return GeneratedMessageLite.newMessageInfo(r4, "\u0000\f\u0000\u0001\u0001\f\f\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဇ\u0001\u0003ለ\u0002\u0004Ț\u0005ဋ\u0003\u0006ဇ\u0004\u0007ለ\u0005\bለ\u0006\tለ\u0007\nለ\b\u000bဌ\t\fဇ\n", new Object[]{"bitField0_", "systemBootTime_", "simulator_", "builtSdkVersion_", "skadnetworkId_", "screenScale_", "canMakePayments_", "xcodeVersion_", "xcodeBuildVersion_", "xcodeSdkBuildVersion_", "bundleVersionFull_", "userInterfaceIdiom_", "adAttributionKitSupported_"});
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

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public boolean getAdAttributionKitSupported() {
                return this.adAttributionKitSupported_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public String getBuiltSdkVersion() {
                return this.builtSdkVersion_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public ByteString getBuiltSdkVersionBytes() {
                return ByteString.copyFromUtf8(this.builtSdkVersion_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public String getBundleVersionFull() {
                return this.bundleVersionFull_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public ByteString getBundleVersionFullBytes() {
                return ByteString.copyFromUtf8(this.bundleVersionFull_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public boolean getCanMakePayments() {
                return this.canMakePayments_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public int getScreenScale() {
                return this.screenScale_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public boolean getSimulator() {
                return this.simulator_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public String getSkadnetworkId(int r3) {
                return this.skadnetworkId_.get(r3);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public ByteString getSkadnetworkIdBytes(int r3) {
                return ByteString.copyFromUtf8(this.skadnetworkId_.get(r3));
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public int getSkadnetworkIdCount() {
                return this.skadnetworkId_.size();
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public List<String> getSkadnetworkIdList() {
                return this.skadnetworkId_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public long getSystemBootTime() {
                return this.systemBootTime_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public UserInterfaceIdiom getUserInterfaceIdiom() {
                UserInterfaceIdiom r3 = UserInterfaceIdiom.forNumber(this.userInterfaceIdiom_);
                if (r3 == null) goto L5;
                return r3;
            L5:
                return UserInterfaceIdiom.UNRECOGNIZED;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public int getUserInterfaceIdiomValue() {
                return this.userInterfaceIdiom_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public String getXcodeBuildVersion() {
                return this.xcodeBuildVersion_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public ByteString getXcodeBuildVersionBytes() {
                return ByteString.copyFromUtf8(this.xcodeBuildVersion_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public String getXcodeSdkBuildVersion() {
                return this.xcodeSdkBuildVersion_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public ByteString getXcodeSdkBuildVersionBytes() {
                return ByteString.copyFromUtf8(this.xcodeSdkBuildVersion_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public String getXcodeVersion() {
                return this.xcodeVersion_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public ByteString getXcodeVersionBytes() {
                return ByteString.copyFromUtf8(this.xcodeVersion_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public boolean hasAdAttributionKitSupported() {
                if ((this.bitField0_ & 1024) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public boolean hasBuiltSdkVersion() {
                if ((this.bitField0_ & 4) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public boolean hasBundleVersionFull() {
                if ((this.bitField0_ & 256) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public boolean hasCanMakePayments() {
                if ((this.bitField0_ & 16) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public boolean hasScreenScale() {
                if ((this.bitField0_ & 8) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public boolean hasSimulator() {
                if ((this.bitField0_ & 2) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public boolean hasSystemBootTime() {
                if ((this.bitField0_ & 1) == 0) goto L5;
                return true;
            L5:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public boolean hasUserInterfaceIdiom() {
                if ((this.bitField0_ & 512) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public boolean hasXcodeBuildVersion() {
                if ((this.bitField0_ & 64) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public boolean hasXcodeSdkBuildVersion() {
                if ((this.bitField0_ & 128) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.IosOrBuilder
            public boolean hasXcodeVersion() {
                if ((this.bitField0_ & 32) == 0) goto L6;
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
            boolean getAdAttributionKitSupported();

            String getBuiltSdkVersion();

            ByteString getBuiltSdkVersionBytes();

            String getBundleVersionFull();

            ByteString getBundleVersionFullBytes();

            boolean getCanMakePayments();

            int getScreenScale();

            boolean getSimulator();

            String getSkadnetworkId(int r3);

            ByteString getSkadnetworkIdBytes(int r3);

            int getSkadnetworkIdCount();

            List<String> getSkadnetworkIdList();

            long getSystemBootTime();

            UserInterfaceIdiom getUserInterfaceIdiom();

            int getUserInterfaceIdiomValue();

            String getXcodeBuildVersion();

            ByteString getXcodeBuildVersionBytes();

            String getXcodeSdkBuildVersion();

            ByteString getXcodeSdkBuildVersionBytes();

            String getXcodeVersion();

            ByteString getXcodeVersionBytes();

            boolean hasAdAttributionKitSupported();

            boolean hasBuiltSdkVersion();

            boolean hasBundleVersionFull();

            boolean hasCanMakePayments();

            boolean hasScreenScale();

            boolean hasSimulator();

            boolean hasSystemBootTime();

            boolean hasUserInterfaceIdiom();

            boolean hasXcodeBuildVersion();

            boolean hasXcodeSdkBuildVersion();

            boolean hasXcodeVersion();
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
                ANDROID = new PlatformSpecificCase("ANDROID", 0, 19);
                IOS = new PlatformSpecificCase("IOS", 1, 20);
                WEB = new PlatformSpecificCase("WEB", 2, 24);
                PLATFORMSPECIFIC_NOT_SET = new PlatformSpecificCase("PLATFORMSPECIFIC_NOT_SET", 3, 0);
                $VALUES = $values();
            }

            private PlatformSpecificCase(String r3, int r4, int r5) {
                super(r3, r4);
                this.value = r5;
            }

            public static PlatformSpecificCase forNumber(int r3) {
                if (r3 == 0) goto L18;
                if (r3 == 24) goto L16;
                if (r3 == 19) goto L14;
                if (r3 == 20) goto L12;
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

        public static final enum UserInterfaceIdiom extends Enum<UserInterfaceIdiom> implements Internal.EnumLite {
            private static final /* synthetic */ UserInterfaceIdiom[] $VALUES = null;
            public static final UserInterfaceIdiom UNRECOGNIZED = null;
            public static final UserInterfaceIdiom USER_INTERFACE_IDIOM_CARPLAY = null;
            public static final int USER_INTERFACE_IDIOM_CARPLAY_VALUE = 4;
            public static final UserInterfaceIdiom USER_INTERFACE_IDIOM_MAC = null;
            public static final int USER_INTERFACE_IDIOM_MAC_VALUE = 5;
            public static final UserInterfaceIdiom USER_INTERFACE_IDIOM_PAD = null;
            public static final int USER_INTERFACE_IDIOM_PAD_VALUE = 2;
            public static final UserInterfaceIdiom USER_INTERFACE_IDIOM_PHONE = null;
            public static final int USER_INTERFACE_IDIOM_PHONE_VALUE = 1;
            public static final UserInterfaceIdiom USER_INTERFACE_IDIOM_TV = null;
            public static final int USER_INTERFACE_IDIOM_TV_VALUE = 3;
            public static final UserInterfaceIdiom USER_INTERFACE_IDIOM_UNSPECIFIED = null;
            public static final int USER_INTERFACE_IDIOM_UNSPECIFIED_VALUE = 0;
            public static final UserInterfaceIdiom USER_INTERFACE_IDIOM_VISION = null;
            public static final int USER_INTERFACE_IDIOM_VISION_VALUE = 6;
            private static final Internal.EnumLiteMap<UserInterfaceIdiom> internalValueMap = null;
            private final int value;

            private static final class UserInterfaceIdiomVerifier implements Internal.EnumVerifier {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                static final Internal.EnumVerifier f81887a = null;

                static {
                    f81887a = new UserInterfaceIdiomVerifier();
                }

                private UserInterfaceIdiomVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int r3) {
                    if (UserInterfaceIdiom.forNumber(r3) == null) goto L6;
                    return true;
                L6:
                    return false;
                }
            }

            private static /* synthetic */ UserInterfaceIdiom[] $values() {
                return new UserInterfaceIdiom[]{USER_INTERFACE_IDIOM_UNSPECIFIED, USER_INTERFACE_IDIOM_PHONE, USER_INTERFACE_IDIOM_PAD, USER_INTERFACE_IDIOM_TV, USER_INTERFACE_IDIOM_CARPLAY, USER_INTERFACE_IDIOM_MAC, USER_INTERFACE_IDIOM_VISION, UNRECOGNIZED};
            }

            static {
                USER_INTERFACE_IDIOM_UNSPECIFIED = new UserInterfaceIdiom("USER_INTERFACE_IDIOM_UNSPECIFIED", 0, 0);
                USER_INTERFACE_IDIOM_PHONE = new UserInterfaceIdiom("USER_INTERFACE_IDIOM_PHONE", 1, 1);
                USER_INTERFACE_IDIOM_PAD = new UserInterfaceIdiom("USER_INTERFACE_IDIOM_PAD", 2, 2);
                USER_INTERFACE_IDIOM_TV = new UserInterfaceIdiom("USER_INTERFACE_IDIOM_TV", 3, 3);
                USER_INTERFACE_IDIOM_CARPLAY = new UserInterfaceIdiom("USER_INTERFACE_IDIOM_CARPLAY", 4, 4);
                USER_INTERFACE_IDIOM_MAC = new UserInterfaceIdiom("USER_INTERFACE_IDIOM_MAC", 5, 5);
                USER_INTERFACE_IDIOM_VISION = new UserInterfaceIdiom("USER_INTERFACE_IDIOM_VISION", 6, 6);
                UNRECOGNIZED = new UserInterfaceIdiom("UNRECOGNIZED", 7, -1);
                $VALUES = $values();
                internalValueMap = new AnonymousClass1();
            }

            private UserInterfaceIdiom(String r3, int r4, int r5) {
                super(r3, r4);
                this.value = r5;
            }

            public static UserInterfaceIdiom forNumber(int r3) {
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
                return USER_INTERFACE_IDIOM_VISION;
            L8:
                return USER_INTERFACE_IDIOM_MAC;
            L10:
                return USER_INTERFACE_IDIOM_CARPLAY;
            L12:
                return USER_INTERFACE_IDIOM_TV;
            L14:
                return USER_INTERFACE_IDIOM_PAD;
            L16:
                return USER_INTERFACE_IDIOM_PHONE;
            L18:
                return USER_INTERFACE_IDIOM_UNSPECIFIED;
            }

            public static Internal.EnumLiteMap<UserInterfaceIdiom> internalGetValueMap() {
                return internalValueMap;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return UserInterfaceIdiomVerifier.f81887a;
            }

            public static UserInterfaceIdiom valueOf(String r3) {
                return (UserInterfaceIdiom) Enum.valueOf(UserInterfaceIdiom.class, r3);
            }

            public static UserInterfaceIdiom[] values() {
                return (UserInterfaceIdiom[]) $VALUES.clone();
            }

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                if (this == UNRECOGNIZED) goto L7;
                return this.value;
            L7:
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            @Deprecated
            public static UserInterfaceIdiom valueOf(int r3) {
                return forNumber(r3);
            }
        }

        public static final class Web extends GeneratedMessageLite<Web, Builder> implements WebOrBuilder {
            public static final int BROWSER_FIELD_NUMBER = 1;
            public static final int BROWSER_VERSION_FIELD_NUMBER = 2;
            private static final Web DEFAULT_INSTANCE = null;
            private static volatile Parser<Web> PARSER = null;
            public static final int USER_AGENT_DATA_MOBILE_FIELD_NUMBER = 4;
            public static final int USER_AGENT_DATA_PLATFORM_FIELD_NUMBER = 3;
            public static final int WEBGL_RENDERER_FIELD_NUMBER = 6;
            public static final int WEBGL_VENDOR_FIELD_NUMBER = 5;
            private int bitField0_;
            private String browserVersion_;
            private String browser_;
            private boolean userAgentDataMobile_;
            private String userAgentDataPlatform_;
            private String webglRenderer_;
            private String webglVendor_;

            public static final class Builder extends GeneratedMessageLite.Builder<Web, Builder> implements WebOrBuilder {
                /* synthetic */ Builder(AnonymousClass1 r3) {
                    this();
                }

                public Builder clearBrowser() {
                    copyOnWrite();
                    Web.access$9500((Web) this.instance);
                    return this;
                }

                public Builder clearBrowserVersion() {
                    copyOnWrite();
                    Web.access$9800((Web) this.instance);
                    return this;
                }

                public Builder clearUserAgentDataMobile() {
                    copyOnWrite();
                    Web.access$10400((Web) this.instance);
                    return this;
                }

                public Builder clearUserAgentDataPlatform() {
                    copyOnWrite();
                    Web.access$10100((Web) this.instance);
                    return this;
                }

                public Builder clearWebglRenderer() {
                    copyOnWrite();
                    Web.access$10900((Web) this.instance);
                    return this;
                }

                public Builder clearWebglVendor() {
                    copyOnWrite();
                    Web.access$10600((Web) this.instance);
                    return this;
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
                public String getBrowser() {
                    return ((Web) this.instance).getBrowser();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
                public ByteString getBrowserBytes() {
                    return ((Web) this.instance).getBrowserBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
                public String getBrowserVersion() {
                    return ((Web) this.instance).getBrowserVersion();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
                public ByteString getBrowserVersionBytes() {
                    return ((Web) this.instance).getBrowserVersionBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
                public boolean getUserAgentDataMobile() {
                    return ((Web) this.instance).getUserAgentDataMobile();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
                public String getUserAgentDataPlatform() {
                    return ((Web) this.instance).getUserAgentDataPlatform();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
                public ByteString getUserAgentDataPlatformBytes() {
                    return ((Web) this.instance).getUserAgentDataPlatformBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
                public String getWebglRenderer() {
                    return ((Web) this.instance).getWebglRenderer();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
                public ByteString getWebglRendererBytes() {
                    return ((Web) this.instance).getWebglRendererBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
                public String getWebglVendor() {
                    return ((Web) this.instance).getWebglVendor();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
                public ByteString getWebglVendorBytes() {
                    return ((Web) this.instance).getWebglVendorBytes();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
                public boolean hasBrowser() {
                    return ((Web) this.instance).hasBrowser();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
                public boolean hasBrowserVersion() {
                    return ((Web) this.instance).hasBrowserVersion();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
                public boolean hasUserAgentDataMobile() {
                    return ((Web) this.instance).hasUserAgentDataMobile();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
                public boolean hasUserAgentDataPlatform() {
                    return ((Web) this.instance).hasUserAgentDataPlatform();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
                public boolean hasWebglRenderer() {
                    return ((Web) this.instance).hasWebglRenderer();
                }

                @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
                public boolean hasWebglVendor() {
                    return ((Web) this.instance).hasWebglVendor();
                }

                public Builder setBrowser(String r3) {
                    copyOnWrite();
                    Web.access$9400((Web) this.instance, r3);
                    return this;
                }

                public Builder setBrowserBytes(ByteString r3) {
                    copyOnWrite();
                    Web.access$9600((Web) this.instance, r3);
                    return this;
                }

                public Builder setBrowserVersion(String r3) {
                    copyOnWrite();
                    Web.access$9700((Web) this.instance, r3);
                    return this;
                }

                public Builder setBrowserVersionBytes(ByteString r3) {
                    copyOnWrite();
                    Web.access$9900((Web) this.instance, r3);
                    return this;
                }

                public Builder setUserAgentDataMobile(boolean r3) {
                    copyOnWrite();
                    Web.access$10300((Web) this.instance, r3);
                    return this;
                }

                public Builder setUserAgentDataPlatform(String r3) {
                    copyOnWrite();
                    Web.access$10000((Web) this.instance, r3);
                    return this;
                }

                public Builder setUserAgentDataPlatformBytes(ByteString r3) {
                    copyOnWrite();
                    Web.access$10200((Web) this.instance, r3);
                    return this;
                }

                public Builder setWebglRenderer(String r3) {
                    copyOnWrite();
                    Web.access$10800((Web) this.instance, r3);
                    return this;
                }

                public Builder setWebglRendererBytes(ByteString r3) {
                    copyOnWrite();
                    Web.access$11000((Web) this.instance, r3);
                    return this;
                }

                public Builder setWebglVendor(String r3) {
                    copyOnWrite();
                    Web.access$10500((Web) this.instance, r3);
                    return this;
                }

                public Builder setWebglVendorBytes(ByteString r3) {
                    copyOnWrite();
                    Web.access$10700((Web) this.instance, r3);
                    return this;
                }

                private Builder() {
                    super(Web.access$9300());
                }
            }

            static {
                Web r3 = new Web();
                DEFAULT_INSTANCE = r3;
                GeneratedMessageLite.registerDefaultInstance(Web.class, r3);
            }

            private Web() {
                this.browser_ = "";
                this.browserVersion_ = "";
                this.userAgentDataPlatform_ = "";
                this.webglVendor_ = "";
                this.webglRenderer_ = "";
            }

            static /* synthetic */ void access$10000(Web r3, String r4) {
                r3.setUserAgentDataPlatform(r4);
            }

            static /* synthetic */ void access$10100(Web r3) {
                r3.clearUserAgentDataPlatform();
            }

            static /* synthetic */ void access$10200(Web r3, ByteString r4) {
                r3.setUserAgentDataPlatformBytes(r4);
            }

            static /* synthetic */ void access$10300(Web r3, boolean r4) {
                r3.setUserAgentDataMobile(r4);
            }

            static /* synthetic */ void access$10400(Web r3) {
                r3.clearUserAgentDataMobile();
            }

            static /* synthetic */ void access$10500(Web r3, String r4) {
                r3.setWebglVendor(r4);
            }

            static /* synthetic */ void access$10600(Web r3) {
                r3.clearWebglVendor();
            }

            static /* synthetic */ void access$10700(Web r3, ByteString r4) {
                r3.setWebglVendorBytes(r4);
            }

            static /* synthetic */ void access$10800(Web r3, String r4) {
                r3.setWebglRenderer(r4);
            }

            static /* synthetic */ void access$10900(Web r3) {
                r3.clearWebglRenderer();
            }

            static /* synthetic */ void access$11000(Web r3, ByteString r4) {
                r3.setWebglRendererBytes(r4);
            }

            static /* synthetic */ Web access$9300() {
                return DEFAULT_INSTANCE;
            }

            static /* synthetic */ void access$9400(Web r3, String r4) {
                r3.setBrowser(r4);
            }

            static /* synthetic */ void access$9500(Web r3) {
                r3.clearBrowser();
            }

            static /* synthetic */ void access$9600(Web r3, ByteString r4) {
                r3.setBrowserBytes(r4);
            }

            static /* synthetic */ void access$9700(Web r3, String r4) {
                r3.setBrowserVersion(r4);
            }

            static /* synthetic */ void access$9800(Web r3) {
                r3.clearBrowserVersion();
            }

            static /* synthetic */ void access$9900(Web r3, ByteString r4) {
                r3.setBrowserVersionBytes(r4);
            }

            private void clearBrowser() {
                this.bitField0_ &= -2;
                this.browser_ = getDefaultInstance().getBrowser();
            }

            private void clearBrowserVersion() {
                this.bitField0_ &= -3;
                this.browserVersion_ = getDefaultInstance().getBrowserVersion();
            }

            private void clearUserAgentDataMobile() {
                this.bitField0_ &= -9;
                this.userAgentDataMobile_ = false;
            }

            private void clearUserAgentDataPlatform() {
                this.bitField0_ &= -5;
                this.userAgentDataPlatform_ = getDefaultInstance().getUserAgentDataPlatform();
            }

            private void clearWebglRenderer() {
                this.bitField0_ &= -33;
                this.webglRenderer_ = getDefaultInstance().getWebglRenderer();
            }

            private void clearWebglVendor() {
                this.bitField0_ &= -17;
                this.webglVendor_ = getDefaultInstance().getWebglVendor();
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

            private void setBrowser(String r3) {
                r3.getClass();
                this.bitField0_ |= 1;
                this.browser_ = r3;
            }

            private void setBrowserBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.browser_ = r3.toStringUtf8();
                this.bitField0_ |= 1;
            }

            private void setBrowserVersion(String r3) {
                r3.getClass();
                this.bitField0_ |= 2;
                this.browserVersion_ = r3;
            }

            private void setBrowserVersionBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.browserVersion_ = r3.toStringUtf8();
                this.bitField0_ |= 2;
            }

            private void setUserAgentDataMobile(boolean r3) {
                this.bitField0_ |= 8;
                this.userAgentDataMobile_ = r3;
            }

            private void setUserAgentDataPlatform(String r3) {
                r3.getClass();
                this.bitField0_ |= 4;
                this.userAgentDataPlatform_ = r3;
            }

            private void setUserAgentDataPlatformBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.userAgentDataPlatform_ = r3.toStringUtf8();
                this.bitField0_ |= 4;
            }

            private void setWebglRenderer(String r3) {
                r3.getClass();
                this.bitField0_ |= 32;
                this.webglRenderer_ = r3;
            }

            private void setWebglRendererBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.webglRenderer_ = r3.toStringUtf8();
                this.bitField0_ |= 32;
            }

            private void setWebglVendor(String r3) {
                r3.getClass();
                this.bitField0_ |= 16;
                this.webglVendor_ = r3;
            }

            private void setWebglVendorBytes(ByteString r3) {
                AbstractMessageLite.checkByteStringIsUtf8(r3);
                this.webglVendor_ = r3.toStringUtf8();
                this.bitField0_ |= 16;
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r8, Object r9, Object r10) {
                AnonymousClass1 r11 = null;
                switch(AnonymousClass1.f81886a[r8.ordinal()]) {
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
                return GeneratedMessageLite.newMessageInfo(r14, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ለ\u0002\u0004ဇ\u0003\u0005ለ\u0004\u0006ለ\u0005", new Object[]{"bitField0_", "browser_", "browserVersion_", "userAgentDataPlatform_", "userAgentDataMobile_", "webglVendor_", "webglRenderer_"});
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

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
            public String getBrowser() {
                return this.browser_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
            public ByteString getBrowserBytes() {
                return ByteString.copyFromUtf8(this.browser_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
            public String getBrowserVersion() {
                return this.browserVersion_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
            public ByteString getBrowserVersionBytes() {
                return ByteString.copyFromUtf8(this.browserVersion_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
            public boolean getUserAgentDataMobile() {
                return this.userAgentDataMobile_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
            public String getUserAgentDataPlatform() {
                return this.userAgentDataPlatform_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
            public ByteString getUserAgentDataPlatformBytes() {
                return ByteString.copyFromUtf8(this.userAgentDataPlatform_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
            public String getWebglRenderer() {
                return this.webglRenderer_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
            public ByteString getWebglRendererBytes() {
                return ByteString.copyFromUtf8(this.webglRenderer_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
            public String getWebglVendor() {
                return this.webglVendor_;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
            public ByteString getWebglVendorBytes() {
                return ByteString.copyFromUtf8(this.webglVendor_);
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
            public boolean hasBrowser() {
                if ((this.bitField0_ & 1) == 0) goto L5;
                return true;
            L5:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
            public boolean hasBrowserVersion() {
                if ((this.bitField0_ & 2) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
            public boolean hasUserAgentDataMobile() {
                if ((this.bitField0_ & 8) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
            public boolean hasUserAgentDataPlatform() {
                if ((this.bitField0_ & 4) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
            public boolean hasWebglRenderer() {
                if ((this.bitField0_ & 32) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo.WebOrBuilder
            public boolean hasWebglVendor() {
                if ((this.bitField0_ & 16) == 0) goto L6;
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
            String getBrowser();

            ByteString getBrowserBytes();

            String getBrowserVersion();

            ByteString getBrowserVersionBytes();

            boolean getUserAgentDataMobile();

            String getUserAgentDataPlatform();

            ByteString getUserAgentDataPlatformBytes();

            String getWebglRenderer();

            ByteString getWebglRendererBytes();

            String getWebglVendor();

            ByteString getWebglVendorBytes();

            boolean hasBrowser();

            boolean hasBrowserVersion();

            boolean hasUserAgentDataMobile();

            boolean hasUserAgentDataPlatform();

            boolean hasWebglRenderer();

            boolean hasWebglVendor();
        }

        static {
            StaticDeviceInfo r3 = new StaticDeviceInfo();
            DEFAULT_INSTANCE = r3;
            GeneratedMessageLite.registerDefaultInstance(StaticDeviceInfo.class, r3);
        }

        private StaticDeviceInfo() {
            this.platformSpecificCase_ = 0;
            this.bundleId_ = "";
            this.bundleVersion_ = "";
            this.osVersion_ = "";
            this.deviceMake_ = "";
            this.deviceModel_ = "";
            this.webviewUa_ = "";
            this.stores_ = GeneratedMessageLite.emptyProtobufList();
            this.cpuModel_ = "";
            this.gpuModel_ = "";
            this.keyboardLanguages_ = GeneratedMessageLite.emptyProtobufList();
        }

        static /* synthetic */ StaticDeviceInfo access$11200() {
            return DEFAULT_INSTANCE;
        }

        static /* synthetic */ void access$11300(StaticDeviceInfo r3) {
            r3.clearPlatformSpecific();
        }

        static /* synthetic */ void access$11400(StaticDeviceInfo r3, String r4) {
            r3.setBundleId(r4);
        }

        static /* synthetic */ void access$11500(StaticDeviceInfo r3) {
            r3.clearBundleId();
        }

        static /* synthetic */ void access$11600(StaticDeviceInfo r3, ByteString r4) {
            r3.setBundleIdBytes(r4);
        }

        static /* synthetic */ void access$11700(StaticDeviceInfo r3, String r4) {
            r3.setBundleVersion(r4);
        }

        static /* synthetic */ void access$11800(StaticDeviceInfo r3) {
            r3.clearBundleVersion();
        }

        static /* synthetic */ void access$11900(StaticDeviceInfo r3, ByteString r4) {
            r3.setBundleVersionBytes(r4);
        }

        static /* synthetic */ void access$12000(StaticDeviceInfo r3, boolean r4) {
            r3.setAppDebuggable(r4);
        }

        static /* synthetic */ void access$12100(StaticDeviceInfo r3) {
            r3.clearAppDebuggable();
        }

        static /* synthetic */ void access$12200(StaticDeviceInfo r3, boolean r4) {
            r3.setRooted(r4);
        }

        static /* synthetic */ void access$12300(StaticDeviceInfo r3) {
            r3.clearRooted();
        }

        static /* synthetic */ void access$12400(StaticDeviceInfo r3, String r4) {
            r3.setOsVersion(r4);
        }

        static /* synthetic */ void access$12500(StaticDeviceInfo r3) {
            r3.clearOsVersion();
        }

        static /* synthetic */ void access$12600(StaticDeviceInfo r3, ByteString r4) {
            r3.setOsVersionBytes(r4);
        }

        static /* synthetic */ void access$12700(StaticDeviceInfo r3, String r4) {
            r3.setDeviceMake(r4);
        }

        static /* synthetic */ void access$12800(StaticDeviceInfo r3) {
            r3.clearDeviceMake();
        }

        static /* synthetic */ void access$12900(StaticDeviceInfo r3, ByteString r4) {
            r3.setDeviceMakeBytes(r4);
        }

        static /* synthetic */ void access$13000(StaticDeviceInfo r3, String r4) {
            r3.setDeviceModel(r4);
        }

        static /* synthetic */ void access$13100(StaticDeviceInfo r3) {
            r3.clearDeviceModel();
        }

        static /* synthetic */ void access$13200(StaticDeviceInfo r3, ByteString r4) {
            r3.setDeviceModelBytes(r4);
        }

        static /* synthetic */ void access$13300(StaticDeviceInfo r3, String r4) {
            r3.setWebviewUa(r4);
        }

        static /* synthetic */ void access$13400(StaticDeviceInfo r3) {
            r3.clearWebviewUa();
        }

        static /* synthetic */ void access$13500(StaticDeviceInfo r3, ByteString r4) {
            r3.setWebviewUaBytes(r4);
        }

        static /* synthetic */ void access$13600(StaticDeviceInfo r3, int r4) {
            r3.setScreenDensity(r4);
        }

        static /* synthetic */ void access$13700(StaticDeviceInfo r3) {
            r3.clearScreenDensity();
        }

        static /* synthetic */ void access$13800(StaticDeviceInfo r3, int r4) {
            r3.setScreenWidth(r4);
        }

        static /* synthetic */ void access$13900(StaticDeviceInfo r3) {
            r3.clearScreenWidth();
        }

        static /* synthetic */ void access$14000(StaticDeviceInfo r3, int r4) {
            r3.setScreenHeight(r4);
        }

        static /* synthetic */ void access$14100(StaticDeviceInfo r3) {
            r3.clearScreenHeight();
        }

        static /* synthetic */ void access$14200(StaticDeviceInfo r3, int r4) {
            r3.setScreenSize(r4);
        }

        static /* synthetic */ void access$14300(StaticDeviceInfo r3) {
            r3.clearScreenSize();
        }

        static /* synthetic */ void access$14400(StaticDeviceInfo r3, int r4, String r5) {
            r3.setStores(r4, r5);
        }

        static /* synthetic */ void access$14500(StaticDeviceInfo r3, String r4) {
            r3.addStores(r4);
        }

        static /* synthetic */ void access$14600(StaticDeviceInfo r3, Iterable r4) {
            r3.addAllStores(r4);
        }

        static /* synthetic */ void access$14700(StaticDeviceInfo r3) {
            r3.clearStores();
        }

        static /* synthetic */ void access$14800(StaticDeviceInfo r3, ByteString r4) {
            r3.addStoresBytes(r4);
        }

        static /* synthetic */ void access$14900(StaticDeviceInfo r3, long r4) {
            r3.setTotalDiskSpace(r4);
        }

        static /* synthetic */ void access$15000(StaticDeviceInfo r3) {
            r3.clearTotalDiskSpace();
        }

        static /* synthetic */ void access$15100(StaticDeviceInfo r3, long r4) {
            r3.setTotalRamMemory(r4);
        }

        static /* synthetic */ void access$15200(StaticDeviceInfo r3) {
            r3.clearTotalRamMemory();
        }

        static /* synthetic */ void access$15300(StaticDeviceInfo r3, String r4) {
            r3.setCpuModel(r4);
        }

        static /* synthetic */ void access$15400(StaticDeviceInfo r3) {
            r3.clearCpuModel();
        }

        static /* synthetic */ void access$15500(StaticDeviceInfo r3, ByteString r4) {
            r3.setCpuModelBytes(r4);
        }

        static /* synthetic */ void access$15600(StaticDeviceInfo r3, long r4) {
            r3.setCpuCount(r4);
        }

        static /* synthetic */ void access$15700(StaticDeviceInfo r3) {
            r3.clearCpuCount();
        }

        static /* synthetic */ void access$15800(StaticDeviceInfo r3, String r4) {
            r3.setGpuModel(r4);
        }

        static /* synthetic */ void access$15900(StaticDeviceInfo r3) {
            r3.clearGpuModel();
        }

        static /* synthetic */ void access$16000(StaticDeviceInfo r3, ByteString r4) {
            r3.setGpuModelBytes(r4);
        }

        static /* synthetic */ void access$16100(StaticDeviceInfo r3, boolean r4) {
            r3.setMadeWithUnity(r4);
        }

        static /* synthetic */ void access$16200(StaticDeviceInfo r3) {
            r3.clearMadeWithUnity();
        }

        static /* synthetic */ void access$16300(StaticDeviceInfo r3, int r4, String r5) {
            r3.setKeyboardLanguages(r4, r5);
        }

        static /* synthetic */ void access$16400(StaticDeviceInfo r3, String r4) {
            r3.addKeyboardLanguages(r4);
        }

        static /* synthetic */ void access$16500(StaticDeviceInfo r3, Iterable r4) {
            r3.addAllKeyboardLanguages(r4);
        }

        static /* synthetic */ void access$16600(StaticDeviceInfo r3) {
            r3.clearKeyboardLanguages();
        }

        static /* synthetic */ void access$16700(StaticDeviceInfo r3, ByteString r4) {
            r3.addKeyboardLanguagesBytes(r4);
        }

        static /* synthetic */ void access$16800(StaticDeviceInfo r3, long r4) {
            r3.setTotalDiskSpaceBytes(r4);
        }

        static /* synthetic */ void access$16900(StaticDeviceInfo r3) {
            r3.clearTotalDiskSpaceBytes();
        }

        static /* synthetic */ void access$17000(StaticDeviceInfo r3, Android r4) {
            r3.setAndroid(r4);
        }

        static /* synthetic */ void access$17100(StaticDeviceInfo r3, Android r4) {
            r3.mergeAndroid(r4);
        }

        static /* synthetic */ void access$17200(StaticDeviceInfo r3) {
            r3.clearAndroid();
        }

        static /* synthetic */ void access$17300(StaticDeviceInfo r3, Ios r4) {
            r3.setIos(r4);
        }

        static /* synthetic */ void access$17400(StaticDeviceInfo r3, Ios r4) {
            r3.mergeIos(r4);
        }

        static /* synthetic */ void access$17500(StaticDeviceInfo r3) {
            r3.clearIos();
        }

        static /* synthetic */ void access$17600(StaticDeviceInfo r3, Web r4) {
            r3.setWeb(r4);
        }

        static /* synthetic */ void access$17700(StaticDeviceInfo r3, Web r4) {
            r3.mergeWeb(r4);
        }

        static /* synthetic */ void access$17800(StaticDeviceInfo r3) {
            r3.clearWeb();
        }

        private void addAllKeyboardLanguages(Iterable<String> r3) {
            ensureKeyboardLanguagesIsMutable();
            AbstractMessageLite.addAll(r3, this.keyboardLanguages_);
        }

        private void addAllStores(Iterable<String> r3) {
            ensureStoresIsMutable();
            AbstractMessageLite.addAll(r3, this.stores_);
        }

        private void addKeyboardLanguages(String r3) {
            r3.getClass();
            ensureKeyboardLanguagesIsMutable();
            this.keyboardLanguages_.add(r3);
        }

        private void addKeyboardLanguagesBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            ensureKeyboardLanguagesIsMutable();
            this.keyboardLanguages_.add(r3.toStringUtf8());
        }

        private void addStores(String r3) {
            r3.getClass();
            ensureStoresIsMutable();
            this.stores_.add(r3);
        }

        private void addStoresBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            ensureStoresIsMutable();
            this.stores_.add(r3.toStringUtf8());
        }

        private void clearAndroid() {
            if (this.platformSpecificCase_ != 19) goto L6;
            this.platformSpecificCase_ = 0;
            this.platformSpecific_ = null;
            return;
        }

        private void clearAppDebuggable() {
            this.bitField0_ &= -5;
            this.appDebuggable_ = false;
        }

        private void clearBundleId() {
            this.bitField0_ &= -2;
            this.bundleId_ = getDefaultInstance().getBundleId();
        }

        private void clearBundleVersion() {
            this.bitField0_ &= -3;
            this.bundleVersion_ = getDefaultInstance().getBundleVersion();
        }

        private void clearCpuCount() {
            this.bitField0_ &= -32769;
            this.cpuCount_ = 0;
        }

        private void clearCpuModel() {
            this.bitField0_ &= -16385;
            this.cpuModel_ = getDefaultInstance().getCpuModel();
        }

        private void clearDeviceMake() {
            this.bitField0_ &= -33;
            this.deviceMake_ = getDefaultInstance().getDeviceMake();
        }

        private void clearDeviceModel() {
            this.bitField0_ &= -65;
            this.deviceModel_ = getDefaultInstance().getDeviceModel();
        }

        private void clearGpuModel() {
            this.bitField0_ &= -65537;
            this.gpuModel_ = getDefaultInstance().getGpuModel();
        }

        private void clearIos() {
            if (this.platformSpecificCase_ != 20) goto L6;
            this.platformSpecificCase_ = 0;
            this.platformSpecific_ = null;
            return;
        }

        private void clearKeyboardLanguages() {
            this.keyboardLanguages_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void clearMadeWithUnity() {
            this.bitField0_ &= -131073;
            this.madeWithUnity_ = false;
        }

        private void clearOsVersion() {
            this.bitField0_ &= -17;
            this.osVersion_ = getDefaultInstance().getOsVersion();
        }

        private void clearPlatformSpecific() {
            this.platformSpecificCase_ = 0;
            this.platformSpecific_ = null;
        }

        private void clearRooted() {
            this.bitField0_ &= -9;
            this.rooted_ = false;
        }

        private void clearScreenDensity() {
            this.bitField0_ &= -257;
            this.screenDensity_ = 0;
        }

        private void clearScreenHeight() {
            this.bitField0_ &= -1025;
            this.screenHeight_ = 0;
        }

        private void clearScreenSize() {
            this.bitField0_ &= -2049;
            this.screenSize_ = 0;
        }

        private void clearScreenWidth() {
            this.bitField0_ &= -513;
            this.screenWidth_ = 0;
        }

        private void clearStores() {
            this.stores_ = GeneratedMessageLite.emptyProtobufList();
        }

        private void clearTotalDiskSpace() {
            this.bitField0_ &= -4097;
            this.totalDiskSpace_ = 0;
        }

        private void clearTotalDiskSpaceBytes() {
            this.bitField0_ &= -262145;
            this.totalDiskSpaceBytes_ = 0;
        }

        private void clearTotalRamMemory() {
            this.bitField0_ &= -8193;
            this.totalRamMemory_ = 0;
        }

        private void clearWeb() {
            if (this.platformSpecificCase_ != 24) goto L6;
            this.platformSpecificCase_ = 0;
            this.platformSpecific_ = null;
            return;
        }

        private void clearWebviewUa() {
            this.bitField0_ &= -129;
            this.webviewUa_ = getDefaultInstance().getWebviewUa();
        }

        private void ensureKeyboardLanguagesIsMutable() {
            Internal.ProtobufList<String> r3 = this.keyboardLanguages_;
            if (r3.isModifiable() == true) goto L6;
            this.keyboardLanguages_ = GeneratedMessageLite.mutableCopy(r3);
            return;
        }

        private void ensureStoresIsMutable() {
            Internal.ProtobufList<String> r3 = this.stores_;
            if (r3.isModifiable() == true) goto L6;
            this.stores_ = GeneratedMessageLite.mutableCopy(r3);
            return;
        }

        public static StaticDeviceInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private void mergeAndroid(Android r4) {
            r4.getClass();
            if (this.platformSpecificCase_ == 19) goto L5;
        L7:
            this.platformSpecific_ = r4;
        L8:
            this.platformSpecificCase_ = 19;
            return;
        L5:
            if (this.platformSpecific_ == Android.getDefaultInstance()) goto L7;
            this.platformSpecific_ = Android.newBuilder((Android) this.platformSpecific_).mergeFrom(r4).buildPartial();
            goto L8
        }

        private void mergeIos(Ios r4) {
            r4.getClass();
            if (this.platformSpecificCase_ == 20) goto L5;
        L7:
            this.platformSpecific_ = r4;
        L8:
            this.platformSpecificCase_ = 20;
            return;
        L5:
            if (this.platformSpecific_ == Ios.getDefaultInstance()) goto L7;
            this.platformSpecific_ = Ios.newBuilder((Ios) this.platformSpecific_).mergeFrom(r4).buildPartial();
            goto L8
        }

        private void mergeWeb(Web r4) {
            r4.getClass();
            if (this.platformSpecificCase_ == 24) goto L5;
        L7:
            this.platformSpecific_ = r4;
        L8:
            this.platformSpecificCase_ = 24;
            return;
        L5:
            if (this.platformSpecific_ == Web.getDefaultInstance()) goto L7;
            this.platformSpecific_ = Web.newBuilder((Web) this.platformSpecific_).mergeFrom(r4).buildPartial();
            goto L8
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static StaticDeviceInfo parseDelimitedFrom(InputStream r3) throws IOException {
            return (StaticDeviceInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3);
        }

        public static StaticDeviceInfo parseFrom(ByteBuffer r3) throws InvalidProtocolBufferException {
            return (StaticDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static Parser<StaticDeviceInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setAndroid(Android r3) {
            r3.getClass();
            this.platformSpecific_ = r3;
            this.platformSpecificCase_ = 19;
        }

        private void setAppDebuggable(boolean r3) {
            this.bitField0_ |= 4;
            this.appDebuggable_ = r3;
        }

        private void setBundleId(String r3) {
            r3.getClass();
            this.bitField0_ |= 1;
            this.bundleId_ = r3;
        }

        private void setBundleIdBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.bundleId_ = r3.toStringUtf8();
            this.bitField0_ |= 1;
        }

        private void setBundleVersion(String r3) {
            r3.getClass();
            this.bitField0_ |= 2;
            this.bundleVersion_ = r3;
        }

        private void setBundleVersionBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.bundleVersion_ = r3.toStringUtf8();
            this.bitField0_ |= 2;
        }

        private void setCpuCount(long r3) {
            this.bitField0_ |= 32768;
            this.cpuCount_ = r3;
        }

        private void setCpuModel(String r3) {
            r3.getClass();
            this.bitField0_ |= 16384;
            this.cpuModel_ = r3;
        }

        private void setCpuModelBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.cpuModel_ = r3.toStringUtf8();
            this.bitField0_ |= 16384;
        }

        private void setDeviceMake(String r3) {
            r3.getClass();
            this.bitField0_ |= 32;
            this.deviceMake_ = r3;
        }

        private void setDeviceMakeBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.deviceMake_ = r3.toStringUtf8();
            this.bitField0_ |= 32;
        }

        private void setDeviceModel(String r3) {
            r3.getClass();
            this.bitField0_ |= 64;
            this.deviceModel_ = r3;
        }

        private void setDeviceModelBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.deviceModel_ = r3.toStringUtf8();
            this.bitField0_ |= 64;
        }

        private void setGpuModel(String r3) {
            r3.getClass();
            this.bitField0_ |= 65536;
            this.gpuModel_ = r3;
        }

        private void setGpuModelBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.gpuModel_ = r3.toStringUtf8();
            this.bitField0_ |= 65536;
        }

        private void setIos(Ios r3) {
            r3.getClass();
            this.platformSpecific_ = r3;
            this.platformSpecificCase_ = 20;
        }

        private void setKeyboardLanguages(int r3, String r4) {
            r4.getClass();
            ensureKeyboardLanguagesIsMutable();
            this.keyboardLanguages_.set(r3, r4);
        }

        private void setMadeWithUnity(boolean r3) {
            this.bitField0_ |= 131072;
            this.madeWithUnity_ = r3;
        }

        private void setOsVersion(String r3) {
            r3.getClass();
            this.bitField0_ |= 16;
            this.osVersion_ = r3;
        }

        private void setOsVersionBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.osVersion_ = r3.toStringUtf8();
            this.bitField0_ |= 16;
        }

        private void setRooted(boolean r3) {
            this.bitField0_ |= 8;
            this.rooted_ = r3;
        }

        private void setScreenDensity(int r3) {
            this.bitField0_ |= 256;
            this.screenDensity_ = r3;
        }

        private void setScreenHeight(int r3) {
            this.bitField0_ |= 1024;
            this.screenHeight_ = r3;
        }

        private void setScreenSize(int r3) {
            this.bitField0_ |= 2048;
            this.screenSize_ = r3;
        }

        private void setScreenWidth(int r3) {
            this.bitField0_ |= 512;
            this.screenWidth_ = r3;
        }

        private void setStores(int r3, String r4) {
            r4.getClass();
            ensureStoresIsMutable();
            this.stores_.set(r3, r4);
        }

        private void setTotalDiskSpace(long r3) {
            this.bitField0_ |= 4096;
            this.totalDiskSpace_ = r3;
        }

        private void setTotalDiskSpaceBytes(long r3) {
            this.bitField0_ |= 262144;
            this.totalDiskSpaceBytes_ = r3;
        }

        private void setTotalRamMemory(long r3) {
            this.bitField0_ |= 8192;
            this.totalRamMemory_ = r3;
        }

        private void setWeb(Web r3) {
            r3.getClass();
            this.platformSpecific_ = r3;
            this.platformSpecificCase_ = 24;
        }

        private void setWebviewUa(String r3) {
            r3.getClass();
            this.bitField0_ |= 128;
            this.webviewUa_ = r3;
        }

        private void setWebviewUaBytes(ByteString r3) {
            AbstractMessageLite.checkByteStringIsUtf8(r3);
            this.webviewUa_ = r3.toStringUtf8();
            this.bitField0_ |= 128;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke r30, Object r31, Object r32) {
            AnonymousClass1 r3 = null;
            switch(AnonymousClass1.f81886a[r30.ordinal()]) {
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
            Parser<StaticDeviceInfo> r4 = PARSER;
            if (r4 == null) goto L12;
            return r4;
        L12:
            monitor-enter(StaticDeviceInfo.class);
            Parser r5 = PARSER;     // Catch: Throwable -> L16
            if (r5 != null) goto L18;
            r5 = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);     // Catch: Throwable -> L16
            PARSER = r5;     // Catch: Throwable -> L16
        L18:
            monitor-exit(StaticDeviceInfo.class);     // Catch: Throwable -> L16
            return r5;
        L16:
            th = move-exception;
            throw th;
        L25:
            StaticDeviceInfo r6 = DEFAULT_INSTANCE;
            return GeneratedMessageLite.newMessageInfo(r6, "\u0000\u0018\u0001\u0001\u0001\u0018\u0018\u0000\u0002\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ለ\u0004\u0006ለ\u0005\u0007ለ\u0006\bለ\u0007\tဋ\b\nဋ\t\u000bဋ\n\fဋ\u000b\rȚ\u000eဂ\f\u000fဂ\r\u0010ለ\u000e\u0011ဂ\u000f\u0012ለ\u0010\u0013<\u0000\u0014<\u0000\u0015ဇ\u0011\u0016Ț\u0017ဂ\u0012\u0018<\u0000", new Object[]{"platformSpecific_", "platformSpecificCase_", "bitField0_", "bundleId_", "bundleVersion_", "appDebuggable_", "rooted_", "osVersion_", "deviceMake_", "deviceModel_", "webviewUa_", "screenDensity_", "screenWidth_", "screenHeight_", "screenSize_", "stores_", "totalDiskSpace_", "totalRamMemory_", "cpuModel_", "cpuCount_", "gpuModel_", Android.class, Ios.class, "madeWithUnity_", "keyboardLanguages_", "totalDiskSpaceBytes_", Web.class});
        L5:
            throw new UnsupportedOperationException();
        L8:
            return (byte) 1;
        L24:
            return DEFAULT_INSTANCE;
        L28:
            return new Builder(r3);
        L30:
            return new StaticDeviceInfo();
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public Android getAndroid() {
            if (this.platformSpecificCase_ != 19) goto L7;
            return (Android) this.platformSpecific_;
        L7:
            return Android.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean getAppDebuggable() {
            return this.appDebuggable_;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public String getBundleId() {
            return this.bundleId_;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public ByteString getBundleIdBytes() {
            return ByteString.copyFromUtf8(this.bundleId_);
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public String getBundleVersion() {
            return this.bundleVersion_;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public ByteString getBundleVersionBytes() {
            return ByteString.copyFromUtf8(this.bundleVersion_);
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public long getCpuCount() {
            return this.cpuCount_;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public String getCpuModel() {
            return this.cpuModel_;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public ByteString getCpuModelBytes() {
            return ByteString.copyFromUtf8(this.cpuModel_);
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public String getDeviceMake() {
            return this.deviceMake_;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public ByteString getDeviceMakeBytes() {
            return ByteString.copyFromUtf8(this.deviceMake_);
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public String getDeviceModel() {
            return this.deviceModel_;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public ByteString getDeviceModelBytes() {
            return ByteString.copyFromUtf8(this.deviceModel_);
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public String getGpuModel() {
            return this.gpuModel_;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public ByteString getGpuModelBytes() {
            return ByteString.copyFromUtf8(this.gpuModel_);
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public Ios getIos() {
            if (this.platformSpecificCase_ != 20) goto L7;
            return (Ios) this.platformSpecific_;
        L7:
            return Ios.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public String getKeyboardLanguages(int r3) {
            return this.keyboardLanguages_.get(r3);
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public ByteString getKeyboardLanguagesBytes(int r3) {
            return ByteString.copyFromUtf8(this.keyboardLanguages_.get(r3));
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public int getKeyboardLanguagesCount() {
            return this.keyboardLanguages_.size();
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public List<String> getKeyboardLanguagesList() {
            return this.keyboardLanguages_;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean getMadeWithUnity() {
            return this.madeWithUnity_;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public String getOsVersion() {
            return this.osVersion_;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public ByteString getOsVersionBytes() {
            return ByteString.copyFromUtf8(this.osVersion_);
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public PlatformSpecificCase getPlatformSpecificCase() {
            return PlatformSpecificCase.forNumber(this.platformSpecificCase_);
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean getRooted() {
            return this.rooted_;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public int getScreenDensity() {
            return this.screenDensity_;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public int getScreenHeight() {
            return this.screenHeight_;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public int getScreenSize() {
            return this.screenSize_;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public int getScreenWidth() {
            return this.screenWidth_;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public String getStores(int r3) {
            return this.stores_.get(r3);
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public ByteString getStoresBytes(int r3) {
            return ByteString.copyFromUtf8(this.stores_.get(r3));
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public int getStoresCount() {
            return this.stores_.size();
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public List<String> getStoresList() {
            return this.stores_;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public long getTotalDiskSpace() {
            return this.totalDiskSpace_;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public long getTotalDiskSpaceBytes() {
            return this.totalDiskSpaceBytes_;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public long getTotalRamMemory() {
            return this.totalRamMemory_;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public Web getWeb() {
            if (this.platformSpecificCase_ != 24) goto L7;
            return (Web) this.platformSpecific_;
        L7:
            return Web.getDefaultInstance();
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public String getWebviewUa() {
            return this.webviewUa_;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public ByteString getWebviewUaBytes() {
            return ByteString.copyFromUtf8(this.webviewUa_);
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean hasAndroid() {
            if (this.platformSpecificCase_ != 19) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean hasAppDebuggable() {
            if ((this.bitField0_ & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean hasBundleId() {
            if ((this.bitField0_ & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean hasBundleVersion() {
            if ((this.bitField0_ & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean hasCpuCount() {
            if ((this.bitField0_ & 32768) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean hasCpuModel() {
            if ((this.bitField0_ & 16384) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean hasDeviceMake() {
            if ((this.bitField0_ & 32) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean hasDeviceModel() {
            if ((this.bitField0_ & 64) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean hasGpuModel() {
            if ((this.bitField0_ & 65536) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean hasIos() {
            if (this.platformSpecificCase_ != 20) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean hasMadeWithUnity() {
            if ((this.bitField0_ & 131072) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean hasOsVersion() {
            if ((this.bitField0_ & 16) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean hasRooted() {
            if ((this.bitField0_ & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean hasScreenDensity() {
            if ((this.bitField0_ & 256) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean hasScreenHeight() {
            if ((this.bitField0_ & 1024) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean hasScreenSize() {
            if ((this.bitField0_ & 2048) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean hasScreenWidth() {
            if ((this.bitField0_ & 512) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean hasTotalDiskSpace() {
            if ((this.bitField0_ & 4096) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean hasTotalDiskSpaceBytes() {
            if ((this.bitField0_ & 262144) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean hasTotalRamMemory() {
            if ((this.bitField0_ & 8192) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean hasWeb() {
            if (this.platformSpecificCase_ != 24) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfoOrBuilder
        public boolean hasWebviewUa() {
            if ((this.bitField0_ & 128) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        public static Builder newBuilder(StaticDeviceInfo r3) {
            return DEFAULT_INSTANCE.createBuilder(r3);
        }

        public static StaticDeviceInfo parseDelimitedFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (StaticDeviceInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static StaticDeviceInfo parseFrom(ByteBuffer r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (StaticDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static StaticDeviceInfo parseFrom(ByteString r3) throws InvalidProtocolBufferException {
            return (StaticDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static StaticDeviceInfo parseFrom(ByteString r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (StaticDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static StaticDeviceInfo parseFrom(byte[] r3) throws InvalidProtocolBufferException {
            return (StaticDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static StaticDeviceInfo parseFrom(byte[] r3, ExtensionRegistryLite r4) throws InvalidProtocolBufferException {
            return (StaticDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static StaticDeviceInfo parseFrom(InputStream r3) throws IOException {
            return (StaticDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static StaticDeviceInfo parseFrom(InputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (StaticDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }

        public static StaticDeviceInfo parseFrom(CodedInputStream r3) throws IOException {
            return (StaticDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3);
        }

        public static StaticDeviceInfo parseFrom(CodedInputStream r3, ExtensionRegistryLite r4) throws IOException {
            return (StaticDeviceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, r3, r4);
        }
    }

    public interface StaticDeviceInfoOrBuilder extends MessageLiteOrBuilder {
        StaticDeviceInfo.Android getAndroid();

        boolean getAppDebuggable();

        String getBundleId();

        ByteString getBundleIdBytes();

        String getBundleVersion();

        ByteString getBundleVersionBytes();

        long getCpuCount();

        String getCpuModel();

        ByteString getCpuModelBytes();

        String getDeviceMake();

        ByteString getDeviceMakeBytes();

        String getDeviceModel();

        ByteString getDeviceModelBytes();

        String getGpuModel();

        ByteString getGpuModelBytes();

        StaticDeviceInfo.Ios getIos();

        String getKeyboardLanguages(int r3);

        ByteString getKeyboardLanguagesBytes(int r3);

        int getKeyboardLanguagesCount();

        List<String> getKeyboardLanguagesList();

        boolean getMadeWithUnity();

        String getOsVersion();

        ByteString getOsVersionBytes();

        StaticDeviceInfo.PlatformSpecificCase getPlatformSpecificCase();

        boolean getRooted();

        int getScreenDensity();

        int getScreenHeight();

        int getScreenSize();

        int getScreenWidth();

        String getStores(int r3);

        ByteString getStoresBytes(int r3);

        int getStoresCount();

        List<String> getStoresList();

        long getTotalDiskSpace();

        long getTotalDiskSpaceBytes();

        long getTotalRamMemory();

        StaticDeviceInfo.Web getWeb();

        String getWebviewUa();

        ByteString getWebviewUaBytes();

        boolean hasAndroid();

        boolean hasAppDebuggable();

        boolean hasBundleId();

        boolean hasBundleVersion();

        boolean hasCpuCount();

        boolean hasCpuModel();

        boolean hasDeviceMake();

        boolean hasDeviceModel();

        boolean hasGpuModel();

        boolean hasIos();

        boolean hasMadeWithUnity();

        boolean hasOsVersion();

        boolean hasRooted();

        boolean hasScreenDensity();

        boolean hasScreenHeight();

        boolean hasScreenSize();

        boolean hasScreenWidth();

        boolean hasTotalDiskSpace();

        boolean hasTotalDiskSpaceBytes();

        boolean hasTotalRamMemory();

        boolean hasWeb();

        boolean hasWebviewUa();
    }

    static {
    }

    private StaticDeviceInfoOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite r3) {
    }
}
