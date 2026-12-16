package com.pgl.ssdk.ces.out;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class PglSSConfig {
    public static final int COLLECT_MODE_DEFAULT = 0;
    public static final int COLLECT_MODE_ML_MINIMIZE = 1;
    public static final String CUSTOMINFO_KEY_ADS_URL_BACKUP = "key_ads_url_backup";
    public static final String CUSTOMINFO_KEY_ALLOWED_FIELDS = "fields_allowed";
    public static final String CUSTOMINFO_KEY_CHECKCLAZZ = "check_clz";
    public static final String CUSTOMINFO_KEY_IPV6 = "key_ipv6";
    public static final String CUSTOMINFO_KEY_SEC_CONFIG_STR = "sec_config";
    public static final String CUSTOMINFO_KEY_TARGET_IDC = "target-idc";
    public static final String CUSTOMINFO_KEY_TRANSFER_HOST = "key_transfer_host";
    public static final int OVREGION_TYPE_SG = 2;
    public static final int OVREGION_TYPE_UNKNOWN = -1;
    public static final int OVREGION_TYPE_VA = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f58714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f58715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f58716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f58717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, Object> f58718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PglSSCallBack f58719f;

    /* JADX INFO: renamed from: com.pgl.ssdk.ces.out.PglSSConfig$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f58720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f58721b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f58722c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f58723d;

        public Builder() {
            this.f58721b = -1;
            this.f58722c = 0;
        }

        public PglSSConfig build() {
            if (TextUtils.isEmpty(this.f58720a) == false) goto L7;
            return null;
        L7:
            return new PglSSConfig(this.f58720a, this.f58721b, this.f58722c, this.f58723d, null);
        }

        public Builder setAdsdkVersion(String r3) {
            this.f58723d = r3;
            return this;
        }

        public Builder setAppId(String r3) {
            this.f58720a = r3;
            return this;
        }

        public Builder setCollectMode(int r3) {
            this.f58722c = r3;
            return this;
        }

        public Builder setOVRegionType(int r3) {
            this.f58721b = r3;
            return this;
        }
    }

    private PglSSConfig(String r3, int r4, int r5, String r6) {
        this.f58714a = r3;
        this.f58715b = r4;
        this.f58716c = r5;
        this.f58717d = r6;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getAdSdkVersion() {
        return this.f58717d;
    }

    public String getAppId() {
        return this.f58714a;
    }

    public PglSSCallBack getCallBack() {
        return this.f58719f;
    }

    public int getCollectMode() {
        return this.f58716c;
    }

    public Map<String, Object> getCustomInfo() {
        return this.f58718e;
    }

    public int getOVRegionType() {
        return this.f58715b;
    }

    public void setCallBack(PglSSCallBack r3) {
        this.f58719f = r3;
    }

    public void setCustomInfo(Map<String, Object> r3) {
        this.f58718e = r3;
    }

    /* synthetic */ PglSSConfig(String r3, int r4, int r5, String r6, AnonymousClass1 r7) {
        this(r3, r4, r5, r6);
    }
}
