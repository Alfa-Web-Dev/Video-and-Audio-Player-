package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.qam.qam.qam.no.nf;
import com.bytedance.sdk.component.utils.qi;
import com.bytedance.sdk.openadsdk.gow.lej;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class AdSlot {
    public static final int ANCHORED_BANNER = 2;
    public static final int FIX_BANNER = 1;
    public static final int INLINE_BANNER = 3;
    public static final int TYPE_BANNER = 1;
    public static final int TYPE_CACHED_SPLASH = 4;
    public static final int TYPE_FEED = 5;
    public static final int TYPE_FULL_SCREEN_VIDEO = 8;
    public static final int TYPE_INTERACTION_AD = 2;
    public static final int TYPE_OPEN_AD = 3;
    public static final int TYPE_REWARD_VIDEO = 7;
    private int as;
    private String bb;
    private boolean cd;
    private String dvi;
    private int ev;
    private boolean gow;
    private Map<String, Object> hvj;
    private float jdl;
    private int jgs;
    private int lej;
    private boolean mug;
    private int nf;
    private String nih;
    private boolean no;
    private int oe;
    private String qam;
    private String qgq;
    private String qi;
    private String qz;
    private String rmk;
    private float sh;
    private int sks;
    private int szh;
    private int vpf;
    private int wc;
    private long xb;
    private int xi;
    private String xp;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AdSlot$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {
        private boolean bb;
        private String cd;
        private float dvi;
        private int ev;
        private int jdl;
        private int jgs;
        private int lej;
        private boolean mug;
        private int nf;
        private int nih;
        private final int no;
        private float oe;
        private String qam;
        private String qgq;
        private String qi;
        private String qz;
        private String rmk;
        private final boolean sh;
        private Map<String, Object> vpf;
        private final String wc;
        private String xi;
        private String xp;

        public Builder() {
            this.nf = 640;
            this.lej = 320;
            this.sh = true;
            this.jdl = 1;
            this.wc = "";
            this.no = 0;
            this.xi = "defaultUser";
            this.bb = true;
            this.vpf = null;
            this.ev = 1;
        }

        public AdSlot build() {
            AdSlot r3 = new AdSlot(null);
            AdSlot.qam(r3, this.qam);
            AdSlot.qam(r3, this.jdl);
            AdSlot.qam(r3, true);
            AdSlot.nf(r3, this.nf);
            AdSlot.lej(r3, this.lej);
            float r4 = this.dvi;
            if (r4 > 0.0f) goto L5;
            AdSlot.qam(r3, this.nf);
            AdSlot.nf(r3, this.lej);
        L6:
            AdSlot.nf(r3, "");
            AdSlot.sh(r3, 0);
            AdSlot.lej(r3, this.qgq);
            AdSlot.sh(r3, this.xi);
            AdSlot.jdl(r3, this.nih);
            AdSlot.nf(r3, this.bb);
            AdSlot.lej(r3, this.mug);
            AdSlot.jdl(r3, this.cd);
            AdSlot.wc(r3, this.qi);
            AdSlot.no(r3, this.rmk);
            AdSlot.qgq(r3, this.xp);
            AdSlot.xi(r3, this.qz);
            AdSlot.qam(r3, this.vpf);
            AdSlot.wc(r3, this.jgs);
            AdSlot.no(r3, this.ev);
            return r3;
        L5:
            AdSlot.qam(r3, r4);
            AdSlot.nf(r3, this.oe);
            goto L6
        }

        public Builder isExpressAd(boolean r3) {
            this.mug = r3;
            return this;
        }

        public Builder setAdCount(int r3) {
            if (r3 > 0) goto L5;
            r3 = 1;
        L5:
            if (r3 <= 20) goto L7;
            r3 = 20;
        L7:
            this.jdl = r3;
            return this;
        }

        public Builder setAdId(String r3) {
            this.qi = r3;
            return this;
        }

        public Builder setBannerType(int r3) {
            this.ev = r3;
            return this;
        }

        public Builder setCodeId(String r3) {
            this.qam = r3;
            return this;
        }

        public Builder setCreativeId(String r3) {
            this.rmk = r3;
            return this;
        }

        public Builder setDurationSlotType(int r3) {
            this.jgs = r3;
            return this;
        }

        public Builder setExpressViewAcceptedSize(float r3, float r4) {
            this.dvi = r3;
            this.oe = r4;
            return this;
        }

        public Builder setExt(String r3) {
            this.xp = r3;
            return this;
        }

        public Builder setImageAcceptedSize(int r3, int r4) {
            this.nf = r3;
            this.lej = r4;
            return this;
        }

        public Builder setIsAutoPlay(boolean r3) {
            this.bb = r3;
            return this;
        }

        public Builder setMediaExtra(String r3) {
            this.qgq = r3;
            return this;
        }

        public Builder setNativeAdType(int r3) {
            this.nih = r3;
            return this;
        }

        public Builder setRequestExtraMap(Map<String, Object> r3) {
            this.vpf = r3;
            return this;
        }

        public Builder setRewardAmount(int r3) {
            return this;
        }

        public Builder setRewardName(String r3) {
            return this;
        }

        public Builder setSupportDeepLink(boolean r3) {
            return this;
        }

        public Builder setUserData(String r3) {
            this.qz = r3;
            return this;
        }

        public Builder setUserID(String r3) {
            this.xi = r3;
            return this;
        }

        public Builder withBid(String r3) {
            if (TextUtils.isEmpty(r3) == false) goto L6;
            return this;
        L6:
            if (qi.lej() == false) goto L8;
            nf.a(r3);
        L8:
            this.cd = r3;
            return this;
        }
    }

    /* synthetic */ AdSlot(AnonymousClass1 r3) {
        this();
    }

    public static int getPosition(int r3) {
        if (r3 != 1) goto L5;
        return 2;
    L5:
        if (r3 != 2) goto L7;
        return 4;
    L7:
        if (r3 == 3) goto L14;
        if (r3 != 4) goto L10;
        return 5;
    L10:
        if (r3 != 7) goto L12;
        return 5;
    L12:
        if (r3 == 8) goto L20;
        return 3;
    L20:
        return 5;
    L14:
        return 5;
    }

    public static AdSlot getSlot(JSONObject r11) {
        if (r11 != null) goto L5;
        return null;
    L5:
        Builder r3 = new Builder();
        int r4 = r11.optInt("mImgAcceptedWidth", 640);     // Catch: Exception -> L8
        int r5 = r11.optInt("mImgAcceptedHeight", 320);     // Catch: Exception -> L8
        double r8 = r11.optDouble("mExpressViewAcceptedWidth", 0.0d);     // Catch: Exception -> L8
        double r6 = r11.optDouble("mExpressViewAcceptedHeight", 0.0d);     // Catch: Exception -> L8
        r3.setCodeId(r11.optString("mCodeId", null));     // Catch: Exception -> L8
        r3.setAdCount(r11.optInt("mAdCount", 1));     // Catch: Exception -> L8
        r3.setIsAutoPlay(r11.optBoolean("mIsAutoPlay"));     // Catch: Exception -> L8
        r3.setImageAcceptedSize(r4, r5);     // Catch: Exception -> L8
        r3.setExpressViewAcceptedSize(Double.valueOf(r8).floatValue(), Double.valueOf(r6).floatValue());     // Catch: Exception -> L8
        r3.setSupportDeepLink(r11.optBoolean("mSupportDeepLink", false));     // Catch: Exception -> L8
        r3.setRewardName(r11.optString("mRewardName", null));     // Catch: Exception -> L8
        r3.setRewardAmount(r11.optInt("mRewardAmount"));     // Catch: Exception -> L8
        r3.setMediaExtra(r11.optString("mMediaExtra", null));     // Catch: Exception -> L8
        r3.setUserID(r11.optString("mUserID", null));     // Catch: Exception -> L8
        r3.setNativeAdType(r11.optInt("mNativeAdType"));     // Catch: Exception -> L8
        r3.isExpressAd(r11.optBoolean("mIsExpressAd"));     // Catch: Exception -> L8
        r3.withBid(r11.optString("mBidAdm"));     // Catch: Exception -> L8
        r3.setAdId(r11.optString("mAdId"));     // Catch: Exception -> L8
        r3.setCreativeId(r11.optString("mCreativeId"));     // Catch: Exception -> L8
        r3.setExt(r11.optString("mExt"));     // Catch: Exception -> L8
        r3.setMediaExtra(r11.optString("mMediaExtra"));     // Catch: Exception -> L8
        r3.setBannerType(r11.optInt("mBannerType"));     // Catch: Exception -> L8
    L10:
        AdSlot r7 = r3.build();
        r7.setDurationSlotType(r11.optInt("mDurationSlotType"));
        return r7;
    L8:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07c", "euoemQyo", "XOs5pg+zfQ==", 377);
        goto L10
    }

    static /* synthetic */ int jdl(AdSlot r3, int r4) {
        r3.oe = r4;
        return r4;
    }

    static /* synthetic */ int lej(AdSlot r3, int r4) {
        r3.lej = r4;
        return r4;
    }

    static /* synthetic */ float nf(AdSlot r3, float r4) {
        r3.jdl = r4;
        return r4;
    }

    static /* synthetic */ int no(AdSlot r3, int r4) {
        r3.sks = r4;
        return r4;
    }

    static /* synthetic */ float qam(AdSlot r3, float r4) {
        r3.sh = r4;
        return r4;
    }

    static /* synthetic */ String qgq(AdSlot r3, String r4) {
        r3.qz = r4;
        return r4;
    }

    static /* synthetic */ int sh(AdSlot r3, int r4) {
        r3.xi = r4;
        return r4;
    }

    static /* synthetic */ int wc(AdSlot r3, int r4) {
        r3.as = r4;
        return r4;
    }

    static /* synthetic */ String xi(AdSlot r3, String r4) {
        r3.bb = r4;
        return r4;
    }

    public int getAdCount() {
        return this.wc;
    }

    public String getAdId() {
        return this.rmk;
    }

    public int getBannerType() {
        return this.sks;
    }

    public String getBidAdm() {
        return this.qi;
    }

    public int getCacheScene() {
        return this.szh;
    }

    public long getCacheTime() {
        return this.xb;
    }

    public String getCodeId() {
        return this.qam;
    }

    public String getCreativeId() {
        return this.xp;
    }

    public int getDurationSlotType() {
        return this.as;
    }

    public float getExpressViewAcceptedHeight() {
        return this.jdl;
    }

    public float getExpressViewAcceptedWidth() {
        return this.sh;
    }

    public String getExt() {
        return this.qz;
    }

    public int getImgAcceptedHeight() {
        return this.lej;
    }

    public int getImgAcceptedWidth() {
        return this.nf;
    }

    public int getIsRotateBanner() {
        return this.vpf;
    }

    public String getMediaExtra() {
        return this.nih;
    }

    @Nullable
    public Map<String, Object> getRequestExtraMap() {
        return this.hvj;
    }

    public int getRewardAmount() {
        return this.xi;
    }

    public String getRewardName() {
        return this.qgq;
    }

    public int getRotateOrder() {
        return this.ev;
    }

    public int getRotateTime() {
        return this.jgs;
    }

    public String getUserData() {
        return this.bb;
    }

    public String getUserID() {
        return this.dvi;
    }

    public boolean isAutoPlay() {
        return this.mug;
    }

    public boolean isExpressAd() {
        return this.cd;
    }

    public boolean isPreload() {
        return this.gow;
    }

    public boolean isSupportDeepLink() {
        return this.no;
    }

    public void setAdCount(int r3) {
        this.wc = r3;
    }

    public void setCacheScene(int r3) {
        this.szh = r3;
    }

    public void setCacheTime(long r3) {
        this.xb = r3;
    }

    public void setDurationSlotType(int r3) {
        this.as = r3;
    }

    public void setExpressViewAccepted(float r3, float r4) {
        this.sh = r3;
        this.jdl = r4;
    }

    public void setIsRotateBanner(int r3) {
        this.vpf = r3;
    }

    public void setPreload(boolean r3) {
        this.gow = r3;
    }

    public void setRotateOrder(int r3) {
        this.ev = r3;
    }

    public void setRotateTime(int r3) {
        this.jgs = r3;
    }

    public void setUserData(String r3) {
        this.bb = r3;
    }

    public JSONObject toJsonObj() {
        JSONObject r3 = new JSONObject();
        r3.put("mCodeId", this.qam);     // Catch: Exception -> L5
        r3.put("mAdCount", this.wc);     // Catch: Exception -> L5
        r3.put("mIsAutoPlay", this.mug);     // Catch: Exception -> L5
        r3.put("mImgAcceptedWidth", this.nf);     // Catch: Exception -> L5
        r3.put("mImgAcceptedHeight", this.lej);     // Catch: Exception -> L5
        r3.put("mExpressViewAcceptedWidth", this.sh);     // Catch: Exception -> L5
        r3.put("mExpressViewAcceptedHeight", this.jdl);     // Catch: Exception -> L5
        r3.put("mSupportDeepLink", this.no);     // Catch: Exception -> L5
        r3.put("mRewardName", this.qgq);     // Catch: Exception -> L5
        r3.put("mRewardAmount", this.xi);     // Catch: Exception -> L5
        r3.put("mMediaExtra", this.nih);     // Catch: Exception -> L5
        r3.put("mUserID", this.dvi);     // Catch: Exception -> L5
        r3.put("mNativeAdType", this.oe);     // Catch: Exception -> L5
        r3.put("mIsExpressAd", this.cd);     // Catch: Exception -> L5
        r3.put("mAdId", this.rmk);     // Catch: Exception -> L5
        r3.put("mCreativeId", this.xp);     // Catch: Exception -> L5
        r3.put("mExt", this.qz);     // Catch: Exception -> L5
        r3.put("mBidAdm", this.qi);     // Catch: Exception -> L5
        r3.put("mUserData", this.bb);     // Catch: Exception -> L5
        r3.put("mDurationSlotType", this.as);     // Catch: Exception -> L5
        r3.put("mBannerType", this.sks);     // Catch: Exception -> L5
        return r3;
    L5:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07c", "euoemQyo", "T+EHhgyyRsWK", 339);
        return r3;
    }

    public String toString() {
        return super.toString();
    }

    private AdSlot() {
        this.mug = true;
        this.cd = false;
        this.vpf = 0;
        this.jgs = 0;
        this.ev = 0;
        this.sks = 1;
    }

    static /* synthetic */ String jdl(AdSlot r3, String r4) {
        r3.qi = r4;
        return r4;
    }

    static /* synthetic */ String lej(AdSlot r3, String r4) {
        r3.nih = r4;
        return r4;
    }

    static /* synthetic */ int nf(AdSlot r3, int r4) {
        r3.nf = r4;
        return r4;
    }

    static /* synthetic */ String no(AdSlot r3, String r4) {
        r3.xp = r4;
        return r4;
    }

    static /* synthetic */ int qam(AdSlot r3, int r4) {
        r3.wc = r4;
        return r4;
    }

    static /* synthetic */ String sh(AdSlot r3, String r4) {
        r3.dvi = r4;
        return r4;
    }

    static /* synthetic */ String wc(AdSlot r3, String r4) {
        r3.rmk = r4;
        return r4;
    }

    static /* synthetic */ boolean lej(AdSlot r3, boolean r4) {
        r3.cd = r4;
        return r4;
    }

    static /* synthetic */ String nf(AdSlot r3, String r4) {
        r3.qgq = r4;
        return r4;
    }

    static /* synthetic */ String qam(AdSlot r3, String r4) {
        r3.qam = r4;
        return r4;
    }

    static /* synthetic */ boolean nf(AdSlot r3, boolean r4) {
        r3.mug = r4;
        return r4;
    }

    static /* synthetic */ Map qam(AdSlot r3, Map r4) {
        r3.hvj = r4;
        return r4;
    }

    static /* synthetic */ boolean qam(AdSlot r3, boolean r4) {
        r3.no = r4;
        return r4;
    }
}
