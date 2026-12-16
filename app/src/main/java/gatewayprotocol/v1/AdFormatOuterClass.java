package gatewayprotocol.v1;

import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.Internal;

/* JADX INFO: loaded from: classes7.dex */
public final class AdFormatOuterClass {

    public static final enum AdFormat extends Enum<AdFormat> implements Internal.EnumLite {
        private static final /* synthetic */ AdFormat[] $VALUES = null;
        public static final AdFormat AD_FORMAT_BANNER = null;
        public static final int AD_FORMAT_BANNER_VALUE = 3;
        public static final AdFormat AD_FORMAT_INTERSTITIAL = null;
        public static final int AD_FORMAT_INTERSTITIAL_VALUE = 1;
        public static final AdFormat AD_FORMAT_MREC = null;
        public static final int AD_FORMAT_MREC_VALUE = 4;
        public static final AdFormat AD_FORMAT_NATIVE = null;
        public static final int AD_FORMAT_NATIVE_VALUE = 5;
        public static final AdFormat AD_FORMAT_REWARDED = null;
        public static final int AD_FORMAT_REWARDED_VALUE = 2;
        public static final AdFormat AD_FORMAT_UNSPECIFIED = null;
        public static final int AD_FORMAT_UNSPECIFIED_VALUE = 0;
        public static final AdFormat UNRECOGNIZED = null;
        private static final Internal.EnumLiteMap<AdFormat> internalValueMap = null;
        private final int value;

        private static final class AdFormatVerifier implements Internal.EnumVerifier {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final Internal.EnumVerifier f81817a = null;

            static {
                f81817a = new AdFormatVerifier();
            }

            private AdFormatVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int r3) {
                if (AdFormat.forNumber(r3) == null) goto L6;
                return true;
            L6:
                return false;
            }
        }

        private static /* synthetic */ AdFormat[] $values() {
            return new AdFormat[]{AD_FORMAT_UNSPECIFIED, AD_FORMAT_INTERSTITIAL, AD_FORMAT_REWARDED, AD_FORMAT_BANNER, AD_FORMAT_MREC, AD_FORMAT_NATIVE, UNRECOGNIZED};
        }

        static {
            AD_FORMAT_UNSPECIFIED = new AdFormat("AD_FORMAT_UNSPECIFIED", 0, 0);
            AD_FORMAT_INTERSTITIAL = new AdFormat("AD_FORMAT_INTERSTITIAL", 1, 1);
            AD_FORMAT_REWARDED = new AdFormat("AD_FORMAT_REWARDED", 2, 2);
            AD_FORMAT_BANNER = new AdFormat("AD_FORMAT_BANNER", 3, 3);
            AD_FORMAT_MREC = new AdFormat("AD_FORMAT_MREC", 4, 4);
            AD_FORMAT_NATIVE = new AdFormat("AD_FORMAT_NATIVE", 5, 5);
            UNRECOGNIZED = new AdFormat("UNRECOGNIZED", 6, -1);
            $VALUES = $values();
            internalValueMap = new AnonymousClass1();
        }

        private AdFormat(String r3, int r4, int r5) {
            super(r3, r4);
            this.value = r5;
        }

        public static AdFormat forNumber(int r3) {
            if (r3 == 0) goto L26;
            if (r3 == 1) goto L24;
            if (r3 == 2) goto L22;
            if (r3 == 3) goto L20;
            if (r3 == 4) goto L18;
            if (r3 == 5) goto L16;
            return null;
        L16:
            return AD_FORMAT_NATIVE;
        L18:
            return AD_FORMAT_MREC;
        L20:
            return AD_FORMAT_BANNER;
        L22:
            return AD_FORMAT_REWARDED;
        L24:
            return AD_FORMAT_INTERSTITIAL;
        L26:
            return AD_FORMAT_UNSPECIFIED;
        }

        public static Internal.EnumLiteMap<AdFormat> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return AdFormatVerifier.f81817a;
        }

        public static AdFormat valueOf(String r3) {
            return (AdFormat) Enum.valueOf(AdFormat.class, r3);
        }

        public static AdFormat[] values() {
            return (AdFormat[]) $VALUES.clone();
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) goto L7;
            return this.value;
        L7:
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static AdFormat valueOf(int r3) {
            return forNumber(r3);
        }
    }

    static {
    }

    private AdFormatOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite r3) {
    }
}
