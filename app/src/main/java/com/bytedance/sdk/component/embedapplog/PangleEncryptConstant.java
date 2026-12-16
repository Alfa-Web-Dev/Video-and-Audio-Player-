package com.bytedance.sdk.component.embedapplog;

/* JADX INFO: loaded from: classes2.dex */
public class PangleEncryptConstant {
    public static final int DECRYPT = 2;
    public static final int ENCRYPT = 1;
    public static final int REASON_BASE64 = 3;
    public static final int REASON_CRYPT = 2;
    public static final int REASON_GZIP = 1;
    public static final int REASON_PARAMS_ERROR = 4;
    public static final int REASON_SO_LOAD_FAIL = 6;
    public static final int UNKNOWN = 0;

    public static final enum CryptDataScene extends Enum<CryptDataScene> {
        private static final /* synthetic */ CryptDataScene[] $VALUES = null;
        public static final CryptDataScene APP_LOG = null;
        public static final CryptDataScene BIDDING_TOKEN = null;
        public static final CryptDataScene COMPLIANCE_STATUS = null;
        public static final CryptDataScene DISLIKE = null;
        public static final CryptDataScene DUAL_EVENT = null;
        public static final CryptDataScene GET_ADS = null;
        public static final CryptDataScene JSB_REQUEST = null;
        public static final CryptDataScene REGISTER_STATUS = null;
        public static final CryptDataScene REWARD_VERIFY = null;
        public static final CryptDataScene SETTINGS = null;
        public static final CryptDataScene STATS_LOG = null;
        public static final CryptDataScene STRATEGY = null;
        public static final CryptDataScene UNKNOWN = null;
        private final int value;

        static {
            CryptDataScene r3 = new CryptDataScene("UNKNOWN", 0, 0);
            UNKNOWN = r3;
            CryptDataScene r4 = new CryptDataScene("SETTINGS", 1, 1);
            SETTINGS = r4;
            CryptDataScene r5 = new CryptDataScene("GET_ADS", 2, 2);
            GET_ADS = r5;
            CryptDataScene r6 = new CryptDataScene("APP_LOG", 3, 3);
            APP_LOG = r6;
            CryptDataScene r7 = new CryptDataScene("STATS_LOG", 4, 4);
            STATS_LOG = r7;
            CryptDataScene r8 = new CryptDataScene("REWARD_VERIFY", 5, 5);
            REWARD_VERIFY = r8;
            CryptDataScene r9 = new CryptDataScene("DISLIKE", 6, 6);
            DISLIKE = r9;
            CryptDataScene r10 = new CryptDataScene("BIDDING_TOKEN", 7, 7);
            BIDDING_TOKEN = r10;
            CryptDataScene r11 = new CryptDataScene("DUAL_EVENT", 8, 8);
            DUAL_EVENT = r11;
            CryptDataScene r12 = new CryptDataScene("STRATEGY", 9, 9);
            STRATEGY = r12;
            CryptDataScene r13 = new CryptDataScene("REGISTER_STATUS", 10, 10);
            REGISTER_STATUS = r13;
            CryptDataScene r14 = new CryptDataScene("COMPLIANCE_STATUS", 11, 11);
            COMPLIANCE_STATUS = r14;
            CryptDataScene r15 = new CryptDataScene("JSB_REQUEST", 12, 12);
            JSB_REQUEST = r15;
            $VALUES = new CryptDataScene[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15};
        }

        private CryptDataScene(String r3, int r4, int r5) {
            super(r3, r4);
            this.value = r5;
        }

        public static CryptDataScene valueOf(String r3) {
            return (CryptDataScene) Enum.valueOf(CryptDataScene.class, r3);
        }

        public static CryptDataScene[] values() {
            return (CryptDataScene[]) $VALUES.clone();
        }

        public int value() {
            return this.value;
        }
    }

    public PangleEncryptConstant() {
    }
}
