package com.tiktok.iap.billing;

import android.app.Application;
import android.text.TextUtils;
import com.rareprob.adsengine.ListAdTypeShortCode;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.util.TTReflect;

/* JADX INFO: loaded from: classes6.dex */
public class GPBillVersions {
    private static volatile String sVersion;

    public static final enum GPBillingVer extends Enum<GPBillingVer> {
        private static final /* synthetic */ GPBillingVer[] $VALUES = null;
        public static final GPBillingVer NONE = null;
        public static final GPBillingVer V1 = null;
        public static final GPBillingVer V2_V4 = null;
        public static final GPBillingVer V5_V8 = null;

        static {
            GPBillingVer r3 = new GPBillingVer(ListAdTypeShortCode.NONE, 0);
            NONE = r3;
            GPBillingVer r4 = new GPBillingVer("V1", 1);
            V1 = r4;
            GPBillingVer r5 = new GPBillingVer("V2_V4", 2);
            V2_V4 = r5;
            GPBillingVer r6 = new GPBillingVer("V5_V8", 3);
            V5_V8 = r6;
            $VALUES = new GPBillingVer[]{r3, r4, r5, r6};
        }

        private GPBillingVer(String r3, int r4) {
            super(r3, r4);
        }

        public static GPBillingVer valueOf(String r3) {
            return (GPBillingVer) Enum.valueOf(GPBillingVer.class, r3);
        }

        public static GPBillingVer[] values() {
            return (GPBillingVer[]) $VALUES.clone();
        }
    }

    public GPBillVersions() {
    }

    public static GPBillingVer getMajorVersion() {
        String r3 = getVersion();     // Catch: Throwable -> L17
        if (r3 == null) goto L16;
        int r4 = Integer.parseInt(r3.split("\\.")[0]);     // Catch: Throwable -> L17
        if (r4 == 1) goto L7;
        if (r4 <= 1) goto L14;
        if (r4 >= 5) goto L14;
        return GPBillingVer.V2_V4;
    L14:
        return GPBillingVer.V5_V8;
    L7:
        return GPBillingVer.V1;
    L16:
        return GPBillingVer.NONE;
    }

    public static String getVersion() {
        if (TextUtils.isEmpty(sVersion) == false) goto L5;
        sVersion = readFromMeta();
        if (TextUtils.isEmpty(sVersion) == false) goto L9;
        sVersion = readFromBuildConfig();
        if (TextUtils.isEmpty(sVersion) == false) goto L13;
        return "";
    L13:
        return sVersion;
    L9:
        return sVersion;
    L5:
        return sVersion;
    }

    private static String readFromBuildConfig() {
        String r3 = (String) TTReflect.on("com.android.billingclient.BuildConfig").findField("VERSION_NAME").getValue(null);     // Catch: Throwable -> L10
        if (r3 == null) goto L9;
        if (r3.length() <= 2) goto L9;
        return r3;
    L9:
        return null;
    }

    private static String readFromMeta() {
        Application r3 = TikTokBusinessSdk.getApplicationContext();     // Catch: Throwable -> L12
        if (r3 == null) goto L11;
        r3.getPackageManager().getInstallerPackageName("");     // Catch: Throwable -> L12
        String r4 = r3.getPackageManager().getApplicationInfo(r3.getPackageName(), 128).metaData.getString("com.google.android.play.billingclient.version", null);     // Catch: Throwable -> L12
        if (r4 == null) goto L11;
        if (r4.length() <= 2) goto L11;
        return r4;
    L11:
        return null;
    }
}
